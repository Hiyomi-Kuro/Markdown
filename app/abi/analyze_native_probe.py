#!/usr/bin/env python3
"""Build a source/descriptor/error/owner audit for the Markdown native probe."""

from __future__ import annotations

import argparse
import collections
import csv
import json
import pathlib
import re
import struct
import sys
from typing import Any


_SOURCE_TEXT_CACHE: dict[pathlib.Path, list[str]] = {}


def read_csv(path: pathlib.Path) -> list[dict[str, str]]:
    if not path.is_file():
        return []
    with path.open(encoding="utf-8-sig", newline="") as stream:
        return list(csv.DictReader(stream))


def write_csv(path: pathlib.Path, fields: list[str], rows: list[dict[str, Any]]) -> None:
    path.parent.mkdir(parents=True, exist_ok=True)
    with path.open("w", encoding="utf-8-sig", newline="") as stream:
        writer = csv.DictWriter(stream, fieldnames=fields, extrasaction="ignore")
        writer.writeheader()
        for row in rows:
            writer.writerow({key: row.get(key, "") for key in fields})


def normalize_source(value: str) -> str:
    value = value.replace("\\", "/")
    marker = "/src/recovered/java/"
    if marker in value:
        return value.split(marker, 1)[1]
    return value.lstrip("./")


def descriptor_for_java_path(source: str) -> str:
    source = normalize_source(source)
    if not source.endswith(".java"):
        return ""
    binary = source[:-5].replace("/", "$") if "$" in source else source[:-5].replace("/", "/")
    # A top-level source path maps to a package descriptor. Descriptor-named
    # Outer$Inner.java files already carry their binary-name separator.
    if "/" in binary:
        package, simple = binary.rsplit("/", 1)
        binary = package + "/" + simple.replace("$", "$")
    return f"L{binary};"


def parse_diagnostics(log_path: pathlib.Path, project_root: pathlib.Path) -> tuple[list[dict[str, Any]], int | None, int]:
    lines = log_path.read_text(encoding="utf-8", errors="replace").splitlines()
    task_name = "> Task :app:compileDebugJavaWithJavac"
    task_start = next((i for i, line in enumerate(lines) if line.strip() == task_name), 0)
    end = next(
        (i for i in range(task_start, len(lines)) if re.match(r"^\s*[\d,]+ errors$", lines[i])),
        len(lines),
    )
    # Javac can emit the first diagnostic just before Gradle prints the
    # compile-task banner. Include the output after the previous task marker,
    # then stop at Javac's own summary so Gradle's nested exception copy is not
    # parsed a second time.
    prior_task_markers = [i for i in range(task_start) if lines[i].lstrip().startswith("> Task ")]
    parse_start = prior_task_markers[-1] if prior_task_markers else task_start
    task_lines = lines[parse_start : min(end + 1, len(lines))]
    rows: dict[tuple[Any, ...], dict[str, Any]] = {}
    for i, line in enumerate(task_lines):
        match = re.match(r"^\s*(.+\.java):(\d+): error: (.+)$", line)
        if not match:
            continue
        raw_path, line_number, message = match.groups()
        symbol = ""
        location = ""
        for following in task_lines[i + 1 : i + 6]:
            if re.match(r"^\s*.+\.java:\d+: error:", following):
                break
            symbol_match = re.match(r"^\s*symbol:\s*(.+)$", following)
            location_match = re.match(r"^\s*location:\s*(.+)$", following)
            if symbol_match:
                symbol = symbol_match.group(1).strip()
            if location_match:
                location = location_match.group(1).strip()
        source = normalize_source(raw_path)
        key = (source, int(line_number), message.strip(), symbol, location)
        rows.setdefault(
            key,
            {
                "sourceFile": source,
                "line": int(line_number),
                "error": message.strip(),
                "symbol": symbol,
                "location": location,
                "rawPath": raw_path,
                "sourceLine": source_line(project_root, source, int(line_number)),
                "rawOccurrenceCount": 0,
            },
        )
        rows[key]["rawOccurrenceCount"] += 1
    raw_diagnostic_count = sum(
        1 for line in task_lines if re.match(r"^\s*.+\.java:\d+: error: .+$", line)
    )
    summary = next(
        (int(m.group(1).replace(",", "")) for line in task_lines if (m := re.match(r"^\s*([\d,]+) errors$", line))),
        None,
    )
    return list(rows.values()), summary, raw_diagnostic_count


def source_line(project_root: pathlib.Path, source: str, number: int) -> str:
    path = project_root / "migration/native-probe/app/src/recovered/java" / pathlib.PurePosixPath(source)
    if not path.is_file():
        return ""
    if path not in _SOURCE_TEXT_CACHE:
        _SOURCE_TEXT_CACHE[path] = path.read_text(encoding="utf-8", errors="replace").splitlines()
    lines = _SOURCE_TEXT_CACHE[path]
    return lines[number - 1].strip()[:500] if 1 <= number <= len(lines) else ""


def classify(error: str) -> str:
    text = error.lower()
    if "cannot find symbol" in text or text.startswith("package "):
        return "symbol_resolution"
    if "does not override" in text or "cannot implement" in text or "cannot override" in text:
        return "override_or_interface_abi"
    if "non-static variable this" in text or "non-static variable super" in text or "non-static variable r" in text:
        return "enclosing_instance_or_static_context"
    if "cannot inherit from final" in text or "has private access" in text or "has protected access" in text or "not an enclosing class" in text:
        return "owner_visibility_or_hierarchy"
    if "incompatible types" in text or "bad type in conditional" in text or "incomparable types" in text:
        return "type_or_erasure_mismatch"
    if "must be first statement in constructor" in text:
        return "constructor_chain_or_capture"
    if "abstract method" in text or "abstract; cannot be instantiated" in text:
        return "abstract_api_mismatch"
    if "does not exist" in text:
        return "package_or_dependency"
    return "other"


def owner_context(location: str, package: str, source_file: str = "") -> tuple[str, str]:
    match = re.match(r"(?:class|interface|enum)\s+([\w.$]+)", location)
    if not match:
        return "", ""
    name = match.group(1)
    outer = pathlib.PurePosixPath(source_file).stem if source_file else ""
    if "." in name:
        first, nested = name.split(".", 1)
        if outer and first == outer:
            # Javac may describe an owner as `class i.g`; the source owner is
            # i.java, with binary descriptor Lpkg/i$g;.
            binary = f"{package + '/' if package else ''}{first}${nested.replace('.', '$')}"
            return (f"{package.replace('/', '.')}.{name}" if package else name), f"L{binary};"
        return name, ""
    binary = f"{package + '/' if package else ''}{name}"
    return (f"{package.replace('/', '.')}.{name}" if package else name), f"L{binary};"


def required_method_owner(project_root: pathlib.Path, source_file: str, package: str, simple_name: str) -> str:
    """Resolve a compiler-rendered interface/class simple name when source evidence permits."""
    source_root = project_root / "migration/native-probe/app/src/recovered/java"
    source_path = source_root / pathlib.PurePosixPath(source_file)
    source_text = source_path.read_text(encoding="utf-8", errors="replace") if source_path.is_file() else ""
    imported = re.findall(rf"(?m)^\s*import\s+([\w.]+\.{re.escape(simple_name)})\s*;", source_text)
    qualified = re.findall(rf"\b([\w.]+\.{re.escape(simple_name)})\b", source_text)
    candidates = list(dict.fromkeys(imported + qualified))
    for candidate in candidates:
        owner_path = source_root / pathlib.Path(*candidate.split("."))
        if owner_path.with_suffix(".java").is_file():
            return "L" + candidate.replace(".", "/") + ";"
    local_path = source_root / pathlib.Path(*package.split("/")) / f"{simple_name}.java" if package else source_root / f"{simple_name}.java"
    if local_path.is_file():
        return "L" + (package + "/" if package else "") + simple_name + ";"
    return ""


def parse_class(path: pathlib.Path) -> dict[str, Any] | None:
    """Read enough class-file structure to verify this_class, ABI members, and InnerClasses."""
    data = path.read_bytes()
    if len(data) < 10 or data[:4] != b"\xca\xfe\xba\xbe":
        return None
    offset = 8
    count = struct.unpack_from(">H", data, offset)[0]
    offset += 2
    cp: list[Any] = [None] * count
    index = 1
    while index < count:
        tag = data[offset]
        offset += 1
        if tag == 1:
            size = struct.unpack_from(">H", data, offset)[0]
            offset += 2
            cp[index] = (tag, data[offset : offset + size].decode("utf-8", "replace"))
            offset += size
        elif tag in (3, 4):
            cp[index] = (tag, data[offset : offset + 4])
            offset += 4
        elif tag in (5, 6):
            cp[index] = (tag, data[offset : offset + 8])
            offset += 8
            index += 1
        elif tag in (7, 8, 16, 19, 20):
            cp[index] = (tag, struct.unpack_from(">H", data, offset)[0])
            offset += 2
        elif tag in (9, 10, 11, 12, 17, 18):
            cp[index] = (tag, struct.unpack_from(">HH", data, offset))
            offset += 4
        elif tag == 15:
            cp[index] = (tag, data[offset : offset + 3])
            offset += 3
        else:
            return None
        index += 1

    def utf8(i: int) -> str:
        item = cp[i] if 0 < i < len(cp) else None
        return item[1] if item and item[0] == 1 else ""

    def class_name(i: int) -> str:
        item = cp[i] if 0 < i < len(cp) else None
        return utf8(item[1]) if item and item[0] == 7 else ""

    access, this_index, super_index = struct.unpack_from(">HHH", data, offset)
    offset += 6
    interfaces_count = struct.unpack_from(">H", data, offset)[0]
    offset += 2
    interfaces = []
    for _ in range(interfaces_count):
        interfaces.append(class_name(struct.unpack_from(">H", data, offset)[0]))
        offset += 2

    def read_members(position: int) -> tuple[list[dict[str, str]], int]:
        size = struct.unpack_from(">H", data, position)[0]
        position += 2
        members = []
        for _ in range(size):
            flags, name_index, descriptor_index, attr_count = struct.unpack_from(">HHHH", data, position)
            position += 8
            members.append({"name": utf8(name_index), "descriptor": utf8(descriptor_index), "access": f"0x{flags:04x}"})
            for _ in range(attr_count):
                _, attr_len = struct.unpack_from(">HI", data, position)
                position += 6 + attr_len
        return members, position

    fields, offset = read_members(offset)
    methods, offset = read_members(offset)
    attribute_count = struct.unpack_from(">H", data, offset)[0]
    offset += 2
    inner_classes = []
    enclosing_method = ""
    for _ in range(attribute_count):
        name_index, length = struct.unpack_from(">HI", data, offset)
        offset += 6
        name = utf8(name_index)
        end = offset + length
        if name == "InnerClasses" and length >= 2:
            n = struct.unpack_from(">H", data, offset)[0]
            cursor = offset + 2
            for _ in range(n):
                inner, outer, inner_name, flags = struct.unpack_from(">HHHH", data, cursor)
                cursor += 8
                inner_classes.append({"inner": class_name(inner), "outer": class_name(outer), "name": utf8(inner_name), "access": f"0x{flags:04x}"})
        elif name == "EnclosingMethod" and length == 4:
            class_index, method_index = struct.unpack_from(">HH", data, offset)
            enclosing_method = f"{class_name(class_index)}#{method_index}"
        offset = end
    internal = class_name(this_index)
    return {
        "descriptor": f"L{internal};" if internal else "",
        "internalName": internal,
        "super": class_name(super_index),
        "interfaces": interfaces,
        "access": f"0x{access:04x}",
        "fields": fields,
        "methods": methods,
        "innerClasses": inner_classes,
        "enclosingMethod": enclosing_method,
        "path": str(path),
    }


def scan_class_outputs(project_root: pathlib.Path) -> tuple[list[dict[str, Any]], str]:
    candidates = [
        project_root / "migration/native-probe/app/build/intermediates/javac/debug/compileDebugJavaWithJavac/classes",
        project_root / "migration/native-probe/app/build/tmp/kotlin-classes/debug",
    ]
    roots = [path for path in candidates if path.is_dir()]
    records: list[dict[str, Any]] = []
    for root in roots:
        for path in root.rglob("*.class"):
            info = parse_class(path)
            if not info:
                continue
            expected_path = info["internalName"] + ".class"
            actual = path.relative_to(root).as_posix()
            records.append(
                {
                    "descriptor": info["descriptor"],
                    "classPath": actual,
                    "pathMatchesThisClass": actual.casefold() == expected_path.casefold(),
                    "caseOnlyPathMismatch": actual.casefold() == expected_path.casefold() and actual != expected_path,
                    "super": info["super"],
                    "fields": info["fields"],
                    "methods": info["methods"],
                    "innerClasses": info["innerClasses"],
                    "enclosingMethod": info["enclosingMethod"],
                }
            )
    status = "class_outputs_scanned" if roots else "no_class_output_directory"
    return records, status


def parse_classpath_file(path: pathlib.Path | None) -> tuple[list[str], dict[str, list[tuple[str, str]]]]:
    classpath: list[str] = []
    artifacts: dict[str, list[tuple[str, str]]] = collections.defaultdict(list)
    if path and path.is_file():
        for line in path.read_text(encoding="utf-8", errors="replace").splitlines():
            if line.startswith("CLASSPATH|"):
                classpath.append(line.split("|", 1)[1])
            elif line.startswith("ARTIFACT|"):
                _, configuration, component, artifact_path = line.split("|", 3)
                artifacts[configuration].append((component, artifact_path))
    return classpath, artifacts


def main() -> int:
    script = pathlib.Path(__file__).resolve()
    root_default = script.parents[2]
    parser = argparse.ArgumentParser()
    parser.add_argument("--project-root", type=pathlib.Path, default=root_default)
    parser.add_argument("--log", type=pathlib.Path, default=pathlib.Path("migration/reports/native-probe-clean-round179.txt"))
    parser.add_argument("--classpath-file", type=pathlib.Path, default=pathlib.Path("migration/reports/native-probe-resolved-classpath-round188-complete.txt"))
    parser.add_argument("--output-dir", type=pathlib.Path, default=pathlib.Path("migration/analysis"))
    args = parser.parse_args()
    root = args.project_root.resolve()
    log = args.log if args.log.is_absolute() else root / args.log
    log_label = log.relative_to(root).as_posix() if log.is_relative_to(root) else str(log)
    out = args.output_dir if args.output_dir.is_absolute() else root / args.output_dir
    classpath_file = args.classpath_file
    if not classpath_file.is_absolute():
        classpath_file = root / classpath_file
    if not classpath_file.is_file():
        parser.error(f"Resolved compile/runtime classpath evidence is required: {classpath_file}")

    inventory = root / "migration/inventory"
    descriptor_rows = read_csv(inventory / "complete-descriptor-source-map.csv")
    smali_rows = [row for row in descriptor_rows if row.get("DescriptorClass") == "original Smali"]
    source_rows = read_csv(inventory / "native-probe-source-ownership.csv")
    published_rows = read_csv(inventory / "published-artifact-class-index.csv")
    aliases = read_csv(inventory / "native-probe-class-aliases-existing.csv")
    source_root = root / "migration/native-probe/app/src/recovered/java"
    dependencies = [line.strip() for line in (inventory / "native-probe-dependencies.txt").read_text(encoding="utf-8", errors="replace").splitlines() if line.strip()]
    classpath, artifact_resolutions = parse_classpath_file(classpath_file)

    source_descriptors: dict[str, list[dict[str, str]]] = collections.defaultdict(list)
    for row in source_rows:
        source_descriptors[row.get("JadxSourceCandidate", "").replace("\\", "/")].append(row)
    descriptor_by_candidate: dict[str, list[dict[str, str]]] = collections.defaultdict(list)
    for row in smali_rows:
        candidate = row.get("JadxSourceCandidate", "").replace("\\", "/")
        if candidate:
            descriptor_by_candidate[candidate].append(row)

    diagnostics, javac_summary, raw_diagnostic_count = parse_diagnostics(log, root)
    error_nodes = []
    ranking = collections.Counter()
    raw_ranking = collections.Counter()
    ranking_files: dict[str, set[str]] = collections.defaultdict(set)
    ranking_categories: dict[str, collections.Counter[str]] = collections.defaultdict(collections.Counter)
    for index, item in enumerate(diagnostics):
        category = classify(item["error"])
        package = item["sourceFile"].rsplit("/", 1)[0] if "/" in item["sourceFile"] else ""
        source_descriptors_for_file = (
            source_descriptors.get(item["sourceFile"], [])
            or descriptor_by_candidate.get(item["sourceFile"], [])
        )
        descriptor_candidates = sorted({row.get("Descriptor", "") for row in source_descriptors_for_file if row.get("Descriptor")})
        smali_evidence = sorted({row.get("OriginalSmaliFile", "") for row in source_descriptors_for_file if row.get("OriginalSmaliFile")})
        context_name, context_descriptor = owner_context(item["location"], package, item["sourceFile"])
        missing_method = re.search(
            r"does not override abstract method\s+(.+?)\s+in\s+([A-Za-z_$][\w$]*)$",
            item["error"],
        )
        required_method = missing_method.group(1) if missing_method else ""
        required_simple_owner = missing_method.group(2) if missing_method else ""
        required_owner_descriptor = (
            required_method_owner(root, item["sourceFile"], package, required_simple_owner)
            if required_simple_owner
            else ""
        )
        if missing_method:
            api_owner = required_owner_descriptor or required_simple_owner
            root_key = f"{category}|required:{api_owner}->{required_method}"
        else:
            root_key = f"{category}|{context_descriptor or item['location'] or item['symbol'] or item['error']}"
        ranking[root_key] += 1
        raw_ranking[root_key] += item.get("rawOccurrenceCount", 1)
        ranking_files[root_key].add(item["sourceFile"])
        ranking_categories[root_key][category] += 1
        error_nodes.append(
            {
                "id": f"javac-{index + 1}",
                **item,
                "category": category,
                "sourceDescriptors": descriptor_candidates,
                "smaliEvidence": smali_evidence,
                "upstreamOwner": context_name,
                "upstreamOwnerDescriptorCandidate": context_descriptor,
                "requiredMethod": required_method,
                "requiredMethodOwnerDescriptorCandidate": required_owner_descriptor,
                "requiredMethodOwnerSmaliEvidence": sorted({
                    row.get("OriginalSmaliFile", "")
                    for row in descriptor_rows
                    if row.get("Descriptor") == required_owner_descriptor and row.get("OriginalSmaliFile")
                }) if required_owner_descriptor else [],
                "rawOccurrenceCount": item.get("rawOccurrenceCount", 1),
                "rootCauseCluster": root_key,
                "classpath": {
                    "compileConfiguration": "debugCompileClasspath",
                    "declaredScope": "compileOnly for native-probe-dependencies.txt coordinates",
                    "dependencyManifest": "migration/inventory/native-probe-dependencies.txt",
                    "resolvedClasspathEvidence": str(classpath_file.relative_to(root) if classpath_file and classpath_file.is_relative_to(root) else classpath_file or "unresolved"),
                },
                "verification": verification_for(category),
            }
        )

    ranking_rows = []
    for root_key, count in ranking.most_common():
        category, owner = root_key.split("|", 1)
        files = sorted(ranking_files[root_key])
        priority = "P1" if len(files) >= 10 or count >= 50 else "P2" if len(files) >= 3 or count >= 10 else "P3"
        ranking_rows.append(
            {
                "Priority": priority,
                "RootCauseCandidate": owner,
                "Category": category,
                "DiagnosticCount": count,
                "UniqueDiagnosticCount": count,
                "RawDiagnosticCount": raw_ranking[root_key],
                "AffectedFileCount": len(files),
                "AffectedFiles": ";".join(files[:80]),
                "Evidence": f"{log_label} first Javac diagnostic block, deduplicated by source/line/message/symbol/location; shared method owner is a propagation candidate",
                "Verification": (
                    "Compare the abstract erased method, each implementer's source and exact Smali bridge; verify bridge casts and typed target before restoring it."
                    if "required:" in owner
                    else verification_for(category)
                ),
            }
        )

    # Exact same-descriptor source/dependency candidates; a match is not ABI proof.
    artifact_by_descriptor = {row.get("Descriptor", ""): row for row in published_rows}
    collision_rows = []
    for source in source_rows:
        descriptor = source.get("Descriptor", "")
        artifact = artifact_by_descriptor.get(descriptor)
        if not artifact:
            continue
        candidate_coordinates = set(re.findall(
            r"([A-Za-z0-9_.-]+:[A-Za-z0-9_.-]+:[A-Za-z0-9_.+-]+)",
            artifact.get("PublishedArtifactClassCandidates", ""),
        ))
        compile_matches = [
            f"{component} | {artifact_path}"
            for component, artifact_path in artifact_resolutions.get("debugCompileClasspath", [])
            if component in candidate_coordinates
        ]
        runtime_matches = [
            f"{component} | {artifact_path}"
            for component, artifact_path in artifact_resolutions.get("debugRuntimeClasspath", [])
            if component in candidate_coordinates
        ]
        collision_rows.append(
            {
                "Descriptor": descriptor,
                "RecoveredSourceCandidate": source.get("JadxSourceCandidate", ""),
                "ProbeDisposition": source.get("ProbeDisposition", ""),
                "PublishedArtifactCandidates": artifact.get("PublishedArtifactClassCandidates", ""),
                "CandidateCount": artifact.get("CandidateCount", ""),
                "ResolvedCompileArtifactMatches": ";".join(compile_matches),
                "ResolvedRuntimeArtifactMatches": ";".join(runtime_matches),
                "ResolvedClasspathEvidence": str(classpath_file.relative_to(root) if classpath_file and classpath_file.is_relative_to(root) else classpath_file or "not captured"),
                "OwnerDecision": "UNRESOLVED_SAME_DESCRIPTOR_CANDIDATE",
                "RequiredEvidence": "Compare Smali, actual resolved class methods/fields/super/interfaces and call sites; then select one runtime provider",
            }
        )

    # Heuristic package/class roots: report a fully qualified-looking reference
    # whose first segment is also a type in this package and a package on disk.
    declarations_by_package: dict[str, set[str]] = collections.defaultdict(set)
    for source in sorted(source_root.rglob("*.java")):
        text = source.read_text(encoding="utf-8", errors="replace")
        match = re.search(r"(?m)^\s*package\s+([\w.]+)\s*;", text)
        package = match.group(1) if match else ""
        for declaration in re.finditer(r"\b(?:class|interface|enum|record)\s+([A-Za-z_$][\w$]*)", text):
            declarations_by_package[package].add(declaration.group(1))
    collision_package_rows = []
    for source in sorted(source_root.rglob("*.java")):
        text = source.read_text(encoding="utf-8", errors="replace")
        match = re.search(r"(?m)^\s*package\s+([\w.]+)\s*;", text)
        package = match.group(1) if match else ""
        package_path = source_root / pathlib.Path(*package.split(".")) if package else source_root
        for occurrence in re.finditer(r"(?<![\w$])([A-Za-z_$][\w$]*)\.([A-Za-z_$][\w$]*)\b", text):
            root_name, child = occurrence.groups()
            child_package = source_root / root_name
            child_java = child_package / f"{child}.java"
            if root_name not in declarations_by_package.get(package, set()) or not child_java.is_file():
                continue
            line = text.count("\n", 0, occurrence.start()) + 1
            collision_package_rows.append(
                {
                    "SourceFile": source.relative_to(source_root).as_posix(),
                    "Line": line,
                    "ShadowingType": f"{package}.{root_name}" if package else root_name,
                    "ExpectedPackageChild": f"{root_name}.{child}",
                    "ExpectedDescriptorCandidate": descriptor_for_java_path(f"{root_name}/{child}.java"),
                    "Context": " ".join(text.splitlines()[line - 1].strip().split())[:500],
                    "Evidence": "same-package type shares the package root; verify source resolution against Smali before repair",
                }
            )

    class_records, class_scan_status = scan_class_outputs(root)
    compiled_by_descriptor: dict[str, list[dict[str, Any]]] = collections.defaultdict(list)
    for record in class_records:
        compiled_by_descriptor[record["descriptor"]].append(record)
    source_output_rows = []
    for source in source_rows:
        descriptor = source.get("Descriptor", "")
        records = compiled_by_descriptor.get(descriptor, [])
        if records:
            for record in records:
                source_output_rows.append(
                    {
                        "Descriptor": descriptor,
                        "SourceCandidate": source.get("JadxSourceCandidate", ""),
                        "ProbeDisposition": source.get("ProbeDisposition", ""),
                        "ClassOutput": record["classPath"],
                        "ThisClassDescriptor": record["descriptor"],
                        "PathMatchesThisClass": record["pathMatchesThisClass"],
                        "InnerClassesEntryCount": len(record["innerClasses"]),
                        "VerificationStatus": "CLASS_FOUND",
                    }
                )
        else:
            source_output_rows.append(
                {
                    "Descriptor": descriptor,
                    "SourceCandidate": source.get("JadxSourceCandidate", ""),
                    "ProbeDisposition": source.get("ProbeDisposition", ""),
                    "ClassOutput": "",
                    "ThisClassDescriptor": "",
                    "PathMatchesThisClass": "",
                    "InnerClassesEntryCount": "",
                    "VerificationStatus": "NOT_CHECKABLE_FAILED_OR_ABSENT_COMPILE" if javac_summary is not None else "CLASS_NOT_FOUND",
                }
            )

    unique_errors = len(diagnostics)
    error_graph = {
        "schemaVersion": 1,
        "project": str(root),
        "baseline": {
            "log": str(log.relative_to(root) if log.is_relative_to(root) else log),
            "compileTask": ":app:compileDebugJavaWithJavac",
            "compilerSummaryCount": javac_summary,
            "rawDiagnosticLineCountIncludingPreBanner": raw_diagnostic_count,
            "parsedUniqueDiagnosticCount": unique_errors,
            "deduplicatedOccurrenceCount": raw_diagnostic_count - unique_errors,
            "diagnosticDeduplicationKey": ["sourceFile", "line", "error", "symbol", "location"],
            "sourceSetScope": "Probe recovered/java plus production app/src/main/java",
            "declaredDependencyScope": "compileOnly for pinned coordinate list; runtime suitability not implied",
        },
        "descriptorInventory": {
            "completeMapRows": len(descriptor_rows),
            "originalSmaliDescriptors": len(smali_rows),
            "probeSourceOwnerRows": len(source_rows),
        },
        "classpath": {
            "evidenceFile": str(classpath_file.relative_to(root) if classpath_file and classpath_file.is_relative_to(root) else classpath_file or "not captured"),
            "compileClasspathEntries": classpath,
            "resolvedCompileArtifacts": artifact_resolutions.get("debugCompileClasspath", []),
            "resolvedRuntimeArtifacts": artifact_resolutions.get("debugRuntimeClasspath", []),
            "declaredPinnedCoordinates": dependencies,
        },
        "diagnostics": error_nodes,
        "clusters": [
            {
                "key": row["Category"] + "|" + row["RootCauseCandidate"],
                "priority": row["Priority"],
                "diagnosticCount": row["DiagnosticCount"],
                "rawDiagnosticCount": row["RawDiagnosticCount"],
                "affectedFiles": row["AffectedFiles"].split(";") if row["AffectedFiles"] else [],
                "status": "candidate_requires_owner_and_Smali_verification",
            }
            for row in ranking_rows
        ],
        "packageClassCollisionHeuristics": collision_package_rows,
        "sameDescriptorSourceDependencyCandidates": collision_rows,
        "classOutputAudit": {"status": class_scan_status, "classFilesScanned": len(class_records), "records": class_records},
    }
    exact_compile_owner_components = {
        match.split(" | ", 1)[0]
        for row in collision_rows
        for match in row.get("ResolvedCompileArtifactMatches", "").split(";")
        if match
    }
    out.mkdir(parents=True, exist_ok=True)
    (out / "error-dependency-graph.json").write_text(json.dumps(error_graph, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    write_csv(out / "root-cause-ranking.csv", ["Priority", "RootCauseCandidate", "Category", "DiagnosticCount", "UniqueDiagnosticCount", "RawDiagnosticCount", "AffectedFileCount", "AffectedFiles", "Evidence", "Verification"], ranking_rows)
    write_csv(out / "owner-collision-report.csv", ["Descriptor", "RecoveredSourceCandidate", "ProbeDisposition", "PublishedArtifactCandidates", "CandidateCount", "ResolvedCompileArtifactMatches", "ResolvedRuntimeArtifactMatches", "ResolvedClasspathEvidence", "OwnerDecision", "RequiredEvidence"], collision_rows)
    write_csv(out / "package-class-collision-report.csv", ["SourceFile", "Line", "ShadowingType", "ExpectedPackageChild", "ExpectedDescriptorCandidate", "Context", "Evidence"], collision_package_rows)
    write_csv(out / "source-class-output-audit.csv", ["Descriptor", "SourceCandidate", "ProbeDisposition", "ClassOutput", "ThisClassDescriptor", "PathMatchesThisClass", "InnerClassesEntryCount", "VerificationStatus"], source_output_rows)
    summary = {
        "JavacSummaryCount": javac_summary,
        "RawDiagnosticLinesIncludingPreBanner": raw_diagnostic_count,
        "ParsedUniqueDiagnostics": unique_errors,
        "DeduplicatedOccurrences": raw_diagnostic_count - unique_errors,
        "FilesWithDiagnostics": len({item["sourceFile"] for item in diagnostics}),
        "OriginalSmaliDescriptors": len(smali_rows),
        "ProbeSourceOwnerRows": len(source_rows),
        "ExactSourceDependencyDescriptorCandidates": len(collision_rows),
        "ExactResolvedCompileArtifactOwnerCandidates": sum(bool(row.get("ResolvedCompileArtifactMatches")) for row in collision_rows),
        "ExactResolvedCompileArtifactCoordinateCount": len(exact_compile_owner_components),
        "ResolvedRuntimeArtifactOwnerCandidates": sum(bool(row.get("ResolvedRuntimeArtifactMatches")) for row in collision_rows),
        "ResolvedClasspathEvidence": classpath_file.relative_to(root).as_posix() if classpath_file.is_relative_to(root) else str(classpath_file),
        "ResolvedCompileClasspathFileCount": len(classpath),
        "ResolvedCompileArtifactRows": len(artifact_resolutions.get("debugCompileClasspath", [])),
        "ResolvedCompileArtifactCoordinateCount": len({component for component, _ in artifact_resolutions.get("debugCompileClasspath", [])}),
        "ResolvedRuntimeArtifactRows": len(artifact_resolutions.get("debugRuntimeClasspath", [])),
        "PackageClassCollisionHeuristicRows": len(collision_package_rows),
        "ClassOutputScanStatus": class_scan_status,
        "ClassFilesScanned": len(class_records),
        "Outputs": ["error-dependency-graph.json", "root-cause-ranking.csv", "owner-collision-report.csv", "package-class-collision-report.csv", "source-class-output-audit.csv"],
        "Important": "Compiler clusters and same-name artifact matches are candidates. Confirm each owner using Smali, resolved ABI, and call sites; failed Javac cannot establish missing class outputs.",
    }
    (out / "root-cause-analysis-summary.json").write_text(json.dumps(summary, indent=2, ensure_ascii=False) + "\n", encoding="utf-8")
    print(json.dumps(summary, indent=2, ensure_ascii=False))
    return 0


def verification_for(category: str) -> str:
    return {
        "symbol_resolution": "Resolve the exact referenced descriptor and owner from Smali; inspect package/class collisions, source inclusion, and actual resolved classpath.",
        "override_or_interface_abi": "Compare erased method name/descriptor, parent/interface descriptors, bridge methods, and resolved artifact ABI with Smali.",
        "enclosing_instance_or_static_context": "Compare InnerClasses/EnclosingMethod metadata, synthetic capture fields, constructor descriptors, and outer-instance reads in Smali.",
        "owner_visibility_or_hierarchy": "Check exact super/interface descriptor and access/final flags in Smali and source owner; do not loosen access speculatively.",
        "type_or_erasure_mismatch": "Trace register types, invocation descriptors, generic erasure, bridge methods, and collection iteration casts in Smali.",
        "constructor_chain_or_capture": "Rebuild this/super call order, captured synthetic parameters, field writes, and exception behavior from the constructor bytecode.",
        "abstract_api_mismatch": "Compare every implemented interface method descriptor and superclass ABI against Smali and the actual dependency artifact.",
        "package_or_dependency": "Resolve package owner against exact source/compiled descriptor and selected dependency artifact; inspect runtime scope separately.",
    }.get(category, "Inspect the exact source line, owner descriptor, Smali control flow, and resolved classpath before changing source.")


if __name__ == "__main__":
    raise SystemExit(main())

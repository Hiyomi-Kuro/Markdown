#!/usr/bin/env python3
"""Merge all dex class inputs with an auditable PROJECT-over-dependency rule.

The PROJECT jar produced by debugRestoreNativeOwnerAbi always wins. Identical
duplicate entries are deduplicated; differing duplicate entries are recorded as
conflicts and rejected unless explicitly resolved by a later reviewed rule.
"""
from __future__ import annotations

import argparse
import csv
import hashlib
import json
import zipfile
from collections import Counter
from pathlib import Path


def sha(data: bytes) -> str:
    return hashlib.sha256(data).hexdigest()


def sha_file(path: Path) -> str:
    return sha(path.read_bytes())


def valid_class_entry(name: str) -> bool:
    if not name.endswith(".class"):
        return False
    if name == "module-info.class":
        return False
    if name.startswith(("META-INF/", "BOOT-INF/", "WEB-INF/")):
        return False
    return True


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--project-jar", type=Path, required=True)
    parser.add_argument("--output", type=Path, required=True)
    parser.add_argument("--audit", type=Path, required=True)
    parser.add_argument("--class-audit", type=Path, required=True)
    parser.add_argument("--jar", action="append", type=Path, default=[])
    parser.add_argument("--directory", action="append", type=Path, default=[])
    args = parser.parse_args()

    input_records = []
    chosen: dict[str, tuple[bytes, str]] = {}
    dropped = []
    conflicts = []
    skipped = Counter()

    project_bytes = args.project_jar.read_bytes()
    with zipfile.ZipFile(args.project_jar) as archive:
        project_entries = sorted(
            name
            for name in archive.namelist()
            if valid_class_entry(name)
        )
        for name in project_entries:
            data = archive.read(name)
            if name in chosen:
                raise SystemExit(f"duplicate class inside PROJECT jar: {name}")
            chosen[name] = (data, f"PROJECT:{args.project_jar}")
    input_records.append(
        {
            "kind": "PROJECT",
            "path": args.project_jar.as_posix(),
            "sha256": sha(project_bytes),
            "classEntries": len(project_entries),
        }
    )

    def add_input(kind: str, path: Path, entries: list[tuple[str, bytes]]) -> None:
        seen_here = set()
        count = 0
        for name, data in entries:
            if not valid_class_entry(name):
                skipped[
                    "module-info"
                    if name == "module-info.class"
                    else "non-class-or-meta-inf"
                ] += 1
                continue
            if name in seen_here:
                conflicts.append(
                    {
                        "entry": name,
                        "winner": f"{kind}:{path}",
                        "loser": f"{kind}:{path}",
                        "reason": "duplicate-inside-input",
                    }
                )
                continue
            seen_here.add(name)
            count += 1
            if name in chosen:
                winner_data, winner = chosen[name]
                if winner_data == data:
                    status = "identical-dropped"
                else:
                    status = "conflict-dropped"
                    if not winner.startswith("PROJECT:"):
                        conflicts.append(
                            {
                                "entry": name,
                                "winner": winner,
                                "loser": f"{kind}:{path}",
                                "winnerSha256": sha(winner_data),
                                "loserSha256": sha(data),
                            }
                        )
                dropped.append(
                    {
                        "entry": name,
                        "winner": winner,
                        "loser": f"{kind}:{path}",
                        "status": status,
                        "winnerSha256": sha(winner_data),
                        "loserSha256": sha(data),
                    }
                )
            else:
                chosen[name] = (data, f"{kind}:{path}")
        input_records.append(
            {
                "kind": kind,
                "path": path.as_posix(),
                "sha256": sha_file(path),
                "classEntries": count,
            }
        )

    project_resolved = args.project_jar.resolve()
    for jar in sorted({p.resolve() for p in args.jar}):
        if jar == project_resolved:
            continue
        with zipfile.ZipFile(jar) as archive:
            entries = [
                (name, archive.read(name))
                for name in sorted(archive.namelist())
                if not name.endswith("/")
            ]
        add_input("JAR", jar, entries)

    for directory in sorted({p.resolve() for p in args.directory}):
        entries = []
        if directory.is_dir():
            for path in sorted(directory.rglob("*")):
                if path.is_file():
                    entries.append(
                        (path.relative_to(directory).as_posix(), path.read_bytes())
                    )
        add_input("DIR", directory, entries)

    if conflicts:
        args.audit.parent.mkdir(parents=True, exist_ok=True)
        args.audit.write_text(
            json.dumps(
                {
                    "status": "CONFLICT_REJECTED",
                    "conflicts": conflicts[:100],
                    "conflictCount": len(conflicts),
                },
                indent=2,
            )
            + "\n",
            encoding="utf-8",
        )
        raise SystemExit(f"unresolved class conflicts: {len(conflicts)}")

    args.output.parent.mkdir(parents=True, exist_ok=True)
    args.class_audit.parent.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(args.output, "w", compression=zipfile.ZIP_DEFLATED) as output:
        with args.class_audit.open("w", encoding="utf-8", newline="") as stream:
            writer = csv.DictWriter(
                stream,
                fieldnames=[
                    "entry",
                    "descriptor",
                    "sha256",
                    "bytes",
                    "provider",
                ],
            )
            writer.writeheader()
            for name in sorted(chosen):
                data, provider = chosen[name]
                info = zipfile.ZipInfo(name, (1980, 1, 1, 0, 0, 0))
                info.compress_type = zipfile.ZIP_DEFLATED
                output.writestr(info, data)
                writer.writerow(
                    {
                        "entry": name,
                        "descriptor": "L" + name[:-6] + ";",
                        "sha256": sha(data),
                        "bytes": len(data),
                        "provider": provider,
                    }
                )

    dropped_by_status = Counter(item["status"] for item in dropped)
    project_overlap = [item for item in dropped if item["winner"].startswith("PROJECT:")]
    report = {
        "status": "MERGED_WITH_PROJECT_PRECEDENCE",
        "projectJar": {
            "path": args.project_jar.as_posix(),
            "sha256": sha(project_bytes),
            "classCount": len(project_entries),
        },
        "inputs": input_records,
        "output": {
            "path": args.output.as_posix(),
            "sha256": sha_file(args.output),
            "classCount": len(chosen),
        },
        "classAudit": {
            "path": args.class_audit.as_posix(),
            "sha256": sha_file(args.class_audit),
            "rows": len(chosen),
        },
        "droppedCount": len(dropped),
        "droppedByStatus": dict(sorted(dropped_by_status.items())),
        "projectOverlapDroppedCount": len(project_overlap),
        "projectOverlapEntries": sorted(item["entry"] for item in project_overlap),
        "dropped": dropped,
        "conflicts": conflicts,
        "skippedNonClassEntries": dict(skipped),
    }
    args.audit.write_text(
        json.dumps(report, indent=2, ensure_ascii=False) + "\n", encoding="utf-8"
    )
    print(
        json.dumps(
            {
                "output": args.output.as_posix(),
                "outputSha256": report["output"]["sha256"],
                "classes": len(chosen),
                "dropped": len(dropped),
                "projectOverlapDropped": len(project_overlap),
                "inputs": len(input_records),
                "audit": args.audit.as_posix(),
                "auditSha256": sha_file(args.audit),
            },
            indent=2,
        )
    )
    return 0


if __name__ == "__main__":
    raise SystemExit(main())

"""Deterministic, fail-closed ABI transform of newly source-built classes.

Applies reviewed binary-name, interface and member-flag metadata recipes.
No original class, DEX, APK, or assembled Smali can supply a method body here.
"""
import argparse
import hashlib
import io
import json
from pathlib import Path
import struct
import zipfile
from restore_r193_accessor_metadata import locations

ROOT = Path(__file__).resolve().parents[2]


def pool(data):
    assert data[:4] == b'\xca\xfe\xba\xbe', 'Not a JVM class'
    count = struct.unpack_from('>H', data, 8)[0]
    pos = 10
    entries = {}
    index = 1
    while index < count:
        start = pos
        tag = data[pos]
        pos += 1
        if tag == 1:
            size = struct.unpack_from('>H', data, pos)[0]
            pos += 2 + size
        elif tag in (3, 4, 9, 10, 11, 12, 17, 18):
            pos += 4
        elif tag in (5, 6):
            pos += 8
        elif tag in (7, 8, 16, 19, 20):
            pos += 2
        elif tag == 15:
            pos += 3
        else:
            raise ValueError('Unknown CP tag ' + str(tag))
        entries[index] = data[start:pos]
        if tag in (5, 6):
            index += 1
        index += 1
    return entries, pos


def owner(data):
    entries, pos = pool(data)
    this_index = struct.unpack_from('>H', data, pos + 2)[0]
    name_index = struct.unpack_from('>H', entries[this_index], 1)[0]
    return entries[name_index][3:].decode('ascii')


def class_members(data):
    """Return class access offset and exact field/method member layouts."""
    entries, end = pool(data)
    pos = end
    class_access_offset = pos
    pos += 6  # access_flags, this_class, super_class
    interface_count = struct.unpack_from('>H', data, pos)[0]
    pos += 2 + 2 * interface_count
    result = {}
    for category in ('fields', 'methods'):
        count_offset = pos
        count = struct.unpack_from('>H', data, pos)[0]
        pos += 2
        members = []
        for _ in range(count):
            start = pos
            flags, name_index, desc_index, attribute_count = struct.unpack_from('>HHHH', data, pos)
            pos += 8
            def utf8(index):
                item = entries[index]
                assert item[0] == 1
                length = struct.unpack_from('>H', item, 1)[0]
                return item[3:3 + length].decode('utf-8')
            name, descriptor = utf8(name_index), utf8(desc_index)
            for _ in range(attribute_count):
                length = struct.unpack_from('>I', data, pos + 2)[0]
                pos += 6 + length
            members.append(dict(category=category, name=name, descriptor=descriptor,
                                flags=flags, start=start, nameOffset=start + 2, end=pos))
        result[category] = dict(countOffset=count_offset, members=members, end=pos)
    result['classAttributesOffset'] = pos
    return class_access_offset, result


def inner_class_locations(data):
    entries, _end = pool(data)
    _access_offset, groups = class_members(data)
    pos = groups['classAttributesOffset']
    attribute_count = struct.unpack_from('>H', data, pos)[0]
    pos += 2
    result = []
    def utf8(index):
        item = entries[index]
        assert item[0] == 1
        length = struct.unpack_from('>H', item, 1)[0]
        return item[3:3 + length].decode('utf-8')
    def class_name(index):
        if index == 0:
            return ''
        item = entries[index]
        assert item[0] == 7
        return utf8(struct.unpack_from('>H', item, 1)[0])
    for _ in range(attribute_count):
        name_index, length = struct.unpack_from('>HI', data, pos)
        payload = pos + 6
        if utf8(name_index) == 'InnerClasses':
            count = struct.unpack_from('>H', data, payload)[0]
            cursor = payload + 2
            for _ in range(count):
                inner_index, outer_index, simple_index, flags = struct.unpack_from('>HHHH', data, cursor)
                result.append(dict(inner=class_name(inner_index), outer=class_name(outer_index),
                                   simpleName=utf8(simple_index) if simple_index else '',
                                   flags=flags, offset=cursor + 6, simpleNameOffset=cursor + 4))
                cursor += 8
            assert cursor == payload + length
        pos = payload + length
    return result


def utf8_index(data, value):
    entries, end = pool(data)
    encoded = value.encode('utf-8')
    for index, item in entries.items():
        if item[0] == 1:
            length = struct.unpack_from('>H', item, 1)[0]
            if item[3:3 + length] == encoded:
                return data, index
    assert len(encoded) <= 65535
    count = struct.unpack_from('>H', data, 8)[0]
    assert count < 65535
    appended = b'\x01' + struct.pack('>H', len(encoded)) + encoded
    return bytearray(data[:8] + struct.pack('>H', count + 1) + data[10:end] + appended + data[end:]), count


def cp_entry_index(data, tag, payload):
    entries, end = pool(data)
    for index, item in entries.items():
        if item[0] == tag and item[1:] == payload:
            return data, index
    count = struct.unpack_from('>H', data, 8)[0]
    assert count < 65535
    appended = bytes([tag]) + payload
    return bytearray(data[:8] + struct.pack('>H', count + 1) + data[10:end]
                     + appended + data[end:]), count


def cp_offsets(data, entries):
    offsets = {}
    cursor = 10
    for index, item in entries.items():
        offsets[index] = cursor
        cursor += len(item)
    assert cursor == pool(data)[1]
    return offsets


def cp_utf8(entries, index):
    item = entries[index]
    assert item[0] == 1
    length = struct.unpack_from('>H', item, 1)[0]
    return item[3:3 + length].decode('utf-8')


def cp_class_name(entries, index):
    item = entries[index]
    assert item[0] == 7
    return cp_utf8(entries, struct.unpack_from('>H', item, 1)[0])


def binary_name(name, recipe):
    renames = {**recipe.get('externalBinaryRenames', {}), **recipe['binaryRenames']}
    for old, new in sorted(renames.items(), key=lambda item: len(item[0]), reverse=True):
        name = name.replace(old, new)
    return name


def rewrite_member_names(data, original_owner, recipe):
    """Rename declarations and symbolic refs using Smali-derived owner/name/descriptor rules."""
    rule_groups = {'fields': [], 'methods': []}
    for category, key in (('fields', 'fieldNameRewrites'), ('methods', 'methodNameRewrites')):
        for owner_name, rules in recipe.get(key, {}).items():
            target_owner = binary_name(owner_name, recipe)
            for rule in rules:
                item = dict(owner=target_owner, category=category, name=rule['beforeName'],
                            descriptor=rule['descriptor'], afterName=rule['afterName'])
                rule_groups[category].append(item)
    # Some source-only alias fields must disappear from declarations while
    # their initializer bytecode still links to the corresponding obfuscated
    # enum constant. Keep those symbolic-reference rewrites separate from
    # declaration renames so they never create duplicate fields.
    for owner_name, rules in recipe.get('referenceNameRewrites', {}).items():
        target_owner = binary_name(owner_name, recipe)
        for rule in rules:
            rule_groups['fields'].append(dict(owner=target_owner, category='fields',
                name=rule['beforeName'], descriptor=rule['descriptor'], afterName=rule['afterName']))
    lookup = {}
    for category, rules in rule_groups.items():
        for rule in rules:
            key = (rule['owner'], rule['name'], rule['descriptor'])
            assert key not in lookup or lookup[key] == rule['afterName'], ('Ambiguous member rename', key)
            lookup[key] = rule['afterName']

    declaration_changes = []
    for category in ('fields', 'methods'):
        for rule in recipe.get('fieldNameRewrites' if category == 'fields' else 'methodNameRewrites', {}).get(original_owner, []):
            _access_offset, groups = class_members(data)
            matches = [item for item in groups[category]['members']
                       if (item['name'], item['descriptor']) == (rule['beforeName'], rule['descriptor'])]
            assert len(matches) == 1, (original_owner, category, rule, matches)
            data, new_name_index = utf8_index(data, rule['afterName'])
            _access_offset, groups = class_members(data)
            current = next(item for item in groups[category]['members']
                           if (item['name'], item['descriptor']) == (rule['beforeName'], rule['descriptor']))
            struct.pack_into('>H', data, current['nameOffset'], new_name_index)
            declaration_changes.append(dict(owner=original_owner, category=category, **rule))

    # Constant-pool references are updated by symbolic owner and descriptor.
    # This keeps Code attributes byte-for-byte intact while preserving linkage.
    entries, _end = pool(data)
    replacements = []
    for index, item in entries.items():
        if item[0] not in (9, 10, 11):
            continue
        class_index, nat_index = struct.unpack_from('>HH', item, 1)
        class_name = cp_class_name(entries, class_index)
        nat = entries[nat_index]
        assert nat[0] == 12
        name_index, desc_index = struct.unpack_from('>HH', nat, 1)
        name, descriptor = cp_utf8(entries, name_index), cp_utf8(entries, desc_index)
        category = 'fields' if item[0] == 9 else 'methods'
        replacement = lookup.get((class_name, name, descriptor))
        if replacement is not None:
            replacements.append((index, replacement, desc_index))
    reference_changes = []
    for reference_index, replacement, descriptor_index in replacements:
        data, name_index = utf8_index(data, replacement)
        data, nat_index = cp_entry_index(data, 12, struct.pack('>HH', name_index, descriptor_index))
        entries, _end = pool(data)
        offsets = cp_offsets(data, entries)
        struct.pack_into('>H', data, offsets[reference_index] + 3, nat_index)
        reference_changes.append(reference_index)
    return data, declaration_changes, len(reference_changes)


def class_attribute_table(data):
    entries, _end = pool(data)
    _access_offset, groups = class_members(data)
    count_offset = groups['classAttributesOffset']
    count = struct.unpack_from('>H', data, count_offset)[0]
    cursor = count_offset + 2
    attrs = []
    for _ in range(count):
        name_index, length = struct.unpack_from('>HI', data, cursor)
        name = cp_utf8(entries, name_index)
        attrs.append(dict(name=name, start=cursor, payload=cursor + 6, length=length,
                          end=cursor + 6 + length))
        cursor += 6 + length
    return count_offset, attrs, cursor


def append_class_attribute(data, name, payload):
    count_offset, attrs, end = class_attribute_table(data)
    assert all(item['name'] != name for item in attrs), ('Duplicate class attribute', name, attrs)
    data, name_index = utf8_index(data, name)
    count_offset, attrs, end = class_attribute_table(data)
    count = struct.unpack_from('>H', data, count_offset)[0]
    attribute = struct.pack('>HI', name_index, len(payload)) + payload
    result = bytearray(data[:end] + attribute + data[end:])
    struct.pack_into('>H', result, count_offset, count + 1)
    return result


def restore_empty_initializers(data, original_owner, rules):
    changes = []
    for rule in rules:
        if rule['owner'] != original_owner:
            continue
        _access_offset, groups = class_members(data)
        method = (rule['name'], rule['descriptor'])
        matches = [item for item in groups['methods']['members']
                   if (item['name'], item['descriptor']) == method]
        assert not matches, ('Empty initializer precondition: method must be absent', original_owner, rule)
        assert rule['name'] == '<clinit>' and rule['descriptor'] == '()V'
        assert rule['flags'] == 0x0008 and rule['codeHex'] == 'b1'
        data, method_name_index = utf8_index(data, rule['name'])
        data, descriptor_index = utf8_index(data, rule['descriptor'])
        data, code_name_index = utf8_index(data, 'Code')
        _access_offset, groups = class_members(data)
        code = bytes.fromhex(rule['codeHex'])
        code_payload = (struct.pack('>HHI', 0, 0, len(code)) + code
                        + struct.pack('>HH', 0, 0))
        code_attribute = struct.pack('>HI', code_name_index, len(code_payload)) + code_payload
        method_bytes = (struct.pack('>HHHH', rule['flags'], method_name_index,
                                    descriptor_index, 1) + code_attribute)
        count_offset = groups['methods']['countOffset']
        method_end = groups['methods']['end']
        count = struct.unpack_from('>H', data, count_offset)[0]
        result = bytearray(data[:count_offset] + struct.pack('>H', count + 1)
                           + data[count_offset + 2:method_end] + method_bytes + data[method_end:])
        _access_offset, check = class_members(result)
        added = [item for item in check['methods']['members']
                 if (item['name'], item['descriptor']) == method]
        assert len(added) == 1 and added[0]['flags'] == rule['flags'], (original_owner, rule, added)
        changes.append(dict(owner=original_owner, methodName=rule['name'],
                            methodDescriptor=rule['descriptor'], flags=rule['flags'],
                            codeHex=rule['codeHex'], change='inserted-empty-class-initializer'))
        data = result
    return data, changes


def rewrite_inner_class_names(data, original_owner, rules):
    changes = []
    for rule in rules:
        if rule['owner'] != original_owner:
            continue
        matches = [item for item in inner_class_locations(data) if item['inner'] == rule['inner']]
        assert len(matches) == rule['expectedMatches'], (original_owner, rule, matches)
        for item in matches:
            assert item['simpleName'] == rule['beforeSimpleName'], (original_owner, rule, item)
            data, name_index = (data, 0) if rule['afterSimpleName'] is None else utf8_index(
                data, rule['afterSimpleName'])
            _access_offset, groups = class_members(data)
            entries, _end = pool(data)
            pos = groups['classAttributesOffset']
            attr_count = struct.unpack_from('>H', data, pos)[0]
            pos += 2
            found = []
            for _ in range(attr_count):
                attr_name_index, length = struct.unpack_from('>HI', data, pos)
                payload = pos + 6
                if cp_utf8(entries, attr_name_index) == 'InnerClasses':
                    count = struct.unpack_from('>H', data, payload)[0]
                    cursor = payload + 2
                    for _ in range(count):
                        inner_index, outer_index, simple_index, flags = struct.unpack_from('>HHHH', data, cursor)
                        inner_name = cp_class_name(entries, inner_index)
                        if inner_name == rule['inner']:
                            found.append(cursor + 4)
                        cursor += 8
                pos = payload + length
            assert len(found) == rule['expectedMatches'], (original_owner, rule, found)
            for offset in found:
                struct.pack_into('>H', data, offset, name_index)
            changes.append(dict(owner=original_owner, inner=rule['inner'],
                                beforeSimpleName=rule['beforeSimpleName'],
                                afterSimpleName=rule['afterSimpleName'],
                                expectedMatches=rule['expectedMatches']))
    return data, changes


def add_enclosing_methods(data, original_owner, rules):
    changes = []
    for rule in rules:
        if rule['owner'] != original_owner:
            continue
        count_offset, attrs, _end = class_attribute_table(data)
        assert rule['requireAbsent'] and all(item['name'] != 'EnclosingMethod' for item in attrs), (
            'EnclosingMethod precondition: attribute must be absent', original_owner, attrs)
        data, owner_utf8 = utf8_index(data, rule['enclosingOwner'])
        data, owner_class = cp_entry_index(data, 7, struct.pack('>H', owner_utf8))
        data, method_name = utf8_index(data, rule['methodName'])
        data, method_descriptor = utf8_index(data, rule['methodDescriptor'])
        data, name_type = cp_entry_index(data, 12, struct.pack('>HH', method_name, method_descriptor))
        payload = struct.pack('>HH', owner_class, name_type)
        data = append_class_attribute(data, 'EnclosingMethod', payload)
        _count, attrs, _end = class_attribute_table(data)
        added = [item for item in attrs if item['name'] == 'EnclosingMethod']
        assert len(added) == 1 and added[0]['length'] == 4, (original_owner, rule, attrs)
        changes.append(dict(owner=original_owner, enclosingOwner=rule['enclosingOwner'],
                            methodName=rule['methodName'], methodDescriptor=rule['methodDescriptor'],
                            change='added-EnclosingMethod'))
    return data, changes


def remove_member(data, category, name, descriptor):
    _class_access_offset, groups = class_members(data)
    group = groups[category]
    matched = [item for item in group['members']
               if (item['name'], item['descriptor']) == (name, descriptor)]
    assert len(matched) == 1, (category, name, descriptor, matched)
    target = matched[0]
    kept = [data[item['start']:item['end']] for item in group['members'] if item is not target]
    count = len(group['members']) - 1
    return bytearray(data[:group['countOffset']] + struct.pack('>H', count)
                     + b''.join(kept) + data[group['end']:])


def method_attribute_table(data, member):
    entries, _end = pool(data)
    count = struct.unpack_from('>H', data, member['start'] + 6)[0]
    cursor = member['start'] + 8
    attributes = []
    for _ in range(count):
        name_index, length = struct.unpack_from('>HI', data, cursor)
        attributes.append(dict(name=cp_utf8(entries, name_index), start=cursor,
                               end=cursor + 6 + length))
        cursor += 6 + length
    assert cursor == member['end'], (member, cursor)
    return attributes


def remove_method_attributes(data, original_owner, rules):
    changes = []
    for rule in rules:
        if rule['owner'] != original_owner:
            continue
        _access, groups = class_members(data)
        matches = [item for item in groups['methods']['members']
                   if (item['name'], item['descriptor']) == (rule['name'], rule['descriptor'])]
        assert len(matches) == 1, ('Method-attribute owner/member mismatch', original_owner, rule, matches)
        target = matches[0]
        attributes = method_attribute_table(data, target)
        requested = rule['attributes']
        assert len(requested) == len(set(requested)), ('Duplicate requested method attribute', rule)
        selected = []
        for name in requested:
            found = [item for item in attributes if item['name'] == name]
            assert len(found) == 1, ('Method attribute match count', original_owner, rule, name, found)
            selected.extend(found)
        assert len(selected) == rule['expectedMatches'], ('Method attribute expected match count', rule, selected)
        kept = [item for item in attributes if item not in selected]
        header = data[target['start']:target['start'] + 6] + struct.pack('>H', len(kept))
        replacement = header + b''.join(data[item['start']:item['end']] for item in kept)
        member_bytes = [replacement if item is target else data[item['start']:item['end']]
                        for item in groups['methods']['members']]
        data = bytes(data[:groups['methods']['countOffset']] + struct.pack('>H', len(member_bytes))
                     + b''.join(member_bytes) + data[groups['methods']['end']:])
        changes.extend(dict(owner=original_owner, methodName=rule['name'],
                            methodDescriptor=rule['descriptor'], removedAttribute=item['name'],
                            guardId=rule['id']) for item in selected)
    return bytearray(data), changes


def bytecode_instructions(code):
    """Yield (offset, opcode, cp-index-or-None) for JVM bytecode."""
    one_byte = set(range(0x00, 0x10)) | set(range(0x1a, 0x36)) | set(range(0x3b, 0x84))
    one_byte |= {0x85, 0x86, 0x87, 0x88, 0x89, 0x8a, 0x8b, 0x8c, 0x8d,
                 0x8e, 0x8f, 0x90, 0x91, 0x92, 0x93, 0x94, 0x95, 0x96, 0x97,
                 0x98, 0xac, 0xad, 0xae, 0xaf, 0xb0, 0xb1, 0xbe, 0xbf, 0xc2, 0xc3}
    two_byte = {0x10, 0x12, 0x15, 0x16, 0x17, 0x18, 0x19, 0x36, 0x37, 0x38,
                0x39, 0x3a, 0xa9, 0xbc}
    three_byte = {0x11, 0x13, 0x14, 0x84, *range(0x99, 0xa9), 0xc6, 0xc7}
    cp_three_byte = {0x13, 0x14, *range(0xb2, 0xb9), 0xbb, 0xbd, 0xc0, 0xc1}
    offset = 0
    while offset < len(code):
        opcode = code[offset]
        cp_index = None
        if opcode in one_byte:
            length = 1
        elif opcode in two_byte:
            length = 2
        elif opcode in three_byte:
            length = 3
        elif opcode == 0x12:
            length = 2
            cp_index = code[offset + 1]
        elif opcode in cp_three_byte:
            length = 3
            cp_index = struct.unpack_from('>H', code, offset + 1)[0]
        elif opcode in (0xb9, 0xba):
            length = 5
            cp_index = struct.unpack_from('>H', code, offset + 1)[0]
        elif opcode == 0xc5:
            length = 4
            cp_index = struct.unpack_from('>H', code, offset + 1)[0]
        elif opcode in (0xc8, 0xc9):
            length = 5
        elif opcode == 0xaa:  # tableswitch
            cursor = (offset + 4) & ~3
            low, high = struct.unpack_from('>ii', code, cursor + 4)
            length = cursor - offset + 12 + 4 * (high - low + 1)
        elif opcode == 0xab:  # lookupswitch
            cursor = (offset + 4) & ~3
            pairs = struct.unpack_from('>i', code, cursor + 4)[0]
            length = cursor - offset + 8 + 8 * pairs
        elif opcode == 0xc4:  # wide
            length = 6 if code[offset + 1] == 0x84 else 4
        else:
            raise ValueError(f'Unknown JVM opcode 0x{opcode:02x} at {offset}')
        if offset + length > len(code):
            raise ValueError(f'Truncated JVM instruction at {offset}')
        yield offset, opcode, cp_index
        offset += length
    assert offset == len(code)


def ensure_reference(data, tag, owner_name, name, descriptor):
    """Return data and a constant-pool index for a field/method reference."""
    data, owner_utf = utf8_index(data, owner_name)
    data, owner_class = cp_entry_index(data, 7, struct.pack('>H', owner_utf))
    data, name_utf = utf8_index(data, name)
    data, desc_utf = utf8_index(data, descriptor)
    data, name_type = cp_entry_index(data, 12, struct.pack('>HH', name_utf, desc_utf))
    data, reference = cp_entry_index(data, tag, struct.pack('>HH', owner_class, name_type))
    return data, reference


def rewrite_code_references(data, original_owner, rules):
    changes = []
    for rule in rules:
        if rule['owner'] != original_owner:
            continue
        data, after_index = ensure_reference(data, rule['afterTag'], rule['afterOwner'],
                                             rule['afterName'], rule['afterDescriptor'])
        _access_offset, groups = class_members(data)
        matches = [member for member in groups['methods']['members']
                   if (member['name'], member['descriptor']) ==
                   (rule['methodName'], rule['methodDescriptor'])]
        assert len(matches) == 1, (original_owner, rule, matches)
        member = matches[0]
        cursor = member['start'] + 8
        attr_count = struct.unpack_from('>H', data, member['start'] + 6)[0]
        code_range = None
        entries, _end = pool(data)
        for _ in range(attr_count):
            attr_name_index, attr_length = struct.unpack_from('>HI', data, cursor)
            payload = cursor + 6
            if cp_utf8(entries, attr_name_index) == 'Code':
                code_length = struct.unpack_from('>I', data, payload + 4)[0]
                code_start = payload + 8
                code_range = (code_start, code_length)
                break
            cursor = payload + attr_length
        assert code_range is not None, (original_owner, rule, 'Code attribute absent')
        code_start, code_length = code_range
        code = data[code_start:code_start + code_length]
        entries, _end = pool(data)
        matches_at = []
        for offset, opcode, cp_index in bytecode_instructions(code):
            if opcode != rule['beforeOpcode'] or cp_index is None:
                continue
            reference = entries.get(cp_index)
            if reference is None or reference[0] not in (9, 10, 11):
                continue
            class_index, nat_index = struct.unpack_from('>HH', reference, 1)
            cp_entries, _ = pool(data)
            class_name = cp_class_name(cp_entries, class_index)
            nat = cp_entries[nat_index]
            assert nat[0] == 12
            name_index, desc_index = struct.unpack_from('>HH', nat, 1)
            name, descriptor = cp_utf8(cp_entries, name_index), cp_utf8(cp_entries, desc_index)
            if (class_name, name, descriptor) == (rule['beforeOwner'], rule['beforeName'],
                                                  rule['beforeDescriptor']):
                matches_at.append(offset)
        assert len(matches_at) == rule.get('expectedMatches', 1), (original_owner, rule, matches_at)
        offset = matches_at[rule.get('occurrence', 0)]
        data[code_start + offset] = rule['afterOpcode']
        struct.pack_into('>H', data, code_start + offset + 1, after_index)
        changes.append(dict(owner=original_owner, methodName=rule['methodName'],
                            methodDescriptor=rule['methodDescriptor'], offset=offset,
                            beforeOpcode=rule['beforeOpcode'], beforeOwner=rule['beforeOwner'],
                            beforeName=rule['beforeName'], beforeDescriptor=rule['beforeDescriptor'],
                            afterOpcode=rule['afterOpcode'], afterOwner=rule['afterOwner'],
                            afterName=rule['afterName'], afterDescriptor=rule['afterDescriptor']))
    return data, changes


def restore_interfaces(data, restoration):
    entries, end = pool(data)
    count = struct.unpack_from('>H', data, 8)[0]
    interface_count = struct.unpack_from('>H', data, end + 6)[0]
    old_indices = data[end + 8:end + 8 + 2 * interface_count]
    original = []
    for offset in range(0, len(old_indices), 2):
        index = struct.unpack_from('>H', old_indices, offset)[0]
        name_index = struct.unpack_from('>H', entries[index], 1)[0]
        original.append(entries[name_index][3:].decode('ascii'))
    assert original == restoration['expectedInputInterfaces'], ('Unreviewed source interfaces', original)
    extra = b''
    indices = b''
    for name in restoration['addInterfaces']:
        assert name not in original
        encoded = name.encode('ascii')
        extra += b'\x01' + struct.pack('>H', len(encoded)) + encoded
        extra += b'\x07' + struct.pack('>H', count)
        indices += struct.pack('>H', count + 1)
        count += 2
    tail = (data[end:end+6] + struct.pack('>H', interface_count + len(restoration['addInterfaces']))
            + old_indices + indices + data[end + 8 + 2 * interface_count:])
    return bytearray(data[:8] + struct.pack('>H', count) + b''.join(entries.values()) + extra + tail)


def transform(data, recipe):
    original_owner = owner(data)
    entries, end = pool(data)
    rewritten = []
    constant_pool_changes = []
    for entry in entries.values():
        if entry[0] == 1:
            value = entry[3:]
            # Rewrite nested owners before their enclosing owner; a parent
            # prefix replacement would otherwise consume the child mapping.
            renames = {**recipe.get('externalBinaryRenames', {}), **recipe['binaryRenames']}
            for old, new in sorted(renames.items(), key=lambda item: len(item[0]), reverse=True):
                value = value.replace(old.encode('ascii'), new.encode('ascii'))
            simple_name = value.decode('ascii', errors='replace')
            if simple_name in recipe.get('innerSimpleNames', {}):
                value = recipe['innerSimpleNames'][simple_name].encode('ascii')
            for rewrite in recipe.get('constantPoolUtf8Rewrites', {}).get(original_owner, []):
                if value == rewrite['before'].encode('utf-8'):
                    value = rewrite['after'].encode('utf-8')
                    constant_pool_changes.append(rewrite)
            entry = b'\x01' + struct.pack('>H', len(value)) + value
        rewritten.append(entry)
    assert len(constant_pool_changes) == len(recipe.get('constantPoolUtf8Rewrites', {}).get(original_owner, [])), (
        original_owner, constant_pool_changes)
    result = bytearray(data[:10] + b''.join(rewritten) + data[end:])
    removed_members = []
    for member in recipe.get('removeMembers', []):
        if member['owner'] == original_owner:
            result = remove_member(result, member['category'], member['name'], member['descriptor'])
            removed_members.append(member)
    result, method_attribute_changes = remove_method_attributes(
        result, original_owner, recipe.get('methodAttributeRemovals', []))
    result, member_name_changes, member_reference_changes = rewrite_member_names(result, original_owner, recipe)
    restored = recipe.get('interfaceRestorations', {}).get(original_owner)
    if restored:
        result = restore_interfaces(result, restored)
    flag_changes = []
    field_flag_changes = []
    for field in recipe.get('syntheticFields', []):
        if field['owner'] != original_owner:
            continue
        _access_offset, groups = class_members(result)
        matches = [item for item in groups['fields']['members']
                   if (item['name'], item['descriptor']) == (field['name'], field['descriptor'])]
        assert len(matches) == 1, (original_owner, field, matches)
        item = matches[0]
        assert item['flags'] == field['beforeFlags'], (original_owner, field, item['flags'])
        struct.pack_into('>H', result, item['start'], field['afterFlags'])
        field_flag_changes.append(field)
    methods = locations(result)
    for method in recipe['syntheticAccessors']:
        if method['owner'] != original_owner:
            continue
        offset, flags = methods[(method['name'], method['descriptor'])]
        assert flags == method['beforeFlags'], (original_owner, method, flags)
        struct.pack_into('>H', result, offset, method['afterFlags'])
        flag_changes.append(method)
    class_flag_changes = []
    class_flags = recipe.get('classFlags', {}).get(original_owner)
    if class_flags:
        access_offset, _groups = class_members(result)
        flags = struct.unpack_from('>H', result, access_offset)[0]
        assert flags == class_flags['beforeFlags'], (original_owner, class_flags, flags)
        struct.pack_into('>H', result, access_offset, class_flags['afterFlags'])
        class_flag_changes.append(class_flags)
    inner_class_changes = []
    for rule in recipe.get('innerClassFlags', []):
        for item in inner_class_locations(result):
            if item['inner'] == rule['inner']:
                assert item['flags'] == rule['beforeFlags'], (original_owner, rule, item)
                struct.pack_into('>H', result, item['offset'], rule['afterFlags'])
                inner_class_changes.append(dict(inner=rule['inner'], containingOwner=original_owner,
                                                beforeFlags=rule['beforeFlags'], afterFlags=rule['afterFlags']))
    result, initializer_changes = restore_empty_initializers(
        result, original_owner, recipe.get('emptyInitializers', []))
    result, inner_name_changes = rewrite_inner_class_names(
        result, original_owner, recipe.get('innerClassNameRewrites', []))
    result, enclosing_method_changes = add_enclosing_methods(
        result, original_owner, recipe.get('enclosingMethods', []))
    result, code_reference_changes = rewrite_code_references(
        result, original_owner, recipe.get('bytecodeReferenceRewrites', []))
    if bytes(result) != data:
        digest = hashlib.sha256(data).hexdigest()
        assert digest in recipe['acceptedClassHashes'].get(original_owner, []), ('Unreviewed changed class hash', original_owner, digest)
    changes = (flag_changes + field_flag_changes + class_flag_changes + inner_class_changes
               + removed_members + method_attribute_changes + member_name_changes + constant_pool_changes
               + initializer_changes + inner_name_changes + enclosing_method_changes
               + code_reference_changes)
    return bytes(result), changes, restored


def guarded_rules(recipe):
    rules = [dict(rule, guardKind='classOwner') for rule in recipe.get('r977BinaryRenameGuards', [])]
    for container, kind in (
        ('syntheticAccessors', 'methodFlags'),
        ('syntheticFields', 'fieldFlags'),
        ('removeMembers', 'removeMember'),
        ('methodAttributeRemovals', 'methodAttributes'),
        ('r977ClassFlagGuards', 'classFlags'),
        ('r977FieldNameGuards', 'fieldName'),
        ('r977FieldReferenceGuards', 'fieldReference'),
        ('innerClassNameRewrites', 'innerClassName'),
        ('enclosingMethods', 'enclosingMethod'),
        ('emptyInitializers', 'emptyInitializer'),
        ('r977ReferenceRenameGuards', 'binaryReference'),
        ('r977MethodNameGuards', 'methodName'),
    ):
        rules.extend(dict(rule, guardKind=kind) for rule in recipe.get(container, [])
                     if rule.get('sourcePath'))
    ids = [rule.get('id') for rule in rules]
    assert all(ids) and len(ids) == len(set(ids)), ('Missing or duplicate R977 rule guard IDs', ids)
    for rule in rules:
        for key in ('owner', 'expectedMatches', 'sourcePath', 'sourceSha256',
                    'preTransformClassSha256', 'member'):
            assert key in rule, ('Incomplete R977 rule guard', rule)
        assert rule['expectedMatches'] > 0
        assert recipe['sourceHashes'].get(rule['sourcePath']) == rule['sourceSha256'], (
            'R977 rule source is not pinned by recipe', rule['id'])
    return rules


def validate_guarded_rule(rule, kind, data, original_owner, recipe):
    if rule['owner'] != original_owner:
        return False
    digest = hashlib.sha256(data).hexdigest()
    assert digest == rule['preTransformClassSha256'], (
        'R977 pre-transform class hash mismatch', rule['id'], digest)
    assert digest in recipe['acceptedClassHashes'].get(original_owner, []), (
        'R977 candidate class hash absent from acceptedClassHashes', rule['id'], digest)
    member = rule['member']
    if kind == 'classOwner':
        assert original_owner == rule['owner'] and rule['expectedMatches'] == 1
        assert recipe['binaryRenames'].get(original_owner) == rule['afterOwner'], (
            'R977 class owner mapping mismatch', rule)
        matches = 1
    elif kind == 'fieldName':
        _access, groups = class_members(data)
        matches_found = [item for item in groups['fields']['members']
                         if (item['name'], item['descriptor']) ==
                         (rule['beforeName'], rule['preTransformDescriptor'])]
        assert len(matches_found) == rule['expectedMatches'], ('R977 field match count', rule, matches_found)
        assert any((x['beforeName'], x['afterName'], x['descriptor']) ==
                   (rule['beforeName'], rule['afterName'], rule['descriptor'])
                   for x in recipe.get('fieldNameRewrites', {}).get(original_owner, [])), (
            'R977 field rename rule absent', rule)
        matches = len(matches_found)
    elif kind == 'methodFlags':
        _access, groups = class_members(data)
        descriptor = rule.get('preTransformDescriptor', rule['descriptor'])
        matches_found = [item for item in groups['methods']['members']
                         if (item['name'], item['descriptor']) == (rule.get('preTransformName', rule['name']), descriptor)]
        assert len(matches_found) == rule['expectedMatches'], ('R977 method match count', rule, matches_found)
        assert all(item['flags'] == rule['beforeFlags'] for item in matches_found), (
            'R977 method flags changed before transform', rule, matches_found)
        matches = len(matches_found)
    elif kind == 'emptyInitializer':
        _access, groups = class_members(data)
        assert member == {'kind': 'emptyInitializer', 'name': '<clinit>', 'descriptor': '()V'}
        assert rule['flags'] == 8 and rule['codeHex'] == 'b1'
        assert any(r['id'] == rule['id'] for r in recipe.get('emptyInitializers', []))
        matches = int(not any((m['name'], m['descriptor']) == ('<clinit>', '()V')
                              for m in groups['methods']['members']))
    elif kind == 'classFlags':
        access_offset, _groups = class_members(data)
        before = struct.unpack_from('>H', data, access_offset)[0]
        configured = recipe.get('classFlags', {}).get(original_owner)
        assert rule['member']['kind'] == 'classFlags'
        assert (before, configured) == (rule['beforeFlags'],
            {'beforeFlags': rule['beforeFlags'], 'afterFlags': rule['afterFlags']})
        assert rule['member']['beforeFlags'] == rule['beforeFlags']
        assert rule['member']['afterFlags'] == rule['afterFlags']
        matches = 1
    elif kind == 'fieldFlags':
        _access, groups = class_members(data)
        matches_found = [item for item in groups['fields']['members']
                         if (item['name'], item['descriptor']) == (rule.get('preTransformName', rule['name']), rule.get('preTransformDescriptor', rule['descriptor']))]
        assert len(matches_found) == rule['expectedMatches'], ('R977 field match count', rule, matches_found)
        assert all(item['flags'] == rule['beforeFlags'] for item in matches_found), (
            'R977 field flags changed before transform', rule, matches_found)
        matches = len(matches_found)
    elif kind == 'methodAttributes':
        _access, groups = class_members(data)
        matches_found = [item for item in groups['methods']['members']
                         if (item['name'], item['descriptor']) == (rule['name'], rule['descriptor'])]
        assert len(matches_found) == 1, ('R977 method attribute owner/member match', rule, matches_found)
        attributes = method_attribute_table(data, matches_found[0])
        requested = rule['member']['attributes']
        assert rule['member']['kind'] == 'methodAttributes'
        assert rule['member']['name'] == rule['name'] and rule['member']['descriptor'] == rule['descriptor']
        assert requested == rule['attributes'] and len(requested) == len(set(requested))
        matches = 0
        for name in requested:
            count = sum(item['name'] == name for item in attributes)
            assert count == 1, ('R977 method attribute expected one match', rule, name, count)
            matches += count
    elif kind == 'removeMember':
        _access, groups = class_members(data)
        matches_found = [item for item in groups[rule['category']]['members']
                         if (item['name'], item['descriptor']) == (rule['name'], rule.get('preTransformDescriptor', rule['descriptor']))]
        assert len(matches_found) == rule['expectedMatches'], ('R977 removal match count', rule, matches_found)
        matches = len(matches_found)
    elif kind == 'innerClassName':
        matches_found = [item for item in inner_class_locations(data)
                         if item['inner'] == rule['preTransformInner']
                         and item['simpleName'] == rule['beforeSimpleName']]
        assert len(matches_found) == rule['expectedMatches'], ('R977 InnerClasses match count', rule, matches_found)
        matches = len(matches_found)
    elif kind == 'enclosingMethod':
        _count, attrs, _end = class_attribute_table(data)
        present = [item for item in attrs if item['name'] == 'EnclosingMethod']
        assert rule.get('requireAbsent') and not present, ('R977 EnclosingMethod precondition', rule, present)
        matches = 1
    elif kind == 'binaryReference':
        entries, _end = pool(data)
        before = member['beforeOwner'].encode('ascii')
        matches = 0
        for entry in entries.values():
            if entry[0] == 1:
                matches += entry[3:].count(before)
        assert recipe['binaryRenames'].get(member['beforeOwner']) == member['afterOwner'], (
            'R977 reference owner mapping mismatch', rule)
    elif kind == 'fieldReference':
        member = rule['member']
        before = member['beforeOwner']
        assert binary_name(before, recipe) == member['afterOwner']
        assert any((x['beforeName'], x['afterName'], x['descriptor']) ==
                   (member['beforeName'], member['afterName'], member['descriptor'])
                   for x in (recipe.get('fieldNameRewrites', {}).get(before, []) + recipe.get('referenceNameRewrites', {}).get(before, [])))
        entries, _end = pool(data)
        matches = 0
        for item in entries.values():
            if item[0] != 9:
                continue
            ci, ni = struct.unpack_from('>HH', item, 1)
            a, b = struct.unpack_from('>HH', entries[ni], 1)
            matches += (cp_class_name(entries, ci), cp_utf8(entries, a), cp_utf8(entries, b)) == (
                before, member['beforeName'], member['preTransformDescriptor'])
    elif kind == 'methodName':
        before_owner = member['beforeOwner']
        assert binary_name(before_owner, recipe) == member['afterOwner'], (
            'R977 method owner mapping mismatch', rule)
        rewrites = recipe.get('methodNameRewrites', {}).get(before_owner, [])
        assert any(r.get('beforeName') == member['beforeName'] and
                   r.get('afterName') == member['afterName'] and
                   r.get('descriptor') == member['descriptor'] for r in rewrites), (
            'R977 method rewrite rule absent', rule)
        if member['kind'] == 'methodDeclaration':
            assert original_owner == before_owner
            _access, groups = class_members(data)
            matches = sum((item['name'], item['descriptor']) ==
                          (member['beforeName'], member.get('preTransformDescriptor', member['descriptor']))
                          for item in groups['methods']['members'])
        elif member['kind'] == 'methodReference':
            entries, _end = pool(data)
            matches = 0
            for entry in entries.values():
                if entry[0] not in (10, 11):
                    continue
                class_index, nat_index = struct.unpack_from('>HH', entry, 1)
                class_name = cp_class_name(entries, class_index)
                nat = entries[nat_index]
                assert nat[0] == 12
                name_index, descriptor_index = struct.unpack_from('>HH', nat, 1)
                name, descriptor = cp_utf8(entries, name_index), cp_utf8(entries, descriptor_index)
                matches += (class_name, name, descriptor) == (
                    before_owner, member['beforeName'], member['descriptor'])
        else:
            raise AssertionError(('Unknown R977 method-name guard member kind', rule))
    else:
        raise AssertionError(('Unknown R977 guard kind', kind, rule))
    assert matches == rule['expectedMatches']
    return True


def validate_guarded_class(data, original_owner, recipe, rules):
    matched = []
    for rule in rules:
        kind = rule['guardKind']
        if rule['owner'] == original_owner:
            source = ROOT / rule['sourcePath']
            source_digest = hashlib.sha256(source.read_bytes()).hexdigest()
            assert source_digest == rule['sourceSha256'], (
                'R977 source hash mismatch', rule['id'], source_digest)
            assert validate_guarded_rule(rule, kind, data, original_owner, recipe)
            matched.append(rule['id'])
    return matched

def main():
    parser = argparse.ArgumentParser(__doc__)
    parser.add_argument('--recipe', type=Path, required=True)
    parser.add_argument('--directory', type=Path, action='append', default=[])
    parser.add_argument('--jar', type=Path, action='append', default=[])
    parser.add_argument('--output', type=Path, required=True)
    parser.add_argument('--audit', type=Path, required=True)
    args = parser.parse_args()
    recipe = json.loads(args.recipe.read_text(encoding='utf-8'))
    for relative, digest in recipe['sourceHashes'].items():
        assert hashlib.sha256((ROOT/relative).read_bytes()).hexdigest() == digest, ('Unreviewed source', relative)
    r977_guards = guarded_rules(recipe)
    inputs = []
    for directory in args.directory:
        assert directory.is_dir(), directory
        for path in sorted(directory.rglob('*')):
            if path.is_file():
                inputs.append((str(path), path.relative_to(directory).as_posix(), path.read_bytes()))
    for path in args.jar:
        with zipfile.ZipFile(path) as archive:
            for name in sorted(archive.namelist()):
                if not name.endswith('/'):
                    inputs.append((str(path) + '!' + name, name, archive.read(name)))
    outputs = {}
    seen_owners = set()
    records = []
    accessors = 0
    interface_owners = set()
    guarded_matches = []
    casefold_outputs = {}
    for source, name, data in inputs:
        assert not name.endswith(('.dex', '.smali')), ('Forbidden class provider', source)
        output = data
        flags = []
        restored = None
        if name.endswith('.class'):
            original_owner = owner(data)
            expected_path_owner = name[:-6]
            assert expected_path_owner == original_owner, (
                'Classfile this_class does not match physical entry path', source,
                expected_path_owner, original_owner)
            assert original_owner not in seen_owners, ('Duplicate input descriptor', original_owner)
            seen_owners.add(original_owner)
            guarded_matches.extend(validate_guarded_class(data, original_owner, recipe, r977_guards))
            output, flags, restored = transform(data, recipe)
            if restored:
                interface_owners.add(original_owner)
            name = owner(output) + '.class'
        assert name not in outputs, ('Duplicate output entry', name)
        folded = name.casefold()
        assert folded not in casefold_outputs, (
            'Case-insensitive output collision', casefold_outputs.get(folded), name)
        casefold_outputs[folded] = name
        outputs[name] = output
        accessors += len(flags)
        records.append(dict(input=source, outputEntry=name,
            inputSha256=hashlib.sha256(data).hexdigest(), outputSha256=hashlib.sha256(output).hexdigest(),
            syntheticChanges=flags, interfaceRestoration=restored, changed=data != output))
    required_changes = (len(recipe['syntheticAccessors']) + len(recipe.get('syntheticFields', []))
                        + len(recipe.get('classFlags', {})) + len(recipe.get('removeMembers', []))
                        + sum(len(fields) for fields in recipe.get('fieldNameRewrites', {}).values())
                        + sum(len(methods) for methods in recipe.get('methodNameRewrites', {}).values())
                        + sum(len(fields) for fields in recipe.get('constantPoolUtf8Rewrites', {}).values())
                        + sum(rule['expectedOccurrences'] for rule in recipe.get('innerClassFlags', []))
                        + sum(rule['expectedMatches'] for rule in recipe.get('innerClassNameRewrites', []))
                        + len(recipe.get('emptyInitializers', []))
                        + len(recipe.get('enclosingMethods', []))
                        + sum(rule['expectedMatches'] for rule in recipe.get('methodAttributeRemovals', []))
                        + len(recipe.get('bytecodeReferenceRewrites', [])))
    assert accessors == required_changes, 'Required source-owner ABI metadata change absent'
    assert set(recipe['binaryRenames']) <= seen_owners, 'Required nested owner absent'
    assert interface_owners == set(recipe.get('interfaceRestorations', {})), 'Required restored interface owner absent'
    assert len(guarded_matches) == len(r977_guards) and set(guarded_matches) == {rule['id'] for rule in r977_guards}, (
        'Required R977 guarded owner/member absent or duplicated', guarded_matches,
        sorted(rule['id'] for rule in r977_guards))
    args.output.parent.mkdir(parents=True, exist_ok=True)
    buffer = io.BytesIO()
    with zipfile.ZipFile(buffer, 'w', compression=zipfile.ZIP_STORED) as archive:
        for name, data in sorted(outputs.items()):
            archive.writestr(zipfile.ZipInfo(name, (1980, 1, 1, 0, 0, 0)), data)
    args.output.write_bytes(buffer.getvalue())
    args.audit.parent.mkdir(parents=True, exist_ok=True)
    args.audit.write_text(json.dumps(dict(recipeSha256=hashlib.sha256(args.recipe.read_bytes()).hexdigest(),
        outputSha256=hashlib.sha256(buffer.getvalue()).hexdigest(), classCount=len(seen_owners),
        syntheticMethods=accessors, r977GuardedRules=guarded_matches, classes=records,
        scope='New source-class ABI transform; not full APK acceptance.'), indent=2)+'\n', encoding='utf-8')
    print('Source ABI transform:', len(seen_owners), 'classes,', accessors, 'audited ABI metadata changes')


if __name__ == '__main__':
    main()

"""Add only ACC_SYNTHETIC to two freshly source-compiled accessor methods.

Diagnostic prototype, not wired into the Android packaging graph. No DEX or old
class provider is input; copied outputs remain separate from raw Javac outputs.
"""
import argparse
import hashlib
import json
import pathlib
import struct

from analyze_native_probe import parse_class


def locations(data):
    pos = 8
    count = struct.unpack_from('>H',data,pos)[0]; pos += 2
    pool = {}; index = 1
    while index < count:
        tag = data[pos]; pos += 1
        if tag == 1:
            length = struct.unpack_from('>H',data,pos)[0]; pos += 2
            pool[index] = data[pos:pos+length].decode('utf-8',errors='replace'); pos += length
        elif tag in (3,4,9,10,11,12,17,18): pos += 4
        elif tag in (5,6): pos += 8; index += 1
        elif tag in (7,8,16,19,20): pos += 2
        elif tag == 15: pos += 3
        else: raise ValueError(tag)
        index += 1
    pos += 6
    n = struct.unpack_from('>H',data,pos)[0]; pos += 2+2*n
    result = {}
    for category in ('fields','methods'):
        n = struct.unpack_from('>H',data,pos)[0]; pos += 2
        for _ in range(n):
            start = pos
            flags,name,desc,attrs = struct.unpack_from('>HHHH',data,pos); pos += 8
            if category == 'methods': result[(pool[name],pool[desc])] = (start,flags)
            for _ in range(attrs):
                length = struct.unpack_from('>I',data,pos+2)[0]; pos += 6+length
    return result


def main():
    root = pathlib.Path(__file__).resolve().parents[2]
    parser = argparse.ArgumentParser(__doc__)
    parser.add_argument('--input-dir',type=pathlib.Path,default=root/'.tmp/work/native-r193/target-classes')
    parser.add_argument('--output-dir',type=pathlib.Path,default=root/'.tmp/work/native-r193/accessor-metadata-classes')
    args = parser.parse_args()
    recipe = {'La9/b;': ('s','(La9/b;)I','a9/b'), 'La9/b$a;': ('p','(La9/b$a;)I','a9/b$a')}
    records = []
    transformed = 0
    for path in sorted(args.input_dir.rglob('*.class')):
        info = parse_class(path)
        original = path.read_bytes(); output = bytearray(original)
        method_change = None
        if info['descriptor'] in recipe:
            name,desc,smali_owner = recipe[info['descriptor']]
            smali_path = root/f'app/src/main/smali/{smali_owner}.smali'
            assert f'.method public static final synthetic {name}{desc}' in smali_path.read_text()
            offset,flags = locations(original)[(name,desc)]
            assert flags == 0x19, hex(flags)
            struct.pack_into('>H',output,offset,flags|0x1000)
            differences = [i for i,(a,b) in enumerate(zip(original,output)) if a!=b]
            assert differences == [offset]
            method_change = dict(name=name,descriptor=desc,beforeAccess=hex(flags),afterAccess='0x1019',
                                 changedByteOffsets=differences,smaliSha256=hashlib.sha256(smali_path.read_bytes()).hexdigest())
            transformed += 1
        target = args.output_dir/path.relative_to(args.input_dir)
        target.parent.mkdir(parents=True,exist_ok=True)
        if target.exists(): assert target.read_bytes() == bytes(output), 'Refuse unknown output overwrite'
        target.write_bytes(output)
        after = parse_class(target)
        assert after['descriptor'] == info['descriptor']
        if method_change:
            method = next(m for m in after['methods'] if (m['name'],m['descriptor']) == (method_change['name'],method_change['descriptor']))
            assert method['access'] == '0x1019'
        records.append(dict(descriptor=info['descriptor'],input=str(path),output=str(target),
                            beforeSha256=hashlib.sha256(original).hexdigest(),afterSha256=hashlib.sha256(output).hexdigest(),
                            methodChange=method_change))
    assert transformed == 2
    (root/'migration/analysis/round193/accessor-metadata-validation.json').write_text(json.dumps(dict(
        transformedMethods=transformed,sourceBuildGraphIntegrated=False,classes=records,
        scope='Prototype source-class metadata strategy; not a native APK or accepted full owner ABI.'),indent=2)+'\n',encoding='utf-8')
    print('verified ACC_SYNTHETIC on two exact source-produced accessors; build graph integration pending')


if __name__ == '__main__':
    main()

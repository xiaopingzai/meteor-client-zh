import re

YARN = '/home/user/.gradle/caches/fabric-loom/1.21.11/net.fabricmc.yarn.1_21_11.1.21.11+build.3-v2/mappings.tiny'

PRIM = {'void':'V','boolean':'Z','byte':'B','char':'C','short':'S','int':'I','long':'J','float':'F','double':'D'}

def type_to_internal(t):
    dims = 0
    while t.endswith('[]'):
        t = t[:-2]; dims += 1
    base = PRIM[t] if t in PRIM else 'L' + t.replace('.', '/') + ';'
    return '[' * dims + base

def desc_to_obf(desc, mp):
    return re.sub(r'L([^;]+);', lambda m: 'L' + mp.get(m.group(1), m.group(1)) + ';', desc)

def convert_desc(desc, obf_to_target, missing):
    def repl(m):
        cls = m.group(1)
        t = obf_to_target.get(cls)
        if t is None:
            missing.add(cls); t = cls
        return 'L' + t + ';'
    return re.sub(r'L([^;]+);', repl, desc)

yarn_classes = []
fields_by_owner = {}
methods_by_owner = {}
cur = None
with open(YARN, encoding='utf-8') as f:
    header = f.readline().split()
    ns = header[3:]
    i_off = ns.index('official'); i_int = ns.index('intermediary'); i_named = ns.index('named')
    for line in f:
        if line.startswith('c\t'):
            p = line.rstrip('\n').split('\t')
            obf = p[1+i_off]; named = p[1+i_named]
            cur = obf
            yarn_classes.append((obf, named))
        elif line.startswith('\tf\t'):
            p = line.rstrip('\n').split('\t')
            fields_by_owner.setdefault(cur, []).append((p[2], p[3+i_off], p[3+i_named]))
        elif line.startswith('\tm\t'):
            p = line.rstrip('\n').split('\t')
            methods_by_owner.setdefault(cur, []).append((p[2], p[3+i_off], p[3+i_named]))

obf_to_named = dict(yarn_classes)
obf_to_moj = {}
moj_to_obf = {}
for path in ['client_mojmap.txt', 'server_mojmap.txt']:
    with open(path, encoding='utf-8') as f:
        for line in f:
            if line.startswith('#') or not line.strip(): continue
            if not line.startswith(' '):
                m = re.match(r'^(.*) -> (.*):$', line.rstrip('\n'))
                if m:
                    moj, obf = m.group(1), m.group(2).replace('.', '/')
                    obf_to_moj[obf] = moj
                    moj_to_obf[moj] = obf

moj_to_obf_internal = {k.replace('.', '/'): v.replace('.', '/') for k, v in moj_to_obf.items()}
method_maps = {}
field_maps = {}
for path in ['client_mojmap.txt', 'server_mojmap.txt']:
    cur = None
    with open(path, encoding='utf-8') as f:
        for line in f:
            if line.startswith('#'): continue
            line = line.rstrip('\n')
            if not line.strip(): continue
            if not line.startswith(' '):
                m = re.match(r'^(.*) -> (.*):$', line)
                if m: cur = m.group(2).replace('.', '/')
                continue
            if cur is None: continue
            s = line.strip()
            m = re.match(r'^(?:\d+:\d+:)?(.+?) (\S+)\((.*?)\) -> (\S+)$', s)
            if m:
                ret, name, params, obfname = m.groups()
                desc = '(' + ''.join(type_to_internal(x.strip()) for x in params.split(',') if x.strip()) + ')' + type_to_internal(ret)
                method_maps[(cur, obfname, desc_to_obf(desc, moj_to_obf_internal))] = name
                continue
            m = re.match(r'^(?:\d+:\d+:)?(\S+) (\S+) -> (\S+)$', s)
            if m:
                typ, name, obfname = m.groups()
                field_maps[(cur, obfname, desc_to_obf(type_to_internal(typ), moj_to_obf_internal))] = name

print('yarn classes', len(yarn_classes), 'moj classes', len(obf_to_moj), 'field maps', len(field_maps), 'method maps', len(method_maps))

moj_internal = {k: v.replace('.', '/') for k, v in obf_to_moj.items()}
missing_named = set(); missing_moj = set()
nf = nm = unk_f = unk_m = 0
with open('named_to_mojmap.tiny', 'w', encoding='utf-8') as out:
    out.write('tiny\t2\t0\tnamed\tmojmap\n')
    for obf, named in yarn_classes:
        moj = moj_internal.get(obf, named)
        out.write(f'c\t{named}\t{moj}\n')
        for descObf, obfName, namedName in fields_by_owner.get(obf, []):
            descNamed = convert_desc(descObf, obf_to_named, missing_named)
            mojName = field_maps.get((obf, obfName, descObf))
            if mojName is None:
                mojName = obfName; unk_f += 1
            else: nf += 1
            out.write(f'\tf\t{descNamed}\t{namedName}\t{mojName}\n')
        for descObf, obfName, namedName in methods_by_owner.get(obf, []):
            descNamed = convert_desc(descObf, obf_to_named, missing_named)
            mojName = method_maps.get((obf, obfName, descObf))
            if mojName is None:
                mojName = obfName; unk_m += 1
            else: nm += 1
            out.write(f'\tm\t{descNamed}\t{namedName}\t{mojName}\n')
print('mapped fields', nf, 'unmapped', unk_f, 'mapped methods', nm, 'unmapped', unk_m, 'missing classes', len(missing_named))

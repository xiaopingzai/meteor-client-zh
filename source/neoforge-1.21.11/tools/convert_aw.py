import sys
# parse named_to_mojmap.tiny
classes = {}
fields = {}
methods = {}
cur = None
with open('named_to_mojmap.tiny', encoding='utf-8') as f:
    f.readline()
    for line in f:
        if line.startswith('c\t'):
            p = line.rstrip('\n').split('\t')
            cur = p[1]
            classes.setdefault(cur, p[2])
        elif line.startswith('\tf\t'):
            p = line.rstrip('\n').split('\t')
            fields[(cur, p[3], p[2])] = p[4]
        elif line.startswith('\tm\t'):
            p = line.rstrip('\n').split('\t')
            methods[(cur, p[3], p[2])] = p[4]

def map_cls(n):
    return classes.get(n, n).replace('/', '.')

def map_desc(d):
    out = ''
    i = 0
    while i < len(d):
        c = d[i]
        if c == 'L':
            j = d.index(';', i)
            cls = d[i+1:j]
            out += 'L' + classes.get(cls, cls) + ';'
            i = j + 1
        else:
            out += c; i += 1
    return out

inp = sys.argv[1] if len(sys.argv) > 1 else '/home/user/Doubao/chats/38461235581599746/work/meteor12111/src/main/resources/meteor-client.accesswidener'
out = []
missing = []
for raw in open(inp, encoding='utf-8'):
    line = raw.strip()
    if not line or line.startswith('#') or line.startswith('accessWidener'): continue
    p = line.split()
    access = 'public'
    if p[0].startswith('accessible') or p[0] == 'extendable' or p[0] == 'mutable':
        access = 'public' if p[0] == 'accessible' else ('public-f' if p[0] == 'mutable' else 'public')
    if p[0] == 'accessible':
        kind = p[1]
        if kind == 'class':
            out.append(f'public {map_cls(p[2])}')
        elif kind == 'field':
            owner, name, desc = p[2], p[3], p[4]
            mapper = classes.get(owner, owner)
            mojName = fields.get((owner, name, desc))
            if mojName is None:
                missing.append(line)
                mojName = name
            out.append(f'public {map_cls(owner)} {mojName}')
        elif kind == 'method':
            owner, name, desc = p[2], p[3], p[4]
            mojName = methods.get((owner, name, desc))
            if mojName is None:
                missing.append(line)
                mojName = name
            out.append(f'public {map_cls(owner)} {mojName}{map_desc(desc)}')
        else:
            missing.append('UNKNOWN TYPE: ' + line)
    else:
        missing.append('UNKNOWN: ' + line)
open('accesstransformer.cfg', 'w', encoding='utf-8').write('\n'.join(out) + '\n')
print('lines', len(out), 'missing', len(missing))
for m in missing[:20]: print('MISSING', m)

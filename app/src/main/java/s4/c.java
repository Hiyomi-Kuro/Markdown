package s4;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import l9.l;
import m9.k;
import m9.t;
import m9.v;
import z8.n;
import z8.p0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f18168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s4.b f18169b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f18170q = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence m(Map.Entry entry) {
            t.e(entry, "entry");
            Object value = entry.getValue();
            return "  " + ((f.a) entry.getKey()).a() + " = " + (value instanceof byte[] ? n.i0((byte[]) value, ", ", "[", "]", 0, null, null, 56, null) : String.valueOf(entry.getValue()));
        }

        @Override
        public Object m(Object codexArg1) {
            return m((Map.Entry) codexArg1);
        }
    }

    public /* synthetic */ c(Map map, boolean z10, int i10, k kVar) {
        this((i10 & 1) != 0 ? new LinkedHashMap() : map, (i10 & 2) != 0 ? true : z10);
    }

    @Override // s4.f
    public Map a() {
        y8.v vVar;
        Set<Map.Entry> setEntrySet = this.f18168a.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(s9.g.e(p0.e(u.w(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                t.d(bArrCopyOf, "copyOf(this, size)");
                vVar = new y8.v(key, bArrCopyOf);
            } else {
                vVar = new y8.v(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(vVar.c(), vVar.d());
        }
        return s4.a.b(linkedHashMap);
    }

    @Override // s4.f
    public Object b(f.a aVar) {
        t.e(aVar, "key");
        Object obj = this.f18168a.get(aVar);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        t.d(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    public final void e() {
        if (this.f18169b.a()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0063  */
    public boolean equals(Object obj) {
        boolean zA;
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        Map map = cVar.f18168a;
        if (map == this.f18168a) {
            return true;
        }
        if (map.size() != this.f18168a.size()) {
            return false;
        }
        Map map2 = cVar.f18168a;
        if (map2.isEmpty()) {
            return true;
        }
        for (Object entryObject : map2.entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            Object obj2 = this.f18168a.get(entry.getKey());
            if (obj2 != null) {
                Object value = entry.getValue();
                if (!(value instanceof byte[])) {
                    zA = t.a(value, obj2);
                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                    zA = true;
                } else {
                    zA = false;
                }
            } else {
                zA = false;
            }
            if (!zA) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        this.f18169b.b(true);
    }

    public final void g(f.b... bVarArr) {
        t.e(bVarArr, "pairs");
        e();
        if (bVarArr.length <= 0) {
            return;
        }
        f.b bVar = bVarArr[0];
        throw null;
    }

    public final Object h(f.a aVar) {
        t.e(aVar, "key");
        e();
        return this.f18168a.remove(aVar);
    }

    public int hashCode() {
        Iterator it = this.f18168a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final void i(f.a aVar, Object obj) {
        t.e(aVar, "key");
        j(aVar, obj);
    }

    public final void j(f.a aVar, Object obj) {
        t.e(aVar, "key");
        e();
        if (obj == null) {
            h(aVar);
            return;
        }
        if (obj instanceof Set) {
            this.f18168a.put(aVar, s4.a.a((Set) obj));
            return;
        }
        if (!(obj instanceof byte[])) {
            this.f18168a.put(aVar, obj);
            return;
        }
        Map map = this.f18168a;
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        t.d(bArrCopyOf, "copyOf(this, size)");
        map.put(aVar, bArrCopyOf);
    }

    public String toString() {
        return u.k0(this.f18168a.entrySet(), ",\n", "{\n", "\n}", 0, null, a.f18170q, 24, null);
    }

    public c(Map map, boolean z10) {
        t.e(map, "preferencesMap");
        this.f18168a = map;
        this.f18169b = new s4.b(z10);
    }
}

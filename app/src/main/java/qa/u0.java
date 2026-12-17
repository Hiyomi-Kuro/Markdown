package qa;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16995a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List f16996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f16997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List f16998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f16999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f17000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set f17001g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Set f17002h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a.C0315a f17003i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Map f17004j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map f17005k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Set f17006l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Set f17007m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Map f17008n;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: qa.u0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0315a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f17009a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final gb.f f17010b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final String f17011c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final String f17012d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private final String f17013e;

            public C0315a(String str, gb.f fVar, String str2, String str3) {
                m9.t.e(str, "classInternalName");
                m9.t.e(fVar, "name");
                m9.t.e(str2, "parameters");
                m9.t.e(str3, "returnType");
                this.f17009a = str;
                this.f17010b = fVar;
                this.f17011c = str2;
                this.f17012d = str3;
                String descriptor = new StringBuilder().append(fVar).append('(').append(str2).append(')').append(str3).toString();
                this.f17013e = za.f0.f24538a.m(str, descriptor);
            }

            public static /* synthetic */ C0315a b(C0315a c0315a, String str, gb.f fVar, String str2, String str3, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = c0315a.f17009a;
                }
                if ((i10 & 2) != 0) {
                    fVar = c0315a.f17010b;
                }
                if ((i10 & 4) != 0) {
                    str2 = c0315a.f17011c;
                }
                if ((i10 & 8) != 0) {
                    str3 = c0315a.f17012d;
                }
                return c0315a.a(str, fVar, str2, str3);
            }

            public final C0315a a(String str, gb.f fVar, String str2, String str3) {
                m9.t.e(str, "classInternalName");
                m9.t.e(fVar, "name");
                m9.t.e(str2, "parameters");
                m9.t.e(str3, "returnType");
                return new C0315a(str, fVar, str2, str3);
            }

            public final gb.f c() {
                return this.f17010b;
            }

            public final String d() {
                return this.f17013e;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0315a)) {
                    return false;
                }
                C0315a c0315a = (C0315a) obj;
                return m9.t.a(this.f17009a, c0315a.f17009a) && m9.t.a(this.f17010b, c0315a.f17010b) && m9.t.a(this.f17011c, c0315a.f17011c) && m9.t.a(this.f17012d, c0315a.f17012d);
            }

            public int hashCode() {
                return (((((this.f17009a.hashCode() * 31) + this.f17010b.hashCode()) * 31) + this.f17011c.hashCode()) * 31) + this.f17012d.hashCode();
            }

            public String toString() {
                return "NameAndSignature(classInternalName=" + this.f17009a + ", name=" + this.f17010b + ", parameters=" + this.f17011c + ", returnType=" + this.f17012d + ')';
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final C0315a m(String str, String str2, String str3, String str4) {
            gb.f fVarL = gb.f.l(str2);
            m9.t.d(fVarL, "identifier(...)");
            return new C0315a(str, fVarL, str3, str4);
        }

        public final gb.f b(gb.f fVar) {
            m9.t.e(fVar, "name");
            return (gb.f) f().get(fVar);
        }

        public final List c() {
            return u0.f16997c;
        }

        public final Set d() {
            return u0.f17001g;
        }

        public final Set e() {
            return u0.f17002h;
        }

        public final Map f() {
            return u0.f17008n;
        }

        public final Set g() {
            return u0.f17007m;
        }

        public final C0315a h() {
            return u0.f17003i;
        }

        public final Map i() {
            return u0.f17000f;
        }

        public final Map j() {
            return u0.f17005k;
        }

        public final boolean k(gb.f fVar) {
            m9.t.e(fVar, "<this>");
            return g().contains(fVar);
        }

        public final b l(String str) {
            m9.t.e(str, "builtinSignature");
            if (c().contains(str)) {
                return b.ONE_COLLECTION_PARAMETER;
            }
            return ((c) z8.p0.j(i(), str)) == c.f17021q ? b.OBJECT_PARAMETER_GENERIC : b.OBJECT_PARAMETER_NON_GENERIC;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum b {
        ONE_COLLECTION_PARAMETER("Ljava/util/Collection<+Ljava/lang/Object;>;", false),
        OBJECT_PARAMETER_NON_GENERIC(null, true),
        OBJECT_PARAMETER_GENERIC("Ljava/lang/Object;", true);


        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private static final /* synthetic */ f9.a f17018v = f9.b.a(values());

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final String f17019p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f17020q;

        b(String str, boolean z10) {
            this.f17019p = str;
            this.f17020q = z10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum c {
        NULL(null),
        INDEX(-1),
        FALSE(Boolean.FALSE),
        MAP_GET_OR_DEFAULT(null) {
        };

        /* JADX INFO: renamed from: q, reason: collision with package name */
        public static final c f17021q = NULL;

        /* JADX INFO: renamed from: r, reason: collision with package name */
        public static final c f17022r = INDEX;

        /* JADX INFO: renamed from: s, reason: collision with package name */
        public static final c f17023s = FALSE;

        /* JADX INFO: renamed from: t, reason: collision with package name */
        public static final c f17024t = MAP_GET_OR_DEFAULT;

        /* JADX INFO: renamed from: u, reason: collision with package name */
        private static final c[] f17025u = values();

        /* JADX INFO: renamed from: v, reason: collision with package name */
        private static final f9.a f17026v = f9.b.a(f17025u);

        /* JADX INFO: renamed from: p, reason: collision with package name */
        private final Object f17027p;

        private c(Object obj) {
            this.f17027p = obj;
        }
    }

    static {
        Set<String> setG = x0.g("containsAll", "removeAll", "retainAll");
        ArrayList arrayList = new ArrayList(z8.u.w(setG, 10));
        for (String str : setG) {
            a aVar = f16995a;
            String strI = pb.e.BOOLEAN.i();
            m9.t.d(strI, "getDesc(...)");
            arrayList.add(aVar.m("java/util/Collection", str, "Ljava/util/Collection;", strI));
        }
        f16996b = arrayList;
        ArrayList arrayList2 = new ArrayList(z8.u.w(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a.C0315a) it.next()).d());
        }
        f16997c = arrayList2;
        List list = f16996b;
        ArrayList arrayList3 = new ArrayList(z8.u.w(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((a.C0315a) it2.next()).c().f());
        }
        f16998d = arrayList3;
        za.f0 f0Var = za.f0.f24538a;
        a aVar2 = f16995a;
        String strI2 = f0Var.i("Collection");
        pb.e eVar = pb.e.BOOLEAN;
        String strI3 = eVar.i();
        m9.t.d(strI3, "getDesc(...)");
        a.C0315a c0315aM = aVar2.m(strI2, "contains", "Ljava/lang/Object;", strI3);
        c cVar = c.f17023s;
        y8.v vVarA = y8.c0.a(c0315aM, cVar);
        String strI4 = f0Var.i("Collection");
        String strI5 = eVar.i();
        m9.t.d(strI5, "getDesc(...)");
        y8.v vVarA2 = y8.c0.a(aVar2.m(strI4, "remove", "Ljava/lang/Object;", strI5), cVar);
        String strI6 = f0Var.i("Map");
        String strI7 = eVar.i();
        m9.t.d(strI7, "getDesc(...)");
        y8.v vVarA3 = y8.c0.a(aVar2.m(strI6, "containsKey", "Ljava/lang/Object;", strI7), cVar);
        String strI8 = f0Var.i("Map");
        String strI9 = eVar.i();
        m9.t.d(strI9, "getDesc(...)");
        y8.v vVarA4 = y8.c0.a(aVar2.m(strI8, "containsValue", "Ljava/lang/Object;", strI9), cVar);
        String strI10 = f0Var.i("Map");
        String strI11 = eVar.i();
        m9.t.d(strI11, "getDesc(...)");
        y8.v vVarA5 = y8.c0.a(aVar2.m(strI10, "remove", "Ljava/lang/Object;Ljava/lang/Object;", strI11), cVar);
        y8.v vVarA6 = y8.c0.a(aVar2.m(f0Var.i("Map"), "getOrDefault", "Ljava/lang/Object;Ljava/lang/Object;", "Ljava/lang/Object;"), c.f17024t);
        a.C0315a c0315aM2 = aVar2.m(f0Var.i("Map"), "get", "Ljava/lang/Object;", "Ljava/lang/Object;");
        c cVar2 = c.f17021q;
        y8.v vVarA7 = y8.c0.a(c0315aM2, cVar2);
        y8.v vVarA8 = y8.c0.a(aVar2.m(f0Var.i("Map"), "remove", "Ljava/lang/Object;", "Ljava/lang/Object;"), cVar2);
        String strI12 = f0Var.i("List");
        pb.e eVar2 = pb.e.INT;
        String strI13 = eVar2.i();
        m9.t.d(strI13, "getDesc(...)");
        a.C0315a c0315aM3 = aVar2.m(strI12, "indexOf", "Ljava/lang/Object;", strI13);
        c cVar3 = c.f17022r;
        y8.v vVarA9 = y8.c0.a(c0315aM3, cVar3);
        String strI14 = f0Var.i("List");
        String strI15 = eVar2.i();
        m9.t.d(strI15, "getDesc(...)");
        Map mapL = z8.p0.l(vVarA, vVarA2, vVarA3, vVarA4, vVarA5, vVarA6, vVarA7, vVarA8, vVarA9, y8.c0.a(aVar2.m(strI14, "lastIndexOf", "Ljava/lang/Object;", strI15), cVar3));
        f16999e = mapL;
        LinkedHashMap linkedHashMap = new LinkedHashMap(z8.p0.e(mapL.size()));
        for (Map.Entry entry : (Set<Map.Entry>) mapL.entrySet()) {
            linkedHashMap.put(((a.C0315a) entry.getKey()).d(), entry.getValue());
        }
        f17000f = linkedHashMap;
        Set setJ = x0.j(f16999e.keySet(), f16996b);
        ArrayList arrayList4 = new ArrayList(z8.u.w(setJ, 10));
        Iterator it3 = setJ.iterator();
        while (it3.hasNext()) {
            arrayList4.add(((a.C0315a) it3.next()).c());
        }
        f17001g = z8.u.N0(arrayList4);
        ArrayList arrayList5 = new ArrayList(z8.u.w(setJ, 10));
        Iterator it4 = setJ.iterator();
        while (it4.hasNext()) {
            arrayList5.add(((a.C0315a) it4.next()).d());
        }
        f17002h = z8.u.N0(arrayList5);
        a aVar3 = f16995a;
        pb.e eVar3 = pb.e.INT;
        String strI16 = eVar3.i();
        m9.t.d(strI16, "getDesc(...)");
        a.C0315a c0315aM4 = aVar3.m("java/util/List", "removeAt", strI16, "Ljava/lang/Object;");
        f17003i = c0315aM4;
        za.f0 f0Var2 = za.f0.f24538a;
        String strH = f0Var2.h("Number");
        String strI17 = pb.e.BYTE.i();
        m9.t.d(strI17, "getDesc(...)");
        y8.v vVarA10 = y8.c0.a(aVar3.m(strH, "toByte", "", strI17), gb.f.l("byteValue"));
        String strH2 = f0Var2.h("Number");
        String strI18 = pb.e.SHORT.i();
        m9.t.d(strI18, "getDesc(...)");
        y8.v vVarA11 = y8.c0.a(aVar3.m(strH2, "toShort", "", strI18), gb.f.l("shortValue"));
        String strH3 = f0Var2.h("Number");
        String strI19 = eVar3.i();
        m9.t.d(strI19, "getDesc(...)");
        y8.v vVarA12 = y8.c0.a(aVar3.m(strH3, "toInt", "", strI19), gb.f.l("intValue"));
        String strH4 = f0Var2.h("Number");
        String strI20 = pb.e.LONG.i();
        m9.t.d(strI20, "getDesc(...)");
        y8.v vVarA13 = y8.c0.a(aVar3.m(strH4, "toLong", "", strI20), gb.f.l("longValue"));
        String strH5 = f0Var2.h("Number");
        String strI21 = pb.e.FLOAT.i();
        m9.t.d(strI21, "getDesc(...)");
        y8.v vVarA14 = y8.c0.a(aVar3.m(strH5, "toFloat", "", strI21), gb.f.l("floatValue"));
        String strH6 = f0Var2.h("Number");
        String strI22 = pb.e.DOUBLE.i();
        m9.t.d(strI22, "getDesc(...)");
        y8.v vVarA15 = y8.c0.a(aVar3.m(strH6, "toDouble", "", strI22), gb.f.l("doubleValue"));
        y8.v vVarA16 = y8.c0.a(c0315aM4, gb.f.l("remove"));
        String strH7 = f0Var2.h("CharSequence");
        String strI23 = eVar3.i();
        m9.t.d(strI23, "getDesc(...)");
        String strI24 = pb.e.CHAR.i();
        m9.t.d(strI24, "getDesc(...)");
        Map mapL2 = z8.p0.l(vVarA10, vVarA11, vVarA12, vVarA13, vVarA14, vVarA15, vVarA16, y8.c0.a(aVar3.m(strH7, "get", strI23, strI24), gb.f.l("charAt")), y8.c0.a(aVar3.m(f0Var2.j("AtomicInteger"), "load", "", "I"), gb.f.l("get")), y8.c0.a(aVar3.m(f0Var2.j("AtomicInteger"), "store", "I", "V"), gb.f.l("set")), y8.c0.a(aVar3.m(f0Var2.j("AtomicInteger"), "exchange", "I", "I"), gb.f.l("getAndSet")), y8.c0.a(aVar3.m(f0Var2.j("AtomicInteger"), "fetchAndAdd", "I", "I"), gb.f.l("getAndAdd")), y8.c0.a(aVar3.m(f0Var2.j("AtomicInteger"), "addAndFetch", "I", "I"), gb.f.l("addAndGet")), y8.c0.a(aVar3.m(f0Var2.j("AtomicLong"), "load", "", "J"), gb.f.l("get")), y8.c0.a(aVar3.m(f0Var2.j("AtomicLong"), "store", "J", "V"), gb.f.l("set")), y8.c0.a(aVar3.m(f0Var2.j("AtomicLong"), "exchange", "J", "J"), gb.f.l("getAndSet")), y8.c0.a(aVar3.m(f0Var2.j("AtomicLong"), "fetchAndAdd", "J", "J"), gb.f.l("getAndAdd")), y8.c0.a(aVar3.m(f0Var2.j("AtomicLong"), "addAndFetch", "J", "J"), gb.f.l("addAndGet")), y8.c0.a(aVar3.m(f0Var2.j("AtomicBoolean"), "load", "", "Z"), gb.f.l("get")), y8.c0.a(aVar3.m(f0Var2.j("AtomicBoolean"), "store", "Z", "V"), gb.f.l("set")), y8.c0.a(aVar3.m(f0Var2.j("AtomicBoolean"), "exchange", "Z", "Z"), gb.f.l("getAndSet")), y8.c0.a(aVar3.m(f0Var2.j("AtomicReference"), "load", "", "Ljava/lang/Object;"), gb.f.l("get")), y8.c0.a(aVar3.m(f0Var2.j("AtomicReference"), "store", "Ljava/lang/Object;", "V"), gb.f.l("set")), y8.c0.a(aVar3.m(f0Var2.j("AtomicReference"), "exchange", "Ljava/lang/Object;", "Ljava/lang/Object;"), gb.f.l("getAndSet")), y8.c0.a(aVar3.m(f0Var2.j("AtomicIntegerArray"), "loadAt", "I", "I"), gb.f.l("get")), y8.c0.a(aVar3.m(f0Var2.j("AtomicIntegerArray"), "storeAt", "II", "V"), gb.f.l("set")), y8.c0.a(aVar3.m(f0Var2.j("AtomicIntegerArray"), "exchangeAt", "II", "I"), gb.f.l("getAndSet")), y8.c0.a(aVar3.m(f0Var2.j("AtomicIntegerArray"), "compareAndSetAt", "III", "Z"), gb.f.l("compareAndSet")), y8.c0.a(aVar3.m(f0Var2.j("AtomicIntegerArray"), "fetchAndAddAt", "II", "I"), gb.f.l("getAndAdd")), y8.c0.a(aVar3.m(f0Var2.j("AtomicIntegerArray"), "addAndFetchAt", "II", "I"), gb.f.l("addAndGet")), y8.c0.a(aVar3.m(f0Var2.j("AtomicLongArray"), "loadAt", "I", "J"), gb.f.l("get")), y8.c0.a(aVar3.m(f0Var2.j("AtomicLongArray"), "storeAt", "IJ", "V"), gb.f.l("set")), y8.c0.a(aVar3.m(f0Var2.j("AtomicLongArray"), "exchangeAt", "IJ", "J"), gb.f.l("getAndSet")), y8.c0.a(aVar3.m(f0Var2.j("AtomicLongArray"), "compareAndSetAt", "IJJ", "Z"), gb.f.l("compareAndSet")), y8.c0.a(aVar3.m(f0Var2.j("AtomicLongArray"), "fetchAndAddAt", "IJ", "J"), gb.f.l("getAndAdd")), y8.c0.a(aVar3.m(f0Var2.j("AtomicLongArray"), "addAndFetchAt", "IJ", "J"), gb.f.l("addAndGet")), y8.c0.a(aVar3.m(f0Var2.j("AtomicReferenceArray"), "loadAt", "I", "Ljava/lang/Object;"), gb.f.l("get")), y8.c0.a(aVar3.m(f0Var2.j("AtomicReferenceArray"), "storeAt", "ILjava/lang/Object;", "V"), gb.f.l("set")), y8.c0.a(aVar3.m(f0Var2.j("AtomicReferenceArray"), "exchangeAt", "ILjava/lang/Object;", "Ljava/lang/Object;"), gb.f.l("getAndSet")), y8.c0.a(aVar3.m(f0Var2.j("AtomicReferenceArray"), "compareAndSetAt", "ILjava/lang/Object;Ljava/lang/Object;", "Z"), gb.f.l("compareAndSet")));
        f17004j = mapL2;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(z8.p0.e(mapL2.size()));
        for (Map.Entry entry2 : (Set<Map.Entry>) mapL2.entrySet()) {
            linkedHashMap2.put(((a.C0315a) entry2.getKey()).d(), entry2.getValue());
        }
        f17005k = linkedHashMap2;
        Map map = f17004j;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry entry3 : (Set<Map.Entry>) map.entrySet()) {
            linkedHashSet.add(a.C0315a.b((a.C0315a) entry3.getKey(), null, (gb.f) entry3.getValue(), null, null, 13, null).d());
        }
        f17006l = linkedHashSet;
        Set setKeySet = f17004j.keySet();
        HashSet hashSet = new HashSet();
        Iterator it5 = setKeySet.iterator();
        while (it5.hasNext()) {
            hashSet.add(((a.C0315a) it5.next()).c());
        }
        f17007m = hashSet;
        Set<Map.Entry> setEntrySet = f17004j.entrySet();
        ArrayList<y8.v> arrayList6 = new ArrayList(z8.u.w(setEntrySet, 10));
        for (Map.Entry entry4 : setEntrySet) {
            arrayList6.add(new y8.v(((a.C0315a) entry4.getKey()).c(), entry4.getValue()));
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(s9.g.e(z8.p0.e(z8.u.w(arrayList6, 10)), 16));
        for (y8.v vVar : arrayList6) {
            linkedHashMap3.put((gb.f) vVar.d(), (gb.f) vVar.c());
        }
        f17008n = linkedHashMap3;
    }
}

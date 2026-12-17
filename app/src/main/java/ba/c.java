package ba;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f6289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f6290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f6291c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f6292d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f6293e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final gb.b f6294f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final gb.c f6295g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final gb.b f6296h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final gb.b f6297i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final gb.b f6298j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final HashMap f6299k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final HashMap f6300l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final HashMap f6301m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final HashMap f6302n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final HashMap f6303o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final HashMap f6304p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final List f6305q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final gb.b f6306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final gb.b f6307b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final gb.b f6308c;

        public a(gb.b bVar, gb.b bVar2, gb.b bVar3) {
            m9.t.e(bVar, "javaClass");
            m9.t.e(bVar2, "kotlinReadOnly");
            m9.t.e(bVar3, "kotlinMutable");
            this.f6306a = bVar;
            this.f6307b = bVar2;
            this.f6308c = bVar3;
        }

        public final gb.b a() {
            return this.f6306a;
        }

        public final gb.b b() {
            return this.f6307b;
        }

        public final gb.b c() {
            return this.f6308c;
        }

        public final gb.b d() {
            return this.f6306a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m9.t.a(this.f6306a, aVar.f6306a) && m9.t.a(this.f6307b, aVar.f6307b) && m9.t.a(this.f6308c, aVar.f6308c);
        }

        public int hashCode() {
            return (((this.f6306a.hashCode() * 31) + this.f6307b.hashCode()) * 31) + this.f6308c.hashCode();
        }

        public String toString() {
            return "PlatformMutabilityMapping(javaClass=" + this.f6306a + ", kotlinReadOnly=" + this.f6307b + ", kotlinMutable=" + this.f6308c + ')';
        }
    }

    static {
        c cVar = new c();
        f6289a = cVar;
        StringBuilder sb2 = new StringBuilder();
        aa.f.a aVar = aa.f.a.f854f;
        sb2.append(aVar.b());
        sb2.append('.');
        sb2.append(aVar.a());
        f6290b = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        aa.f.b bVar = aa.f.b.f855f;
        sb3.append(bVar.b());
        sb3.append('.');
        sb3.append(bVar.a());
        f6291c = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        aa.f.d dVar = aa.f.d.f857f;
        sb4.append(dVar.b());
        sb4.append('.');
        sb4.append(dVar.a());
        f6292d = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        aa.f.c cVar2 = aa.f.c.f856f;
        sb5.append(cVar2.b());
        sb5.append('.');
        sb5.append(cVar2.a());
        f6293e = sb5.toString();
        gb.b.a aVar2 = gb.b.f10911d;
        gb.b bVarC = aVar2.c(new gb.c("kotlin.jvm.functions.FunctionN"));
        f6294f = bVarC;
        f6295g = bVarC.a();
        gb.i iVar = gb.i.f10951a;
        f6296h = iVar.l();
        f6297i = iVar.k();
        f6298j = cVar.g(Class.class);
        f6299k = new HashMap();
        f6300l = new HashMap();
        f6301m = new HashMap();
        f6302n = new HashMap();
        f6303o = new HashMap();
        f6304p = new HashMap();
        gb.b bVarC2 = aVar2.c(z9.o.a.W);
        a aVar3 = new a(cVar.g(Iterable.class), bVarC2, new gb.b(bVarC2.f(), gb.e.g(z9.o.a.f24443e0, bVarC2.f()), false));
        gb.b bVarC3 = aVar2.c(z9.o.a.V);
        a aVar4 = new a(cVar.g(Iterator.class), bVarC3, new gb.b(bVarC3.f(), gb.e.g(z9.o.a.f24441d0, bVarC3.f()), false));
        gb.b bVarC4 = aVar2.c(z9.o.a.X);
        a aVar5 = new a(cVar.g(Collection.class), bVarC4, new gb.b(bVarC4.f(), gb.e.g(z9.o.a.f24445f0, bVarC4.f()), false));
        gb.b bVarC5 = aVar2.c(z9.o.a.Y);
        a aVar6 = new a(cVar.g(List.class), bVarC5, new gb.b(bVarC5.f(), gb.e.g(z9.o.a.f24447g0, bVarC5.f()), false));
        gb.b bVarC6 = aVar2.c(z9.o.a.f24435a0);
        a aVar7 = new a(cVar.g(Set.class), bVarC6, new gb.b(bVarC6.f(), gb.e.g(z9.o.a.f24451i0, bVarC6.f()), false));
        gb.b bVarC7 = aVar2.c(z9.o.a.Z);
        a aVar8 = new a(cVar.g(ListIterator.class), bVarC7, new gb.b(bVarC7.f(), gb.e.g(z9.o.a.f24449h0, bVarC7.f()), false));
        gb.c cVar3 = z9.o.a.f24437b0;
        gb.b bVarC8 = aVar2.c(cVar3);
        a aVar9 = new a(cVar.g(Map.class), bVarC8, new gb.b(bVarC8.f(), gb.e.g(z9.o.a.f24453j0, bVarC8.f()), false));
        gb.b bVarD = aVar2.c(cVar3).d(z9.o.a.f24439c0.f());
        List listO = z8.u.o(aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, new a(cVar.g(Map.Entry.class), bVarD, new gb.b(bVarD.f(), gb.e.g(z9.o.a.f24455k0, bVarD.f()), false)));
        f6305q = listO;
        cVar.f(Object.class, z9.o.a.f24436b);
        cVar.f(String.class, z9.o.a.f24448h);
        cVar.f(CharSequence.class, z9.o.a.f24446g);
        cVar.e(Throwable.class, z9.o.a.f24474u);
        cVar.f(Cloneable.class, z9.o.a.f24440d);
        cVar.f(Number.class, z9.o.a.f24468r);
        cVar.e(Comparable.class, z9.o.a.f24476v);
        cVar.f(Enum.class, z9.o.a.f24470s);
        cVar.e(Annotation.class, z9.o.a.G);
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            f6289a.d((a) it.next());
        }
        for (pb.e eVar : pb.e.values()) {
            c cVar4 = f6289a;
            gb.b.a aVar10 = gb.b.f10911d;
            gb.c cVarM = eVar.m();
            m9.t.d(cVarM, "getWrapperFqName(...)");
            gb.b bVarC9 = aVar10.c(cVarM);
            z9.l lVarL = eVar.l();
            m9.t.d(lVarL, "getPrimitiveType(...)");
            cVar4.a(bVarC9, aVar10.c(z9.o.c(lVarL)));
        }
        for (gb.b bVar2 : (java.lang.Iterable<gb.b>) z9.d.f24361a.a()) {
            f6289a.a(gb.b.f10911d.c(new gb.c("kotlin.jvm.internal." + bVar2.h().f() + "CompanionObject")), bVar2.d(gb.h.f10935d));
        }
        for (int i10 = 0; i10 < 23; i10++) {
            c cVar5 = f6289a;
            cVar5.a(gb.b.f10911d.c(new gb.c("kotlin.jvm.functions.Function" + i10)), z9.o.a(i10));
            cVar5.c(new gb.c(f6291c + i10), f6296h);
        }
        for (int i11 = 0; i11 < 22; i11++) {
            aa.f.c cVar6 = aa.f.c.f856f;
            String suspendPrefix = new StringBuilder().append(cVar6.b()).append('.').append(cVar6.a()).toString();
            String indexedFunctionName = new StringBuilder().append(suspendPrefix).append(i11).toString();
            f6289a.c(new gb.c(indexedFunctionName), f6296h);
        }
        c cVar7 = f6289a;
        cVar7.c(new gb.c("kotlin.concurrent.atomics.AtomicInt"), cVar7.g(AtomicInteger.class));
        cVar7.c(new gb.c("kotlin.concurrent.atomics.AtomicLong"), cVar7.g(AtomicLong.class));
        cVar7.c(new gb.c("kotlin.concurrent.atomics.AtomicBoolean"), cVar7.g(AtomicBoolean.class));
        cVar7.c(new gb.c("kotlin.concurrent.atomics.AtomicReference"), cVar7.g(AtomicReference.class));
        cVar7.c(new gb.c("kotlin.concurrent.atomics.AtomicIntArray"), cVar7.g(AtomicIntegerArray.class));
        cVar7.c(new gb.c("kotlin.concurrent.atomics.AtomicLongArray"), cVar7.g(AtomicLongArray.class));
        cVar7.c(new gb.c("kotlin.concurrent.atomics.AtomicArray"), cVar7.g(AtomicReferenceArray.class));
        cVar7.c(z9.o.a.f24438c.m(), cVar7.g(Void.class));
    }

    private c() {
    }

    private final void a(gb.b bVar, gb.b bVar2) {
        b(bVar, bVar2);
        c(bVar2.a(), bVar);
    }

    private final void b(gb.b bVar, gb.b bVar2) {
        f6299k.put(bVar.a().i(), bVar2);
    }

    private final void c(gb.c cVar, gb.b bVar) {
        f6300l.put(cVar.i(), bVar);
    }

    private final void d(a aVar) {
        gb.b bVarA = aVar.a();
        gb.b bVarB = aVar.b();
        gb.b bVarC = aVar.c();
        a(bVarA, bVarB);
        c(bVarC.a(), bVarA);
        f6303o.put(bVarC, bVarB);
        f6304p.put(bVarB, bVarC);
        gb.c cVarA = bVarB.a();
        gb.c cVarA2 = bVarC.a();
        f6301m.put(bVarC.a().i(), cVarA);
        f6302n.put(cVarA.i(), cVarA2);
    }

    private final void e(Class cls, gb.c cVar) {
        a(g(cls), gb.b.f10911d.c(cVar));
    }

    private final void f(Class cls, gb.d dVar) {
        e(cls, dVar.m());
    }

    private final gb.b g(Class cls) {
        if (!cls.isPrimitive()) {
            cls.isArray();
        }
        Class<?> declaringClass = cls.getDeclaringClass();
        if (declaringClass == null) {
            gb.b.a aVar = gb.b.f10911d;
            String canonicalName = cls.getCanonicalName();
            m9.t.d(canonicalName, "getCanonicalName(...)");
            return aVar.c(new gb.c(canonicalName));
        }
        gb.b bVarG = g(declaringClass);
        gb.f fVarL = gb.f.l(cls.getSimpleName());
        m9.t.d(fVarL, "identifier(...)");
        return bVarG.d(fVarL);
    }

    private final boolean j(gb.d dVar, String str) {
        Integer numT;
        String strA = dVar.a();
        if (!lc.p.O(strA, str, false, 2, null)) {
            return false;
        }
        String strSubstring = strA.substring(str.length());
        m9.t.d(strSubstring, "substring(...)");
        return (lc.p.w0(strSubstring, '0', false, 2, null) || (numT = lc.p.t(strSubstring)) == null || numT.intValue() < 23) ? false : true;
    }

    public final gb.c h() {
        return f6295g;
    }

    public final List i() {
        return f6305q;
    }

    public final boolean k(gb.d dVar) {
        return f6301m.containsKey(dVar);
    }

    public final boolean l(gb.d dVar) {
        return f6302n.containsKey(dVar);
    }

    public final gb.b m(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        return (gb.b) f6299k.get(cVar.i());
    }

    public final gb.b n(gb.d dVar) {
        m9.t.e(dVar, "kotlinFqName");
        if (j(dVar, f6290b)) {
            return f6294f;
        }
        if (j(dVar, f6292d)) {
            return f6294f;
        }
        if (j(dVar, f6291c)) {
            return f6296h;
        }
        return j(dVar, f6293e) ? f6296h : (gb.b) f6300l.get(dVar);
    }

    public final gb.c o(gb.d dVar) {
        return (gb.c) f6301m.get(dVar);
    }

    public final gb.c p(gb.d dVar) {
        return (gb.c) f6302n.get(dVar);
    }
}

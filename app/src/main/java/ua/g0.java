package ua;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g0 extends a1 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final xa.u f20324n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final d0 f20325o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final xb.j f20326p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final xb.h f20327q;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final gb.f f20328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final xa.g f20329b;

        public a(gb.f fVar, xa.g gVar) {
            m9.t.e(fVar, "name");
            this.f20328a = fVar;
            this.f20329b = gVar;
        }

        public final xa.g a() {
            return this.f20329b;
        }

        public final gb.f b() {
            return this.f20328a;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && m9.t.a(this.f20328a, ((a) obj).f20328a);
        }

        public int hashCode() {
            return this.f20328a.hashCode();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class b {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final ca.e f20330a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ca.e eVar) {
                super(null);
                m9.t.e(eVar, "descriptor");
                this.f20330a = eVar;
            }

            public final ca.e a() {
                return this.f20330a;
            }
        }

        /* JADX INFO: renamed from: ua.g0$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0360b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0360b f20331a = new C0360b();

            private C0360b() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final c f20332a = new c();

            private c() {
                super(null);
            }
        }

        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(ta.k kVar, xa.u uVar, d0 d0Var) {
        super(kVar);
        m9.t.e(kVar, "c");
        m9.t.e(uVar, "jPackage");
        m9.t.e(d0Var, "ownerDescriptor");
        this.f20324n = uVar;
        this.f20325o = d0Var;
        this.f20326p = kVar.e().h(new e0(kVar, this));
        this.f20327q = kVar.e().a(new f0(this, kVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.e i0(g0 g0Var, ta.k kVar, a aVar) {
        m9.t.e(aVar, "request");
        gb.b bVar = new gb.b(g0Var.R().e(), aVar.b());
        za.v.a aVarC = aVar.a() != null ? kVar.a().j().c(aVar.a(), g0Var.m0()) : kVar.a().j().a(bVar, g0Var.m0());
        za.x xVarA = aVarC != null ? aVarC.a() : null;
        gb.b bVarI = xVarA != null ? xVarA.i() : null;
        if (bVarI != null && (bVarI.j() || bVarI.i())) {
            return null;
        }
        b bVarP0 = g0Var.p0(xVarA);
        if (bVarP0 instanceof b.a) {
            return ((b.a) bVarP0).a();
        }
        if (bVarP0 instanceof b.c) {
            return null;
        }
        if (!(bVarP0 instanceof b.C0360b)) {
            throw new y8.t();
        }
        xa.g gVarA = aVar.a();
        if (gVarA == null) {
            gVarA = kVar.a().d().b(new qa.u.a(bVar, null, null, 4, null));
        }
        xa.g gVar = gVarA;
        if ((gVar != null ? gVar.L() : null) != xa.d0.BINARY) {
            gb.c cVarE = gVar != null ? gVar.e() : null;
            if (cVarE == null || cVarE.c() || !m9.t.a(cVarE.d(), g0Var.R().e())) {
                return null;
            }
            n nVar = new n(kVar, g0Var.R(), gVar, null, 8, null);
            kVar.a().e().a(nVar);
            return nVar;
        }
        throw new IllegalStateException("Couldn't find kotlin binary class for light class created by kotlin binary file\nJavaClass: " + gVar + "\nClassId: " + bVar + "\nfindKotlinClass(JavaClass) = " + za.w.b(kVar.a().j(), gVar, g0Var.m0()) + "\nfindKotlinClass(ClassId) = " + za.w.a(kVar.a().j(), bVar, g0Var.m0()) + '\n');
    }

    private final ca.e j0(gb.f fVar, xa.g gVar) {
        if (!gb.h.f10932a.a(fVar)) {
            return null;
        }
        Set set = (Set) this.f20326p.b();
        if (gVar != null || set == null || set.contains(fVar.f())) {
            return (ca.e) this.f20327q.m(new a(fVar, gVar));
        }
        return null;
    }

    private final db.c m0() {
        return L().a().b().f().g().g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Set o0(ta.k kVar, g0 g0Var) {
        return kVar.a().d().a(g0Var.R().e());
    }

    private final b p0(za.x xVar) {
        if (xVar == null) {
            return b.C0360b.f20331a;
        }
        if (xVar.b().c() != ab.a.EnumC0013a.CLASS) {
            return b.c.f20332a;
        }
        ca.e eVarN = L().a().b().n(xVar);
        return eVarN != null ? new b.a(eVarN) : b.C0360b.f20331a;
    }

    @Override // ua.t0
    protected void B(Collection collection, gb.f fVar) {
        m9.t.e(collection, "result");
        m9.t.e(fVar, "name");
    }

    @Override // ua.t0
    protected Set D(rb.d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        return z8.x0.d();
    }

    @Override // ua.t0, rb.l, rb.k
    public Collection b(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return z8.u.l();
    }

    @Override // ua.t0, rb.l, rb.n
    public Collection f(rb.d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        m9.t.e(lVar, "nameFilter");
        rb.d.a aVar = rb.d.f17341c;
        if (!dVar.a(aVar.e() | aVar.c())) {
            return z8.u.l();
        }
        Iterable iterable = (Iterable) K().b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            ca.m mVar = (ca.m) obj;
            if (mVar instanceof ca.e) {
                gb.f name = ((ca.e) mVar).getName();
                m9.t.d(name, "getName(...)");
                if (((Boolean) lVar.m(name)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final ca.e k0(xa.g gVar) {
        m9.t.e(gVar, "javaClass");
        return j0(gVar.getName(), gVar);
    }

    @Override // rb.l, rb.n
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public ca.e e(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        return j0(fVar, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ua.t0
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public d0 R() {
        return this.f20325o;
    }

    @Override // ua.t0
    protected Set v(rb.d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        if (!dVar.a(rb.d.f17341c.e())) {
            return z8.x0.d();
        }
        Set set = (Set) this.f20326p.b();
        if (set != null) {
            HashSet hashSet = new HashSet();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                hashSet.add(gb.f.l((String) it.next()));
            }
            return hashSet;
        }
        xa.u uVar = this.f20324n;
        if (lVar == null) {
            lVar = ic.i.k();
        }
        Collection<xa.g> collectionV = uVar.v(lVar);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (xa.g gVar : collectionV) {
            gb.f name = gVar.L() == xa.d0.SOURCE ? null : gVar.getName();
            if (name != null) {
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // ua.t0
    protected Set x(rb.d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        return z8.x0.d();
    }

    @Override // ua.t0
    protected c z() {
        return c.a.f20305a;
    }
}

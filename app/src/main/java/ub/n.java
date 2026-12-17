package ub;

import java.util.Spliterator;
import java.util.List;
import kotlin.io.ConstantsKt;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final xb.n f20488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ca.h0 f20489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final o f20490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final j f20491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e f20492e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ca.o0 f20493f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b0 f20494g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final w f20495h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ka.c f20496i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final x f20497j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Iterable f20498k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final ca.m0 f20499l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final m f20500m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ea.a f20501n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ea.c f20502o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ib.g f20503p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final zb.p f20504q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final qb.a f20505r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f20506s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final v f20507t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final l f20508u;

    public n(xb.n nVar, ca.h0 h0Var, o oVar, j jVar, e eVar, ca.o0 o0Var, b0 b0Var, w wVar, ka.c cVar, x xVar, Iterable iterable, ca.m0 m0Var, m mVar, ea.a aVar, ea.c cVar2, ib.g gVar, zb.p pVar, qb.a aVar2, List list, v vVar) {
        m9.t.e(nVar, "storageManager");
        m9.t.e(h0Var, "moduleDescriptor");
        m9.t.e(oVar, "configuration");
        m9.t.e(jVar, "classDataFinder");
        m9.t.e(eVar, "annotationAndConstantLoader");
        m9.t.e(o0Var, "packageFragmentProvider");
        m9.t.e(b0Var, "localClassifierTypeSettings");
        m9.t.e(wVar, "errorReporter");
        m9.t.e(cVar, "lookupTracker");
        m9.t.e(xVar, "flexibleTypeDeserializer");
        m9.t.e(iterable, "fictitiousClassDescriptorFactories");
        m9.t.e(m0Var, "notFoundClasses");
        m9.t.e(mVar, "contractDeserializer");
        m9.t.e(aVar, "additionalClassPartsProvider");
        m9.t.e(cVar2, "platformDependentDeclarationFilter");
        m9.t.e(gVar, "extensionRegistryLite");
        m9.t.e(pVar, "kotlinTypeChecker");
        m9.t.e(aVar2, "samConversionResolver");
        m9.t.e(list, "typeAttributeTranslators");
        m9.t.e(vVar, "enumEntriesDeserializationSupport");
        this.f20488a = nVar;
        this.f20489b = h0Var;
        this.f20490c = oVar;
        this.f20491d = jVar;
        this.f20492e = eVar;
        this.f20493f = o0Var;
        this.f20494g = b0Var;
        this.f20495h = wVar;
        this.f20496i = cVar;
        this.f20497j = xVar;
        this.f20498k = iterable;
        this.f20499l = m0Var;
        this.f20500m = mVar;
        this.f20501n = aVar;
        this.f20502o = cVar2;
        this.f20503p = gVar;
        this.f20504q = pVar;
        this.f20505r = aVar2;
        this.f20506s = list;
        this.f20507t = vVar;
        this.f20508u = new l(this);
    }

    public final p a(ca.n0 n0Var, db.d dVar, db.h hVar, db.j jVar, db.a aVar, wb.s sVar) {
        m9.t.e(n0Var, "descriptor");
        m9.t.e(dVar, "nameResolver");
        m9.t.e(hVar, "typeTable");
        m9.t.e(jVar, "versionRequirementTable");
        m9.t.e(aVar, "metadataVersion");
        return new p(this, dVar, n0Var, hVar, jVar, aVar, sVar, null, z8.u.l());
    }

    public final ca.e b(gb.b bVar) {
        m9.t.e(bVar, "classId");
        return l.f(this.f20508u, bVar, null, 2, null);
    }

    public final ea.a c() {
        return this.f20501n;
    }

    public final e d() {
        return this.f20492e;
    }

    public final j e() {
        return this.f20491d;
    }

    public final l f() {
        return this.f20508u;
    }

    public final o g() {
        return this.f20490c;
    }

    public final m h() {
        return this.f20500m;
    }

    public final v i() {
        return this.f20507t;
    }

    public final w j() {
        return this.f20495h;
    }

    public final ib.g k() {
        return this.f20503p;
    }

    public final Iterable l() {
        return this.f20498k;
    }

    public final x m() {
        return this.f20497j;
    }

    public final zb.p n() {
        return this.f20504q;
    }

    public final b0 o() {
        return this.f20494g;
    }

    public final ka.c p() {
        return this.f20496i;
    }

    public final ca.h0 q() {
        return this.f20489b;
    }

    public final ca.m0 r() {
        return this.f20499l;
    }

    public final ca.o0 s() {
        return this.f20493f;
    }

    public final ea.c t() {
        return this.f20502o;
    }

    public final xb.n u() {
        return this.f20488a;
    }

    public final List v() {
        return this.f20506s;
    }

    public /* synthetic */ n(xb.n nVar, ca.h0 h0Var, o oVar, j jVar, e eVar, ca.o0 o0Var, b0 b0Var, w wVar, ka.c cVar, x xVar, Iterable iterable, ca.m0 m0Var, m mVar, ea.a aVar, ea.c cVar2, ib.g gVar, zb.p pVar, qb.a aVar2, List list, v vVar, int i10, m9.k kVar) {
        this(nVar, h0Var, oVar, jVar, eVar, o0Var, b0Var, wVar, cVar, xVar, iterable, m0Var, mVar, (i10 & ConstantsKt.DEFAULT_BUFFER_SIZE) != 0 ? ea.a.C0159a.f9703a : aVar, (i10 & Spliterator.SUBSIZED) != 0 ? ea.c.a.f9704a : cVar2, gVar, (65536 & i10) != 0 ? zb.p.f24659b.a() : pVar, aVar2, (262144 & i10) != 0 ? z8.u.e(yb.x.f24028a) : list, (i10 & 524288) != 0 ? v.a.f20559a : vVar);
    }
}

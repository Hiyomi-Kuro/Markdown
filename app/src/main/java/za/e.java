package za;

import ca.g1;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import ub.o0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e implements ub.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f24527b = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f24528a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class a {
        public abstract Map a();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        public final x a(o0 o0Var, boolean z10, boolean z11, Boolean bool, boolean z12, v vVar, db.c cVar) {
            o0.a aVarH;
            m9.t.e(o0Var, "container");
            m9.t.e(vVar, "kotlinClassFinder");
            m9.t.e(cVar, "metadataVersion");
            if (z10) {
                if (bool == null) {
                    throw new IllegalStateException(("isConst should not be null for property (container=" + o0Var + ')').toString());
                }
                if (o0Var instanceof o0.a) {
                    o0.a aVar = (o0.a) o0Var;
                    if (aVar.g() == bb.c.EnumC0108c.INTERFACE) {
                        gb.b bVarE = aVar.e();
                        gb.f fVarL = gb.f.l("DefaultImpls");
                        m9.t.d(fVarL, "identifier(...)");
                        return w.a(vVar, bVarE.d(fVarL), cVar);
                    }
                }
                if (bool.booleanValue() && (o0Var instanceof o0.b)) {
                    g1 g1VarC = o0Var.c();
                    r rVar = g1VarC instanceof r ? (r) g1VarC : null;
                    pb.d dVarF = rVar != null ? rVar.f() : null;
                    if (dVarF != null) {
                        gb.b.a aVar2 = gb.b.f10911d;
                        String strF = dVarF.f();
                        m9.t.d(strF, "getInternalName(...)");
                        return w.a(vVar, aVar2.c(new gb.c(lc.p.H(strF, '/', '.', false, 4, null))), cVar);
                    }
                }
            }
            if (z11 && (o0Var instanceof o0.a)) {
                o0.a aVar3 = (o0.a) o0Var;
                if (aVar3.g() == bb.c.EnumC0108c.COMPANION_OBJECT && (aVarH = aVar3.h()) != null && (aVarH.g() == bb.c.EnumC0108c.CLASS || aVarH.g() == bb.c.EnumC0108c.ENUM_CLASS || (z12 && (aVarH.g() == bb.c.EnumC0108c.INTERFACE || aVarH.g() == bb.c.EnumC0108c.ANNOTATION_CLASS)))) {
                    g1 g1VarC2 = aVarH.c();
                    z zVar = g1VarC2 instanceof z ? (z) g1VarC2 : null;
                    if (zVar != null) {
                        return zVar.d();
                    }
                    return null;
                }
            }
            if (!(o0Var instanceof o0.b) || !(o0Var.c() instanceof r)) {
                return null;
            }
            g1 g1VarC3 = o0Var.c();
            m9.t.c(g1VarC3, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
            r rVar2 = (r) g1VarC3;
            x xVarG = rVar2.g();
            return xVarG == null ? w.a(vVar, rVar2.d(), cVar) : xVarG;
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private enum c {
        PROPERTY,
        BACKING_FIELD,
        DELEGATE_FIELD;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final /* synthetic */ f9.a f24533t = f9.b.a(values());
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24534a;

        static {
            int[] iArr = new int[ub.d.values().length];
            try {
                iArr[ub.d.PROPERTY_GETTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ub.d.PROPERTY_SETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ub.d.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f24534a = iArr;
        }
    }

    /* JADX INFO: renamed from: za.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0419e implements x.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e f24535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f24536b;

        C0419e(e eVar, ArrayList arrayList) {
            this.f24535a = eVar;
            this.f24536b = arrayList;
        }

        @Override // za.x.c
        public void a() {
        }

        @Override // za.x.c
        public x.a b(gb.b bVar, g1 g1Var) {
            m9.t.e(bVar, "classId");
            m9.t.e(g1Var, "source");
            return this.f24535a.A(bVar, g1Var, this.f24536b);
        }
    }

    public e(v vVar) {
        m9.t.e(vVar, "kotlinClassFinder");
        this.f24528a = vVar;
    }

    private final List B(o0 o0Var, ib.p pVar, ub.d dVar, int i10) {
        a0 a0VarU = u(this, pVar, o0Var.b(), o0Var.d(), dVar, false, 16, null);
        return a0VarU == null ? z8.u.l() : p(this, o0Var, a0.f24512b.e(a0VarU, i10), false, false, null, false, 60, null);
    }

    private final List C(o0 o0Var, bb.o oVar, c cVar) {
        Boolean boolD = db.b.D.d(oVar.H0());
        m9.t.d(boolD, "get(...)");
        boolD.booleanValue();
        boolean zF = fb.h.f(oVar);
        if (cVar == c.PROPERTY) {
            a0 a0VarB = f.b(oVar, o0Var.b(), o0Var.d(), false, true, false, 40, null);
            return a0VarB == null ? z8.u.l() : p(this, o0Var, a0VarB, true, false, boolD, zF, 8, null);
        }
        a0 a0VarB2 = f.b(oVar, o0Var.b(), o0Var.d(), true, false, false, 48, null);
        if (a0VarB2 == null) {
            return z8.u.l();
        }
        return lc.p.S(a0VarB2.a(), "$delegate", false, 2, null) != (cVar == c.DELEGATE_FIELD) ? z8.u.l() : o(o0Var, a0VarB2, true, true, boolD, zF);
    }

    private final x D(o0.a aVar) {
        g1 g1VarC = aVar.c();
        z zVar = g1VarC instanceof z ? (z) g1VarC : null;
        if (zVar != null) {
            return zVar.d();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0012  */
    private final int n(o0 o0Var, ib.p pVar) {
        int iV = v(pVar);
        int i10 = 0;
        if (pVar instanceof bb.j) {
            if (db.g.g((bb.j) pVar)) {
                i10 = 1;
            }
        } else if (pVar instanceof bb.o) {
            if (db.g.h((bb.o) pVar)) {
                i10 = 1;
            }
        } else {
            if (!(pVar instanceof bb.e)) {
                throw new UnsupportedOperationException("Unsupported message: " + pVar.getClass());
            }
            m9.t.c(o0Var, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class");
            o0.a aVar = (o0.a) o0Var;
            if (aVar.g() == bb.c.EnumC0108c.ENUM_CLASS) {
                i10 = 2;
            } else if (aVar.i()) {
                i10 = 1;
            }
        }
        return iV + i10;
    }

    private final List o(o0 o0Var, a0 a0Var, boolean z10, boolean z11, Boolean bool, boolean z12) {
        x xVarQ = q(o0Var, f24527b.a(o0Var, z10, z11, bool, z12, this.f24528a, x()));
        if (xVarQ == null) {
            return z8.u.l();
        }
        List list = (List) r(xVarQ).a().get(a0Var);
        return list == null ? z8.u.l() : list;
    }

    static /* synthetic */ List p(e eVar, o0 o0Var, a0 a0Var, boolean z10, boolean z11, Boolean bool, boolean z12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        if ((i10 & 16) != 0) {
            bool = null;
        }
        if ((i10 & 32) != 0) {
            z12 = false;
        }
        return eVar.o(o0Var, a0Var, z10, z11, bool, z12);
    }

    public static /* synthetic */ a0 u(e eVar, ib.p pVar, db.d dVar, db.h hVar, ub.d dVar2, boolean z10, int i10, Object obj) {
        if (obj == null) {
            return eVar.t(pVar, dVar, hVar, dVar2, (i10 & 16) != 0 ? false : z10);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
    }

    private final int v(ib.p pVar) {
        if (pVar instanceof bb.j) {
            return ((bb.j) pVar).j0();
        }
        if (pVar instanceof bb.o) {
            return ((bb.o) pVar).t0();
        }
        return 0;
    }

    protected final x.a A(gb.b bVar, g1 g1Var, List list) {
        m9.t.e(bVar, "annotationClassId");
        m9.t.e(g1Var, "source");
        m9.t.e(list, "result");
        if (y9.a.f23740a.b().contains(bVar)) {
            return null;
        }
        return z(bVar, g1Var, list);
    }

    @Override // ub.h
    public List a(bb.t tVar, db.d dVar) {
        m9.t.e(tVar, "proto");
        m9.t.e(dVar, "nameResolver");
        Object objU = tVar.u(eb.a.f9714h);
        m9.t.d(objU, "getExtension(...)");
        Iterable<bb.b> iterable = (Iterable) objU;
        ArrayList arrayList = new ArrayList(z8.u.w(iterable, 10));
        for (bb.b bVar : iterable) {
            m9.t.b(bVar);
            arrayList.add(l(bVar, dVar));
        }
        return arrayList;
    }

    @Override // ub.h
    public List b(o0 o0Var, ib.p pVar, ub.d dVar, int i10, bb.v vVar) {
        m9.t.e(o0Var, "container");
        m9.t.e(pVar, "callableProto");
        m9.t.e(dVar, "kind");
        return B(o0Var, pVar, dVar, i10);
    }

    @Override // ub.h
    public List d(o0 o0Var, ib.p pVar, ub.d dVar, int i10, bb.v vVar) {
        m9.t.e(o0Var, "container");
        m9.t.e(pVar, "callableProto");
        m9.t.e(dVar, "kind");
        m9.t.e(vVar, "proto");
        return B(o0Var, pVar, dVar, i10 + n(o0Var, pVar));
    }

    @Override // ub.h
    public List e(o0 o0Var, bb.h hVar) {
        m9.t.e(o0Var, "container");
        m9.t.e(hVar, "proto");
        return p(this, o0Var, a0.f24512b.a(o0Var.b().getString(hVar.K()), fb.b.b(((o0.a) o0Var).e().b())), false, false, null, false, 60, null);
    }

    @Override // ub.h
    public List f(o0 o0Var, ib.p pVar, ub.d dVar) {
        m9.t.e(o0Var, "container");
        m9.t.e(pVar, "proto");
        m9.t.e(dVar, "kind");
        return B(o0Var, pVar, dVar, v(pVar));
    }

    @Override // ub.h
    public List h(o0.a aVar) {
        m9.t.e(aVar, "container");
        x xVarD = D(aVar);
        if (xVarD != null) {
            ArrayList arrayList = new ArrayList(1);
            xVarD.c(new C0419e(this, arrayList), s(xVarD));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + aVar.a()).toString());
    }

    @Override // ub.h
    public List i(o0 o0Var, bb.o oVar) {
        m9.t.e(o0Var, "container");
        m9.t.e(oVar, "proto");
        return C(o0Var, oVar, c.DELEGATE_FIELD);
    }

    @Override // ub.h
    public List j(o0 o0Var, bb.o oVar) {
        m9.t.e(o0Var, "container");
        m9.t.e(oVar, "proto");
        return C(o0Var, oVar, c.BACKING_FIELD);
    }

    @Override // ub.h
    public List k(o0 o0Var, ib.p pVar, ub.d dVar) {
        m9.t.e(o0Var, "container");
        m9.t.e(pVar, "proto");
        m9.t.e(dVar, "kind");
        if (dVar == ub.d.PROPERTY) {
            return C(o0Var, (bb.o) pVar, c.PROPERTY);
        }
        a0 a0VarU = u(this, pVar, o0Var.b(), o0Var.d(), dVar, false, 16, null);
        return a0VarU == null ? z8.u.l() : p(this, o0Var, a0VarU, false, false, null, false, 60, null);
    }

    @Override // ub.h
    public abstract Object l(bb.b bVar, db.d dVar);

    @Override // ub.h
    public List m(bb.r rVar, db.d dVar) {
        m9.t.e(rVar, "proto");
        m9.t.e(dVar, "nameResolver");
        Object objU = rVar.u(eb.a.f9712f);
        m9.t.d(objU, "getExtension(...)");
        Iterable<bb.b> iterable = (Iterable) objU;
        ArrayList arrayList = new ArrayList(z8.u.w(iterable, 10));
        for (bb.b bVar : iterable) {
            m9.t.b(bVar);
            arrayList.add(l(bVar, dVar));
        }
        return arrayList;
    }

    protected final x q(o0 o0Var, x xVar) {
        m9.t.e(o0Var, "container");
        if (xVar != null) {
            return xVar;
        }
        if (o0Var instanceof o0.a) {
            return D((o0.a) o0Var);
        }
        return null;
    }

    protected abstract a r(x xVar);

    protected byte[] s(x xVar) {
        m9.t.e(xVar, "kotlinClass");
        return null;
    }

    protected final a0 t(ib.p pVar, db.d dVar, db.h hVar, ub.d dVar2, boolean z10) {
        m9.t.e(pVar, "proto");
        m9.t.e(dVar, "nameResolver");
        m9.t.e(hVar, "typeTable");
        m9.t.e(dVar2, "kind");
        if (pVar instanceof bb.e) {
            a0.a aVar = a0.f24512b;
            fb.d.b bVarB = fb.h.f10520a.b((bb.e) pVar, dVar, hVar);
            if (bVarB == null) {
                return null;
            }
            return aVar.b(bVarB);
        }
        if (pVar instanceof bb.j) {
            a0.a aVar2 = a0.f24512b;
            fb.d.b bVarE = fb.h.f10520a.e((bb.j) pVar, dVar, hVar);
            if (bVarE == null) {
                return null;
            }
            return aVar2.b(bVarE);
        }
        if (pVar instanceof bb.o) {
            ib.i.f fVar = eb.a.f9710d;
            m9.t.d(fVar, "propertySignature");
            eb.a.d dVar3 = (eb.a.d) db.f.a((ib.i.d) pVar, fVar);
            if (dVar3 == null) {
                return null;
            }
            int i10 = d.f24534a[dVar2.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return null;
                    }
                    return f.a((bb.o) pVar, dVar, hVar, true, true, z10);
                }
                if (!dVar3.H()) {
                    return null;
                }
                a0.a aVar3 = a0.f24512b;
                eb.a.c cVarC = dVar3.C();
                m9.t.d(cVarC, "getSetter(...)");
                return aVar3.c(dVar, cVarC);
            }
            if (dVar3.G()) {
                a0.a aVar4 = a0.f24512b;
                eb.a.c cVarB = dVar3.B();
                m9.t.d(cVarB, "getGetter(...)");
                return aVar4.c(dVar, cVarB);
            }
        }
        return null;
    }

    protected final v w() {
        return this.f24528a;
    }

    public abstract db.c x();

    protected final boolean y(gb.b bVar) {
        x xVarA;
        m9.t.e(bVar, "classId");
        return bVar.e() != null && m9.t.a(bVar.h().f(), "Container") && (xVarA = w.a(this.f24528a, bVar, x())) != null && y9.a.f23740a.c(xVarA);
    }

    protected abstract x.a z(gb.b bVar, g1 g1Var, List list);
}

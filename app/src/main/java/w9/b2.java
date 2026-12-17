package w9;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b2 extends g1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Class f22136s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final y8.o f22137t;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends g1.b {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        static final /* synthetic */ t9.k[] f22138j = {m9.p0.g(new m9.g0(a.class, "kotlinClass", "getKotlinClass()Lorg/jetbrains/kotlin/descriptors/runtime/components/ReflectKotlinClass;", 0)), m9.p0.g(new m9.g0(a.class, "scope", "getScope()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0)), m9.p0.g(new m9.g0(a.class, "members", "getMembers()Ljava/util/Collection;", 0))};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final l3.a f22139d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final l3.a f22140e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final y8.o f22141f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final y8.o f22142g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final l3.a f22143h;

        public a() {
            super();
            this.f22139d = l3.c(new w1(b2.this));
            this.f22140e = l3.c(new x1(this));
            y8.s sVar = y8.s.PUBLICATION;
            this.f22141f = y8.p.b(sVar, new y1(this, b2.this));
            this.f22142g = y8.p.b(sVar, new z1(this));
            this.f22143h = l3.c(new a2(b2.this, this));
        }

        private final ha.f i() {
            return (ha.f) this.f22139d.c(this, f22138j[0]);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ha.f m(b2 b2Var) {
            return ha.f.f11651c.a(b2Var.e());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Collection n(b2 b2Var, a aVar) {
            return b2Var.A(aVar.l(), g1.d.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.b0 o(a aVar) {
            ab.a aVarB;
            ha.f fVarI = aVar.i();
            if (fVarI != null && (aVarB = fVarI.b()) != null) {
                String[] strArrA = aVarB.a();
                String[] strArrG = aVarB.g();
                if (strArrA != null && strArrG != null) {
                    y8.v vVarM = fb.h.m(strArrA, strArrG);
                    return new y8.b0((fb.e) vVarM.a(), (bb.m) vVarM.b(), aVarB.d());
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        private static final <T extends Throwable> Class p(a aVar, b2 b2Var) throws T {
            ab.a aVarB;
            ha.f fVarI = aVar.i();
            String strE = (fVarI == null || (aVarB = fVarI.b()) == null) ? null : aVarB.e();
            if (strE == null || strE.length() <= 0) {
                return null;
            }
            try {
                return b2Var.e().getClassLoader().loadClass(lc.p.H(strE, '/', '.', false, 4, null));
            } catch (ClassNotFoundException failure) {
                throw (T) failure;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        static Class f(a aVar, b2 b2Var) {
            return p(aVar, b2Var);
        }

        public static final rb.k q(a aVar) {
            ha.f fVarI = aVar.i();
            return fVarI != null ? aVar.b().c().a(fVarI) : rb.k.b.f17382b;
        }

        public final y8.b0 j() {
            return (y8.b0) this.f22142g.getValue();
        }

        public final Class k() {
            return (Class) this.f22141f.getValue();
        }

        public final rb.k l() {
            Object objC = this.f22140e.c(this, f22138j[1]);
            m9.t.d(objC, "getValue(...)");
            return (rb.k) objC;
        }
    }

    public b2(Class cls) {
        m9.t.e(cls, "jClass");
        this.f22136s = cls;
        this.f22137t = y8.p.b(y8.s.PUBLICATION, new u1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a K(b2 b2Var) {
        return b2Var.new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.y0 L(ub.l0 l0Var, bb.o oVar) {
        m9.t.e(l0Var, "$this$deserializeToDescriptor");
        m9.t.e(oVar, "proto");
        return l0Var.x(oVar, true);
    }

    private final rb.k M() {
        return ((a) this.f22137t.getValue()).l();
    }

    @Override // w9.g1
    protected Class B() {
        Class clsK = ((a) this.f22137t.getValue()).k();
        return clsK == null ? e() : clsK;
    }

    @Override // w9.g1
    public Collection C(gb.f fVar) {
        m9.t.e(fVar, "name");
        return M().b(fVar, ka.d.FROM_REFLECTION);
    }

    @Override // m9.h
    public Class e() {
        return this.f22136s;
    }

    public boolean equals(Object obj) {
        return (obj instanceof b2) && m9.t.a(e(), ((b2) obj).e());
    }

    public int hashCode() {
        return e().hashCode();
    }

    public String toString() {
        return "file class " + ia.f.e(e()).a();
    }

    @Override // w9.g1
    public Collection x() {
        return z8.u.l();
    }

    @Override // w9.g1
    public Collection y(gb.f fVar) {
        m9.t.e(fVar, "name");
        return M().d(fVar, ka.d.FROM_REFLECTION);
    }

    @Override // w9.g1
    public ca.y0 z(int i10) {
        y8.b0 b0VarJ = ((a) this.f22137t.getValue()).j();
        if (b0VarJ != null) {
            fb.e eVar = (fb.e) b0VarJ.a();
            bb.m mVar = (bb.m) b0VarJ.b();
            db.c cVar = (db.c) b0VarJ.c();
            ib.i.f fVar = eb.a.f9720n;
            m9.t.d(fVar, "packageLocalVariable");
            bb.o oVar = (bb.o) db.f.b(mVar, fVar, i10);
            if (oVar != null) {
                Class clsE = e();
                bb.u uVarV = mVar.V();
                m9.t.d(uVarV, "getTypeTable(...)");
                return (ca.y0) y3.h(clsE, oVar, eVar, new db.h(uVarV), cVar, v1.f22344p);
            }
        }
        return null;
    }
}

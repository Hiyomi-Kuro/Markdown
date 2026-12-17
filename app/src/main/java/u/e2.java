package u;

import kotlin.jvm.internal.IntCompanionObject;
import x0.a5;
import x0.n5;
import x0.o4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e2 implements w.g1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f19771i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final g1.k f19772j = g1.n.e(new l9.p() { // from class: u.c2
        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return e2.k((g1.o) obj, (e2) obj2);
        }
    }, new l9.l() { // from class: u.d2
        @Override // l9.l
        public final Object m(Object obj) {
            return e2.l(((Integer) obj).intValue());
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x0.d2 f19773a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f19777e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x0.d2 f19774b = o4.a(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x.l f19775c = x.k.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private x0.d2 f19776d = o4.a(IntCompanionObject.MAX_VALUE);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final w.g1 f19778f = w.i1.b(new l9.l() { // from class: u.z1
        @Override // l9.l
        public final Object m(Object obj) {
            return Float.valueOf(e2.s(e2.this, ((Float) obj).floatValue()));
        }
    });

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final n5 f19779g = a5.c(new l9.a() { // from class: u.a2
        @Override // l9.a
        public final Object b() {
            return Boolean.valueOf(e2.o(e2.this));
        }
    });

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final n5 f19780h = a5.c(new l9.a() { // from class: u.b2
        @Override // l9.a
        public final Object b() {
            return Boolean.valueOf(e2.n(e2.this));
        }
    });

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final g1.k a() {
            return e2.f19772j;
        }

        private a() {
        }
    }

    public e2(int i10) {
        this.f19773a = o4.a(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer k(g1.o oVar, e2 e2Var) {
        return Integer.valueOf(e2Var.r());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e2 l(int i10) {
        return new e2(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(e2 e2Var) {
        return e2Var.r() > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean o(e2 e2Var) {
        return e2Var.r() < e2Var.q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float s(e2 e2Var, float f10) {
        float fR = e2Var.r() + f10 + e2Var.f19777e;
        float fK = s9.g.k(fR, 0.0f, e2Var.q());
        boolean z10 = fR == fK;
        float fR2 = fK - e2Var.r();
        int iRound = Math.round(fR2);
        e2Var.u(e2Var.r() + iRound);
        e2Var.f19777e = fR2 - iRound;
        return !z10 ? fR2 : f10;
    }

    private final void u(int i10) {
        this.f19773a.h(i10);
    }

    @Override // w.g1
    public boolean a() {
        return this.f19778f.a();
    }

    @Override // w.g1
    public Object b(a1 a1Var, l9.p pVar, c9.e eVar) {
        Object objB = this.f19778f.b(a1Var, pVar, eVar);
        return objB == d9.b.f() ? objB : y8.n0.f23721a;
    }

    @Override // w.g1
    public boolean c() {
        return ((Boolean) this.f19780h.getValue()).booleanValue();
    }

    @Override // w.g1
    public boolean d() {
        return ((Boolean) this.f19779g.getValue()).booleanValue();
    }

    @Override // w.g1
    public float e(float f10) {
        return this.f19778f.e(f10);
    }

    public final x.l p() {
        return this.f19775c;
    }

    public final int q() {
        return this.f19776d.d();
    }

    public final int r() {
        return this.f19773a.d();
    }

    public final void t(int i10) {
        this.f19776d.h(i10);
        h1.l.a aVar = h1.l.f11412e;
        h1.l lVarD = aVar.d();
        l9.l lVarG = lVarD != null ? lVarD.g() : null;
        h1.l lVarE = aVar.e(lVarD);
        try {
            if (r() > i10) {
                u(i10);
            }
            y8.n0 n0Var = y8.n0.f23721a;
        } finally {
            aVar.l(lVarD, lVarE, lVarG);
        }
    }

    public final void v(int i10) {
        this.f19774b.h(i10);
    }
}

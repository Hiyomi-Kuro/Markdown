package w1;

import m9.v;
import x0.d2;
import x0.g2;
import x0.o4;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends v1.b {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f22020n = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final g2 f22021g = x0.a5.f(q1.k.c(q1.k.f16627b.b()), x0.a5.n());

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final g2 f22022h = x0.a5.f(Boolean.FALSE, x0.a5.n());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final m f22023i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final d2 f22024j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f22025k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.compose.ui.graphics.d f22026l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f22027m;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends v implements l9.a {
        a() {
            super(0);
        }

        public final void a() {
            if (q.this.f22027m == q.this.o()) {
                q.this.s(q.this.o() + 1);
            }
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return n0.f23721a;
        }
    }

    public q(c cVar) {
        m mVar = new m(cVar);
        mVar.o(new a());
        this.f22023i = mVar;
        this.f22024j = o4.a(0);
        this.f22025k = 1.0f;
        this.f22027m = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int o() {
        return this.f22024j.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s(int i10) {
        this.f22024j.h(i10);
    }

    @Override // v1.b
    protected boolean a(float f10) {
        this.f22025k = f10;
        return true;
    }

    @Override // v1.b
    protected boolean b(androidx.compose.ui.graphics.d dVar) {
        this.f22026l = dVar;
        return true;
    }

    @Override // v1.b
    public long h() {
        return p();
    }

    @Override // v1.b
    protected void j(t1.g gVar) {
        m mVar = this.f22023i;
        androidx.compose.ui.graphics.d dVarK = this.f22026l;
        if (dVarK == null) {
            dVarK = mVar.k();
        }
        if (n() && gVar.getLayoutDirection() == f3.v.Rtl) {
            long jH1 = gVar.h1();
            t1.d dVarU0 = gVar.U0();
            long jC = dVarU0.c();
            dVarU0.i().i();
            try {
                dVarU0.f().e(-1.0f, 1.0f, jH1);
                mVar.i(gVar, this.f22025k, dVarK);
                dVarU0.i().q();
                dVarU0.g(jC);
            } catch (Throwable th) {
                dVarU0.i().q();
                dVarU0.g(jC);
                throw th;
            }
        } else {
            mVar.i(gVar, this.f22025k, dVarK);
        }
        this.f22027m = o();
    }

    public final boolean n() {
        return ((Boolean) this.f22022h.getValue()).booleanValue();
    }

    public final long p() {
        return ((q1.k) this.f22021g.getValue()).m();
    }

    public final void q(boolean z10) {
        this.f22022h.setValue(Boolean.valueOf(z10));
    }

    public final void r(androidx.compose.ui.graphics.d dVar) {
        this.f22023i.n(dVar);
    }

    public final void t(String str) {
        this.f22023i.p(str);
    }

    public final void u(long j10) {
        this.f22021g.setValue(q1.k.c(j10));
    }

    public final void v(long j10) {
        this.f22023i.q(j10);
    }
}

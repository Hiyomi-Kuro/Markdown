package n0;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;
import r1.c3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9.l f14609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b2 f14610b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14613e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f14614f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f14615g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f14616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f14617i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private y2.w0 f14618j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private t2.s2 f14619k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private y2.m0 f14620l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private q1.g f14621m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private q1.g f14622n;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f14611c = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final CursorAnchorInfo.Builder f14623o = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final float[] f14624p = c3.c(null, 1, null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Matrix f14625q = new Matrix();

    public g2(l9.l lVar, b2 b2Var) {
        this.f14609a = lVar;
        this.f14610b = b2Var;
    }

    private final void c() {
        if (!this.f14610b.b() || this.f14618j == null || this.f14620l == null || this.f14619k == null || this.f14621m == null || this.f14622n == null) {
            return;
        }
        c3.h(this.f14624p);
        this.f14609a.m(c3.a(this.f14624p));
        float[] fArr = this.f14624p;
        q1.g gVar = this.f14622n;
        m9.t.b(gVar);
        float f10 = -gVar.h();
        q1.g gVar2 = this.f14622n;
        m9.t.b(gVar2);
        c3.n(fArr, f10, -gVar2.k(), 0.0f);
        __NativeAliasR1P0.a(this.f14625q, this.f14624p);
        b2 b2Var = this.f14610b;
        CursorAnchorInfo.Builder builder = this.f14623o;
        y2.w0 w0Var = this.f14618j;
        m9.t.b(w0Var);
        y2.m0 m0Var = this.f14620l;
        m9.t.b(m0Var);
        t2.s2 s2Var = this.f14619k;
        m9.t.b(s2Var);
        Matrix matrix = this.f14625q;
        q1.g gVar3 = this.f14621m;
        m9.t.b(gVar3);
        q1.g gVar4 = this.f14622n;
        m9.t.b(gVar4);
        b2Var.f(f2.b(builder, w0Var, m0Var, s2Var, matrix, gVar3, gVar4, this.f14614f, this.f14615g, this.f14616h, this.f14617i));
        this.f14613e = false;
    }

    public final void a() {
        synchronized (this.f14611c) {
            this.f14618j = null;
            this.f14620l = null;
            this.f14619k = null;
            this.f14621m = null;
            this.f14622n = null;
            y8.n0 n0Var = y8.n0.f23721a;
        }
    }

    public final void b(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        synchronized (this.f14611c) {
            try {
                this.f14614f = z12;
                this.f14615g = z13;
                this.f14616h = z14;
                this.f14617i = z15;
                if (z10) {
                    this.f14613e = true;
                    if (this.f14618j != null) {
                        c();
                    }
                }
                this.f14612d = z11;
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(y2.w0 w0Var, y2.m0 m0Var, t2.s2 s2Var, q1.g gVar, q1.g gVar2) {
        synchronized (this.f14611c) {
            try {
                this.f14618j = w0Var;
                this.f14620l = m0Var;
                this.f14619k = s2Var;
                this.f14621m = gVar;
                this.f14622n = gVar2;
                if (this.f14613e || this.f14612d) {
                    c();
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

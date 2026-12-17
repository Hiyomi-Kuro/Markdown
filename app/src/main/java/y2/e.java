package y2;

import android.graphics.Matrix;
import android.view.inputmethod.CursorAnchorInfo;
import r1.c3;
import t2.s2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d2.i f23447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final v f23448b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f23450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f23451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f23452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f23453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f23454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f23455i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private w0 f23456j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private s2 f23457k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private m0 f23458l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private q1.g f23460n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private q1.g f23461o;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f23449c = new Object();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private l9.l f23459m = b.f23466q;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final CursorAnchorInfo.Builder f23462p = new CursorAnchorInfo.Builder();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final float[] f23463q = c3.c(null, 1, null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Matrix f23464r = new Matrix();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f23465q = new a();

        a() {
            super(1);
        }

        public final void a(float[] fArr) {
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a(((c3) obj).p());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final b f23466q = new b();

        b() {
            super(1);
        }

        public final void a(float[] fArr) {
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a(((c3) obj).p());
            return y8.n0.f23721a;
        }
    }

    public e(d2.i iVar, v vVar) {
        this.f23447a = iVar;
        this.f23448b = vVar;
    }

    private final void c() {
        if (this.f23448b.b()) {
            this.f23459m.m(c3.a(this.f23463q));
            this.f23447a.u(this.f23463q);
            r1.p0.a(this.f23464r, this.f23463q);
            v vVar = this.f23448b;
            CursorAnchorInfo.Builder builder = this.f23462p;
            w0 w0Var = this.f23456j;
            m9.t.b(w0Var);
            m0 m0Var = this.f23458l;
            m9.t.b(m0Var);
            s2 s2Var = this.f23457k;
            m9.t.b(s2Var);
            Matrix matrix = this.f23464r;
            q1.g gVar = this.f23460n;
            m9.t.b(gVar);
            q1.g gVar2 = this.f23461o;
            m9.t.b(gVar2);
            vVar.f(d.b(builder, w0Var, m0Var, s2Var, matrix, gVar, gVar2, this.f23452f, this.f23453g, this.f23454h, this.f23455i));
            this.f23451e = false;
        }
    }

    public final void a() {
        synchronized (this.f23449c) {
            this.f23456j = null;
            this.f23458l = null;
            this.f23457k = null;
            this.f23459m = a.f23465q;
            this.f23460n = null;
            this.f23461o = null;
            y8.n0 n0Var = y8.n0.f23721a;
        }
    }

    public final void b(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15) {
        synchronized (this.f23449c) {
            try {
                this.f23452f = z12;
                this.f23453g = z13;
                this.f23454h = z14;
                this.f23455i = z15;
                if (z10) {
                    this.f23451e = true;
                    if (this.f23456j != null) {
                        c();
                    }
                }
                this.f23450d = z11;
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(w0 w0Var, m0 m0Var, s2 s2Var, l9.l lVar, q1.g gVar, q1.g gVar2) {
        synchronized (this.f23449c) {
            try {
                this.f23456j = w0Var;
                this.f23458l = m0Var;
                this.f23457k = s2Var;
                this.f23459m = lVar;
                this.f23460n = gVar;
                this.f23461o = gVar2;
                if (this.f23451e || this.f23450d) {
                    c();
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

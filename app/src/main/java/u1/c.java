package u1;

import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.RectF;
import android.os.Build;
import java.util.Locale;
import p.b1;
import r1.e3;
import r1.f1;
import r1.g1;
import r1.g3;
import r1.i3;
import r1.j3;
import r1.n1;
import r1.o1;
import r1.r3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static final g0 A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final a f19990y = new a(null);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final boolean f19991z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f19992a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Outline f19997f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f19999h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f20000i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f20001j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private e3 f20002k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private j3 f20003l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private j3 f20004m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f20005n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private t1.a f20006o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private g3 f20007p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f20008q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final u1.a f20009r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f20010s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f20011t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f20012u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f20013v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f20014w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private RectF f20015x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f3.e f19993b = t1.e.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f3.v f19994c = f3.v.Ltr;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private l9.l f19995d = C0357c.f20017q;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l9.l f19996e = new b(this);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f19998g = true;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {
        final c q;

        b(c cVar) {
            super(1);
            this.q = cVar;
        }

        public final void a(t1.g gVar) {
            j3 j3Var = this.q.f20003l;
            if (!this.q.f20005n || !this.q.l() || j3Var == null) {
                this.q.i(gVar);
                return;
            }
            c cVar = this.q;
            int iB = n1.f17173a.b();
            t1.d dVarU0 = gVar.U0();
            long jC = dVarU0.c();
            dVarU0.i().i();
            try {
                dVarU0.f().b(j3Var, iB);
                cVar.i(gVar);
            } finally {
                dVarU0.i().q();
                dVarU0.g(jC);
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((t1.g) obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: renamed from: u1.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0357c extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final C0357c f20017q = new C0357c();

        C0357c() {
            super(1);
        }

        public final void a(t1.g gVar) {
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((t1.g) obj);
            return y8.n0.f23721a;
        }
    }

    static {
        g0 g0Var;
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        m9.t.d(lowerCase, "toLowerCase(...)");
        boolean zA = m9.t.a(lowerCase, "robolectric");
        f19991z = zA;
        if (zA) {
            g0Var = h0.f20097a;
        } else if (Build.VERSION.SDK_INT >= 28) {
            g0Var = j0.f20099a;
        } else {
            g0Var = s0.f20106a.a() ? i0.f20098a : h0.f20097a;
        }
        A = g0Var;
    }

    public c(e eVar) {
        this.f19992a = eVar;
        q1.e.a aVar = q1.e.f16606b;
        this.f19999h = aVar.c();
        this.f20000i = q1.k.f16627b.a();
        this.f20009r = new u1.a();
        eVar.E(false);
        this.f20011t = f3.p.f10005b.b();
        this.f20012u = f3.t.f10015b.a();
        this.f20013v = aVar.b();
    }

    private final Outline A() {
        Outline outline = this.f19997f;
        if (outline != null) {
            return outline;
        }
        Outline outline2 = new Outline();
        this.f19997f = outline2;
        return outline2;
    }

    private final RectF B() {
        RectF rectF = this.f20015x;
        if (rectF != null) {
            return rectF;
        }
        RectF rectF2 = new RectF();
        this.f20015x = rectF2;
        return rectF2;
    }

    private final void C() {
        this.f20008q++;
    }

    private final void D() {
        this.f20008q--;
        f();
    }

    private final void F() {
        this.f19992a.K(this.f19993b, this.f19994c, this, this.f19996e);
    }

    private final void G() {
        if (this.f19992a.u()) {
            return;
        }
        try {
            F();
        } catch (Throwable unused) {
        }
    }

    private final void I() {
        this.f20002k = null;
        this.f20003l = null;
        this.f20000i = q1.k.f16627b.a();
        this.f19999h = q1.e.f16606b.c();
        this.f20001j = 0.0f;
        this.f19998g = true;
        this.f20005n = false;
    }

    private final void S(long j10, long j11) {
        this.f19992a.B(f3.p.g(j10), f3.p.h(j10), j11);
    }

    private final void c0(long j10) {
        if (f3.t.e(this.f20012u, j10)) {
            return;
        }
        this.f20012u = j10;
        S(this.f20011t, j10);
        if (this.f20000i == 9205357640488583168L) {
            this.f19998g = true;
            e();
        }
    }

    private final void d(c cVar) {
        if (this.f20009r.i(cVar)) {
            cVar.C();
        }
    }

    private final void e() {
        if (this.f19998g) {
            Outline outline = null;
            if (this.f20014w || v() > 0.0f) {
                j3 j3Var = this.f20003l;
                if (j3Var != null) {
                    RectF rectFB = B();
                    if (!(j3Var instanceof r1.r0)) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    ((r1.r0) j3Var).r().computeBounds(rectFB, false);
                    Outline outlineI0 = i0(j3Var);
                    if (outlineI0 != null) {
                        outlineI0.setAlpha(j());
                        outline = outlineI0;
                    }
                    this.f19992a.v(outline, f3.t.c((4294967295L & ((long) Math.round(rectFB.height()))) | (((long) Math.round(rectFB.width())) << 32)));
                    if (this.f20005n && this.f20014w) {
                        this.f19992a.E(false);
                        this.f19992a.t();
                    } else {
                        this.f19992a.E(this.f20014w);
                    }
                } else {
                    this.f19992a.E(this.f20014w);
                    q1.k.f16627b.b();
                    Outline outlineA = A();
                    long jC = f3.u.c(this.f20012u);
                    long j10 = this.f19999h;
                    long j11 = this.f20000i;
                    long j12 = j11 == 9205357640488583168L ? jC : j11;
                    int i10 = (int) (j10 >> 32);
                    int i11 = (int) (j10 & 4294967295L);
                    outlineA.setRoundRect(Math.round(Float.intBitsToFloat(i10)), Math.round(Float.intBitsToFloat(i11)), Math.round(Float.intBitsToFloat(i10) + Float.intBitsToFloat((int) (j12 >> 32))), Math.round(Float.intBitsToFloat(i11) + Float.intBitsToFloat((int) (4294967295L & j12))), this.f20001j);
                    outlineA.setAlpha(j());
                    this.f19992a.v(outlineA, f3.u.b(j12));
                }
            } else {
                this.f19992a.E(false);
                this.f19992a.v(null, f3.t.f10015b.a());
            }
        }
        this.f19998g = false;
    }

    private final void f() {
        if (this.f20010s && this.f20008q == 0) {
            g();
        }
    }

    private final void h0(Canvas canvas) {
        Canvas canvas2;
        float fG = f3.p.g(this.f20011t);
        float fH = f3.p.h(this.f20011t);
        float fG2 = f3.p.g(this.f20011t) + ((int) (this.f20012u >> 32));
        float fH2 = f3.p.h(this.f20011t) + ((int) (this.f20012u & 4294967295L));
        float fJ = j();
        androidx.compose.ui.graphics.d dVarM = m();
        int iK = k();
        if (fJ < 1.0f || !androidx.compose.ui.graphics.c.E(iK, androidx.compose.ui.graphics.c.f2426a.B()) || dVarM != null || u1.b.e(n(), u1.b.f19986a.c())) {
            g3 g3VarA = this.f20007p;
            if (g3VarA == null) {
                g3VarA = r1.q0.a();
                this.f20007p = g3VarA;
            }
            g3VarA.e(fJ);
            g3VarA.b(iK);
            g3VarA.d(dVarM);
            canvas2 = canvas;
            canvas2.saveLayer(fG, fH, fG2, fH2, g3VarA.l());
        } else {
            canvas.save();
            canvas2 = canvas;
        }
        canvas2.translate(fG, fH);
        canvas2.concat(this.f19992a.O());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x008f A[LOOP:0: B:20:0x0058->B:30:0x008f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0092 A[EDGE_INSN: B:34:0x0092->B:31:0x0092 BREAK  A[LOOP:0: B:20:0x0058->B:30:0x008f], SYNTHETIC] */
    public final void i(t1.g gVar) {
        u1.a aVar = this.f20009r;
        u1.a.g(aVar, u1.a.b(aVar));
        p.p0 p0Var = u1.a.a(aVar);
        if (p0Var != null && p0Var.e()) {
            p.p0 p0VarB = u1.a.c(aVar);
            if (p0VarB == null) {
                p0VarB = b1.b();
                u1.a.f(aVar, p0VarB);
            }
            p0VarB.j(p0Var);
            p0Var.m();
        }
        u1.a.h(aVar, true);
        this.f19995d.m(gVar);
        u1.a.h(aVar, false);
        c cVar = u1.a.d(aVar);
        if (cVar != null) {
            cVar.D();
        }
        p.p0 p0Var2 = u1.a.c(aVar);
        if (p0Var2 == null || !p0Var2.e()) {
            return;
        }
        Object[] objArr = p0Var2.f15256b;
        long[] jArr = p0Var2.f15255a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            ((c) objArr[(i10 << 3) + i12]).D();
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        p0Var2.m();
    }

    private final Outline i0(j3 j3Var) {
        Outline outline;
        int i10 = Build.VERSION.SDK_INT;
        if (i10 > 28 || j3Var.c()) {
            Outline outlineA = A();
            if (i10 >= 30) {
                m0.f20101a.a(outlineA, j3Var);
            } else {
                if (!(j3Var instanceof r1.r0)) {
                    throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                }
                outlineA.setConvexPath(((r1.r0) j3Var).r());
            }
            this.f20005n = !outlineA.canClip();
            outline = outlineA;
        } else {
            Outline outline2 = this.f19997f;
            if (outline2 != null) {
                outline2.setEmpty();
            }
            this.f20005n = true;
            this.f19992a.a(true);
            outline = null;
        }
        this.f20003l = j3Var;
        return outline;
    }

    public final void E(f3.e eVar, f3.v vVar, long j10, l9.l lVar) {
        c0(j10);
        this.f19993b = eVar;
        this.f19994c = vVar;
        this.f19995d = lVar;
        this.f19992a.a(true);
        F();
    }

    public final void H() {
        if (this.f20010s) {
            return;
        }
        this.f20010s = true;
        f();
    }

    public final void J(float f10) {
        if (this.f19992a.f() == f10) {
            return;
        }
        this.f19992a.e(f10);
    }

    public final void K(long j10) {
        if (o1.m(j10, this.f19992a.J())) {
            return;
        }
        this.f19992a.A(j10);
    }

    public final void L(int i10) {
        if (androidx.compose.ui.graphics.c.E(this.f19992a.h(), i10)) {
            return;
        }
        this.f19992a.b(i10);
    }

    public final void M(float f10) {
        if (this.f19992a.C() == f10) {
            return;
        }
        this.f19992a.p(f10);
    }

    public final void N(boolean z10) {
        if (this.f20014w != z10) {
            this.f20014w = z10;
            this.f19998g = true;
            e();
        }
    }

    public final void O(androidx.compose.ui.graphics.d dVar) {
        if (m9.t.a(this.f19992a.c(), dVar)) {
            return;
        }
        this.f19992a.d(dVar);
    }

    public final void P(int i10) {
        if (u1.b.e(this.f19992a.y(), i10)) {
            return;
        }
        this.f19992a.N(i10);
    }

    public final void Q(j3 j3Var) {
        I();
        this.f20003l = j3Var;
        e();
    }

    public final void R(long j10) {
        if (q1.e.j(this.f20013v, j10)) {
            return;
        }
        this.f20013v = j10;
        this.f19992a.H(j10);
    }

    public final void T(long j10, long j11) {
        Y(j10, j11, 0.0f);
    }

    public final void U(r3 r3Var) {
        this.f19992a.o();
        if (m9.t.a(null, r3Var)) {
            return;
        }
        this.f19992a.l(r3Var);
    }

    public final void V(float f10) {
        if (this.f19992a.F() == f10) {
            return;
        }
        this.f19992a.q(f10);
    }

    public final void W(float f10) {
        if (this.f19992a.w() == f10) {
            return;
        }
        this.f19992a.g(f10);
    }

    public final void X(float f10) {
        if (this.f19992a.x() == f10) {
            return;
        }
        this.f19992a.i(f10);
    }

    public final void Y(long j10, long j11, float f10) {
        if (q1.e.j(this.f19999h, j10) && q1.k.f(this.f20000i, j11) && this.f20001j == f10 && this.f20003l == null) {
            return;
        }
        I();
        this.f19999h = j10;
        this.f20000i = j11;
        this.f20001j = f10;
        e();
    }

    public final void Z(float f10) {
        if (this.f19992a.r() == f10) {
            return;
        }
        this.f19992a.m(f10);
    }

    public final void a0(float f10) {
        if (this.f19992a.I() == f10) {
            return;
        }
        this.f19992a.k(f10);
    }

    public final void b0(float f10) {
        if (this.f19992a.Q() == f10) {
            return;
        }
        this.f19992a.s(f10);
        this.f19998g = true;
        e();
    }

    public final void d0(long j10) {
        if (o1.m(j10, this.f19992a.L())) {
            return;
        }
        this.f19992a.G(j10);
    }

    public final void e0(long j10) {
        if (f3.p.f(this.f20011t, j10)) {
            return;
        }
        this.f20011t = j10;
        S(j10, this.f20012u);
    }

    public final void f0(float f10) {
        if (this.f19992a.D() == f10) {
            return;
        }
        this.f19992a.n(f10);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0059 A[LOOP:0: B:10:0x0022->B:20:0x0059, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x005c A[EDGE_INSN: B:25:0x005c->B:21:0x005c BREAK  A[LOOP:0: B:10:0x0022->B:20:0x0059], SYNTHETIC] */
    public final void g() {
        u1.a aVar = this.f20009r;
        c cVar = u1.a.b(aVar);
        if (cVar != null) {
            cVar.D();
            u1.a.e(aVar, null);
        }
        p.p0 p0Var = u1.a.a(aVar);
        if (p0Var != null) {
            Object[] objArr = p0Var.f15256b;
            long[] jArr = p0Var.f15255a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                ((c) objArr[(i10 << 3) + i12]).D();
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            p0Var.m();
        }
        this.f19992a.t();
    }

    public final void g0(float f10) {
        if (this.f19992a.z() == f10) {
            return;
        }
        this.f19992a.j(f10);
    }

    public final void h(g1 g1Var, c cVar) {
        if (this.f20010s) {
            return;
        }
        e();
        G();
        boolean z10 = v() > 0.0f;
        if (z10) {
            g1Var.s();
        }
        Canvas canvasD = r1.e0.d(g1Var);
        boolean zIsHardwareAccelerated = canvasD.isHardwareAccelerated();
        if (!zIsHardwareAccelerated) {
            h0(canvasD);
        }
        boolean z11 = !zIsHardwareAccelerated && this.f20014w;
        if (z11) {
            g1Var.i();
            e3 e3VarO = o();
            if (e3VarO instanceof e3.b) {
                f1.d(g1Var, ((e3.b) e3VarO).a(), 0, 2, null);
            } else if (e3VarO instanceof e3.c) {
                j3 j3VarA = this.f20004m;
                if (j3VarA != null) {
                    j3VarA.l();
                } else {
                    j3VarA = r1.u0.a();
                    this.f20004m = j3VarA;
                }
                i3.c(j3VarA, ((e3.c) e3VarO).b(), null, 2, null);
                f1.b(g1Var, j3VarA, 0, 2, null);
            } else {
                if (!(e3VarO instanceof e3.a)) {
                    throw new y8.t();
                }
                f1.b(g1Var, ((e3.a) e3VarO).b(), 0, 2, null);
            }
        }
        if (cVar != null) {
            cVar.d(this);
        }
        if (r1.e0.d(g1Var).isHardwareAccelerated() || this.f19992a.P()) {
            this.f19992a.M(g1Var);
        } else {
            t1.a aVar = this.f20006o;
            if (aVar == null) {
                aVar = new t1.a();
                this.f20006o = aVar;
            }
            t1.g gVar = aVar;
            f3.e eVar = this.f19993b;
            f3.v vVar = this.f19994c;
            long jC = f3.u.c(this.f20012u);
            f3.e density = gVar.U0().getDensity();
            f3.v layoutDirection = gVar.U0().getLayoutDirection();
            g1 g1VarI = gVar.U0().i();
            long jC2 = gVar.U0().c();
            c cVarH = gVar.U0().h();
            t1.d dVarU0 = gVar.U0();
            dVarU0.a(eVar);
            dVarU0.b(vVar);
            dVarU0.e(g1Var);
            dVarU0.g(jC);
            dVarU0.d(this);
            g1Var.i();
            try {
                i(gVar);
                g1Var.q();
                t1.d dVarU1 = gVar.U0();
                dVarU1.a(density);
                dVarU1.b(layoutDirection);
                dVarU1.e(g1VarI);
                dVarU1.g(jC2);
                dVarU1.d(cVarH);
            } catch (Throwable th) {
                g1Var.q();
                t1.d dVarU2 = gVar.U0();
                dVarU2.a(density);
                dVarU2.b(layoutDirection);
                dVarU2.e(g1VarI);
                dVarU2.g(jC2);
                dVarU2.d(cVarH);
                throw th;
            }
        }
        if (z11) {
            g1Var.q();
        }
        if (z10) {
            g1Var.l();
        }
        if (zIsHardwareAccelerated) {
            return;
        }
        canvasD.restore();
    }

    public final float j() {
        return this.f19992a.f();
    }

    public final int k() {
        return this.f19992a.h();
    }

    public final boolean l() {
        return this.f20014w;
    }

    public final androidx.compose.ui.graphics.d m() {
        return this.f19992a.c();
    }

    public final int n() {
        return this.f19992a.y();
    }

    public final e3 o() {
        e3 bVar;
        e3 e3Var = this.f20002k;
        j3 j3Var = this.f20003l;
        if (e3Var != null) {
            return e3Var;
        }
        if (j3Var != null) {
            e3.a aVar = new e3.a(j3Var);
            this.f20002k = aVar;
            return aVar;
        }
        long jC = f3.u.c(this.f20012u);
        long j10 = this.f19999h;
        long j11 = this.f20000i;
        if (j11 != 9205357640488583168L) {
            jC = j11;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        float fIntBitsToFloat3 = fIntBitsToFloat + Float.intBitsToFloat((int) (jC >> 32));
        float fIntBitsToFloat4 = fIntBitsToFloat2 + Float.intBitsToFloat((int) (jC & 4294967295L));
        float f10 = this.f20001j;
        if (f10 > 0.0f) {
            bVar = new e3.c(q1.j.c(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, q1.a.b((((long) Float.floatToRawIntBits(f10)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f10))))));
        } else {
            bVar = new e3.b(new q1.g(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.f20002k = bVar;
        return bVar;
    }

    public final long p() {
        return this.f20013v;
    }

    public final float q() {
        return this.f19992a.F();
    }

    public final float r() {
        return this.f19992a.w();
    }

    public final float s() {
        return this.f19992a.x();
    }

    public final float t() {
        return this.f19992a.r();
    }

    public final float u() {
        return this.f19992a.I();
    }

    public final float v() {
        return this.f19992a.Q();
    }

    public final long w() {
        return this.f20012u;
    }

    public final float x() {
        return this.f19992a.D();
    }

    public final float y() {
        return this.f19992a.z();
    }

    public final boolean z() {
        return this.f20010s;
    }
}

package r2;

import android.os.Trace;
import androidx.appcompat.app.g0;
import f3.p;
import f3.q;
import f3.t;
import java.util.Spliterator;
import j2.a1;
import j2.__NativeAlias_h1_bf2635;
import j2.__NativeAlias_j1_bf2635;
import j2.__NativeAlias_r1_bf2635;
import k1.i;
import m9.v;
import p.f0;
import p.l0;
import p.m;
import q1.e;
import r1.c3;
import r1.d3;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f17251a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f17255e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17256f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f17257g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Object f17258h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r2.a f17252b = new r2.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f17253c = new d();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l0 f17254d = new l0(0, 1, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f17259i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final l9.a f17260j = new a(this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final q1.c f17261k = new q1.c(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l9.a {
        final b owner;

        a(b owner) {
            super(0);
            this.owner = owner;
        }

        public final void a() {
            this.owner.f17258h = null;
            b bVar = this.owner;
            Trace.beginSection("OnPositionedDispatch");
            try {
                bVar.d();
                n0 n0Var = n0.f23721a;
            } finally {
                Trace.endSection();
            }
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return n0.f23721a;
        }
    }

    public b(m mVar) {
        this.f17251a = mVar;
    }

    private final long b(__NativeAlias_h1_bf2635 h1Var, long j10) {
        __NativeAlias_r1_bf2635 r1VarQ2 = h1Var.q2();
        if (r1VarQ2 == null) {
            return j10;
        }
        float[] fArrMo1getUnderlyingMatrixsQKQjiQ = r1VarQ2.mo1getUnderlyingMatrixsQKQjiQ();
        int iC = c.c(fArrMo1getUnderlyingMatrixsQKQjiQ);
        if (iC == 3) {
            return j10;
        }
        if ((iC & 2) == 0) {
            return p.f10005b.a();
        }
        float fG = p.g(j10);
        return q.c(c3.f(fArrMo1getUnderlyingMatrixsQKQjiQ, e.e((((long) Float.floatToRawIntBits(p.h(j10))) & 4294967295L) | (Float.floatToRawIntBits(fG) << 32))));
    }

    private final void c(__NativeAlias_h1_bf2635 h1Var, q1.c cVar) {
        while (h1Var != null) {
            __NativeAlias_r1_bf2635 r1VarQ2 = h1Var.q2();
            if (r1VarQ2 != null) {
                float[] fArrMo1getUnderlyingMatrixsQKQjiQ = r1VarQ2.mo1getUnderlyingMatrixsQKQjiQ();
                if (!d3.a(fArrMo1getUnderlyingMatrixsQKQjiQ)) {
                    c3.g(fArrMo1getUnderlyingMatrixsQKQjiQ, cVar);
                }
            }
            long jY1 = h1Var.y1();
            cVar.m(e.e((((long) Float.floatToRawIntBits(p.g(jY1))) << 32) | (((long) Float.floatToRawIntBits(p.h(jY1))) & 4294967295L)));
            h1Var = h1Var.y2();
        }
    }

    private final void f(j2.n0 n0Var, boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int iV = n0Var.v();
        if (!z10) {
            i14 = i10;
            i15 = i11;
            i16 = i12;
            i17 = i13;
            if (!this.f17252b.f(iV, i14, i15, i16, i17)) {
            }
            i();
        }
        i14 = i10;
        i15 = i11;
        i16 = i12;
        i17 = i13;
        j2.n0 n0VarZ0 = n0Var.z0();
        this.f17252b.d(iV, i14, i15, i16, i17, n0VarZ0 != null ? n0VarZ0.v() : -1, n0Var.s0().p(__NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE)), n0Var.s0().p(__NativeAlias_j1_bf2635.a(16)));
        i();
    }

    private final void g(j2.n0 n0Var, boolean z10) {
        __NativeAlias_h1_bf2635 h1VarV0 = n0Var.v0();
        a1 a1VarL0 = n0Var.l0();
        int iB0 = a1VarL0.B0();
        int iY0 = a1VarL0.y0();
        q1.c cVar = this.f17261k;
        cVar.g(0.0f, 0.0f, iB0, iY0);
        c(h1VarV0, cVar);
        int iB = (int) cVar.b();
        int iD = (int) cVar.d();
        int iC = (int) cVar.c();
        int iA = (int) cVar.a();
        int iV = n0Var.v();
        if (z10 || !this.f17252b.i(iV, iB, iD, iC, iA)) {
            j2.n0 n0VarZ0 = n0Var.z0();
            this.f17252b.d(iV, iB, iD, iC, iA, n0VarZ0 != null ? n0VarZ0.v() : -1, n0Var.s0().p(__NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE)), n0Var.s0().p(__NativeAlias_j1_bf2635.a(16)));
        }
        i();
    }

    private final void h(j2.n0 n0Var) {
        z0.c cVarH0 = n0Var.H0();
        Object[] objArr = cVarH0.f24249p;
        int iN = cVarH0.n();
        for (int i10 = 0; i10 < iN; i10++) {
            j2.n0 n0Var2 = (j2.n0) objArr[i10];
            g(n0Var2, false);
            h(n0Var2);
        }
    }

    private final long m(j2.n0 n0Var) {
        __NativeAlias_h1_bf2635 h1VarV0 = n0Var.v0();
        long jB = p.f10005b.b();
        for (__NativeAlias_h1_bf2635 h1VarX = n0Var.X(); h1VarX != null && h1VarX != h1VarV0; h1VarX = h1VarX.y2()) {
            long jB2 = b(h1VarX, jB);
            p.a aVar = p.f10005b;
            if (p.f(jB2, aVar.a())) {
                return aVar.a();
            }
            jB = p.k(jB2, h1VarX.y1());
        }
        return jB;
    }

    private final void n(j2.n0 n0Var) {
        long jW0;
        __NativeAlias_h1_bf2635 h1VarV0 = n0Var.v0();
        p.a aVar = p.f10005b;
        long jB = b(h1VarV0, aVar.b());
        if (!c.d(jB)) {
            n0Var.T1(aVar.a());
            return;
        }
        long jK = p.k(jB, h1VarV0.y1());
        j2.n0 n0VarZ0 = n0Var.z0();
        if (n0VarZ0 != null) {
            if (!c.d(n0VarZ0.t0())) {
                n(n0VarZ0);
            }
            long jT0 = n0VarZ0.t0();
            if (c.d(jT0)) {
                if (n0VarZ0.x0()) {
                    jW0 = m(n0VarZ0);
                    n0VarZ0.U1(jW0);
                    n0VarZ0.V1(false);
                } else {
                    jW0 = n0VarZ0.w0();
                }
                jK = !c.d(jW0) ? aVar.a() : p.k(p.k(jT0, jW0), jK);
            } else {
                jK = aVar.a();
            }
        }
        n0Var.T1(jK);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x009e A[LOOP:2: B:24:0x0069->B:34:0x009e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1 A[EDGE_INSN: B:54:0x00a1->B:35:0x00a1 BREAK  A[LOOP:2: B:24:0x0069->B:34:0x009e], SYNTHETIC] */
    public final void d() {
        long jB = k1.c.b();
        boolean z10 = this.f17255e;
        boolean z11 = z10 || this.f17256f;
        if (z10) {
            this.f17255e = false;
            l0 l0Var = this.f17254d;
            Object[] objArr = l0Var.f15388a;
            int i10 = l0Var.f15389b;
            for (int i11 = 0; i11 < i10; i11++) {
                ((l9.a) objArr[i11]).b();
            }
            r2.a aVar = this.f17252b;
            long[] jArr = aVar.f17248a;
            int i12 = aVar.f17250c;
            for (int i13 = 0; i13 < jArr.length - 2 && i13 < i12; i13 += 3) {
                long j10 = jArr[i13 + 2];
                if ((((int) (j10 >> 61)) & 1) != 0) {
                    this.f17253c.c(((int) j10) & 67108863, jArr[i13], jArr[i13 + 1], jB);
                }
            }
            f0 f0VarE = this.f17253c.e();
            Object[] objArr2 = f0VarE.f15327c;
            long[] jArr2 = f0VarE.f15325a;
            int length = jArr2.length - 2;
            if (length >= 0) {
                int i14 = 0;
                while (true) {
                    long j11 = jArr2[i14];
                    if ((((~j11) << 7) & j11 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i14 != length) {
                            break;
                        }
                        i14++;
                    } else {
                        int i15 = 8 - ((~(i14 - length)) >>> 31);
                        for (int i16 = 0; i16 < i15; i16++) {
                            if ((255 & j11) < 128) {
                                g0.a(objArr2[(i14 << 3) + i16]);
                            }
                            j11 >>= 8;
                        }
                        if (i15 != 8) {
                            break;
                        } else if (i14 != length) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                }
            }
            this.f17252b.a();
        }
        if (this.f17256f) {
            this.f17256f = false;
            this.f17253c.b(jB);
        }
        if (z11) {
            this.f17253c.a(jB);
        }
        if (this.f17257g) {
            this.f17257g = false;
            this.f17252b.b();
        }
        this.f17253c.f(jB);
        if (this.f17253c.d() > 0) {
            p(true);
        }
    }

    public final r2.a e() {
        return this.f17252b;
    }

    public final void i() {
        this.f17255e = true;
    }

    public final void j(j2.n0 n0Var) {
        this.f17255e = true;
        this.f17252b.e(n0Var.v());
        p(true);
    }

    public final void k(j2.n0 n0Var) {
        if (i.f13120b) {
            long jM = m(n0Var);
            if (!c.d(jM)) {
                h(n0Var);
                return;
            }
            n0Var.U1(jM);
            n0Var.V1(false);
            z0.c cVarH0 = n0Var.H0();
            Object[] objArr = cVarH0.f24249p;
            int iN = cVarH0.n();
            for (int i10 = 0; i10 < iN; i10++) {
                l((j2.n0) objArr[i10], false);
            }
            j(n0Var);
        }
    }

    public final void l(j2.n0 n0Var, boolean z10) {
        if (i.f13120b) {
            a1 a1VarL0 = n0Var.l0();
            int iB0 = a1VarL0.B0();
            int iY0 = a1VarL0.y0();
            long jT0 = n0Var.t0();
            long jB0 = n0Var.b0();
            int i10 = (int) (jB0 >> 32);
            int i11 = (int) (jB0 & 4294967295L);
            n(n0Var);
            long jT1 = n0Var.t0();
            if (!c.d(jT1)) {
                g(n0Var, z10);
                return;
            }
            n0Var.Q1(t.c((((long) iB0) << 32) | (4294967295L & ((long) iY0))));
            int iG = p.g(jT1);
            int iH = p.h(jT1);
            int i12 = iG + iB0;
            int i13 = iH + iY0;
            if (!z10 && p.f(jT1, jT0) && i10 == iB0 && i11 == iY0) {
                return;
            }
            f(n0Var, z10, iG, iH, i12, i13);
        }
    }

    public final void o(j2.n0 n0Var) {
        this.f17252b.g(n0Var.v());
        i();
        this.f17257g = true;
    }

    public final void p(boolean z10) {
        boolean z11 = (z10 && this.f17258h == null) ? false : true;
        long jD = this.f17253c.d();
        if (jD >= 0 || !z11) {
            if (this.f17259i == jD && z11) {
                return;
            }
            Object obj = this.f17258h;
            if (obj != null) {
                k1.c.e(obj);
            }
            long jB = k1.c.b();
            long jMax = Math.max(jD, ((long) 16) + jB);
            this.f17259i = jMax;
            this.f17258h = k1.c.c(jMax - jB, this.f17260j);
        }
    }

    public final void q(j2.n0 n0Var, boolean z10, boolean z11) {
        if (n0Var.f()) {
            this.f17252b.j(n0Var.v(), z10, z11);
        }
    }

    public final void r(long j10, long j11, float[] fArr, int i10, int i11) {
        int iC = c.c(fArr);
        d dVar = this.f17253c;
        if ((iC & 2) != 0) {
            fArr = null;
        }
        this.f17256f = dVar.g(j10, j11, fArr, i10, i11) || this.f17256f;
    }
}

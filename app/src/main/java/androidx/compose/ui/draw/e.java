package androidx.compose.ui.draw;

import androidx.compose.ui.layout.s;
import f3.p;
import f3.t;
import h2.b0;
import h2.e0;
import h2.f0;
import h2.m;
import j2.i0;
import j2.u;
import j2.v;
import k1.n;
import kotlin.jvm.internal.IntCompanionObject;
import l9.l;
import q1.k;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class e extends n.c implements i0, v {
    private v1.b D;
    private boolean E;
    private k1.e F;
    private h2.f G;
    private float H;
    private androidx.compose.ui.graphics.d I;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ s f2322q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(s sVar) {
            super(1);
            this.f2322q = sVar;
        }

        public final void a(s.a aVar) {
            s.a.P(aVar, this.f2322q, 0, 0, 0.0f, 4, null);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((s.a) obj);
            return n0.f23721a;
        }
    }

    public e(v1.b bVar, boolean z10, k1.e eVar, h2.f fVar, float f10, androidx.compose.ui.graphics.d dVar) {
        this.D = bVar;
        this.E = z10;
        this.F = eVar;
        this.G = fVar;
        this.H = f10;
        this.I = dVar;
    }

    private final long e2(long j10) {
        if (!h2()) {
            return j10;
        }
        long jD = k.d((((long) Float.floatToRawIntBits(!j2(this.D.h()) ? Float.intBitsToFloat((int) (j10 >> 32)) : Float.intBitsToFloat((int) (this.D.h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(!i2(this.D.h()) ? Float.intBitsToFloat((int) (j10 & 4294967295L)) : Float.intBitsToFloat((int) (this.D.h() & 4294967295L)))) & 4294967295L));
        return (Float.intBitsToFloat((int) (j10 >> 32)) == 0.0f || Float.intBitsToFloat((int) (4294967295L & j10)) == 0.0f) ? k.f16627b.b() : h2.n0.a(jD, this.G.a(jD, j10));
    }

    private final boolean h2() {
        return this.E && this.D.h() != 9205357640488583168L;
    }

    private final boolean i2(long j10) {
        return !k.f(j10, k.f16627b.a()) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L))) & IntCompanionObject.MAX_VALUE) < 2139095040;
    }

    private final boolean j2(long j10) {
        return !k.f(j10, k.f16627b.a()) && (Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32))) & IntCompanionObject.MAX_VALUE) < 2139095040;
    }

    private final long k2(long j10) {
        boolean z10 = false;
        boolean z11 = f3.b.h(j10) && f3.b.g(j10);
        if (f3.b.j(j10) && f3.b.i(j10)) {
            z10 = true;
        }
        if ((!h2() && z11) || z10) {
            return f3.b.d(j10, f3.b.l(j10), 0, f3.b.k(j10), 0, 10, null);
        }
        long jH = this.D.h();
        int iRound = j2(jH) ? Math.round(Float.intBitsToFloat((int) (jH >> 32))) : f3.b.n(j10);
        int iRound2 = i2(jH) ? Math.round(Float.intBitsToFloat((int) (jH & 4294967295L))) : f3.b.m(j10);
        long jE2 = e2(k.d((((long) Float.floatToRawIntBits(f3.c.f(j10, iRound2))) & 4294967295L) | (((long) Float.floatToRawIntBits(f3.c.g(j10, iRound))) << 32)));
        return f3.b.d(j10, f3.c.g(j10, Math.round(Float.intBitsToFloat((int) (jE2 >> 32)))), 0, f3.c.f(j10, Math.round(Float.intBitsToFloat((int) (jE2 & 4294967295L)))), 0, 10, null);
    }

    @Override // k1.n.c
    public boolean G1() {
        return false;
    }

    @Override // j2.i0
    public int H(m mVar, h2.l lVar, int i10) {
        if (!h2()) {
            return lVar.R(i10);
        }
        long jK2 = k2(f3.c.b(0, 0, 0, i10, 7, null));
        return Math.max(f3.b.n(jK2), lVar.R(i10));
    }

    public final void d(androidx.compose.ui.graphics.d dVar) {
        this.I = dVar;
    }

    public final void e(float f10) {
        this.H = f10;
    }

    @Override // j2.i0
    public e0 f(androidx.compose.ui.layout.l lVar, b0 b0Var, long j10) {
        s sVarT = b0Var.T(k2(j10));
        return f0.b(lVar, sVarT.E0(), sVarT.w0(), null, new a(sVarT), 4, null);
    }

    public final v1.b f2() {
        return this.D;
    }

    public final boolean g2() {
        return this.E;
    }

    @Override // j2.v
    public void h(t1.c cVar) {
        long jH = this.D.h();
        float fIntBitsToFloat = j2(jH) ? Float.intBitsToFloat((int) (jH >> 32)) : Float.intBitsToFloat((int) (cVar.c() >> 32));
        long jD = k.d((((long) Float.floatToRawIntBits(i2(jH) ? Float.intBitsToFloat((int) (jH & 4294967295L)) : Float.intBitsToFloat((int) (cVar.c() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32));
        long jB = (Float.intBitsToFloat((int) (cVar.c() >> 32)) == 0.0f || Float.intBitsToFloat((int) (cVar.c() & 4294967295L)) == 0.0f) ? k.f16627b.b() : h2.n0.a(jD, this.G.a(jD, cVar.c()));
        long jA = this.F.a(t.c((((long) Math.round(Float.intBitsToFloat((int) (jB & 4294967295L)))) & 4294967295L) | (((long) Math.round(Float.intBitsToFloat((int) (jB >> 32)))) << 32)), t.c((((long) Math.round(Float.intBitsToFloat((int) (cVar.c() >> 32)))) << 32) | (4294967295L & ((long) Math.round(Float.intBitsToFloat((int) (cVar.c() & 4294967295L)))))), cVar.getLayoutDirection());
        float fG = p.g(jA);
        float fH = p.h(jA);
        cVar.U0().f().d(fG, fH);
        try {
            this.D.g(cVar, jB, this.H, this.I);
            cVar.U0().f().d(-fG, -fH);
            cVar.u1();
        } catch (Throwable th) {
            cVar.U0().f().d(-fG, -fH);
            throw th;
        }
    }

    public final void l2(k1.e eVar) {
        this.F = eVar;
    }

    public final void m2(h2.f fVar) {
        this.G = fVar;
    }

    public final void n2(v1.b bVar) {
        this.D = bVar;
    }

    @Override // j2.i0
    public int o(m mVar, h2.l lVar, int i10) {
        if (!h2()) {
            return lVar.B(i10);
        }
        long jK2 = k2(f3.c.b(0, i10, 0, 0, 13, null));
        return Math.max(f3.b.m(jK2), lVar.B(i10));
    }

    public final void o2(boolean z10) {
        this.E = z10;
    }

    public String toString() {
        return "PainterModifier(painter=" + this.D + ", sizeToIntrinsics=" + this.E + ", alignment=" + this.F + ", alpha=" + this.H + ", colorFilter=" + this.I + ')';
    }

    @Override // j2.i0
    public int u(m mVar, h2.l lVar, int i10) {
        if (!h2()) {
            return lVar.m0(i10);
        }
        long jK2 = k2(f3.c.b(0, i10, 0, 0, 13, null));
        return Math.max(f3.b.m(jK2), lVar.m0(i10));
    }

    @Override // j2.v
    public /* synthetic */ void w0() {
        u.a(this);
    }

    @Override // j2.i0
    public int y(m mVar, h2.l lVar, int i10) {
        if (!h2()) {
            return lVar.S(i10);
        }
        long jK2 = k2(f3.c.b(0, 0, 0, i10, 7, null));
        return Math.max(f3.b.n(jK2), lVar.S(i10));
    }
}

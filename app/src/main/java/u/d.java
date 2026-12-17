package u;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.jvm.internal.IntCompanionObject;
import x0.a5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements __NativeAlias_h1_51e698 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f3.e f19746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f19747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h0 f19748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x0.g2 f19749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f19750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f19751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f19752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f19753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d2.s0 f19754i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final j2.k f19755j;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        long f19756s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f19757t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f19759v;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f19757t = obj;
            this.f19759v |= IntCompanionObject.MIN_VALUE;
            return d.this.a(0L, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class b implements PointerInputEventHandler {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.k implements l9.p {

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            int f19761r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            private /* synthetic */ Object f19762s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ d f19763t;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(d dVar, c9.e eVar) {
                super(2, eVar);
                this.f19763t = dVar;
            }

            /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
            public final Object C(d2.c cVar, c9.e eVar) {
                return ((a) a(cVar, eVar)).z(y8.n0.f23721a);
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                return C((d2.c) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                a aVar = new a(this.f19763t, eVar);
                aVar.f19762s = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:26:0x0093  */
            /* JADX WARN: Code duplicated, block: B:29:0x00a9 A[LOOP:1: B:25:0x0091->B:29:0x00a9, LOOP_END] */
            /* JADX WARN: Code duplicated, block: B:44:0x00ad A[EDGE_INSN: B:44:0x00ad->B:31:0x00ad BREAK  A[LOOP:1: B:25:0x0091->B:29:0x00a9], SYNTHETIC] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005e -> B:18:0x0061). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // e9.a
            public final java.lang.Object z(java.lang.Object r15) {
                /*
                    Method dump skipped, instruction units count: 224
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: u.d.b.a.z(java.lang.Object):java.lang.Object");
            }
        }

        b() {
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(d2.k0 k0Var, c9.e eVar) {
            Object objD = w.d0.d(k0Var, new a(d.this, null), eVar);
            return objD == d9.b.f() ? objD : y8.n0.f23721a;
        }
    }

    public /* synthetic */ d(Context context, f3.e eVar, long j10, z.p0 p0Var, m9.k kVar) {
        this(context, eVar, j10, p0Var);
    }

    private final void g() {
        boolean z10;
        h0 h0Var = this.f19748c;
        EdgeEffect edgeEffect = h0.d(h0Var);
        boolean z11 = true;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z10 = !edgeEffect.isFinished();
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect2 = h0.a(h0Var);
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z10 = !edgeEffect2.isFinished() || z10;
        }
        EdgeEffect edgeEffect3 = h0.b(h0Var);
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z10 = !edgeEffect3.isFinished() || z10;
        }
        EdgeEffect edgeEffect4 = h0.c(h0Var);
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            if (edgeEffect4.isFinished() && !z10) {
                z11 = false;
            }
            z10 = z11;
        }
        if (z10) {
            j();
        }
    }

    private final float k(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (h() >> 32));
        int i10 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f19752g & 4294967295L));
        EdgeEffect edgeEffectG = this.f19748c.g();
        f0 f0Var = f0.f19783a;
        return f0Var.c(edgeEffectG) == 0.0f ? (-f0Var.e(edgeEffectG, -fIntBitsToFloat2, 1 - fIntBitsToFloat)) * Float.intBitsToFloat((int) (4294967295L & this.f19752g)) : Float.intBitsToFloat(i10);
    }

    private final float l(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (h() & 4294967295L));
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f19752g >> 32));
        EdgeEffect edgeEffectI = this.f19748c.i();
        f0 f0Var = f0.f19783a;
        return f0Var.c(edgeEffectI) == 0.0f ? f0Var.e(edgeEffectI, fIntBitsToFloat2, 1 - fIntBitsToFloat) * Float.intBitsToFloat((int) (this.f19752g >> 32)) : Float.intBitsToFloat(i10);
    }

    private final float m(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (h() & 4294967295L));
        int i10 = (int) (j10 >> 32);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f19752g >> 32));
        EdgeEffect edgeEffectK = this.f19748c.k();
        f0 f0Var = f0.f19783a;
        return f0Var.c(edgeEffectK) == 0.0f ? (-f0Var.e(edgeEffectK, -fIntBitsToFloat2, fIntBitsToFloat)) * Float.intBitsToFloat((int) (this.f19752g >> 32)) : Float.intBitsToFloat(i10);
    }

    private final float n(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (h() >> 32));
        int i10 = (int) (j10 & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat(i10) / Float.intBitsToFloat((int) (this.f19752g & 4294967295L));
        EdgeEffect edgeEffectM = this.f19748c.m();
        f0 f0Var = f0.f19783a;
        return f0Var.c(edgeEffectM) == 0.0f ? f0Var.e(edgeEffectM, fIntBitsToFloat2, fIntBitsToFloat) * Float.intBitsToFloat((int) (4294967295L & this.f19752g)) : Float.intBitsToFloat(i10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002d  */
    private final boolean o(long j10) {
        boolean zS;
        if (this.f19748c.s()) {
            int i10 = (int) (j10 >> 32);
            if (Float.intBitsToFloat(i10) < 0.0f) {
                f0.f19783a.f(this.f19748c.i(), Float.intBitsToFloat(i10));
                zS = this.f19748c.s();
            } else {
                zS = false;
            }
        } else {
            zS = false;
        }
        if (this.f19748c.v()) {
            int i11 = (int) (j10 >> 32);
            if (Float.intBitsToFloat(i11) > 0.0f) {
                f0.f19783a.f(this.f19748c.k(), Float.intBitsToFloat(i11));
                zS = zS || this.f19748c.v();
            }
        }
        if (this.f19748c.z()) {
            int i12 = (int) (j10 & 4294967295L);
            if (Float.intBitsToFloat(i12) < 0.0f) {
                f0.f19783a.f(this.f19748c.m(), Float.intBitsToFloat(i12));
                zS = zS || this.f19748c.z();
            }
        }
        if (this.f19748c.p()) {
            int i13 = (int) (j10 & 4294967295L);
            if (Float.intBitsToFloat(i13) > 0.0f) {
                f0.f19783a.f(this.f19748c.g(), Float.intBitsToFloat(i13));
                return zS || this.f19748c.p();
            }
        }
        return zS;
    }

    @Override // u.h1
    public j2.k B() {
        return this.f19755j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0051, code lost:
    
        if (r14.u(r12, r0) == r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0134, code lost:
    
        if (r15 == r1) goto L50;
     */
    @Override // u.h1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(long j10, l9.p pVar, c9.e eVar) {
        a aVar;
        float fA;
        float fA2;
        long jK;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f19759v;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f19759v = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object objU = aVar.f19757t;
        Object objF = d9.b.f();
        int i11 = aVar.f19759v;
        if (i11 != 0) {
            if (i11 == 1) {
                y8.y.b(objU);
                return y8.n0.f23721a;
            }
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            jK = aVar.f19756s;
            y8.y.b(objU);
            long jK2 = f3.a0.k(jK, ((f3.a0) objU).n());
            this.f19751f = false;
            if (f3.a0.h(jK2) > 0.0f) {
                f0.f19783a.d(this.f19748c.i(), o9.a.b(f3.a0.h(jK2)));
            } else if (f3.a0.h(jK2) < 0.0f) {
                f0.f19783a.d(this.f19748c.k(), -o9.a.b(f3.a0.h(jK2)));
            }
            if (f3.a0.i(jK2) > 0.0f) {
                f0.f19783a.d(this.f19748c.m(), o9.a.b(f3.a0.i(jK2)));
            } else if (f3.a0.i(jK2) < 0.0f) {
                f0.f19783a.d(this.f19748c.g(), -o9.a.b(f3.a0.i(jK2)));
            }
            g();
            return y8.n0.f23721a;
        }
        y8.y.b(objU);
        if (q1.k.k(this.f19752g)) {
            Object objB = f3.a0.b(j10);
            aVar.f19759v = 1;
        } else {
            if (!this.f19748c.u() || f3.a0.h(j10) >= 0.0f) {
                fA = (!this.f19748c.x() || f3.a0.h(j10) <= 0.0f) ? 0.0f : -f0.f19783a.a(this.f19748c.k(), -f3.a0.h(j10), Float.intBitsToFloat((int) (this.f19752g >> 32)), this.f19746a);
            } else {
                fA = f0.f19783a.a(this.f19748c.i(), f3.a0.h(j10), Float.intBitsToFloat((int) (this.f19752g >> 32)), this.f19746a);
            }
            if (!this.f19748c.B() || f3.a0.i(j10) >= 0.0f) {
                fA2 = (!this.f19748c.r() || f3.a0.i(j10) <= 0.0f) ? 0.0f : -f0.f19783a.a(this.f19748c.g(), -f3.a0.i(j10), Float.intBitsToFloat((int) (4294967295L & this.f19752g)), this.f19746a);
            } else {
                fA2 = f0.f19783a.a(this.f19748c.m(), f3.a0.i(j10), Float.intBitsToFloat((int) (4294967295L & this.f19752g)), this.f19746a);
            }
            long jA = f3.b0.a(fA, fA2);
            if (!f3.a0.g(jA, f3.a0.f9982b.a())) {
                j();
            }
            jK = f3.a0.k(j10, jA);
            Object objB2 = f3.a0.b(jK);
            aVar.f19756s = jK;
            aVar.f19759v = 2;
            objU = pVar.u(objB2, aVar);
        }
        return objF;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x022a  */
    /* JADX WARN: Code duplicated, block: B:105:0x022f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0237  */
    /* JADX WARN: Code duplicated, block: B:108:0x023b  */
    /* JADX WARN: Code duplicated, block: B:110:0x023e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:112:0x0242  */
    /* JADX WARN: Code duplicated, block: B:23:0x0081  */
    /* JADX WARN: Code duplicated, block: B:34:0x00b8 A[PHI: r10
  0x00b8: PHI (r10v11 float) = (r10v9 float), (r10v15 float) binds: [B:43:0x00e8, B:32:0x00b1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:58:0x0131 A[PHI: r13
  0x0131: PHI (r13v24 float) = (r13v23 float), (r13v27 float) binds: [B:67:0x0161, B:56:0x012a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // u.h1
    public long b(long j10, int i10, l9.l lVar) {
        float fK;
        float fIntBitsToFloat;
        float fM;
        float fIntBitsToFloat2;
        boolean z10;
        boolean z11;
        int i11;
        boolean z12;
        if (q1.k.k(this.f19752g)) {
            return ((q1.e) lVar.m(q1.e.d(j10))).t();
        }
        if (!this.f19751f) {
            if (this.f19748c.u()) {
                l(q1.e.f16606b.c());
            }
            if (this.f19748c.x()) {
                m(q1.e.f16606b.c());
            }
            if (this.f19748c.B()) {
                n(q1.e.f16606b.c());
            }
            if (this.f19748c.r()) {
                k(q1.e.f16606b.c());
            }
            this.f19751f = true;
        }
        float fC = f.c(i10);
        long jR = q1.e.r(j10, fC);
        int i12 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i12) == 0.0f) {
            fIntBitsToFloat = 0.0f;
        } else if (this.f19748c.B() && Float.intBitsToFloat(i12) < 0.0f) {
            fK = n(jR);
            if (!this.f19748c.B()) {
                this.f19748c.m().finish();
            }
            if (fK == Float.intBitsToFloat((int) (jR & 4294967295L))) {
                fIntBitsToFloat = Float.intBitsToFloat(i12);
            } else {
                fIntBitsToFloat = fK / fC;
            }
        } else if (!this.f19748c.r() || Float.intBitsToFloat(i12) <= 0.0f) {
            fIntBitsToFloat = 0.0f;
        } else {
            fK = k(jR);
            if (!this.f19748c.r()) {
                this.f19748c.g().finish();
            }
            if (fK == Float.intBitsToFloat((int) (jR & 4294967295L))) {
                fIntBitsToFloat = Float.intBitsToFloat(i12);
            } else {
                fIntBitsToFloat = fK / fC;
            }
        }
        int i13 = (int) (j10 >> 32);
        if (Float.intBitsToFloat(i13) == 0.0f) {
            fIntBitsToFloat2 = 0.0f;
        } else if (this.f19748c.u() && Float.intBitsToFloat(i13) < 0.0f) {
            fM = l(jR);
            if (!this.f19748c.u()) {
                this.f19748c.i().finish();
            }
            if (fM == Float.intBitsToFloat((int) (jR >> 32))) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i13);
            } else {
                fIntBitsToFloat2 = fM / fC;
            }
        } else if (!this.f19748c.x() || Float.intBitsToFloat(i13) <= 0.0f) {
            fIntBitsToFloat2 = 0.0f;
        } else {
            fM = m(jR);
            if (!this.f19748c.x()) {
                this.f19748c.k().finish();
            }
            if (fM == Float.intBitsToFloat((int) (jR >> 32))) {
                fIntBitsToFloat2 = Float.intBitsToFloat(i13);
            } else {
                fIntBitsToFloat2 = fM / fC;
            }
        }
        long jE = q1.e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L));
        q1.e.a aVar = q1.e.f16606b;
        if (!q1.e.j(jE, aVar.c())) {
            j();
        }
        long jP = q1.e.p(j10, jE);
        long jT = ((q1.e) lVar.m(q1.e.d(jP))).t();
        long jP2 = q1.e.p(jP, jT);
        if ((Float.intBitsToFloat((int) (jP >> 32)) != 0.0f || Float.intBitsToFloat((int) (jP & 4294967295L)) != 0.0f) && (Float.intBitsToFloat((int) (jT >> 32)) != 0.0f || Float.intBitsToFloat((int) (jT & 4294967295L)) != 0.0f)) {
            h0 h0Var = this.f19748c;
            if (h0Var.u() || h0Var.B() || h0Var.x() || h0Var.r()) {
                g();
            }
        }
        z10 = false;
        if (c2.f.d(i10, c2.f.f7005a.b())) {
            float x = Float.intBitsToFloat((int) (jP2 >> 32));
            float y = Float.intBitsToFloat((int) jP2);
            if (x > 0.5f) { l(jP2); z10 = true; }
            else if (x < -0.5f) { m(jP2); z10 = true; }
            if (y > 0.5f) { n(jP2); z10 = true; }
            else if (y < -0.5f) { k(jP2); z10 = true; }
        }
        if (!q1.e.j(jP, aVar.c())) {
            z10 = o(j10) || z10;
        }
        if (z10) {
            j();
        }
        return q1.e.q(jE, jT);
    }

    @Override // u.h1
    public boolean c() {
        h0 h0Var = this.f19748c;
        EdgeEffect edgeEffect = h0.d(h0Var);
        if (edgeEffect != null && f0.f19783a.c(edgeEffect) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect2 = h0.a(h0Var);
        if (edgeEffect2 != null && f0.f19783a.c(edgeEffect2) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect3 = h0.b(h0Var);
        if (edgeEffect3 != null && f0.f19783a.c(edgeEffect3) != 0.0f) {
            return true;
        }
        EdgeEffect edgeEffect4 = h0.c(h0Var);
        return (edgeEffect4 == null || f0.f19783a.c(edgeEffect4) == 0.0f) ? false : true;
    }

    public final long h() {
        long jA = this.f19747b;
        if ((9223372034707292159L & jA) == 9205357640488583168L) {
            jA = q1.l.a(this.f19752g);
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jA >> 32)) / Float.intBitsToFloat((int) (this.f19752g >> 32));
        return q1.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jA & 4294967295L)) / Float.intBitsToFloat((int) (this.f19752g & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    public final x0.g2 i() {
        return this.f19749d;
    }

    public final void j() {
        if (this.f19750e) {
            this.f19749d.setValue(y8.n0.f23721a);
        }
    }

    public final void p(long j10) {
        boolean zF = q1.k.f(this.f19752g, q1.k.f16627b.b());
        boolean zF2 = q1.k.f(j10, this.f19752g);
        this.f19752g = j10;
        if (!zF2) {
            h0 h0Var = this.f19748c;
            int iB = o9.a.b(Float.intBitsToFloat((int) (j10 >> 32)));
            h0Var.C(f3.t.c((((long) o9.a.b(Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (((long) iB) << 32)));
        }
        if (zF || zF2) {
            return;
        }
        g();
    }

    private d(Context context, f3.e eVar, long j10, z.p0 p0Var) {
        this.f19746a = eVar;
        this.f19747b = q1.e.f16606b.b();
        h0 h0Var = new h0(context, r1.p1.i(j10));
        this.f19748c = h0Var;
        this.f19749d = a5.f(y8.n0.f23721a, a5.h());
        this.f19750e = true;
        this.f19752g = q1.k.f16627b.b();
        this.f19753h = d2.c0.a(-1L);
        d2.s0 s0VarA = d2.q0.a(new b());
        this.f19754i = s0VarA;
        this.f19755j = Build.VERSION.SDK_INT >= 31 ? new k2(s0VarA, this, h0Var) : new n0(s0VarA, this, h0Var, p0Var);
    }
}

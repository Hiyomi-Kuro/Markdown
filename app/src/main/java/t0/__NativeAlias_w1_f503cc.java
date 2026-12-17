package t0;

import u.__NativeAlias_q1_51e698;
import u.u;



import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import r1.x3;
import x0.g4;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_w1_f503cc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19040a = f3.i.m(240);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f19041b = w0.l.f21517a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f19042c = f3.i.m(6);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f19043d = w0.g.f21426a.a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final s.z f19044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final s.z f19045f;

    static {
        w0.n nVar = w0.n.f21536a;
        f19044e = nVar.a();
        f19045f = nVar.c();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0139  */
    /* JADX WARN: Code duplicated, block: B:106:0x0202  */
    /* JADX WARN: Code duplicated, block: B:107:0x0204  */
    /* JADX WARN: Code duplicated, block: B:110:0x020d  */
    /* JADX WARN: Code duplicated, block: B:111:0x020f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0217  */
    /* JADX WARN: Code duplicated, block: B:115:0x0219  */
    /* JADX WARN: Code duplicated, block: B:118:0x022d  */
    /* JADX WARN: Code duplicated, block: B:120:0x0233  */
    /* JADX WARN: Code duplicated, block: B:126:0x0248  */
    /* JADX WARN: Code duplicated, block: B:128:0x024e  */
    /* JADX WARN: Code duplicated, block: B:134:0x025f  */
    /* JADX WARN: Code duplicated, block: B:138:0x026f  */
    /* JADX WARN: Code duplicated, block: B:141:0x0293  */
    /* JADX WARN: Code duplicated, block: B:143:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:90:0x0101  */
    /* JADX WARN: Code duplicated, block: B:93:0x010c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0116  */
    /* JADX WARN: Code duplicated, block: B:96:0x0119  */
    /* JADX WARN: Code duplicated, block: B:98:0x0122  */
    public static final void e(k1.n nVar, long j10, float f10, long j11, int i10, float f11, x0.o oVar, final int i11, final int i12) {
        x0.o composer = oVar.p(333154241);
        int changed = i11;
        if ((i12 & 1) != 0) changed |= 6;
        else if ((i11 & 6) == 0) changed |= composer.U(nVar) ? 4 : 2;
        if ((i11 & 48) == 0) changed |= (i12 & 2) == 0 && composer.j(j10) ? 32 : 16;
        if ((i12 & 4) != 0) changed |= 384;
        else if ((i11 & 384) == 0) changed |= composer.h(f10) ? 256 : 128;
        if ((i11 & 3072) == 0) changed |= (i12 & 8) == 0 && composer.j(j11) ? 2048 : 1024;
        if ((i12 & 16) != 0) changed |= 24576;
        else if ((i11 & 24576) == 0) changed |= composer.i(i10) ? 16384 : 8192;
        if ((i12 & 32) != 0) changed |= 196608;
        else if ((i11 & 196608) == 0) changed |= composer.h(f11) ? 131072 : 65536;
        k1.n modifier = nVar;
        long color = j10, track = j11;
        float width = f10, gap = f11;
        int caps = i10;
        if (composer.C((changed & 74899) != 74898, changed & 1)) {
            composer.o();
            if ((i11 & 1) != 0 || composer.H()) {
                __NativeAlias_r1_f503cc defaults = __NativeAlias_r1_f503cc.f18923a;
                if ((i12 & 1) != 0) modifier = k1.n.f13140a;
                if ((i12 & 2) != 0) { color = defaults.a(composer, 6); changed &= -113; }
                if ((i12 & 4) != 0) width = defaults.e();
                if ((i12 & 8) != 0) { track = defaults.c(composer, 6); changed &= -7169; }
                if ((i12 & 16) != 0) caps = defaults.b();
                if ((i12 & 32) != 0) gap = defaults.d();
            } else composer.z();
            composer.T();
            if (x0.y.L()) x0.y.U(333154241, changed, -1, "androidx.compose.material3.CircularProgressIndicator (ProgressIndicator.kt:630)");
            t1.m stroke = new t1.m(((f3.e) composer.A(androidx.compose.ui.platform.c2.e())).R0(width), 0.0f, caps, 0, null, 26, null);
            s.r0 state = s.w0.g(null, composer, 0, 1);
            int flags = s.r0.f17815f | 432 | (s.p0.f17795d << 9);
            n5 first = s.w0.c(state, 0.0f, 1080.0f, l(), null, composer, flags, 8);
            n5 second = s.w0.c(state, 0.0f, 360.0f, n(), null, composer, flags, 8);
            n5 amount = s.w0.c(state, 0.1f, 0.87f, m(), null, composer, flags, 8);
            k1.n drawing = androidx.compose.foundation.layout.l.k(__NativeAlias_q1_51e698.b(modifier), f19043d);
            boolean update = (changed & 0xe000) == 0x4000;
            update |= composer.U(amount);
            update |= (changed & 0x70000) == 0x20000;
            update |= (changed & 0x380) == 0x100;
            update |= composer.U(first);
            update |= composer.U(second);
            update |= (((changed & 0x1c00) ^ 0xc00) > 0x800 && composer.j(track)) || (changed & 0xc00) == 0x800;
            update |= composer.l(stroke);
            update |= (((changed & 0x70) ^ 0x30) > 0x20 && composer.j(color)) || (changed & 0x30) == 0x20;
            Object value = composer.g();
            if (update || value == x0.o.f22761a.a()) {
                final int capturedCaps = caps;
                final float capturedWidth = width, capturedGap = gap;
                final long capturedTrack = track, capturedColor = color;
                value = new l9.l() {
                    public Object m(Object obj) {
                        return f(amount, capturedCaps, capturedWidth, capturedGap, first, second, capturedTrack, stroke, capturedColor, (t1.g) obj);
                    }
                };
                composer.L(value);
            }
            u.b(drawing, (l9.l) value, composer, 0);
            if (x0.y.L()) x0.y.T();
        } else composer.z();
        x0.g4 scope = composer.w();
        final k1.n capturedModifier = modifier;
        final long capturedColor = color, capturedTrack = track;
        final float capturedWidth = width, capturedGap = gap;
        final int capturedCaps = caps;
        if (scope != null) scope.a(new l9.p() {
            public Object u(Object obj, Object flags) {
                return g(capturedModifier, capturedColor, capturedWidth, capturedTrack, capturedCaps, capturedGap, i11, i12, (x0.o) obj, ((Integer) flags).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 f(n5 n5Var, int i10, float f10, float f11, n5 n5Var2, n5 n5Var3, long j10, t1.m mVar, long j11, t1.g gVar) {
        float fFloatValue = ((Number) n5Var.getValue()).floatValue() * 360.0f;
        if (!x3.e(i10, x3.f17229a.a()) && Float.intBitsToFloat((int) (gVar.c() & 4294967295L)) <= Float.intBitsToFloat((int) (gVar.c() >> 32))) {
            f10 = f3.i.m(f10 + f11);
        }
        float fC0 = (f10 / ((float) (((double) gVar.C0(Float.intBitsToFloat((int) (gVar.c() >> 32)))) * 3.141592653589793d))) * 360.0f;
        float fFloatValue2 = ((Number) n5Var2.getValue()).floatValue() + ((Number) n5Var3.getValue()).floatValue();
        long jH1 = gVar.h1();
        t1.d dVarU0 = gVar.U0();
        long jC = dVarU0.c();
        dVarU0.i().i();
        try {
            dVarU0.f().g(fFloatValue2, jH1);
            j(gVar, fFloatValue + Math.min(fFloatValue, fC0), (360.0f - fFloatValue) - (Math.min(fFloatValue, fC0) * 2), j10, mVar);
            k(gVar, 0.0f, fFloatValue, j11, mVar);
            return y8.n0.f23721a;
        } finally {
            dVarU0.i().q();
            dVarU0.g(jC);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 g(k1.n nVar, long j10, float f10, long j11, int i10, float f11, int i11, int i12, x0.o oVar, int i13) {
        e(nVar, j10, f10, j11, i10, f11, oVar, x0.l3.a(i11 | 1), i12);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 h(s.y0.b bVar) {
        bVar.d(6000);
        bVar.e(bVar.f(Float.valueOf(0.87f), 3000), f19045f);
        bVar.f(Float.valueOf(0.1f), 6000);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 i(s.y0.b bVar) {
        bVar.d(6000);
        Float fValueOf = Float.valueOf(90.0f);
        bVar.e(bVar.f(fValueOf, 300), w0.n.f21536a.b());
        bVar.f(fValueOf, 1500);
        Float fValueOf2 = Float.valueOf(180.0f);
        bVar.f(fValueOf2, 1800);
        bVar.f(fValueOf2, 3000);
        Float fValueOf3 = Float.valueOf(270.0f);
        bVar.f(fValueOf3, 3300);
        bVar.f(fValueOf3, 4500);
        Float fValueOf4 = Float.valueOf(360.0f);
        bVar.f(fValueOf4, 4800);
        bVar.f(fValueOf4, 6000);
        return y8.n0.f23721a;
    }

    private static final void j(t1.g gVar, float f10, float f11, long j10, t1.m mVar) {
        float f12 = 2;
        float f13 = mVar.f() / f12;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (gVar.c() >> 32)) - (f12 * f13);
        t1.f.d(gVar, j10, f10, f11, false, q1.e.e((((long) Float.floatToRawIntBits(f13)) & 4294967295L) | (Float.floatToRawIntBits(f13) << 32)), q1.k.d((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L)), 0.0f, mVar, null, 0, 832, null);
    }

    private static final void k(t1.g gVar, float f10, float f11, long j10, t1.m mVar) {
        j(gVar, f10, f11, j10, mVar);
    }

    public static final s.p0 l() {
        return s.m.e(s.m.j(6000, 0, s.h0.e(), 2, null), null, 0L, 6, null);
    }

    public static final s.p0 m() {
        return s.m.e(s.m.f(new l9.l() { // from class: t0.u1
            @Override // l9.l
            public final Object m(Object obj) {
                return __NativeAlias_w1_f503cc.h((s.y0.b) obj);
            }
        }), null, 0L, 6, null);
    }

    public static final s.p0 n() {
        return s.m.e(s.m.f(new l9.l() { // from class: t0.v1
            @Override // l9.l
            public final Object m(Object obj) {
                return __NativeAlias_w1_f503cc.i((s.y0.b) obj);
            }
        }), null, 0L, 6, null);
    }
}

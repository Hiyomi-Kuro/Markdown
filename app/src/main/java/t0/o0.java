package t0;

import java.util.Spliterator;
import kotlin.uuid.Uuid;
import x0.g4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k1.n f18817a = androidx.compose.foundation.layout.l.k(k1.n.f13140a, w0.t.f21675a.d());

    /* JADX WARN: Code duplicated, block: B:102:0x014f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0180  */
    /* JADX WARN: Code duplicated, block: B:107:0x0187  */
    /* JADX WARN: Code duplicated, block: B:110:0x0192  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:86:0x0103  */
    /* JADX WARN: Code duplicated, block: B:87:0x0107  */
    /* JADX WARN: Code duplicated, block: B:91:0x011e  */
    /* JADX WARN: Code duplicated, block: B:93:0x012a  */
    /* JADX WARN: Code duplicated, block: B:94:0x012c  */
    /* JADX WARN: Code duplicated, block: B:99:0x013b  */
    public static final void d(final v1.b bVar, final String str, k1.n nVar, long color, x0.o oVar, final int i10, final int i11) {
        x0.o composer = oVar.p(-2142239481);
        int changed = i10;
        if ((i11 & 1) != 0) changed |= 6;
        else if ((i10 & 6) == 0) changed |= composer.l(bVar) ? 4 : 2;
        if ((i11 & 2) != 0) changed |= 48;
        else if ((i10 & 48) == 0) changed |= composer.U(str) ? 32 : 16;
        if ((i11 & 4) != 0) changed |= 384;
        else if ((i10 & 384) == 0) changed |= composer.U(nVar) ? 256 : 128;
        if ((i10 & 3072) == 0) changed |= (i11 & 8) == 0 && composer.j(color) ? 2048 : 1024;
        k1.n modifier = nVar;
        long tint = color;
        if (composer.C((changed & 1171) != 1170, changed & 1)) {
            composer.o();
            if ((i10 & 1) != 0 || composer.H()) {
                if ((i11 & 4) != 0) modifier = k1.n.f13140a;
                if ((i11 & 8) != 0) {
                    tint = ((r1.o1) composer.A(__NativeAlias_s_f503cc.a())).u();
                    changed &= -7169;
                }
            } else {
                composer.z();
                if ((i11 & 8) != 0) changed &= -7169;
            }
            composer.T();
            if (x0.y.L()) x0.y.U(-2142239481, changed, -1, "androidx.compose.material3.Icon (Icon.kt:142)");
            boolean update = ((((changed & 7168) ^ 3072) > 2048) && composer.j(tint)) || (changed & 3072) == 2048;
            Object value = composer.g();
            if (update || value == x0.o.f22761a.a()) {
                value = r1.o1.m(tint, r1.o1.f17182b.e()) ? null : androidx.compose.ui.graphics.d.a.b(androidx.compose.ui.graphics.d.f2452b, tint, 0, 2, null);
                composer.L(value);
            }
            androidx.compose.ui.graphics.d filter = (androidx.compose.ui.graphics.d) value;
            k1.n semantics;
            if (str != null) {
                composer.V(-536990979);
                Object label = composer.g();
                if ((changed & 112) == 32 || label == x0.o.f22761a.a()) {
                    label = new l9.l() { public Object m(Object obj) { return o0.g(str, (q2.b0) obj); } };
                    composer.L(label);
                }
                semantics = q2.q.d(k1.n.f13140a, false, (l9.l) label, 1, null);
                composer.K();
            } else {
                composer.V(-536832197);
                composer.K();
                semantics = k1.n.f13140a;
            }
            z.j.b(androidx.compose.ui.draw.d.b(i(androidx.compose.ui.graphics.f.f(modifier), bVar), bVar, false, null, h2.f.f11493a.a(), 0.0f, filter, 22, null).e(semantics), composer, 0);
            if (x0.y.L()) x0.y.T();
        } else composer.z();
        x0.g4 scope = composer.w();
        final k1.n captured = modifier;
        final long capturedTint = tint;
        if (scope != null) scope.a(new l9.p() {
            public Object u(Object obj, Object flags) {
                return o0.h(bVar, str, captured, capturedTint, i10, i11, (x0.o) obj, ((Integer) flags).intValue());
            }
        });
    }

    public static final void e(final w1.d dVar, final String str, k1.n nVar, long color, x0.o oVar, final int i10, final int i11) {
        x0.o composer = oVar.p(-126890956);
        int changed = i10;
        if ((i11 & 1) != 0) changed |= 6;
        else if ((i10 & 6) == 0) changed |= composer.U(dVar) ? 4 : 2;
        if ((i11 & 2) != 0) changed |= 48;
        else if ((i10 & 48) == 0) changed |= composer.U(str) ? 32 : 16;
        if ((i11 & 4) != 0) changed |= 384;
        else if ((i10 & 384) == 0) changed |= composer.U(nVar) ? 256 : 128;
        if ((i10 & 3072) == 0) changed |= (i11 & 8) == 0 && composer.j(color) ? 2048 : 1024;
        k1.n modifier = nVar;
        long tint = color;
        if (composer.C((changed & 1171) != 1170, changed & 1)) {
            composer.o();
            if ((i10 & 1) != 0 || composer.H()) {
                if ((i11 & 4) != 0) modifier = k1.n.f13140a;
                if ((i11 & 8) != 0) {
                    tint = ((r1.o1) composer.A(__NativeAlias_s_f503cc.a())).u();
                    changed &= -7169;
                }
            } else {
                composer.z();
                if ((i11 & 8) != 0) changed &= -7169;
            }
            composer.T();
            if (x0.y.L()) x0.y.U(-126890956, changed, -1, "androidx.compose.material3.Icon (Icon.kt:69)");
            d(w1.r.g(dVar, composer, changed & 14), str, modifier, tint, composer, w1.q.f22020n | (changed & 112) | (changed & 896) | (changed & 7168), 0);
            if (x0.y.L()) x0.y.T();
        } else composer.z();
        x0.g4 scope = composer.w();
        final k1.n captured = modifier;
        final long capturedTint = tint;
        if (scope != null) scope.a(new l9.p() {
            public Object u(Object obj, Object flags) {
                return o0.f(dVar, str, captured, capturedTint, i10, i11, (x0.o) obj, ((Integer) flags).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 f(w1.d dVar, String str, k1.n nVar, long j10, int i10, int i11, x0.o oVar, int i12) {
        e(dVar, str, nVar, j10, oVar, x0.l3.a(i10 | 1), i11);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 g(String str, q2.b0 b0Var) {
        q2.z.F(b0Var, str);
        q2.z.M(b0Var, q2.f.f16645b.e());
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 h(v1.b bVar, String str, k1.n nVar, long j10, int i10, int i11, x0.o oVar, int i12) {
        d(bVar, str, nVar, j10, oVar, x0.l3.a(i10 | 1), i11);
        return y8.n0.f23721a;
    }

    private static final k1.n i(k1.n nVar, v1.b bVar) {
        return nVar.e((q1.k.f(bVar.h(), q1.k.f16627b.a()) || j(bVar.h())) ? f18817a : k1.n.f13140a);
    }

    private static final boolean j(long j10) {
        return Float.isInfinite(Float.intBitsToFloat((int) (j10 >> 32))) && Float.isInfinite(Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }
}

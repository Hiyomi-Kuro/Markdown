package u;

import androidx.compose.foundation.BorderModifierNodeElement;
import r1.i3;
import r1.j3;
import r1.n3;
import r1.v3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static final k1.n g(k1.n nVar, r rVar, v3 v3Var) {
        return h(nVar, rVar.b(), rVar.a(), v3Var);
    }

    public static final k1.n h(k1.n nVar, float f10, r1.d1 d1Var, v3 v3Var) {
        return nVar.e(new BorderModifierNodeElement(f10, d1Var, v3Var, null));
    }

    private static final q1.i i(float f10, q1.i iVar) {
        return new q1.i(f10, f10, iVar.j() - f10, iVar.d() - f10, o(iVar.h(), f10), o(iVar.i(), f10), o(iVar.c(), f10), o(iVar.b(), f10), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j3 j(j3 j3Var, q1.i iVar, float f10, boolean z10) {
        j3Var.reset();
        i3.c(j3Var, iVar, null, 2, null);
        if (!z10) {
            j3 j3VarA = r1.u0.a();
            i3.c(j3VarA, i(f10, iVar), null, 2, null);
            j3Var.m(j3Var, j3VarA, n3.f17176a.a());
        }
        return j3Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o1.h k(o1.d dVar) {
        return dVar.o(new l9.l() { // from class: u.j
            @Override // l9.l
            public final Object m(Object obj) {
                return k.l((t1.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 l(t1.c cVar) {
        cVar.u1();
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o1.h m(o1.d dVar, final r1.d1 d1Var, long j10, long j11, boolean z10, float f10) {
        final long jC = z10 ? q1.e.f16606b.c() : j10;
        final long jC2 = z10 ? dVar.c() : j11;
        final t1.h mVar = z10 ? t1.l.f19099a : new t1.m(f10, 0.0f, 0, 0, null, 30, null);
        return dVar.o(new l9.l() { // from class: u.i
            @Override // l9.l
            public final Object m(Object obj) {
                return k.n(d1Var, jC, jC2, mVar, (t1.c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 n(r1.d1 d1Var, long j10, long j11, t1.h hVar, t1.c cVar) {
        cVar.u1();
        t1.f.j(cVar, d1Var, j10, j11, 0.0f, hVar, null, 0, 104, null);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long o(long j10, float f10) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j10 >> 32)) - f10);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j10 & 4294967295L)) - f10);
        return q1.a.b((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L));
    }
}

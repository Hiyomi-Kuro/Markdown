package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.s;
import h2.b0;
import h2.e0;
import h2.f0;
import j2.i0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class e extends k1.n.c implements i0 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 h2(s sVar, s.a aVar) {
        s.a.R(aVar, sVar, f3.p.f10005b.b(), 0.0f, 2, null);
        return n0.f23721a;
    }

    @Override // j2.i0
    public final e0 f(androidx.compose.ui.layout.l lVar, b0 b0Var, long j10) {
        long jF2 = f2(lVar, b0Var, j10);
        if (g2()) {
            jF2 = f3.c.e(j10, jF2);
        }
        final s sVarT = b0Var.T(jF2);
        return f0.b(lVar, sVarT.E0(), sVarT.w0(), null, new l9.l() { // from class: androidx.compose.foundation.layout.d
            @Override // l9.l
            public final Object m(Object obj) {
                return e.h2(sVarT, (s.a) obj);
            }
        }, 4, null);
    }

    public abstract long f2(androidx.compose.ui.layout.l lVar, b0 b0Var, long j10);

    public abstract boolean g2();

    @Override // j2.i0
    public int o(h2.m mVar, h2.l lVar, int i10) {
        return lVar.B(i10);
    }

    @Override // j2.i0
    public int u(h2.m mVar, h2.l lVar, int i10) {
        return lVar.m0(i10);
    }
}

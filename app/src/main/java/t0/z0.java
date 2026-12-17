package t0;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class z0 extends k1.n.c implements j2.h, j2.i0 {
    private Map D;

    private final Map f2() {
        Map map = this.D;
        if (map != null) {
            return map;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(2);
        this.D = linkedHashMap;
        return linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 g2(int i10, androidx.compose.ui.layout.s sVar, int i11, androidx.compose.ui.layout.s.a aVar) {
        androidx.compose.ui.layout.s.a.K(aVar, sVar, o9.a.b((i10 - sVar.E0()) / 2.0f), o9.a.b((i11 - sVar.w0()) / 2.0f), 0.0f, 4, null);
        return y8.n0.f23721a;
    }

    private final void h2(int i10, androidx.compose.ui.layout.s sVar) {
        Map mapF2 = f2();
        mapF2.put(r0.f(), Integer.valueOf(s9.g.e(Math.round((i10 - sVar.E0()) / 2.0f), 0)));
        mapF2.put(r0.g(), Integer.valueOf(s9.g.e(Math.round((i10 - sVar.w0()) / 2.0f), 0)));
    }

    @Override // j2.i0
    public /* synthetic */ int H(h2.m mVar, h2.l lVar, int i10) {
        return j2.h0.d(this, mVar, lVar, i10);
    }

    @Override // j2.i0
    public h2.e0 f(androidx.compose.ui.layout.l lVar, h2.b0 b0Var, long j10) {
        float f10 = 0;
        float fM = f3.i.m(s9.g.d(((f3.i) j2.i.a(this, r0.e())).r(), f3.i.m(f10)));
        final androidx.compose.ui.layout.s sVarT = b0Var.T(j10);
        boolean z10 = I1() && !Float.isNaN(fM) && f3.i.l(fM, f3.i.m(f10)) > 0;
        int iB1 = Float.isNaN(fM) ? 0 : lVar.b1(fM);
        final int iMax = z10 ? Math.max(sVarT.E0(), iB1) : sVarT.E0();
        final int iMax2 = z10 ? Math.max(sVarT.w0(), iB1) : sVarT.w0();
        if (z10) {
            h2(iB1, sVarT);
        }
        Map mapI = this.D;
        if (mapI == null) {
            mapI = z8.p0.i();
        }
        return lVar.O(iMax, iMax2, mapI, new l9.l() { // from class: t0.y0
            @Override // l9.l
            public final Object m(Object obj) {
                return z0.g2(iMax, sVarT, iMax2, (androidx.compose.ui.layout.s.a) obj);
            }
        });
    }

    @Override // j2.i0
    public /* synthetic */ int o(h2.m mVar, h2.l lVar, int i10) {
        return j2.h0.a(this, mVar, lVar, i10);
    }

    @Override // j2.i0
    public /* synthetic */ int u(h2.m mVar, h2.l lVar, int i10) {
        return j2.h0.c(this, mVar, lVar, i10);
    }

    @Override // j2.i0
    public /* synthetic */ int y(h2.m mVar, h2.l lVar, int i10) {
        return j2.h0.b(this, mVar, lVar, i10);
    }
}

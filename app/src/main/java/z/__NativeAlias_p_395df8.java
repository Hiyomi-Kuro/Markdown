package z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_p_395df8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h2.d0 f24204a = new r(d.f24073a.f(), k1.e.f13092a.i());

    public static final h2.d0 a(d.m mVar, k1.e.b bVar, x0.o oVar, int i10) {
        h2.d0 d0Var;
        if (x0.y.L()) {
            x0.y.U(1089876336, i10, -1, "androidx.compose.foundation.layout.columnMeasurePolicy (Column.kt:108)");
        }
        if (m9.t.a(mVar, d.f24073a.f()) && m9.t.a(bVar, k1.e.f13092a.i())) {
            oVar.V(-1446569784);
            oVar.K();
            d0Var = f24204a;
        } else {
            oVar.V(-1446515937);
            boolean z10 = ((((i10 & 14) ^ 6) > 4 && oVar.U(mVar)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && oVar.U(bVar)) || (i10 & 48) == 32);
            Object objG = oVar.g();
            if (z10 || objG == x0.o.f22761a.a()) {
                objG = new r(mVar, bVar);
                oVar.L(objG);
            }
            d0Var = (r) objG;
            oVar.K();
        }
        if (x0.y.L()) {
            x0.y.T();
        }
        return d0Var;
    }

    public static final long b(boolean z10, int i10, int i11, int i12, int i13) {
        return !z10 ? f3.c.a(i11, i13, i10, i12) : f3.b.f9985b.a(i11, i13, i10, i12);
    }
}

package z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h2.d0 f24237a = new a1(d.f24073a.e(), k1.e.f13092a.j());

    public static final long a(boolean z10, int i10, int i11, int i12, int i13) {
        return !z10 ? f3.c.a(i10, i12, i11, i13) : f3.b.f9985b.b(i10, i12, i11, i13);
    }

    public static final h2.d0 b(d.e eVar, k1.e.c cVar, x0.o oVar, int i10) {
        h2.d0 d0Var;
        if (x0.y.L()) {
            x0.y.U(-837807694, i10, -1, "androidx.compose.foundation.layout.rowMeasurePolicy (Row.kt:118)");
        }
        if (m9.t.a(eVar, d.f24073a.e()) && m9.t.a(cVar, k1.e.f13092a.j())) {
            oVar.V(-1073795767);
            oVar.K();
            d0Var = f24237a;
        } else {
            oVar.V(-1073744896);
            boolean z10 = ((((i10 & 14) ^ 6) > 4 && oVar.U(eVar)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && oVar.U(cVar)) || (i10 & 48) == 32);
            Object objG = oVar.g();
            if (z10 || objG == x0.o.f22761a.a()) {
                objG = new a1(eVar, cVar);
                oVar.L(objG);
            }
            d0Var = (a1) objG;
            oVar.K();
        }
        if (x0.y.L()) {
            x0.y.T();
        }
        return d0Var;
    }
}

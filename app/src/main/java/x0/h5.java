package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class h5 {
    public static final h1.b0 a() {
        return new h1.b0();
    }

    public static final g2 b(Object obj, z4 z4Var) {
        return i5.a(obj, z4Var);
    }

    public static /* synthetic */ g2 c(Object obj, z4 z4Var, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            z4Var = a5.n();
        }
        return a5.f(obj, z4Var);
    }

    public static final n5 d(Object obj, o oVar, int i10) {
        if (y.L()) {
            y.U(-1058319986, i10, -1, "androidx.compose.runtime.rememberUpdatedState (SnapshotState.kt:335)");
        }
        Object objG = oVar.g();
        if (objG == o.f22761a.a()) {
            objG = c(obj, null, 2, null);
            oVar.L(objG);
        }
        g2 g2Var = (g2) objG;
        g2Var.setValue(obj);
        if (y.L()) {
            y.T();
        }
        return g2Var;
    }
}

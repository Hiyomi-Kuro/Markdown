package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final __NativeAlias_y0_2c7c1a f22531a = new __NativeAlias_y0_2c7c1a();

    public static final __NativeAlias_y0_2c7c1a f() {
        return f22531a;
    }

    public static final void a(Object obj, Object obj2, l9.l lVar, o oVar, int i10) {
        if (y.L()) {
            y.U(1429097729, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:190)");
        }
        boolean zU = oVar.U(obj) | oVar.U(obj2);
        Object objG = oVar.g();
        if (zU || objG == o.f22761a.a()) {
            objG = new w0(lVar);
            oVar.L(objG);
        }
        if (y.L()) {
            y.T();
        }
    }

    public static final void b(Object obj, l9.l lVar, o oVar, int i10) {
        if (y.L()) {
            y.U(-1371986847, i10, -1, "androidx.compose.runtime.DisposableEffect (Effects.kt:153)");
        }
        boolean zU = oVar.U(obj);
        Object objG = oVar.g();
        if (zU || objG == o.f22761a.a()) {
            objG = new w0(lVar);
            oVar.L(objG);
        }
        if (y.L()) {
            y.T();
        }
    }

    public static final void c(Object obj, Object obj2, l9.p pVar, o oVar, int i10) {
        if (y.L()) {
            y.U(590241125, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:360)");
        }
        c9.i iVarD = oVar.D();
        boolean zU = oVar.U(obj) | oVar.U(obj2);
        Object objG = oVar.g();
        if (zU || objG == o.f22761a.a()) {
            objG = new p1(iVarD, pVar);
            oVar.L(objG);
        }
        if (y.L()) {
            y.T();
        }
    }

    public static final void d(Object obj, l9.p pVar, o oVar, int i10) {
        if (y.L()) {
            y.U(1179185413, i10, -1, "androidx.compose.runtime.LaunchedEffect (Effects.kt:341)");
        }
        c9.i iVarD = oVar.D();
        boolean zU = oVar.U(obj);
        Object objG = oVar.g();
        if (zU || objG == o.f22761a.a()) {
            objG = new p1(iVarD, pVar);
            oVar.L(objG);
        }
        if (y.L()) {
            y.T();
        }
    }

    public static final void e(l9.a aVar, o oVar, int i10) {
        if (y.L()) {
            y.U(-1288466761, i10, -1, "androidx.compose.runtime.SideEffect (Effects.kt:51)");
        }
        oVar.y(aVar);
        if (y.L()) {
            y.T();
        }
    }

    public static final oc.j0 g(c9.i iVar, o oVar) {
        if (iVar.c(oc.q1.f15017k) == null) {
            return new c4(oVar.D(), iVar);
        }
        oc.y yVarB = oc.v1.b(null, 1, null);
        yVarB.a(new IllegalArgumentException("CoroutineContext supplied to rememberCoroutineScope may not include a parent job"));
        return oc.k0.a(yVarB);
    }
}

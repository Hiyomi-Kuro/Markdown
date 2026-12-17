package c;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import kotlin.KotlinVersion;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f6930a = Color.argb(230, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE, KotlinVersion.MAX_COMPONENT_VALUE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f6931b = Color.argb(Uuid.SIZE_BITS, 27, 27, 27);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static d0 f6932c;

    public static final void a(__NativeAlias_j_84a516 jVar, o0 o0Var, o0 o0Var2) {
        m9.t.e(jVar, "<this>");
        m9.t.e(o0Var, "statusBarStyle");
        m9.t.e(o0Var2, "navigationBarStyle");
        View decorView = jVar.getWindow().getDecorView();
        m9.t.d(decorView, "window.decorView");
        l9.l lVarB = o0Var.b();
        Resources resources = decorView.getResources();
        m9.t.d(resources, "view.resources");
        boolean zBooleanValue = ((Boolean) lVarB.m(resources)).booleanValue();
        l9.l lVarB2 = o0Var2.b();
        Resources resources2 = decorView.getResources();
        m9.t.d(resources2, "view.resources");
        boolean zBooleanValue2 = ((Boolean) lVarB2.m(resources2)).booleanValue();
        d0 tVar = f6932c;
        if (tVar == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                tVar = new b0();
            } else if (i10 >= 29) {
                tVar = new a0();
            } else if (i10 >= 28) {
                tVar = new x();
            } else if (i10 >= 26) {
                tVar = new v();
            } else if (i10 >= 23) {
                tVar = new u();
            } else {
                tVar = new t();
                f6932c = tVar;
            }
        }
        d0 d0Var = tVar;
        Window window = jVar.getWindow();
        m9.t.d(window, "window");
        d0Var.a(o0Var, o0Var2, window, decorView, zBooleanValue, zBooleanValue2);
        Window window2 = jVar.getWindow();
        m9.t.d(window2, "window");
        d0Var.b(window2);
    }

    public static /* synthetic */ void b(__NativeAlias_j_84a516 jVar, o0 o0Var, o0 o0Var2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            o0Var = o0.a.b(o0.f6920e, 0, 0, null, 4, null);
        }
        if ((i10 & 2) != 0) {
            o0Var2 = o0.a.b(o0.f6920e, f6930a, f6931b, null, 4, null);
        }
        a(jVar, o0Var, o0Var2);
    }
}

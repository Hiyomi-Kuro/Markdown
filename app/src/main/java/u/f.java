package u;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f19781a = r1.p1.d(4284900966L);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z.p0 f19782b = androidx.compose.foundation.layout.g.g(0.0f, 0.0f, 3, null);

    public static final i1 b(x0.g0 g0Var) {
        Context context = (Context) g0Var.a(androidx.compose.ui.platform.r0.g());
        f3.e eVar = (f3.e) g0Var.a(androidx.compose.ui.platform.c2.e());
        e1 e1Var = (e1) g0Var.a(__NativeAlias_g1_51e698.c());
        if (e1Var == null) {
            return null;
        }
        return new e(context, eVar, e1Var.b(), e1Var.a(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float c(int i10) {
        return c2.f.d(i10, c2.f.f7005a.a()) ? 4.0f : 1.0f;
    }
}

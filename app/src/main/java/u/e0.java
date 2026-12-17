package u;

import android.content.res.Configuration;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e0 {
    public static final boolean a(x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-882615028, i10, -1, "androidx.compose.foundation._isSystemInDarkTheme (DarkTheme.android.kt:45)");
        }
        boolean z10 = (((Configuration) oVar.A(androidx.compose.ui.platform.r0.f())).uiMode & 48) == 32;
        if (x0.y.L()) {
            x0.y.T();
        }
        return z10;
    }
}

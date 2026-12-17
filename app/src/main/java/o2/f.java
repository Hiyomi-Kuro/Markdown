package o2;

import android.content.res.Resources;
import androidx.compose.ui.platform.r0;
import x0.o;
import x0.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final String a(int i10, o oVar, int i11) {
        if (y.L()) {
            y.U(1223887937, i11, -1, "androidx.compose.ui.res.stringResource (StringResources.android.kt:33)");
        }
        String string = ((Resources) oVar.A(r0.j())).getString(i10);
        if (y.L()) {
            y.T();
        }
        return string;
    }
}

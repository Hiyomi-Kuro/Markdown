package r1;

import android.graphics.ColorFilter;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {
    public static final ColorFilter a(long j10, int i10) {
        return Build.VERSION.SDK_INT >= 29 ? b1.f17127a.a(j10, i10) : new PorterDuffColorFilter(p1.i(j10), androidx.compose.ui.graphics.a.b(i10));
    }

    public static final ColorFilter b(androidx.compose.ui.graphics.d dVar) {
        return dVar.a();
    }
}

package y2;

import android.os.Build;
import android.view.inputmethod.InputConnection;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l0 {
    public static final a0 a(InputConnection inputConnection, l9.l lVar) {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 34) {
            return new k0(inputConnection, lVar);
        }
        if (i10 >= 25) {
            return new h0(inputConnection, lVar);
        }
        return i10 >= 24 ? new f0(inputConnection, lVar) : new b0(inputConnection, lVar);
    }
}

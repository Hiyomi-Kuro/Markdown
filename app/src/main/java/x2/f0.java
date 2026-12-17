package x2;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f0 {
    public static final b0 a() {
        return Build.VERSION.SDK_INT >= 28 ? new d0() : new e0();
    }

    public static final String b(String str, s sVar) {
        int iL = sVar.l() / 100;
        if (iL >= 0 && iL < 2) {
            return str + "-thin";
        }
        if (2 <= iL && iL < 4) {
            return str + "-light";
        }
        if (iL == 4) {
            return str;
        }
        if (iL == 5) {
            return str + "-medium";
        }
        if ((6 <= iL && iL < 8) || 8 > iL || iL >= 11) {
            return str;
        }
        return str + "-black";
    }
}

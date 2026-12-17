package x2;

import android.content.Context;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f23087a = new t();

    private t() {
    }

    public final int a(Context context) {
        if (Build.VERSION.SDK_INT >= 31) {
            return u.f23088a.a(context);
        }
        return 0;
    }
}

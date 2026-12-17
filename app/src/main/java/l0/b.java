package l0;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final boolean f13550a;

    static {
        f13550a = Build.VERSION.SDK_INT >= 34;
    }

    public static final boolean a() {
        return f13550a;
    }
}

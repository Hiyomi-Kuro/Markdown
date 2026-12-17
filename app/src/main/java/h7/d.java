package h7;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static PackageInfo a(PackageManager packageManager, String str) throws PackageManager.NameNotFoundException {
        return b(packageManager, str, 0L);
    }

    public static PackageInfo b(PackageManager packageManager, String str, long j10) throws PackageManager.NameNotFoundException {
        return Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(j10)) : c(packageManager, str, (int) j10);
    }

    private static PackageInfo c(PackageManager packageManager, String str, long j10) throws PackageManager.NameNotFoundException {
        return packageManager.getPackageInfo(str, (int) j10);
    }
}

package h7;

import android.content.Context;
import android.content.pm.PackageInfo;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static String[] a(Context context) {
        try {
            PackageInfo packageInfoB = d.b(context.getPackageManager(), context.getPackageName(), 4096L);
            if (packageInfoB != null) {
                return packageInfoB.requestedPermissions;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String[] b(Context context, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        String[] strArrA = a(context);
        if (strArrA == null || strArrA.length <= 0) {
            return strArr;
        }
        ArrayList arrayList2 = new ArrayList(Arrays.asList(strArrA));
        for (String str : strArr) {
            if (!arrayList2.contains(str)) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    public static boolean c(Context context, String str) {
        String[] strArrA = a(context);
        return strArrA != null && strArrA.length > 0 && new ArrayList(Arrays.asList(strArrA)).contains(str);
    }

    public static boolean d(Context context, String[] strArr) {
        for (String str : strArr) {
            if (!c(context, str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean e(Context context, String[] strArr) {
        for (String str : strArr) {
            if (r3.a.a(context, str) != 0) {
                return false;
            }
        }
        return true;
    }
}

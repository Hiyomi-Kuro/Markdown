package s3;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile m0 f18165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile List f18166b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a {
        static String a(List list) {
            Iterator it = list.iterator();
            int rank = -1;
            String id2 = null;
            while (it.hasNext()) {
                ShortcutInfo shortcutInfo = (ShortcutInfo) it.next();
                if (shortcutInfo.getRank() > rank) {
                    id2 = shortcutInfo.getId();
                    rank = shortcutInfo.getRank();
                }
            }
            return id2;
        }
    }

    static boolean a(Context context, s sVar) {
        Bitmap bitmapDecodeStream;
        IconCompat iconCompat = sVar.f18142i;
        if (iconCompat == null) {
            return false;
        }
        int i10 = iconCompat.f3844a;
        if (i10 != 6 && i10 != 4) {
            return true;
        }
        InputStream inputStreamI = iconCompat.i(context);
        if (inputStreamI == null || (bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamI)) == null) {
            return false;
        }
        sVar.f18142i = i10 == 6 ? IconCompat.b(bitmapDecodeStream) : IconCompat.c(bitmapDecodeStream);
        return true;
    }

    public static List b(Context context) {
        if (Build.VERSION.SDK_INT < 25) {
            try {
                return f(context).b();
            } catch (Exception unused) {
                return new ArrayList();
            }
        }
        List dynamicShortcuts = o0.a(context.getSystemService(n0.a())).getDynamicShortcuts();
        ArrayList arrayList = new ArrayList(dynamicShortcuts.size());
        Iterator it = dynamicShortcuts.iterator();
        while (it.hasNext()) {
            arrayList.add(new s.b(context, u0.a(it.next())).a());
        }
        return arrayList;
    }

    public static int c(Context context) {
        e4.h.g(context);
        if (Build.VERSION.SDK_INT >= 25) {
            return o0.a(context.getSystemService(n0.a())).getMaxShortcutCountPerActivity();
        }
        return 5;
    }

    private static String d(List list) {
        Iterator it = list.iterator();
        int iF = -1;
        String strB = null;
        while (it.hasNext()) {
            s sVar = (s) it.next();
            if (sVar.f() > iF) {
                strB = sVar.b();
                iF = sVar.f();
            }
        }
        return strB;
    }

    private static List e(Context context) {
        Bundle bundle;
        String string;
        if (f18166b == null) {
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("androidx.core.content.pm.SHORTCUT_LISTENER");
            intent.setPackage(context.getPackageName());
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, Uuid.SIZE_BITS).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null && (bundle = activityInfo.metaData) != null && (string = bundle.getString("androidx.core.content.pm.shortcut_listener_impl")) != null) {
                    try {
                        androidx.appcompat.app.g0.a(Class.forName(string, false, x0.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context));
                        arrayList.add(null);
                    } catch (Exception unused) {
                    }
                }
            }
            if (f18166b == null) {
                f18166b = arrayList;
            }
        }
        return f18166b;
    }

    private static m0 f(Context context) {
        if (f18165a == null) {
            if (Build.VERSION.SDK_INT >= 23) {
                try {
                    f18165a = (m0) Class.forName("androidx.sharetarget.ShortcutInfoCompatSaverImpl", false, x0.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context);
                } catch (Exception unused) {
                }
            }
            if (f18165a == null) {
                f18165a = new m0.a();
            }
        }
        return f18165a;
    }

    public static boolean g(Context context, s sVar) {
        e4.h.g(context);
        e4.h.g(sVar);
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 32 && sVar.g(1)) {
            Iterator it = e(context).iterator();
            if (!it.hasNext()) {
                return true;
            }
            androidx.appcompat.app.g0.a(it.next());
            Collections.singletonList(sVar);
            throw null;
        }
        int iC = c(context);
        if (iC == 0) {
            return false;
        }
        if (i10 <= 29) {
            a(context, sVar);
        }
        if (i10 >= 30) {
            o0.a(context.getSystemService(n0.a())).pushDynamicShortcut(sVar.h());
        } else if (i10 >= 25) {
            ShortcutManager shortcutManagerA = o0.a(context.getSystemService(n0.a()));
            if (shortcutManagerA.isRateLimitingActive()) {
                return false;
            }
            List dynamicShortcuts = shortcutManagerA.getDynamicShortcuts();
            if (dynamicShortcuts.size() >= iC) {
                shortcutManagerA.removeDynamicShortcuts(Arrays.asList(a.a(dynamicShortcuts)));
            }
            shortcutManagerA.addDynamicShortcuts(Arrays.asList(sVar.h()));
        }
        m0 m0VarF = f(context);
        try {
            List listB = m0VarF.b();
            if (listB.size() >= iC) {
                m0VarF.c(Arrays.asList(d(listB)));
            }
            m0VarF.a(Arrays.asList(sVar));
            Iterator it2 = e(context).iterator();
            if (!it2.hasNext()) {
                i(context, sVar.b());
                return true;
            }
            androidx.appcompat.app.g0.a(it2.next());
            Collections.singletonList(sVar);
            throw null;
        } catch (Exception unused) {
            Iterator it3 = e(context).iterator();
            if (!it3.hasNext()) {
                i(context, sVar.b());
                return false;
            }
            androidx.appcompat.app.g0.a(it3.next());
            Collections.singletonList(sVar);
            throw null;
        } catch (Throwable th) {
            Iterator it4 = e(context).iterator();
            if (!it4.hasNext()) {
                i(context, sVar.b());
                throw th;
            }
            androidx.appcompat.app.g0.a(it4.next());
            Collections.singletonList(sVar);
            throw null;
        }
    }

    public static void h(Context context, List list) {
        if (Build.VERSION.SDK_INT >= 25) {
            o0.a(context.getSystemService(n0.a())).removeDynamicShortcuts(list);
        }
        f(context).c(list);
        Iterator it = e(context).iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.g0.a(it.next());
            throw null;
        }
    }

    public static void i(Context context, String str) {
        e4.h.g(context);
        e4.h.g(str);
        if (Build.VERSION.SDK_INT >= 25) {
            o0.a(context.getSystemService(n0.a())).reportShortcutUsed(str);
        }
        Iterator it = e(context).iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.g0.a(it.next());
            Collections.singletonList(str);
            throw null;
        }
    }
}

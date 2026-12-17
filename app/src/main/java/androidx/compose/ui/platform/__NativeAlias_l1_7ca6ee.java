package androidx.compose.ui.platform;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
interface __NativeAlias_l1_7ca6ee {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f2969a = a.f2970a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f2970a = new a();

        private a() {
        }

        public final __NativeAlias_l1_7ca6ee a() {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 30) {
                return __NativeAlias_q1_7ca6ee.f3034b;
            }
            if (i10 >= 29) {
                return __NativeAlias_p1_7ca6ee.f3023b;
            }
            if (i10 >= 28) {
                return o1.f3016b;
            }
            return i10 >= 24 ? __NativeAlias_n1_7ca6ee.f2998b : __NativeAlias_m1_7ca6ee.f2993b;
        }
    }

    Rect a(Activity activity);
}

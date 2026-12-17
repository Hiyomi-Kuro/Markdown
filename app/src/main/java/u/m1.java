package u;

import android.os.Build;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f19831a = a.f19832a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f19832a = new a();

        private a() {
        }

        public final m1 a() {
            if (z0.d(0, 1, null)) {
                return Build.VERSION.SDK_INT == 28 ? n1.f19835b : __NativeAlias_o1_51e698.f19841b;
            }
            throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
    }

    boolean a();

    l1 b(View view, boolean z10, long j10, float f10, float f11, boolean z11, f3.e eVar, float f12);
}

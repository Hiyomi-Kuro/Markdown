package k1;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Handler f13091a = new Handler(Looper.getMainLooper());

    public static final long b() {
        return System.currentTimeMillis();
    }

    public static final Object c(long j10, final l9.a aVar) {
        Runnable runnable = new Runnable() { // from class: k1.b
            @Override // java.lang.Runnable
            public final void run() {
                c.d(aVar);
            }
        };
        f13091a.postDelayed(runnable, j10);
        return runnable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(l9.a aVar) {
        aVar.b();
    }

    public static final void e(Object obj) {
        if ((obj instanceof Runnable ? (Runnable) obj : null) == null) {
            return;
        }
        f13091a.removeCallbacks((Runnable) obj);
    }
}

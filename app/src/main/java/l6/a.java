package l6;

import android.os.Handler;
import android.os.Looper;
import k6.r;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f13823a = z3.f.a(Looper.getMainLooper());

    @Override // k6.r
    public void a(long j10, Runnable runnable) {
        this.f13823a.postDelayed(runnable, j10);
    }

    @Override // k6.r
    public void b(Runnable runnable) {
        this.f13823a.removeCallbacks(runnable);
    }
}

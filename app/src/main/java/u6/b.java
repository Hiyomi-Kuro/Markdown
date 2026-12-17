package u6;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import t6.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b implements u6.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f20289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f20290b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f20291c = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Executor {
        a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            b.this.d(runnable);
        }
    }

    public b(Executor executor) {
        this.f20289a = new k(executor);
    }

    @Override // u6.a
    public Executor a() {
        return this.f20291c;
    }

    @Override // u6.a
    public void b(Runnable runnable) {
        this.f20289a.execute(runnable);
    }

    @Override // u6.a
    public k c() {
        return this.f20289a;
    }

    public void d(Runnable runnable) {
        this.f20290b.post(runnable);
    }
}

package z3;

import android.os.CancellationSignal;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f24281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f24282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object f24283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f24284d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {
        void onCancel();
    }

    private void c() {
        while (this.f24284d) {
            try {
                wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public void a() {
        synchronized (this) {
            try {
                if (this.f24281a) {
                    return;
                }
                this.f24281a = true;
                this.f24284d = true;
                a aVar = this.f24282b;
                Object obj = this.f24283c;
                if (aVar != null) {
                    try {
                        aVar.onCancel();
                    } catch (Throwable th) {
                        synchronized (this) {
                            this.f24284d = false;
                            notifyAll();
                            throw th;
                        }
                    }
                }
                if (obj != null) {
                    ((CancellationSignal) obj).cancel();
                }
                synchronized (this) {
                    this.f24284d = false;
                    notifyAll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void b(a aVar) {
        synchronized (this) {
            try {
                c();
                if (this.f24282b == aVar) {
                    return;
                }
                this.f24282b = aVar;
                if (this.f24281a && aVar != null) {
                    aVar.onCancel();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

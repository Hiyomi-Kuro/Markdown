package t6;

import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class l implements Runnable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private l6.j f19391p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f19392q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private WorkerParameters.a f19393r;

    public l(l6.j jVar, String str, WorkerParameters.a aVar) {
        this.f19391p = jVar;
        this.f19392q = str;
        this.f19393r = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
        this.f19391p.o().k(this.f19392q, this.f19393r);

        } catch (Throwable failure) {
            throw y8.y.nativeRethrow(failure);
        }
    }
}

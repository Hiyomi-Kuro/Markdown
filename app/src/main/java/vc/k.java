package vc;

import oc.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends h {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Runnable f20937r;

    public k(Runnable runnable, long j10, i iVar) {
        super(j10, iVar);
        this.f20937r = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f20937r.run();
        } finally {
            this.f20935q.a();
        }
    }

    public String toString() {
        return "Task[" + n0.a(this.f20937r) + '@' + n0.b(this.f20937r) + ", " + this.f20934p + ", " + this.f20935q + ']';
    }
}

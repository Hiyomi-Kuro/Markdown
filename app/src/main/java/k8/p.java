package k8;

import android.os.IBinder;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class p extends j {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ IBinder f13353q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ __NativeAlias_s_a312ea f13354r;

    p(__NativeAlias_s_a312ea sVar, IBinder iBinder) {
        this.f13354r = sVar;
        this.f13353q = iBinder;
    }

    @Override // k8.j
    public final void a() {
        t.k(this.f13354r.f13356a, e.r(this.f13353q));
        t.n(this.f13354r.f13356a);
        t.j(this.f13354r.f13356a, false);
        Iterator it = t.g(this.f13354r.f13356a).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        t.g(this.f13354r.f13356a).clear();
    }
}

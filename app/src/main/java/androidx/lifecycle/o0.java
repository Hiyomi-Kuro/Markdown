package androidx.lifecycle;

import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f5014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f5015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f5016c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final q f5017p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final l.a f5018q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f5019r;

        public a(q qVar, l.a aVar) {
            m9.t.e(qVar, "registry");
            m9.t.e(aVar, "event");
            this.f5017p = qVar;
            this.f5018q = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f5019r) {
                return;
            }
            this.f5017p.h(this.f5018q);
            this.f5019r = true;
        }
    }

    public o0(p pVar) {
        m9.t.e(pVar, "provider");
        this.f5014a = new q(pVar);
        this.f5015b = new Handler();
    }

    private final void f(l.a aVar) {
        a aVar2 = this.f5016c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.f5014a, aVar);
        this.f5016c = aVar3;
        Handler handler = this.f5015b;
        m9.t.b(aVar3);
        handler.postAtFrontOfQueue(aVar3);
    }

    public l a() {
        return this.f5014a;
    }

    public void b() {
        f(l.a.ON_START);
    }

    public void c() {
        f(l.a.ON_CREATE);
    }

    public void d() {
        f(l.a.ON_STOP);
        f(l.a.ON_DESTROY);
    }

    public void e() {
        f(l.a.ON_START);
    }
}

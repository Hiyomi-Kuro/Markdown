package androidx.lifecycle;

import java.util.Map;
import l.c;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    static final Object f5053k = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Object f5054a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private m.b f5055b = new m.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f5056c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f5057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f5058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    volatile Object f5059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f5060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f5061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Runnable f5063j;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            synchronized (v.this.f5054a) {
                obj = v.this.f5059f;
                v.this.f5059f = v.f5053k;
            }
            v.this.j(obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class b extends ObserverWrapper {
        b(y yVar) {
            super(yVar);
        }

        @Override // androidx.lifecycle.v.ObserverWrapper
        boolean c() {
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private abstract class ObserverWrapper {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final y f5066a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f5067b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f5068c = -1;

        ObserverWrapper(y yVar) {
            this.f5066a = yVar;
        }

        void a(boolean z10) {
            if (z10 == this.f5067b) {
                return;
            }
            this.f5067b = z10;
            v.this.b(z10 ? 1 : -1);
            if (this.f5067b) {
                v.this.d(this);
            }
        }

        void b() {
        }

        abstract boolean c();
    }

    public v() {
        Object obj = f5053k;
        this.f5059f = obj;
        this.f5063j = new a();
        this.f5058e = obj;
        this.f5060g = -1;
    }

    static void a(String str) {
        if (c.g().b()) {
            return;
        }
        throw new IllegalStateException("Cannot invoke " + str + " on a background thread");
    }

    private void c(ObserverWrapper cVar) {
        if (cVar.f5067b) {
            if (!cVar.c()) {
                cVar.a(false);
                return;
            }
            int i10 = cVar.f5068c;
            int i11 = this.f5060g;
            if (i10 >= i11) {
                return;
            }
            cVar.f5068c = i11;
            cVar.f5066a.a(this.f5058e);
        }
    }

    void b(int i10) {
        int i11 = this.f5056c;
        this.f5056c = i10 + i11;
        if (this.f5057d) {
            return;
        }
        this.f5057d = true;
        while (true) {
            try {
                int i12 = this.f5056c;
                if (i11 == i12) {
                    this.f5057d = false;
                    return;
                }
                boolean z10 = i11 == 0 && i12 > 0;
                boolean z11 = i11 > 0 && i12 == 0;
                if (z10) {
                    f();
                } else if (z11) {
                    g();
                }
                i11 = i12;
            } catch (Throwable th) {
                this.f5057d = false;
                throw th;
            }
        }
    }

    void d(ObserverWrapper cVar) {
        if (this.f5061h) {
            this.f5062i = true;
            return;
        }
        this.f5061h = true;
        do {
            this.f5062i = false;
            if (cVar != null) {
                c(cVar);
                cVar = null;
            } else {
                m.b.d dVarJ = this.f5055b.j();
                while (dVarJ.hasNext()) {
                    c((ObserverWrapper) ((Map.Entry) dVarJ.next()).getValue());
                    if (this.f5062i) {
                        break;
                    }
                }
            }
        } while (this.f5062i);
        this.f5061h = false;
    }

    public void e(y yVar) {
        a("observeForever");
        b bVar = new b(yVar);
        if (((ObserverWrapper) this.f5055b.p(yVar, bVar)) != null) {
            return;
        }
        bVar.a(true);
    }

    protected void f() {
    }

    protected void g() {
    }

    protected void h(Object obj) {
        boolean z10;
        synchronized (this.f5054a) {
            z10 = this.f5059f == f5053k;
            this.f5059f = obj;
        }
        if (z10) {
            c.g().c(this.f5063j);
        }
    }

    public void i(y yVar) {
        a("removeObserver");
        ObserverWrapper cVar = (ObserverWrapper) this.f5055b.r(yVar);
        if (cVar == null) {
            return;
        }
        cVar.b();
        cVar.a(false);
    }

    protected void j(Object obj) {
        a("setValue");
        this.f5060g++;
        this.f5058e = obj;
        d(null);
    }
}

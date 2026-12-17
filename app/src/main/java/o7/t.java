package o7;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class t extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f14920a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q f14921b = new q();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f14922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f14923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f14924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Exception f14925f;

    t() {
    }

    private final void o() {
        l7.b.c(this.f14922c, "Task is not yet complete");
    }

    private final void p() {
        if (this.f14923d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void q() {
        if (this.f14922c) {
            throw a.a(this);
        }
    }

    private final void r() {
        synchronized (this.f14920a) {
            try {
                if (this.f14922c) {
                    this.f14921b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o7.f
    public final f a(b bVar) {
        this.f14921b.a(new k(h.f14899a, bVar));
        r();
        return this;
    }

    @Override // o7.f
    public final f b(c cVar) {
        i(h.f14899a, cVar);
        return this;
    }

    @Override // o7.f
    public final f c(d dVar) {
        j(h.f14899a, dVar);
        return this;
    }

    @Override // o7.f
    public final Exception d() {
        Exception exc;
        synchronized (this.f14920a) {
            exc = this.f14925f;
        }
        return exc;
    }

    @Override // o7.f
    public final Object e() {
        Object obj;
        synchronized (this.f14920a) {
            try {
                o();
                p();
                Exception exc = this.f14925f;
                if (exc != null) {
                    throw new e(exc);
                }
                obj = this.f14924e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // o7.f
    public final boolean f() {
        return this.f14923d;
    }

    @Override // o7.f
    public final boolean g() {
        boolean z10;
        synchronized (this.f14920a) {
            z10 = this.f14922c;
        }
        return z10;
    }

    @Override // o7.f
    public final boolean h() {
        boolean z10;
        synchronized (this.f14920a) {
            try {
                z10 = false;
                if (this.f14922c && !this.f14923d && this.f14925f == null) {
                    z10 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    public final f i(Executor executor, c cVar) {
        this.f14921b.a(new m(executor, cVar));
        r();
        return this;
    }

    public final f j(Executor executor, d dVar) {
        this.f14921b.a(new o(executor, dVar));
        r();
        return this;
    }

    public final void k(Exception exc) {
        l7.b.b(exc, "Exception must not be null");
        synchronized (this.f14920a) {
            q();
            this.f14922c = true;
            this.f14925f = exc;
        }
        this.f14921b.b(this);
    }

    public final void l(Object obj) {
        synchronized (this.f14920a) {
            q();
            this.f14922c = true;
            this.f14924e = obj;
        }
        this.f14921b.b(this);
    }

    public final boolean m(Exception exc) {
        l7.b.b(exc, "Exception must not be null");
        synchronized (this.f14920a) {
            try {
                if (this.f14922c) {
                    return false;
                }
                this.f14922c = true;
                this.f14925f = exc;
                this.f14921b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean n(Object obj) {
        synchronized (this.f14920a) {
            try {
                if (this.f14922c) {
                    return false;
                }
                this.f14922c = true;
                this.f14924e = obj;
                this.f14921b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

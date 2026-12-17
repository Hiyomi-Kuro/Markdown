package l;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class c extends e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile c f13534c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Executor f13535d = new Executor() { // from class: l.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().c(runnable);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Executor f13536e = new Executor() { // from class: l.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().a(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private e f13537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f13538b;

    private c() {
        d dVar = new d();
        this.f13538b = dVar;
        this.f13537a = dVar;
    }

    public static Executor f() {
        return f13536e;
    }

    public static c g() {
        if (f13534c != null) {
            return f13534c;
        }
        synchronized (c.class) {
            try {
                if (f13534c == null) {
                    f13534c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f13534c;
    }

    @Override // l.e
    public void a(Runnable runnable) {
        this.f13537a.a(runnable);
    }

    @Override // l.e
    public boolean b() {
        return this.f13537a.b();
    }

    @Override // l.e
    public void c(Runnable runnable) {
        this.f13537a.c(runnable);
    }
}

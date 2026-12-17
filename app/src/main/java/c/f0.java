package c;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f6837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.a f6838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f6839c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6840d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6841e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f6842f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f6843g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Runnable f6844h;

    public f0(Executor executor, l9.a aVar) {
        m9.t.e(executor, "executor");
        m9.t.e(aVar, "reportFullyDrawn");
        this.f6837a = executor;
        this.f6838b = aVar;
        this.f6839c = new Object();
        this.f6843g = new ArrayList();
        this.f6844h = new Runnable() { // from class: c.e0
            @Override // java.lang.Runnable
            public final void run() {
                f0.d(f0.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(f0 f0Var) {
        synchronized (f0Var.f6839c) {
            try {
                f0Var.f6841e = false;
                if (f0Var.f6840d == 0 && !f0Var.f6842f) {
                    f0Var.f6838b.b();
                    f0Var.b();
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f6839c) {
            try {
                this.f6842f = true;
                Iterator it = this.f6843g.iterator();
                while (it.hasNext()) {
                    ((l9.a) it.next()).b();
                }
                this.f6843g.clear();
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z10;
        synchronized (this.f6839c) {
            z10 = this.f6842f;
        }
        return z10;
    }
}

package androidx.work;

import android.content.Context;
import androidx.work.impl.utils.futures.c;
import java.util.UUID;
import java.util.concurrent.Executor;
import k6.w;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ListenableWorker {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Context f5781p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private WorkerParameters f5782q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile boolean f5783r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f5784s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f5785t;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class a {

        /* JADX INFO: renamed from: androidx.work.ListenableWorker$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0090a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.work.b f5786a;

            public C0090a() {
                this(androidx.work.b.f5829c);
            }

            public androidx.work.b e() {
                return this.f5786a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || C0090a.class != obj.getClass()) {
                    return false;
                }
                return this.f5786a.equals(((C0090a) obj).f5786a);
            }

            public int hashCode() {
                return (C0090a.class.getName().hashCode() * 31) + this.f5786a.hashCode();
            }

            public String toString() {
                return "Failure {mOutputData=" + this.f5786a + '}';
            }

            public C0090a(androidx.work.b bVar) {
                this.f5786a = bVar;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class b extends a {
            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return obj != null && b.class == obj.getClass();
            }

            public int hashCode() {
                return b.class.getName().hashCode();
            }

            public String toString() {
                return "Retry";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final androidx.work.b f5787a;

            public c() {
                this(androidx.work.b.f5829c);
            }

            public androidx.work.b e() {
                return this.f5787a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj == null || c.class != obj.getClass()) {
                    return false;
                }
                return this.f5787a.equals(((c) obj).f5787a);
            }

            public int hashCode() {
                return (c.class.getName().hashCode() * 31) + this.f5787a.hashCode();
            }

            public String toString() {
                return "Success {mOutputData=" + this.f5787a + '}';
            }

            public c(androidx.work.b bVar) {
                this.f5787a = bVar;
            }
        }

        a() {
        }

        public static a a() {
            return new C0090a();
        }

        public static a b() {
            return new b();
        }

        public static a c() {
            return new c();
        }

        public static a d(androidx.work.b bVar) {
            return new c(bVar);
        }
    }

    public ListenableWorker(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            throw new IllegalArgumentException("Application Context is null");
        }
        if (workerParameters == null) {
            throw new IllegalArgumentException("WorkerParameters is null");
        }
        this.f5781p = context;
        this.f5782q = workerParameters;
    }

    public final Context a() {
        return this.f5781p;
    }

    public Executor c() {
        return this.f5782q.a();
    }

    public m8.a d() {
        c cVarT = c.t();
        cVarT.q(new IllegalStateException("Expedited WorkRequests require a ListenableWorker to provide an implementation for `getForegroundInfoAsync()`"));
        return cVarT;
    }

    public final UUID f() {
        return this.f5782q.c();
    }

    public final b g() {
        return this.f5782q.d();
    }

    public u6.a h() {
        return this.f5782q.f();
    }

    public w i() {
        return this.f5782q.g();
    }

    public boolean j() {
        return this.f5785t;
    }

    public final boolean k() {
        return this.f5783r;
    }

    public final boolean l() {
        return this.f5784s;
    }

    public void m() {
    }

    public void n(boolean z10) {
        this.f5785t = z10;
    }

    public final void o() {
        this.f5784s = true;
    }

    public abstract m8.a p();

    public final void q() {
        this.f5783r = true;
        m();
    }
}

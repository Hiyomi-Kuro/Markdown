package t8;

import android.content.Context;
import androidx.lifecycle.q0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import androidx.lifecycle.w0;
import c.__NativeAlias_j_84a516;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements v8.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final w0 f19441p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Context f19442q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile p8.b f19443r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f19444s = new Object();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements t0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f19445a;

        a(Context context) {
            this.f19445a = context;
        }

        @Override // androidx.lifecycle.t0.c
        public /* synthetic */ q0 a(Class cls) {
            return u0.a(this, cls);
        }

        @Override // androidx.lifecycle.t0.c
        public q0 b(Class cls, s5.a aVar) {
            f fVar = new f(aVar);
            return new c(((InterfaceC0354b) o8.b.a(this.f19445a, InterfaceC0354b.class)).c().a(fVar).build(), fVar);
        }

        @Override // androidx.lifecycle.t0.c
        public /* synthetic */ q0 c(t9.c cVar, s5.a aVar) {
            return u0.c(this, cVar, aVar);
        }
    }

    /* JADX INFO: renamed from: t8.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface InterfaceC0354b {
        r8.b c();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends q0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final p8.b f19447b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f f19448c;

        c(p8.b bVar, f fVar) {
            this.f19447b = bVar;
            this.f19448c = fVar;
        }

        @Override // androidx.lifecycle.q0
        protected void e() {
            super.e();
            ((s8.e) ((d) n8.a.a(this.f19447b, d.class)).a()).a();
        }

        p8.b f() {
            return this.f19447b;
        }

        f g() {
            return this.f19448c;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface d {
        o8.a a();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static abstract class e {
        static o8.a a() {
            return new s8.e();
        }
    }

    b(__NativeAlias_j_84a516 jVar) {
        this.f19441p = jVar;
        this.f19442q = jVar;
    }

    private p8.b a() {
        return ((c) e(this.f19441p, this.f19442q).a(c.class)).f();
    }

    private t0 e(w0 w0Var, Context context) {
        return new t0(w0Var, new a(context));
    }

    @Override // v8.b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p8.b d() {
        if (this.f19443r == null) {
            synchronized (this.f19444s) {
                try {
                    if (this.f19443r == null) {
                        this.f19443r = a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f19443r;
    }

    public f c() {
        return ((c) e(this.f19441p, this.f19442q).a(c.class)).g();
    }
}

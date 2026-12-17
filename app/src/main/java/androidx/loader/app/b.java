package androidx.loader.app;

import androidx.appcompat.app.g0;
import androidx.lifecycle.p;
import androidx.lifecycle.q0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import androidx.lifecycle.v0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import kotlin.uuid.Uuid;
import p.f1;
import t9.c;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class b extends androidx.loader.app.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f5072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f5073b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends q0 {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final t0.c f5074d = new C0079a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private f1 f5075b = new f1();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f5076c = false;

        /* JADX INFO: renamed from: androidx.loader.app.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class C0079a implements t0.c {
            C0079a() {
            }

            @Override // androidx.lifecycle.t0.c
            public q0 a(Class cls) {
                return new a();
            }

            @Override // androidx.lifecycle.t0.c
            public /* synthetic */ q0 b(Class cls, s5.a aVar) {
                return u0.b(this, cls, aVar);
            }

            @Override // androidx.lifecycle.t0.c
            public /* synthetic */ q0 c(c cVar, s5.a aVar) {
                return u0.c(this, cVar, aVar);
            }
        }

        a() {
        }

        static a g(v0 v0Var) {
            return (a) new t0(v0Var, f5074d).a(a.class);
        }

        @Override // androidx.lifecycle.q0
        protected void e() {
            super.e();
            if (this.f5075b.m() <= 0) {
                this.f5075b.b();
            } else {
                g0.a(this.f5075b.n(0));
                throw null;
            }
        }

        public void f(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f5075b.m() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str);
                sb2.append("    ");
                if (this.f5075b.m() <= 0) {
                    return;
                }
                g0.a(this.f5075b.n(0));
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(this.f5075b.k(0));
                printWriter.print(": ");
                throw null;
            }
        }

        void h() {
            if (this.f5075b.m() <= 0) {
                return;
            }
            g0.a(this.f5075b.n(0));
            throw null;
        }
    }

    b(p pVar, v0 v0Var) {
        this.f5072a = pVar;
        this.f5073b = a.g(v0Var);
    }

    @Override // androidx.loader.app.a
    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f5073b.f(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.a
    public void c() {
        this.f5073b.h();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(Uuid.SIZE_BITS);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        e4.b.a(this.f5072a, sb2);
        sb2.append("}}");
        return sb2.toString();
    }
}

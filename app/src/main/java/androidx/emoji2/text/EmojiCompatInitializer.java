package androidx.emoji2.text;

import android.content.Context;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements e6.a {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements androidx.lifecycle.f {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.l f4205p;

        a(androidx.lifecycle.l lVar) {
            this.f4205p = lVar;
        }

        @Override // androidx.lifecycle.f
        public /* synthetic */ void E(androidx.lifecycle.p pVar) {
            androidx.lifecycle.e.e(this, pVar);
        }

        @Override // androidx.lifecycle.f
        public void f(androidx.lifecycle.p pVar) {
            EmojiCompatInitializer.this.e();
            this.f4205p.c(this);
        }

        @Override // androidx.lifecycle.f
        public /* synthetic */ void g(androidx.lifecycle.p pVar) {
            androidx.lifecycle.e.a(this, pVar);
        }

        @Override // androidx.lifecycle.f
        public /* synthetic */ void l(androidx.lifecycle.p pVar) {
            androidx.lifecycle.e.c(this, pVar);
        }

        @Override // androidx.lifecycle.f
        public /* synthetic */ void t(androidx.lifecycle.p pVar) {
            androidx.lifecycle.e.f(this, pVar);
        }

        @Override // androidx.lifecycle.f
        public /* synthetic */ void v(androidx.lifecycle.p pVar) {
            androidx.lifecycle.e.b(this, pVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b extends f.c {
        protected b(Context context) {
            super(new c(context));
            b(1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c implements f.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f4207a;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        class a extends f.i {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ f.i f4208a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ ThreadPoolExecutor f4209b;

            a(f.i iVar, ThreadPoolExecutor threadPoolExecutor) {
                this.f4208a = iVar;
                this.f4209b = threadPoolExecutor;
            }

            @Override // androidx.emoji2.text.f.i
            public void a(Throwable th) {
                try {
                    this.f4208a.a(th);
                } finally {
                    this.f4209b.shutdown();
                }
            }

            @Override // androidx.emoji2.text.f.i
            public void b(n nVar) {
                try {
                    this.f4208a.b(nVar);
                } finally {
                    this.f4209b.shutdown();
                }
            }
        }

        c(Context context) {
            this.f4207a = context.getApplicationContext();
        }

        @Override // androidx.emoji2.text.f.h
        public void a(final f.i iVar) {
            final ThreadPoolExecutor threadPoolExecutorB = androidx.emoji2.text.c.b("EmojiCompatInitializer");
            threadPoolExecutorB.execute(new Runnable() { // from class: androidx.emoji2.text.g
                @Override // java.lang.Runnable
                public final void run() {
                    c.this.c(iVar, threadPoolExecutorB);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void c(f.i iVar, ThreadPoolExecutor threadPoolExecutor) {
            try {
                k kVarA = androidx.emoji2.text.d.a(this.f4207a);
                if (kVarA == null) {
                    throw new RuntimeException("EmojiCompat font provider not available on this device.");
                }
                kVarA.c(threadPoolExecutor);
                kVarA.a().a(new a(iVar, threadPoolExecutor));
            } catch (Throwable th) {
                iVar.a(th);
                threadPoolExecutor.shutdown();
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                z3.o.a("EmojiCompat.EmojiCompatInitializer.run");
                if (f.k()) {
                    f.c().n();
                }
            } finally {
                z3.o.b();
            }
        }
    }

    @Override // e6.a
    public List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // e6.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Boolean b(Context context) {
        f.j(new b(context));
        d(context);
        return Boolean.TRUE;
    }

    void d(Context context) {
        androidx.lifecycle.l lVarW = ((androidx.lifecycle.p) androidx.startup.a.e(context).f(ProcessLifecycleInitializer.class)).w();
        lVarW.a(new a(lVarW));
    }

    void e() {
        androidx.emoji2.text.c.c().postDelayed(new d(), 500L);
    }
}

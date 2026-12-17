package a4;

import android.graphics.Typeface;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k.c f28a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f29b;

    /* JADX INFO: renamed from: a4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class RunnableC0000a implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k.c f30p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ Typeface f31q;

        RunnableC0000a(k.c cVar, Typeface typeface) {
            this.f30p = cVar;
            this.f31q = typeface;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f30p.b(this.f31q);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k.c f33p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f34q;

        b(k.c cVar, int i10) {
            this.f33p = cVar;
            this.f34q = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f33p.a(this.f34q);
        }
    }

    a(k.c cVar, Executor executor) {
        this.f28a = cVar;
        this.f29b = executor;
    }

    private void a(int i10) {
        this.f29b.execute(new b(this.f28a, i10));
    }

    private void c(Typeface typeface) {
        this.f29b.execute(new RunnableC0000a(this.f28a, typeface));
    }

    void b(j.e eVar) {
        if (eVar.a()) {
            c(eVar.f63a);
        } else {
            a(eVar.f64b);
        }
    }
}

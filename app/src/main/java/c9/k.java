package c9;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements e, e9.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final a f7121q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f7122r = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "result");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final e f7123p;
    private volatile Object result;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public k(e eVar, Object obj) {
        t.e(eVar, "delegate");
        this.f7123p = eVar;
        this.result = obj;
    }

    @Override // e9.e
    public e9.e g() {
        e eVar = this.f7123p;
        if (eVar instanceof e9.e) {
            return (e9.e) eVar;
        }
        return null;
    }

    @Override // c9.e
    public i getContext() {
        return this.f7123p.getContext();
    }

    @Override // c9.e
    public void o(Object obj) {
        while (true) {
            Object obj2 = this.result;
            d9.a aVar = d9.a.UNDECIDED;
            if (obj2 == aVar) {
                if (androidx.concurrent.futures.b.a(f7122r, this, aVar, obj)) {
                    return;
                }
            } else {
                if (obj2 != d9.b.f()) {
                    throw new IllegalStateException("Already resumed");
                }
                if (androidx.concurrent.futures.b.a(f7122r, this, d9.b.f(), d9.a.RESUMED)) {
                    this.f7123p.o(obj);
                    return;
                }
            }
        }
    }

    public String toString() {
        return "SafeContinuation for " + this.f7123p;
    }
}

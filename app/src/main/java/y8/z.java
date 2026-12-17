package y8;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class z implements o, Serializable {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f23735s = new a(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f23736t = AtomicReferenceFieldUpdater.newUpdater(z.class, Object.class, "f23738q");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile l9.a f23737p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile Object f23738q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f23739r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public z(l9.a aVar) {
        m9.t.e(aVar, "initializer");
        this.f23737p = aVar;
        j0 j0Var = j0.f23708a;
        this.f23738q = j0Var;
        this.f23739r = j0Var;
    }

    @Override // y8.o
    public boolean d() {
        return this.f23738q != j0.f23708a;
    }

    @Override // y8.o
    public Object getValue() {
        Object obj = this.f23738q;
        j0 j0Var = j0.f23708a;
        if (obj != j0Var) {
            return obj;
        }
        l9.a aVar = this.f23737p;
        if (aVar != null) {
            Object objB = aVar.b();
            if (androidx.concurrent.futures.b.a(f23736t, this, j0Var, objB)) {
                this.f23737p = null;
                return objB;
            }
        }
        return this.f23738q;
    }

    public String toString() {
        return d() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}

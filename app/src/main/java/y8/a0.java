package y8;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class a0 implements o, Serializable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private l9.a f23676p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile Object f23677q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f23678r;

    public a0(l9.a aVar, Object obj) {
        m9.t.e(aVar, "initializer");
        this.f23676p = aVar;
        this.f23677q = j0.f23708a;
        this.f23678r = obj == null ? this : obj;
    }

    @Override // y8.o
    public boolean d() {
        return this.f23677q != j0.f23708a;
    }

    @Override // y8.o
    public Object getValue() {
        Object objB;
        Object obj = this.f23677q;
        j0 j0Var = j0.f23708a;
        if (obj != j0Var) {
            return obj;
        }
        synchronized (this.f23678r) {
            objB = this.f23677q;
            if (objB == j0Var) {
                l9.a aVar = this.f23676p;
                m9.t.b(aVar);
                objB = aVar.b();
                this.f23677q = objB;
                this.f23676p = null;
            }
        }
        return objB;
    }

    public String toString() {
        return d() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ a0(l9.a aVar, Object obj, int i10, m9.k kVar) {
        this(aVar, (i10 & 2) != 0 ? null : obj);
    }
}

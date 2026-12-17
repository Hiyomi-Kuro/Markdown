package p4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final rc.r f16101a;

    public l() {
        h0 h0Var = h0.f15946b;
        m9.t.c(h0Var, "null cannot be cast to non-null type androidx.datastore.core.State<T of androidx.datastore.core.DataStoreInMemoryCache>");
        this.f16101a = rc.g0.a(h0Var);
    }

    public final d0 a() {
        return (d0) this.f16101a.getValue();
    }

    public final rc.d b() {
        return this.f16101a;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    public final d0 c(d0 d0Var) {
        Object value;
        d0 d0Var2;
        m9.t.e(d0Var, "newState");
        rc.r rVar = this.f16101a;
        do {
            value = rVar.getValue();
            d0Var2 = (d0) value;
            if (d0Var2 instanceof x ? true : m9.t.a(d0Var2, h0.f15946b)) {
                d0Var2 = d0Var;
            } else if (d0Var2 instanceof f) {
                if (d0Var.a() > d0Var2.a()) {
                    d0Var2 = d0Var;
                }
            } else if (!(d0Var2 instanceof r)) {
                throw new y8.t();
            }
        } while (!rVar.i(value, d0Var2));
        return d0Var2;
    }
}

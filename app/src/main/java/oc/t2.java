package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class t2 extends tc.b0 {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final ThreadLocal f15032t;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    public t2(c9.i iVar, c9.e eVar) {
        super(iVar.c(u2.f15034p) == null ? iVar.y(u2.f15034p) : iVar, eVar);
        this.f15032t = new ThreadLocal();
        if (eVar.getContext().c(c9.f.f7118d) instanceof f0) {
            return;
        }
        Object objC = tc.j0.c(iVar, null);
        tc.j0.a(iVar, objC);
        i1(iVar, objC);
    }

    @Override // tc.b0, oc.a
    protected void d1(Object obj) {
        if (this.threadLocalIsSet) {
            y8.v vVar = (y8.v) this.f15032t.get();
            if (vVar != null) {
                tc.j0.a((c9.i) vVar.a(), vVar.b());
            }
            this.f15032t.remove();
        }
        Object objA = d0.a(obj, this.f19554s);
        c9.e eVar = this.f19554s;
        c9.i context = eVar.getContext();
        Object objC = tc.j0.c(context, null);
        t2 t2VarG = objC != tc.j0.f19573a ? e0.g(eVar, context, objC) : null;
        try {
            this.f19554s.o(objA);
            y8.n0 n0Var = y8.n0.f23721a;
        } finally {
            if (t2VarG == null || t2VarG.h1()) {
                tc.j0.a(context, objC);
            }
        }
    }

    public final boolean h1() {
        boolean z10 = this.threadLocalIsSet && this.f15032t.get() == null;
        this.f15032t.remove();
        return !z10;
    }

    public final void i1(c9.i iVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f15032t.set(y8.c0.a(iVar, obj));
    }
}

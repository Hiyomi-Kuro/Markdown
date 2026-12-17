package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x4 extends h1.n0 implements h1.x {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final z4 f22970q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private a f22971r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a extends h1.o0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Object f22972c;

        public a(long j10, Object obj) {
            super(j10);
            this.f22972c = obj;
        }

        @Override // h1.o0
        public void c(h1.o0 o0Var) {
            m9.t.c(o0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
            this.f22972c = ((a) o0Var).f22972c;
        }

        @Override // h1.o0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public a d(long j10) {
            return new a(h1.w.M().i(), this.f22972c);
        }

        public final Object j() {
            return this.f22972c;
        }

        public final void k(Object obj) {
            this.f22972c = obj;
        }
    }

    public x4(Object obj, z4 z4Var) {
        this.f22970q = z4Var;
        h1.l lVarM = h1.w.M();
        a aVar = new a(lVarM.i(), obj);
        if (!(lVarM instanceof h1.b)) {
            aVar.g(new a(h1.r.c(1), obj));
        }
        this.f22971r = aVar;
    }

    @Override // h1.x
    public z4 c() {
        return this.f22970q;
    }

    @Override // h1.m0
    public h1.o0 e() {
        return this.f22971r;
    }

    @Override // x0.g2, x0.n5
    public Object getValue() {
        return ((a) h1.w.e0(this.f22971r, this)).j();
    }

    @Override // h1.m0
    public void p(h1.o0 o0Var) {
        m9.t.c(o0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.f22971r = (a) o0Var;
    }

    @Override // h1.n0, h1.m0
    public h1.o0 r(h1.o0 o0Var, h1.o0 o0Var2, h1.o0 o0Var3) {
        m9.t.c(o0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar = (a) o0Var;
        m9.t.c(o0Var2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar2 = (a) o0Var2;
        m9.t.c(o0Var3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar3 = (a) o0Var3;
        if (c().a(aVar2.j(), aVar3.j())) {
            return o0Var2;
        }
        Object objB = c().b(aVar.j(), aVar2.j(), aVar3.j());
        if (objB == null) {
            return null;
        }
        a aVarD = aVar3.d(aVar3.f());
        aVarD.k(objB);
        return aVarD;
    }

    @Override // x0.g2
    public void setValue(Object obj) {
        h1.l lVarC;
        a aVar = (a) h1.w.K(this.f22971r);
        if (c().a(aVar.j(), obj)) {
            return;
        }
        a aVar2 = this.f22971r;
        synchronized (h1.w.O()) {
            lVarC = h1.l.f11412e.c();
            ((a) h1.w.Z(aVar2, this, lVarC, aVar)).k(obj);
            y8.n0 n0Var = y8.n0.f23721a;
        }
        h1.w.X(lVarC, this);
    }

    public String toString() {
        return "MutableState(value=" + ((a) h1.w.K(this.f22971r)).j() + ")@" + hashCode();
    }
}

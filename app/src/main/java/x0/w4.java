package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w4 extends h1.n0 implements f2, h1.x {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f22958q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a extends h1.o0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f22959c;

        public a(long j10, long j11) {
            super(j10);
            this.f22959c = j11;
        }

        @Override // h1.o0
        public void c(h1.o0 o0Var) {
            m9.t.c(o0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
            this.f22959c = ((a) o0Var).f22959c;
        }

        @Override // h1.o0
        public h1.o0 d(long j10) {
            return new a(j10, this.f22959c);
        }

        public final long i() {
            return this.f22959c;
        }

        public final void j(long j10) {
            this.f22959c = j10;
        }
    }

    public w4(long j10) {
        h1.l lVarM = h1.w.M();
        a aVar = new a(lVarM.i(), j10);
        if (!(lVarM instanceof h1.b)) {
            aVar.g(new a(h1.r.c(1), j10));
        }
        this.f22958q = aVar;
    }

    @Override // x0.f2, x0.s1
    public long a() {
        return ((a) h1.w.e0(this.f22958q, this)).i();
    }

    @Override // h1.x
    public z4 c() {
        return a5.n();
    }

    @Override // h1.m0
    public h1.o0 e() {
        return this.f22958q;
    }

    @Override // x0.f2, x0.n5
    public /* synthetic */ Long getValue() {
        return e2.a(this);
    }

    @Override // x0.f2
    public void i(long j10) {
        h1.l lVarC;
        a aVar = (a) h1.w.K(this.f22958q);
        if (aVar.i() != j10) {
            a aVar2 = this.f22958q;
            synchronized (h1.w.O()) {
                lVarC = h1.l.f11412e.c();
                ((a) h1.w.Z(aVar2, this, lVarC, aVar)).j(j10);
                y8.n0 n0Var = y8.n0.f23721a;
            }
            h1.w.X(lVarC, this);
        }
    }

    @Override // x0.f2
    public /* synthetic */ void k(long j10) {
        e2.c(this, j10);
    }

    @Override // h1.m0
    public void p(h1.o0 o0Var) {
        m9.t.c(o0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f22958q = (a) o0Var;
    }

    @Override // h1.n0, h1.m0
    public h1.o0 r(h1.o0 o0Var, h1.o0 o0Var2, h1.o0 o0Var3) {
        m9.t.c(o0Var2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        m9.t.c(o0Var3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        if (((a) o0Var2).i() == ((a) o0Var3).i()) {
            return o0Var2;
        }
        return null;
    }

    @Override // x0.g2
    public /* bridge */ /* synthetic */ void setValue(Object obj) {
        k(((Number) obj).longValue());
    }

    public String toString() {
        return "MutableLongState(value=" + ((a) h1.w.K(this.f22958q)).i() + ")@" + hashCode();
    }

}

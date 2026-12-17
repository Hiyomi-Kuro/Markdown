package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class v4 extends h1.n0 implements d2, h1.x {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f22939q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a extends h1.o0 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f22940c;

        public a(long j10, int i10) {
            super(j10);
            this.f22940c = i10;
        }

        @Override // h1.o0
        public void c(h1.o0 o0Var) {
            m9.t.c(o0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
            this.f22940c = ((a) o0Var).f22940c;
        }

        @Override // h1.o0
        public h1.o0 d(long j10) {
            return new a(j10, this.f22940c);
        }

        public final int i() {
            return this.f22940c;
        }

        public final void j(int i10) {
            this.f22940c = i10;
        }
    }

    public v4(int i10) {
        h1.l lVarM = h1.w.M();
        a aVar = new a(lVarM.i(), i10);
        if (!(lVarM instanceof h1.b)) {
            aVar.g(new a(h1.r.c(1), i10));
        }
        this.f22939q = aVar;
    }

    @Override // h1.x
    public z4 c() {
        return a5.n();
    }

    @Override // x0.d2, x0.j1
    public int d() {
        return ((a) h1.w.e0(this.f22939q, this)).i();
    }

    @Override // h1.m0
    public h1.o0 e() {
        return this.f22939q;
    }

    @Override // x0.d2, x0.n5
    public /* synthetic */ Integer getValue() {
        return c2.a(this);
    }

    @Override // x0.d2
    public void h(int i10) {
        h1.l lVarC;
        a aVar = (a) h1.w.K(this.f22939q);
        if (aVar.i() != i10) {
            a aVar2 = this.f22939q;
            synchronized (h1.w.O()) {
                lVarC = h1.l.f11412e.c();
                ((a) h1.w.Z(aVar2, this, lVarC, aVar)).j(i10);
                y8.n0 n0Var = y8.n0.f23721a;
            }
            h1.w.X(lVarC, this);
        }
    }

    @Override // x0.d2
    public /* synthetic */ void n(int i10) {
        c2.c(this, i10);
    }

    @Override // h1.m0
    public void p(h1.o0 o0Var) {
        m9.t.c(o0Var, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f22939q = (a) o0Var;
    }

    @Override // h1.n0, h1.m0
    public h1.o0 r(h1.o0 o0Var, h1.o0 o0Var2, h1.o0 o0Var3) {
        m9.t.c(o0Var2, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        m9.t.c(o0Var3, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        if (((a) o0Var2).i() == ((a) o0Var3).i()) {
            return o0Var2;
        }
        return null;
    }

    @Override // x0.g2
    public /* bridge */ /* synthetic */ void setValue(Object obj) {
        n(((Number) obj).intValue());
    }

    public String toString() {
        return "MutableIntState(value=" + ((a) h1.w.K(this.f22939q)).i() + ")@" + hashCode();
    }

}

package h1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends o0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a1.f f11409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11411e;

    public k0(long j10, a1.f fVar) {
        super(j10);
        this.f11409c = fVar;
    }

    @Override // h1.o0
    public void c(o0 o0Var) {
        synchronized (c0.b()) {
            m9.t.c(o0Var, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.StateListStateRecord>");
            this.f11409c = ((k0) o0Var).f11409c;
            this.f11410d = ((k0) o0Var).f11410d;
            this.f11411e = ((k0) o0Var).f11411e;
            y8.n0 n0Var = y8.n0.f23721a;
        }
    }

    @Override // h1.o0
    public o0 d(long j10) {
        return new k0(j10, this.f11409c);
    }

    public final a1.f i() {
        return this.f11409c;
    }

    public final int j() {
        return this.f11410d;
    }

    public final int k() {
        return this.f11411e;
    }

    public final void l(a1.f fVar) {
        this.f11409c = fVar;
    }

    public final void m(int i10) {
        this.f11410d = i10;
    }

    public final void n(int i10) {
        this.f11411e = i10;
    }
}

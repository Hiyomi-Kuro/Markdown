package h1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f11427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o0 f11428b;

    public o0(long j10) {
        this.f11427a = j10;
    }

    public abstract void c(o0 o0Var);

    public abstract o0 d(long j10);

    public final o0 e() {
        return this.f11428b;
    }

    public final long f() {
        return this.f11427a;
    }

    public final void g(o0 o0Var) {
        this.f11428b = o0Var;
    }

    public final void h(long j10) {
        this.f11427a = j10;
    }
}

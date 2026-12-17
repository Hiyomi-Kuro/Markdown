package s;


/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x0.g2 f17792a;

    public /* synthetic */ o2(m9.k kVar) {
        this();
    }

    public abstract Object a();

    public final boolean b() {
        return ((Boolean) this.f17792a.getValue()).booleanValue();
    }

    public abstract void c(Object obj);

    public final void d(boolean z10) {
        this.f17792a.setValue(Boolean.valueOf(z10));
    }

    public abstract void e(f2 f2Var);

    public abstract void f();

    protected o2() {
        this.f17792a = x0.a5.f(Boolean.FALSE, x0.a5.n());
    }
}

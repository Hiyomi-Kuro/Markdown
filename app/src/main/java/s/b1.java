package s;


/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b1 extends o2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x0.g2 f17629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x0.g2 f17630c;

    public b1(Object obj) {
        super(null);
        this.f17629b = x0.a5.f(obj, x0.a5.n());
        this.f17630c = x0.a5.f(obj, x0.a5.n());
    }

    @Override // s.o2
    public Object a() {
        return this.f17629b.getValue();
    }

    @Override // s.o2
    public void c(Object obj) {
        this.f17629b.setValue(obj);
    }

    @Override // s.o2
    public void e(f2 f2Var) {
    }

    @Override // s.o2
    public void f() {
    }
}

package e4;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class g extends f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f9671c;

    public g(int i10) {
        super(i10);
        this.f9671c = new Object();
    }

    @Override // e4.f, e4.e
    public boolean a(Object obj) {
        boolean zA;
        t.e(obj, "instance");
        synchronized (this.f9671c) {
            zA = super.a(obj);
        }
        return zA;
    }

    @Override // e4.f, e4.e
    public Object b() {
        Object objB;
        synchronized (this.f9671c) {
            objB = super.b();
        }
        return objB;
    }
}

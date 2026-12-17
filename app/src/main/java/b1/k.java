package b1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k extends a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f6020r;

    public k(Object obj, int i10) {
        super(i10, 1);
        this.f6020r = obj;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        c();
        h(e() + 1);
        return this.f6020r;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        d();
        h(e() - 1);
        return this.f6020r;
    }
}

package b1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object[] f6014r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final m f6015s;

    public i(Object[] objArr, Object[] objArr2, int i10, int i11, int i12) {
        super(i10, i11);
        this.f6014r = objArr2;
        int iD = n.d(i11);
        this.f6015s = new m(objArr, s9.g.h(i10, iD), iD, i12);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        c();
        if (this.f6015s.hasNext()) {
            h(e() + 1);
            return this.f6015s.next();
        }
        Object[] objArr = this.f6014r;
        int iE = e();
        h(iE + 1);
        return objArr[iE - this.f6015s.f()];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        d();
        if (e() <= this.f6015s.f()) {
            h(e() - 1);
            return this.f6015s.previous();
        }
        Object[] objArr = this.f6014r;
        h(e() - 1);
        return objArr[e() - this.f6015s.f()];
    }
}

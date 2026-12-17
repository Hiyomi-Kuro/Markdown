package b1;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object[] f5999r;

    public d(Object[] objArr, int i10, int i11) {
        super(i10, i11);
        this.f5999r = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f5999r;
        int iE = e();
        h(iE + 1);
        return objArr[iE];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = this.f5999r;
        h(e() - 1);
        return objArr[e()];
    }
}

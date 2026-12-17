package b1;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j extends a implements ListIterator, n9.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final h f6016r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f6017s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private m f6018t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6019u;

    public j(h hVar, int i10) {
        super(i10, hVar.size());
        this.f6016r = hVar;
        this.f6017s = hVar.r();
        this.f6019u = -1;
        o();
    }

    private final void k() {
        if (this.f6017s != this.f6016r.r()) {
            throw new ConcurrentModificationException();
        }
    }

    private final void m() {
        if (this.f6019u == -1) {
            throw new IllegalStateException();
        }
    }

    private final void n() {
        j(this.f6016r.size());
        this.f6017s = this.f6016r.r();
        this.f6019u = -1;
        o();
    }

    private final void o() {
        Object[] objArrS = this.f6016r.s();
        if (objArrS == null) {
            this.f6018t = null;
            return;
        }
        int iD = n.d(this.f6016r.size());
        int iH = s9.g.h(e(), iD);
        int iT = (this.f6016r.t() / 5) + 1;
        m mVar = this.f6018t;
        if (mVar == null) {
            this.f6018t = new m(objArrS, iH, iD, iT);
        } else {
            t.b(mVar);
            mVar.o(objArrS, iH, iD, iT);
        }
    }

    @Override // b1.a, java.util.ListIterator
    public void add(Object obj) {
        k();
        this.f6016r.add(e(), obj);
        h(e() + 1);
        n();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        k();
        c();
        this.f6019u = e();
        m mVar = this.f6018t;
        if (mVar == null) {
            Object[] objArrU = this.f6016r.u();
            int iE = e();
            h(iE + 1);
            return objArrU[iE];
        }
        if (mVar.hasNext()) {
            h(e() + 1);
            return mVar.next();
        }
        Object[] objArrU2 = this.f6016r.u();
        int iE2 = e();
        h(iE2 + 1);
        return objArrU2[iE2 - mVar.f()];
    }

    @Override // java.util.ListIterator
    public Object previous() {
        k();
        d();
        this.f6019u = e() - 1;
        m mVar = this.f6018t;
        if (mVar == null) {
            Object[] objArrU = this.f6016r.u();
            h(e() - 1);
            return objArrU[e()];
        }
        if (e() <= mVar.f()) {
            h(e() - 1);
            return mVar.previous();
        }
        Object[] objArrU2 = this.f6016r.u();
        h(e() - 1);
        return objArrU2[e() - mVar.f()];
    }

    @Override // b1.a, java.util.ListIterator, java.util.Iterator
    public void remove() {
        k();
        m();
        this.f6016r.remove(this.f6019u);
        if (this.f6019u < e()) {
            h(this.f6019u);
        }
        n();
    }

    @Override // b1.a, java.util.ListIterator
    public void set(Object obj) {
        k();
        m();
        this.f6016r.set(this.f6019u, obj);
        this.f6017s = this.f6016r.r();
        o();
    }
}

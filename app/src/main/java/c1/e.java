package c1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e implements Iterator, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final u[] f6950p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f6951q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f6952r = true;

    public e(t tVar, u[] uVarArr) {
        this.f6950p = uVarArr;
        uVarArr[0].n(tVar.p(), tVar.m() * 2);
        this.f6951q = 0;
        e();
    }

    private final void c() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    private final void e() {
        if (this.f6950p[this.f6951q].h()) {
            return;
        }
        for (int i10 = this.f6951q; -1 < i10; i10--) {
            int iH = h(i10);
            if (iH == -1 && this.f6950p[i10].j()) {
                this.f6950p[i10].m();
                iH = h(i10);
            }
            if (iH != -1) {
                this.f6951q = iH;
                return;
            }
            if (i10 > 0) {
                this.f6950p[i10 - 1].m();
            }
            this.f6950p[i10].n(t.f6970e.a().p(), 0);
        }
        this.f6952r = false;
    }

    private final int h(int i10) {
        if (this.f6950p[i10].h()) {
            return i10;
        }
        if (!this.f6950p[i10].j()) {
            return -1;
        }
        t tVarD = this.f6950p[i10].d();
        if (i10 == 6) {
            this.f6950p[i10 + 1].n(tVarD.p(), tVarD.p().length);
        } else {
            this.f6950p[i10 + 1].n(tVarD.p(), tVarD.m() * 2);
        }
        return h(i10 + 1);
    }

    protected final Object d() {
        c();
        return this.f6950p[this.f6951q].c();
    }

    protected final u[] f() {
        return this.f6950p;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f6952r;
    }

    protected final void j(int i10) {
        this.f6951q = i10;
    }

    @Override // java.util.Iterator
    public Object next() {
        c();
        Object next = this.f6950p[this.f6951q].next();
        e();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

package c1;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import m9.v0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class g extends e implements Iterator, n9.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final f f6959s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private Object f6960t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f6961u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f6962v;

    public g(f fVar, u[] uVarArr) {
        super(fVar.j(), uVarArr);
        this.f6959s = fVar;
        this.f6962v = fVar.h();
    }

    private final void k() {
        if (this.f6959s.h() != this.f6962v) {
            throw new ConcurrentModificationException();
        }
    }

    private final void m() {
        if (!this.f6961u) {
            throw new IllegalStateException();
        }
    }

    private final void n(int i10, t tVar, Object obj, int i11) {
        int i12 = i11 * 5;
        if (i12 > 30) {
            f()[i11].o(tVar.p(), tVar.p().length, 0);
            while (!m9.t.a(f()[i11].c(), obj)) {
                f()[i11].k();
            }
            j(i11);
            return;
        }
        int iF = 1 << x.f(i10, i12);
        if (tVar.q(iF)) {
            f()[i11].o(tVar.p(), tVar.m() * 2, tVar.n(iF));
            j(i11);
        } else {
            int iO = tVar.O(iF);
            t tVarN = tVar.N(iO);
            f()[i11].o(tVar.p(), tVar.m() * 2, iO);
            n(i10, tVarN, obj, i11 + 1);
        }
    }

    @Override // c1.e, java.util.Iterator
    public Object next() {
        k();
        this.f6960t = d();
        this.f6961u = true;
        return super.next();
    }

    public final void o(Object obj, Object obj2) {
        if (this.f6959s.containsKey(obj)) {
            if (hasNext()) {
                Object objD = d();
                this.f6959s.put(obj, obj2);
                n(objD != null ? objD.hashCode() : 0, this.f6959s.j(), objD, 0);
            } else {
                this.f6959s.put(obj, obj2);
            }
            this.f6962v = this.f6959s.h();
        }
    }

    @Override // c1.e, java.util.Iterator
    public void remove() {
        m();
        if (hasNext()) {
            Object objD = d();
            v0.b(this.f6959s).remove(this.f6960t);
            n(objD != null ? objD.hashCode() : 0, this.f6959s.j(), objD, 0);
        } else {
            v0.b(this.f6959s).remove(this.f6960t);
        }
        this.f6960t = null;
        this.f6961u = false;
        this.f6962v = this.f6959s.h();
    }
}

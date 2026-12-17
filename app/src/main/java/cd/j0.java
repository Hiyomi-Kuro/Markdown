package cd;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j0 implements ad.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ad.f f7300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f7301b;

    public /* synthetic */ j0(ad.f fVar, m9.k kVar) {
        this(fVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return m9.t.a(this.f7300a, j0Var.f7300a) && m9.t.a(n(), j0Var.n());
    }

    @Override // ad.f
    public /* synthetic */ List getAnnotations() {
        return ad.e.a(this);
    }

    public int hashCode() {
        return (this.f7300a.hashCode() * 31) + n().hashCode();
    }

    @Override // ad.f
    public ad.l k() {
        return ad.m.b.f1026a;
    }

    @Override // ad.f
    public /* synthetic */ boolean m() {
        return ad.e.b(this);
    }

    @Override // ad.f
    public /* synthetic */ boolean o() {
        return ad.e.c(this);
    }

    @Override // ad.f
    public int p(String str) {
        m9.t.e(str, "name");
        Integer numT = lc.p.t(str);
        if (numT != null) {
            return numT.intValue();
        }
        throw new IllegalArgumentException(str + " is not a valid list index");
    }

    @Override // ad.f
    public int q() {
        return this.f7301b;
    }

    @Override // ad.f
    public String r(int i10) {
        return String.valueOf(i10);
    }

    @Override // ad.f
    public List s(int i10) {
        if (i10 >= 0) {
            return z8.u.l();
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + n() + " expects only non-negative indices").toString());
    }

    @Override // ad.f
    public ad.f t(int i10) {
        if (i10 >= 0) {
            return this.f7300a;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + n() + " expects only non-negative indices").toString());
    }

    public String toString() {
        return n() + '(' + this.f7300a + ')';
    }

    @Override // ad.f
    public boolean u(int i10) {
        if (i10 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + n() + " expects only non-negative indices").toString());
    }

    private j0(ad.f fVar) {
        this.f7300a = fVar;
        this.f7301b = 1;
    }
}

package cd;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class n0 implements ad.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ad.f f7320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ad.f f7321c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f7322d;

    public /* synthetic */ n0(String str, ad.f fVar, ad.f fVar2, m9.k kVar) {
        this(str, fVar, fVar2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        return m9.t.a(n(), n0Var.n()) && m9.t.a(this.f7320b, n0Var.f7320b) && m9.t.a(this.f7321c, n0Var.f7321c);
    }

    @Override // ad.f
    public /* synthetic */ List getAnnotations() {
        return ad.e.a(this);
    }

    public int hashCode() {
        return (((n().hashCode() * 31) + this.f7320b.hashCode()) * 31) + this.f7321c.hashCode();
    }

    @Override // ad.f
    public ad.l k() {
        return ad.m.c.f1027a;
    }

    @Override // ad.f
    public /* synthetic */ boolean m() {
        return ad.e.b(this);
    }

    @Override // ad.f
    public String n() {
        return this.f7319a;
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
        throw new IllegalArgumentException(str + " is not a valid map index");
    }

    @Override // ad.f
    public int q() {
        return this.f7322d;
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
            int i11 = i10 % 2;
            if (i11 == 0) {
                return this.f7320b;
            }
            if (i11 == 1) {
                return this.f7321c;
            }
            throw new IllegalStateException("Unreached");
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + n() + " expects only non-negative indices").toString());
    }

    public String toString() {
        return n() + '(' + this.f7320b + ", " + this.f7321c + ')';
    }

    @Override // ad.f
    public boolean u(int i10) {
        if (i10 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(("Illegal index " + i10 + ", " + n() + " expects only non-negative indices").toString());
    }

    private n0(String str, ad.f fVar, ad.f fVar2) {
        this.f7319a = str;
        this.f7320b = fVar;
        this.f7321c = fVar2;
        this.f7322d = 2;
    }
}

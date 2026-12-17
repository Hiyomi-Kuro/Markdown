package cd;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class k1 implements ad.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f7307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ad.d f7308b;

    public k1(String str, ad.d dVar) {
        m9.t.e(str, "serialName");
        m9.t.e(dVar, "kind");
        this.f7307a = str;
        this.f7308b = dVar;
    }

    private final Void a() {
        throw new IllegalStateException("Primitive descriptor " + n() + " does not have elements");
    }

    @Override // ad.f
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ad.d k() {
        return this.f7308b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return m9.t.a(n(), k1Var.n()) && m9.t.a(k(), k1Var.k());
    }

    @Override // ad.f
    public /* synthetic */ List getAnnotations() {
        return ad.e.a(this);
    }

    public int hashCode() {
        return n().hashCode() + (k().hashCode() * 31);
    }

    @Override // ad.f
    public /* synthetic */ boolean m() {
        return ad.e.b(this);
    }

    @Override // ad.f
    public String n() {
        return this.f7307a;
    }

    @Override // ad.f
    public /* synthetic */ boolean o() {
        return ad.e.c(this);
    }

    @Override // ad.f
    public int p(String str) {
        m9.t.e(str, "name");
        a();
        throw new y8.k();
    }

    @Override // ad.f
    public int q() {
        return 0;
    }

    @Override // ad.f
    public String r(int i10) {
        a();
        throw new y8.k();
    }

    @Override // ad.f
    public List s(int i10) {
        a();
        throw new y8.k();
    }

    @Override // ad.f
    public ad.f t(int i10) {
        a();
        throw new y8.k();
    }

    public String toString() {
        return "PrimitiveDescriptor(" + n() + ')';
    }

    @Override // ad.f
    public boolean u(int i10) {
        a();
        throw new y8.k();
    }
}

package ec;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f9793a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f9794b;

    public a(Object obj, Object obj2) {
        this.f9793a = obj;
        this.f9794b = obj2;
    }

    public final Object a() {
        return this.f9793a;
    }

    public final Object b() {
        return this.f9794b;
    }

    public final Object c() {
        return this.f9793a;
    }

    public final Object d() {
        return this.f9794b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return t.a(this.f9793a, aVar.f9793a) && t.a(this.f9794b, aVar.f9794b);
    }

    public int hashCode() {
        Object obj = this.f9793a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f9794b;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "ApproximationBounds(lower=" + this.f9793a + ", upper=" + this.f9794b + ')';
    }
}

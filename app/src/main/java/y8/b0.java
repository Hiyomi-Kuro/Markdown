package y8;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Serializable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f23680p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f23681q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f23682r;

    public b0(Object obj, Object obj2, Object obj3) {
        this.f23680p = obj;
        this.f23681q = obj2;
        this.f23682r = obj3;
    }

    public final Object a() {
        return this.f23680p;
    }

    public final Object b() {
        return this.f23681q;
    }

    public final Object c() {
        return this.f23682r;
    }

    public final Object d() {
        return this.f23682r;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return m9.t.a(this.f23680p, b0Var.f23680p) && m9.t.a(this.f23681q, b0Var.f23681q) && m9.t.a(this.f23682r, b0Var.f23682r);
    }

    public int hashCode() {
        Object obj = this.f23680p;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f23681q;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.f23682r;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public String toString() {
        return new StringBuilder().append('(').append(this.f23680p).append(", ").append(this.f23681q).append(", ").append(this.f23682r).append(')').toString();
    }
}

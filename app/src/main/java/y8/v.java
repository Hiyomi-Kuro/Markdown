package y8;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class v implements Serializable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Object f23730p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Object f23731q;

    public v(Object obj, Object obj2) {
        this.f23730p = obj;
        this.f23731q = obj2;
    }

    public final Object a() {
        return this.f23730p;
    }

    public final Object b() {
        return this.f23731q;
    }

    public final Object c() {
        return this.f23730p;
    }

    public final Object d() {
        return this.f23731q;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return m9.t.a(this.f23730p, vVar.f23730p) && m9.t.a(this.f23731q, vVar.f23731q);
    }

    public int hashCode() {
        Object obj = this.f23730p;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f23731q;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "(" + this.f23730p + ", " + this.f23731q + ')';
    }
}

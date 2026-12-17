package p;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class c1 implements Set, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final a1 f15269p;

    public c1(a1 a1Var) {
        m9.t.e(a1Var, "parent");
        this.f15269p = a1Var;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.f15269p.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        m9.t.e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f15269p.a(it.next())) {
                return false;
            }
        }
        return true;
    }

    public int e() {
        return this.f15269p.f15258d;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return m9.t.a(this.f15269p, ((c1) obj).f15269p);
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        return this.f15269p.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f15269p.d();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ int size() {
        return e();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return m9.j.a(this);
    }

    public String toString() {
        return this.f15269p.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        m9.t.e(objArr, "array");
        return m9.j.b(this, objArr);
    }
}

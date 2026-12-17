package p;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class x0 implements Set, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final v0 f15413p;

    public x0(v0 v0Var) {
        m9.t.e(v0Var, "parent");
        this.f15413p = v0Var;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean contains(Object obj) {
        return this.f15413p.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(Collection collection) {
        m9.t.e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f15413p.a(it.next())) {
                return false;
            }
        }
        return true;
    }

    public int e() {
        return this.f15413p.f15404g;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return m9.t.a(this.f15413p, ((x0) obj).f15413p);
    }

    @Override // java.util.Set, java.util.Collection
    public int hashCode() {
        return this.f15413p.hashCode();
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f15413p.d();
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
        return this.f15413p.toString();
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        m9.t.e(objArr, "array");
        return m9.j.b(this, objArr);
    }
}

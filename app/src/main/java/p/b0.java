package p;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class b0 implements Map, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final y0 f15264p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private f f15265q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private __NativeAlias_q_516b97 f15266r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private h1 f15267s;

    public b0(y0 y0Var) {
        m9.t.e(y0Var, "parent");
        this.f15264p = y0Var;
    }

    public Set a() {
        f fVar = this.f15265q;
        if (fVar != null) {
            return fVar;
        }
        f fVar2 = new f(this.f15264p);
        this.f15265q = fVar2;
        return fVar2;
    }

    public Set c() {
        __NativeAlias_q_516b97 qVar = this.f15266r;
        if (qVar != null) {
            return qVar;
        }
        __NativeAlias_q_516b97 qVar2 = new __NativeAlias_q_516b97(this.f15264p);
        this.f15266r = qVar2;
        return qVar2;
    }

    @Override // java.util.Map
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object compute(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object computeIfAbsent(Object obj, Function function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object computeIfPresent(Object obj, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f15264p.c(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return this.f15264p.d(obj);
    }

    public int d() {
        return this.f15264p.f15419e;
    }

    public Collection e() {
        h1 h1Var = this.f15267s;
        if (h1Var != null) {
            return h1Var;
        }
        h1 h1Var2 = new h1(this.f15264p);
        this.f15267s = h1Var2;
        return h1Var2;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return a();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return m9.t.a(this.f15264p, ((b0) obj).f15264p);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f15264p.e(obj);
    }

    @Override // java.util.Map
    public int hashCode() {
        return this.f15264p.hashCode();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f15264p.h();
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return c();
    }

    @Override // java.util.Map
    public Object merge(Object obj, Object obj2, BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object putIfAbsent(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public Object replace(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public void replaceAll(BiFunction biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return d();
    }

    public String toString() {
        return this.f15264p.toString();
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return e();
    }

    @Override // java.util.Map
    public boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public boolean replace(Object obj, Object obj2, Object obj3) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

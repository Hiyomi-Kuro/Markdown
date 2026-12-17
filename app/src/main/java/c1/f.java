package c1;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f extends z8.i implements Map, n9.d {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private d f6953p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private e1.e f6954q = new e1.e();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private t f6955r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Object f6956s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f6957t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f6958u;

    public f(d dVar) {
        this.f6953p = dVar;
        this.f6955r = this.f6953p.t();
        this.f6958u = this.f6953p.size();
    }

    @Override // z8.i
    public Set a() {
        return new h(this);
    }

    @Override // z8.i
    public Set c() {
        return new j(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        t tVarA = t.f6970e.a();
        m9.t.c(tVarA, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f6955r = tVarA;
        p(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f6955r.k(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // z8.i
    public int d() {
        return this.f6958u;
    }

    @Override // z8.i
    public Collection e() {
        return new l(this);
    }

    public abstract d f();

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.f6955r.o(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    public final int h() {
        return this.f6957t;
    }

    public final t j() {
        return this.f6955r;
    }

    public final e1.e k() {
        return this.f6954q;
    }

    public final void m(int i10) {
        this.f6957t = i10;
    }

    public final void n(Object obj) {
        this.f6956s = obj;
    }

    protected final void o(e1.e eVar) {
        this.f6954q = eVar;
    }

    public void p(int i10) {
        this.f6958u = i10;
        this.f6957t++;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.f6956s = null;
        this.f6955r = this.f6955r.D(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f6956s;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void putAll(Map map) {
        d dVarF = map instanceof d ? (d) map : null;
        if (dVarF == null) {
            f fVar = map instanceof f ? (f) map : null;
            dVarF = fVar != null ? fVar.f() : null;
        }
        if (dVarF == null) {
            super.putAll(map);
            return;
        }
        e1.b bVar = new e1.b(0, 1, null);
        int size = size();
        t tVar = this.f6955r;
        t tVarT = dVarF.t();
        m9.t.c(tVarT, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        this.f6955r = tVar.E(tVarT, 0, bVar, this);
        int size2 = (dVarF.size() + size) - bVar.a();
        if (size != size2) {
            p(size2);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.f6956s = null;
        t tVarG = this.f6955r.G(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (tVarG == null) {
            tVarG = t.f6970e.a();
            m9.t.c(tVarG, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.f6955r = tVarG;
        return this.f6956s;
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int size = size();
        t tVarH = this.f6955r.H(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (tVarH == null) {
            tVarH = t.f6970e.a();
            m9.t.c(tVarH, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>");
        }
        this.f6955r = tVarH;
        return size != size();
    }
}

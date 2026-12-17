package c1;

import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d extends z8.f implements Map, n9.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final a f6945s = new a(null);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f6946t = 8;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final d f6947u = new d(t.f6970e.a(), 0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final t f6948q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f6949r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final d a() {
            d dVar = d.f6947u;
            m9.t.c(dVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMap.Companion.emptyOf>");
            return dVar;
        }

        private a() {
        }
    }

    public d(t tVar, int i10) {
        this.f6948q = tVar;
        this.f6949r = i10;
    }

    private final a1.e r() {
        return new n(this);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f6948q.k(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // z8.f
    public final Set f() {
        return r();
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f6948q.o(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // z8.f
    public int j() {
        return this.f6949r;
    }

    @Override // z8.f
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public a1.e h() {
        return new p(this);
    }

    public final t t() {
        return this.f6948q;
    }

    @Override // z8.f
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public a1.b k() {
        return new r(this);
    }

    public d v(Object obj, Object obj2) {
        t.b bVarP = this.f6948q.P(obj != null ? obj.hashCode() : 0, obj, obj2, 0);
        return bVarP == null ? this : new d(bVarP.a(), size() + bVarP.b());
    }

    public d w(Object obj) {
        t tVarQ = this.f6948q.Q(obj != null ? obj.hashCode() : 0, obj, 0);
        if (this.f6948q == tVarQ) {
            return this;
        }
        return tVarQ == null ? f6945s.a() : new d(tVarQ, size() - 1);
    }
}

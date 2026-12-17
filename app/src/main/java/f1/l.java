package f1;

import x0.f0;
import x0.l0;
import x0.s5;
import x0.y2;
import x0.z2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends c1.d implements z2 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final b f9953v = new b(null);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f9954w = 8;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final l f9955x;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends c1.f implements z2.a {

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private l f9956v;

        public a(l lVar) {
            super(lVar);
            this.f9956v = lVar;
        }

        @Override // c1.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsKey(Object obj) {
            if (obj instanceof f0) {
                return s((f0) obj);
            }
            return false;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public final /* bridge */ boolean containsValue(Object obj) {
            if (obj instanceof s5) {
                return t((s5) obj);
            }
            return false;
        }

        @Override // c1.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object get(Object obj) {
            if (obj instanceof f0) {
                return u((f0) obj);
            }
            return null;
        }

        @Override // java.util.Map
        public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
            return !(obj instanceof f0) ? obj2 : v((f0) obj, (s5) obj2);
        }

        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public l r() {
            l lVar;
            if (j() == this.f9956v.t()) {
                lVar = this.f9956v;
            } else {
                o(new e1.e());
                lVar = new l(j(), size());
            }
            this.f9956v = lVar;
            return lVar;
        }

        @Override // c1.f
        public l f() {
            return r();
        }

        @Override // x0.z2.a
        public z2 build() {
            return r();
        }

        @Override // c1.f, java.util.AbstractMap, java.util.Map
        public final /* bridge */ /* synthetic */ Object remove(Object obj) {
            if (obj instanceof f0) {
                return w((f0) obj);
            }
            return null;
        }

        public /* bridge */ boolean s(f0 f0Var) {
            return super.containsKey(f0Var);
        }

        public /* bridge */ boolean t(s5 s5Var) {
            return super.containsValue(s5Var);
        }

        public /* bridge */ s5 u(f0 f0Var) {
            return (s5) super.get(f0Var);
        }

        public /* bridge */ s5 v(f0 f0Var, s5 s5Var) {
            return (s5) super.getOrDefault(f0Var, s5Var);
        }

        public /* bridge */ s5 w(f0 f0Var) {
            return (s5) super.remove(f0Var);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        public final l a() {
            return l.f9955x;
        }

        private b() {
        }
    }

    static {
        c1.t tVarA = c1.t.f6970e.a();
        m9.t.c(tVarA, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.ValueHolder<kotlin.Any?>>");
        f9955x = new l(tVarA, 0);
    }

    public l(c1.t tVar, int i10) {
        super(tVar, i10);
    }

    public /* bridge */ boolean A(s5 s5Var) {
        return super.containsValue(s5Var);
    }

    public /* bridge */ s5 B(f0 f0Var) {
        return (s5) super.get(f0Var);
    }

    public /* bridge */ s5 C(f0 f0Var, s5 s5Var) {
        return (s5) super.getOrDefault(f0Var, s5Var);
    }

    @Override // x0.g0
    public /* synthetic */ Object a(f0 f0Var) {
        return y2.a(this, f0Var);
    }

    @Override // x0.k0
    public Object c(f0 f0Var) {
        return l0.b(this, f0Var);
    }

    @Override // c1.d, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof f0) {
            return z((f0) obj);
        }
        return false;
    }

    @Override // z8.f, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof s5) {
            return A((s5) obj);
        }
        return false;
    }

    @Override // c1.d, java.util.Map
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        if (obj instanceof f0) {
            return B((f0) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof f0) ? obj2 : C((f0) obj, (s5) obj2);
    }

    @Override // x0.z2
    public z2 l(f0 f0Var, s5 s5Var) {
        c1.t.b bVarP = t().P(f0Var.hashCode(), f0Var, s5Var, 0);
        return bVarP == null ? this : new l(bVarP.a(), size() + bVarP.b());
    }

    @Override // x0.z2
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public a builder() {
        return new a(this);
    }

    public /* bridge */ boolean z(f0 f0Var) {
        return super.containsKey(f0Var);
    }
}

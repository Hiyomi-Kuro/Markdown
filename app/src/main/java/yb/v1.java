package yb;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v1 extends d2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f24021c = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: yb.v1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0408a extends v1 {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Map f24022d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ boolean f24023e;

            C0408a(Map map, boolean z10) {
                this.f24022d = map;
                this.f24023e = z10;
            }

            @Override // yb.d2
            public boolean a() {
                return this.f24023e;
            }

            @Override // yb.d2
            public boolean f() {
                return this.f24022d.isEmpty();
            }

            @Override // yb.v1
            public a2 k(u1 u1Var) {
                m9.t.e(u1Var, "key");
                return (a2) this.f24022d.get(u1Var);
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public static /* synthetic */ v1 e(a aVar, Map map, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return aVar.d(map, z10);
        }

        public final d2 a(r0 r0Var) {
            m9.t.e(r0Var, "kotlinType");
            return b(r0Var.T0(), r0Var.R0());
        }

        public final d2 b(u1 u1Var, List list) {
            m9.t.e(u1Var, "typeConstructor");
            m9.t.e(list, "arguments");
            List listA = u1Var.a();
            m9.t.d(listA, "getParameters(...)");
            ca.l1 l1Var = (ca.l1) z8.u.o0(listA);
            if (l1Var == null || !l1Var.q0()) {
                return new m0(listA, list);
            }
            List listA2 = u1Var.a();
            m9.t.d(listA2, "getParameters(...)");
            ArrayList arrayList = new ArrayList(z8.u.w(listA2, 10));
            Iterator it = listA2.iterator();
            while (it.hasNext()) {
                arrayList.add(((ca.l1) it.next()).o());
            }
            return e(this, z8.p0.r(z8.u.R0(arrayList, list)), false, 2, null);
        }

        public final v1 c(Map map) {
            m9.t.e(map, "map");
            return e(this, map, false, 2, null);
        }

        public final v1 d(Map map, boolean z10) {
            m9.t.e(map, "map");
            return new C0408a(map, z10);
        }

        private a() {
        }
    }

    public static final d2 i(u1 u1Var, List list) {
        return f24021c.b(u1Var, list);
    }

    public static final v1 j(Map map) {
        return f24021c.c(map);
    }

    @Override // yb.d2
    public a2 e(r0 r0Var) {
        m9.t.e(r0Var, "key");
        return k(r0Var.T0());
    }

    public abstract a2 k(u1 u1Var);
}

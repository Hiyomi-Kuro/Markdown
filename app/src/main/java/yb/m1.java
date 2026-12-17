package yb;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f23945e = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m1 f23946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ca.k1 f23947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f23948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f23949d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final m1 a(m1 m1Var, ca.k1 k1Var, List list) {
            m9.t.e(k1Var, "typeAliasDescriptor");
            m9.t.e(list, "arguments");
            List listA = k1Var.o().a();
            m9.t.d(listA, "getParameters(...)");
            ArrayList arrayList = new ArrayList(z8.u.w(listA, 10));
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                arrayList.add(((ca.l1) it.next()).a());
            }
            return new m1(m1Var, k1Var, list, z8.p0.r(z8.u.R0(arrayList, list)), null);
        }

        private a() {
        }
    }

    public /* synthetic */ m1(m1 m1Var, ca.k1 k1Var, List list, Map map, m9.k kVar) {
        this(m1Var, k1Var, list, map);
    }

    public final List a() {
        return this.f23948c;
    }

    public final ca.k1 b() {
        return this.f23947b;
    }

    public final a2 c(u1 u1Var) {
        m9.t.e(u1Var, "constructor");
        ca.h hVarD = u1Var.d();
        if (hVarD instanceof ca.l1) {
            return (a2) this.f23949d.get(hVarD);
        }
        return null;
    }

    public final boolean d(ca.k1 k1Var) {
        m9.t.e(k1Var, "descriptor");
        if (m9.t.a(this.f23947b, k1Var)) {
            return true;
        }
        m1 m1Var = this.f23946a;
        return m1Var != null ? m1Var.d(k1Var) : false;
    }

    private m1(m1 m1Var, ca.k1 k1Var, List list, Map map) {
        this.f23946a = m1Var;
        this.f23947b = k1Var;
        this.f23948c = list;
        this.f23949d = map;
    }
}

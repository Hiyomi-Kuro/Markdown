package yb;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class q1 extends fc.e implements Iterable, n9.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f23977q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final q1 f23978r = new q1(z8.u.l());

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends fc.z {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        @Override // fc.z
        public int c(ConcurrentHashMap concurrentHashMap, String str, l9.l lVar) {
            int iIntValue;
            m9.t.e(concurrentHashMap, "<this>");
            m9.t.e(str, "key");
            m9.t.e(lVar, "compute");
            Integer num = (Integer) concurrentHashMap.get(str);
            if (num != null) {
                return num.intValue();
            }
            synchronized (concurrentHashMap) {
                try {
                    Integer num2 = (Integer) concurrentHashMap.get(str);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        Object objM = lVar.m(str);
                        concurrentHashMap.putIfAbsent(str, Integer.valueOf(((Number) objM).intValue()));
                        iIntValue = ((Number) objM).intValue();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return iIntValue;
        }

        public final q1 j(List list) {
            m9.t.e(list, "attributes");
            return list.isEmpty() ? k() : new q1(list, null);
        }

        public final q1 k() {
            return q1.f23978r;
        }

        private a() {
        }

        public static final java.util.Collection i(a aVar) {
            return aVar.h();
        }
    }

    public /* synthetic */ q1(List list, m9.k kVar) {
        this(list);
    }

    @Override // fc.a
    protected fc.z h() {
        return f23977q;
    }

    public final q1 s(q1 q1Var) {
        o1 o1VarA;
        m9.t.e(q1Var, "other");
        if (isEmpty() && q1Var.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = a.i(f23977q).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            o1 o1Var = (o1) e().get(iIntValue);
            o1 o1Var2 = (o1) q1Var.e().get(iIntValue);
            if (o1Var == null) {
                o1VarA = o1Var2 != null ? o1Var2.a(o1Var) : null;
            } else {
                o1VarA = o1Var.a(o1Var2);
            }
            ic.a.a(arrayList, o1VarA);
        }
        return f23977q.j(arrayList);
    }

    public final boolean t(o1 o1Var) {
        m9.t.e(o1Var, "attribute");
        return e().get(f23977q.f(o1Var.b())) != null;
    }

    public final q1 u(q1 q1Var) {
        o1 o1VarC;
        m9.t.e(q1Var, "other");
        if (isEmpty() && q1Var.isEmpty()) {
            return this;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = a.i(f23977q).iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            o1 o1Var = (o1) e().get(iIntValue);
            o1 o1Var2 = (o1) q1Var.e().get(iIntValue);
            if (o1Var == null) {
                o1VarC = o1Var2 != null ? o1Var2.c(o1Var) : null;
            } else {
                o1VarC = o1Var.c(o1Var2);
            }
            ic.a.a(arrayList, o1VarC);
        }
        return f23977q.j(arrayList);
    }

    public final q1 v(o1 o1Var) {
        m9.t.e(o1Var, "attribute");
        if (t(o1Var)) {
            return this;
        }
        if (isEmpty()) {
            return new q1(o1Var);
        }
        return f23977q.j(z8.u.v0(z8.u.J0(this), o1Var));
    }

    public final q1 w(o1 o1Var) {
        m9.t.e(o1Var, "attribute");
        if (!isEmpty()) {
            fc.c cVarE = e();
            ArrayList arrayList = new ArrayList();
            for (Object obj : cVarE) {
                if (!m9.t.a((o1) obj, o1Var)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() != e().e()) {
                return f23977q.j(arrayList);
            }
        }
        return this;
    }

    private q1(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            o1 o1Var = (o1) it.next();
            m(o1Var.b(), o1Var);
        }
    }

    private q1(o1 o1Var) {
        this(z8.u.e(o1Var));
    }
}

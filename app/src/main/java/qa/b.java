package qa;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f16865c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f16866d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f16867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap f16868b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (c cVar : c.values()) {
            String strF = cVar.f();
            if (linkedHashMap.get(strF) == null) {
                linkedHashMap.put(strF, cVar);
            }
        }
        f16866d = linkedHashMap;
    }

    public b(e0 e0Var) {
        m9.t.e(e0Var, "javaTypeEnhancementState");
        this.f16867a = e0Var;
        this.f16868b = new ConcurrentHashMap();
    }

    private final Set b(Set set) {
        return set.contains(c.TYPE_USE) ? x0.j(x0.i(z8.n.N0(c.values()), c.TYPE_PARAMETER_BOUNDS), set) : set;
    }

    private final w e(Object obj) {
        ya.m mVarI;
        w wVarU = u(obj);
        if (wVarU != null) {
            return wVarU;
        }
        y8.v vVarW = w(obj);
        if (vVarW == null) {
            return null;
        }
        Object objA = vVarW.a();
        Set set = (Set) vVarW.b();
        p0 p0VarT = t(obj);
        if (p0VarT == null) {
            p0VarT = s(objA);
        }
        if (p0VarT.g() || (mVarI = i(objA, qa.a.f16864p)) == null) {
            return null;
        }
        return new w(ya.m.b(mVarI, null, p0VarT.i(), 1, null), set, false, false, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(Object obj) {
        m9.t.e(obj, "$this$extractNullability");
        return false;
    }

    private final ya.m i(Object obj, l9.l lVar) {
        ya.m mVarQ;
        ya.m mVarQ2 = q(obj, ((Boolean) lVar.m(obj)).booleanValue());
        if (mVarQ2 != null) {
            return mVarQ2;
        }
        Object objV = v(obj);
        if (objV == null) {
            return null;
        }
        p0 p0VarS = s(obj);
        if (p0VarS.g() || (mVarQ = q(objV, ((Boolean) lVar.m(objV)).booleanValue())) == null) {
            return null;
        }
        return ya.m.b(mVarQ, null, p0VarS.i(), 1, null);
    }

    private final Object j(Object obj, gb.c cVar) {
        for (Object obj2 : m(obj)) {
            if (m9.t.a(k(obj2), cVar)) {
                return obj2;
            }
        }
        return null;
    }

    private final boolean n(Object obj, gb.c cVar) {
        Iterable iterableM = m(obj);
        if ((iterableM instanceof Collection) && ((Collection) iterableM).isEmpty()) {
            return false;
        }
        Iterator it = iterableM.iterator();
        while (it.hasNext()) {
            if (m9.t.a(k(it.next()), cVar)) {
                return true;
            }
        }
        return false;
    }

    /* String-switch branches restored from DEX q(Ljava/lang/Object;Z)Lya/m;. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ya.m q(Object obj, boolean z10) {
        ya.l lVar;
        gb.c cVarK = k(obj);
        if (cVarK == null) {
            return null;
        }
        p0 p0Var = (p0) this.f16867a.b().m(cVarK);
        if (p0Var.g()) {
            return null;
        }
        if (k0.m().contains(cVarK)) {
            lVar = ya.l.NOT_NULL;
        } else if (k0.n().contains(cVarK)) {
            lVar = ya.l.NULLABLE;
        } else if (k0.b().contains(cVarK)) {
            lVar = ya.l.FORCE_FLEXIBILITY;
        } else {
            if (!m9.t.a(cVarK, k0.c())) {
                return null;
            }
            String str = (String) z8.u.c0(c(obj, false));
            if (str != null) {
                switch (str.hashCode()) {
                    case 73135176:
                        if (!str.equals("MAYBE")) {
                            return null;
                        }
                        lVar = ya.l.NULLABLE;
                        break;
                    case 74175084:
                        if (!str.equals("NEVER")) {
                            return null;
                        }
                        lVar = ya.l.NULLABLE;
                        break;
                    case 433141802:
                        if (str.equals("UNKNOWN")) {
                            lVar = ya.l.FORCE_FLEXIBILITY;
                            break;
                        }
                        return null;
                    case 1933739535:
                        if (str.equals("ALWAYS")) {
                            lVar = ya.l.NOT_NULL;
                            break;
                        }
                        return null;
                    default:
                        return null;
                }
            } else {
                lVar = ya.l.NOT_NULL;
            }
        }
        return new ya.m(lVar, p0Var.i() || z10);
    }

    private final p0 r(Object obj) {
        gb.c cVarK = k(obj);
        return (cVarK == null || !x.b().containsKey(cVarK)) ? s(obj) : (p0) this.f16867a.b().m(cVarK);
    }

    private final p0 s(Object obj) {
        p0 p0VarT = t(obj);
        return p0VarT != null ? p0VarT : this.f16867a.c().c();
    }

    private final p0 t(Object obj) {
        Iterable iterableC;
        String str;
        p0 p0Var = (p0) this.f16867a.c().e().get(k(obj));
        if (p0Var != null) {
            return p0Var;
        }
        Object objJ = j(obj, k0.p());
        if (objJ == null || (iterableC = c(objJ, false)) == null || (str = (String) z8.u.c0(iterableC)) == null) {
            return null;
        }
        p0 p0VarD = this.f16867a.c().d();
        if (p0VarD != null) {
            return p0VarD;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -2137067054) {
            if (iHashCode != -1838656823) {
                if (iHashCode == 2656902 && str.equals("WARN")) {
                    return p0.WARN;
                }
            } else if (str.equals("STRICT")) {
                return p0.STRICT;
            }
        } else if (str.equals("IGNORE")) {
            return p0.IGNORE;
        }
        return null;
    }

    private final w u(Object obj) {
        w wVar;
        if (this.f16867a.a() || (wVar = (w) x.a().get(k(obj))) == null) {
            return null;
        }
        p0 p0VarR = r(obj);
        if (p0VarR == p0.IGNORE) {
            p0VarR = null;
        }
        if (p0VarR == null) {
            return null;
        }
        return w.b(wVar, ya.m.b(wVar.d(), null, p0VarR.i(), 1, null), null, false, false, 14, null);
    }

    private final y8.v w(Object obj) {
        Object objJ;
        Object next;
        if (this.f16867a.c().f() || (objJ = j(obj, k0.g())) == null) {
            return null;
        }
        Iterator it = m(obj).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (v(next) == null);
        if (next == null) {
            return null;
        }
        Iterable iterableC = c(objJ, true);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = iterableC.iterator();
        while (it2.hasNext()) {
            c cVar = (c) f16866d.get((String) it2.next());
            if (cVar != null) {
                linkedHashSet.add(cVar);
            }
        }
        return new y8.v(next, b(linkedHashSet));
    }

    protected abstract Iterable c(Object obj, boolean z10);

    public final f0 d(f0 f0Var, Iterable iterable) {
        EnumMap enumMapB;
        m9.t.e(iterable, "annotations");
        if (!this.f16867a.a()) {
            ArrayList<w> arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                w wVarE = e(it.next());
                if (wVarE != null) {
                    arrayList.add(wVarE);
                }
            }
            if (!arrayList.isEmpty()) {
                EnumMap enumMap = new EnumMap(c.class);
                for (w wVar : arrayList) {
                    for (c cVar : (java.lang.Iterable<c>) wVar.e()) {
                        if (enumMap.containsKey(cVar) && o()) {
                            w wVar2 = (w) enumMap.get(cVar);
                            if (wVar2 != null) {
                                ya.m mVarD = wVar2.d();
                                ya.m mVarD2 = wVar.d();
                                if (!m9.t.a(mVarD2, mVarD) && (!mVarD2.d() || mVarD.d())) {
                                    wVar2 = (mVarD2.d() || !mVarD.d()) ? null : wVar;
                                }
                                enumMap.put(cVar, wVar2);
                            }
                        } else {
                            enumMap.put(cVar, wVar);
                        }
                    }
                }
                EnumMap enumMap2 = (f0Var == null || (enumMapB = f0Var.b()) == null) ? new EnumMap(c.class) : new EnumMap(enumMapB);
                boolean z10 = false;
                for (Object entryObject : enumMap.entrySet()) {
                    Map.Entry entry = (Map.Entry) entryObject;
                    c cVar2 = (c) entry.getKey();
                    w wVar3 = (w) entry.getValue();
                    if (wVar3 != null) {
                        enumMap2.put(cVar2, wVar3);
                        z10 = true;
                    }
                }
                if (z10) {
                    return new f0(enumMap2);
                }
            }
        }
        return f0Var;
    }

    public final ya.j g(Iterable iterable) {
        ya.j jVar;
        m9.t.e(iterable, "annotations");
        Iterator it = iterable.iterator();
        ya.j jVar2 = null;
        while (it.hasNext()) {
            gb.c cVarK = k(it.next());
            if (z8.u.V(k0.o(), cVarK)) {
                jVar = ya.j.READ_ONLY;
            } else if (z8.u.V(k0.l(), cVarK)) {
                jVar = ya.j.MUTABLE;
            } else {
                continue;
            }
            if (jVar2 != null && jVar2 != jVar) {
                return null;
            }
            jVar2 = jVar;
        }
        return jVar2;
    }

    public final ya.m h(Iterable iterable, l9.l lVar) {
        m9.t.e(iterable, "annotations");
        m9.t.e(lVar, "forceWarning");
        Iterator it = iterable.iterator();
        ya.m mVar = null;
        while (it.hasNext()) {
            ya.m mVarI = i(it.next(), lVar);
            if (mVar != null) {
                if (mVarI != null && !m9.t.a(mVarI, mVar) && (!mVarI.d() || mVar.d())) {
                    if (mVarI.d() || !mVar.d()) {
                        return null;
                    }
                }
            }
            mVar = mVarI;
        }
        return mVar;
    }

    protected abstract gb.c k(Object obj);

    protected abstract Object l(Object obj);

    protected abstract Iterable m(Object obj);

    public abstract boolean o();

    public final boolean p(Object obj) {
        m9.t.e(obj, "annotation");
        Object objJ = j(obj, z9.o.a.H);
        if (objJ == null) {
            return false;
        }
        Iterable iterableC = c(objJ, false);
        if ((iterableC instanceof Collection) && ((Collection) iterableC).isEmpty()) {
            return false;
        }
        Iterator it = iterableC.iterator();
        while (it.hasNext()) {
            if (m9.t.a((String) it.next(), "TYPE")) {
                return true;
            }
        }
        return false;
    }

    public final Object v(Object obj) {
        Object objV;
        m9.t.e(obj, "annotation");
        if (this.f16867a.c().f()) {
            return null;
        }
        if (z8.u.V(k0.a(), k(obj)) || n(obj, k0.f())) {
            return obj;
        }
        if (!n(obj, k0.h())) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.f16868b;
        Object objL = l(obj);
        Object obj2 = concurrentHashMap.get(objL);
        if (obj2 != null) {
            return obj2;
        }
        Iterator it = m(obj).iterator();
        do {
            if (!it.hasNext()) {
                objV = null;
                break;
            }
            objV = v(it.next());
        } while (objV == null);
        if (objV == null) {
            return null;
        }
        Object objPutIfAbsent = concurrentHashMap.putIfAbsent(objL, objV);
        return objPutIfAbsent == null ? objV : objPutIfAbsent;
    }
}

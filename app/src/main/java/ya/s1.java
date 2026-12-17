package ya;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final da.h f23850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f23851b;

    public static final g c() {
        return f23851b;
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23852a;

        static {
            int[] iArr = new int[l.values().length];
            try {
                iArr[l.NULLABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l.NOT_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f23852a = iArr;
        }
    }

    static {
        gb.c cVar = qa.j0.f16940v;
        m9.t.d(cVar, "ENHANCED_NULLABILITY_ANNOTATION");
        f23850a = new g(cVar);
        gb.c cVar2 = qa.j0.f16941w;
        m9.t.d(cVar2, "ENHANCED_MUTABILITY_ANNOTATION");
        f23851b = new g(cVar2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final da.h e(List list) {
        int size = list.size();
        if (size != 0) {
            return size != 1 ? new da.o(z8.u.J0(list)) : (da.h) z8.u.x0(list);
        }
        throw new IllegalStateException("At least one Annotations object expected");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ca.h f(ca.h hVar, i iVar, p1 p1Var) {
        ba.d dVar = ba.d.f6309a;
        if (!q1.a(p1Var) || !(hVar instanceof ca.e)) {
            return null;
        }
        if (iVar.e() == j.READ_ONLY && p1Var == p1.FLEXIBLE_LOWER) {
            ca.e eVar = (ca.e) hVar;
            if (dVar.c(eVar)) {
                return dVar.a(eVar);
            }
        }
        if (iVar.e() == j.MUTABLE && p1Var == p1.FLEXIBLE_UPPER) {
            ca.e eVar2 = (ca.e) hVar;
            if (dVar.d(eVar2)) {
                return dVar.b(eVar2);
            }
        }
        return null;
    }

    public static final da.h g() {
        return f23850a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean h(i iVar, p1 p1Var) {
        if (!q1.a(p1Var)) {
            return null;
        }
        l lVarF = iVar.f();
        int i10 = lVarF == null ? -1 : a.f23852a[lVarF.ordinal()];
        if (i10 == 1) {
            return Boolean.TRUE;
        }
        if (i10 != 2) {
            return null;
        }
        return Boolean.FALSE;
    }

    public static final boolean i(yb.r0 r0Var) {
        m9.t.e(r0Var, "<this>");
        return t1.c(zb.__NativeAlias_s_c65d8a.f24666a, r0Var);
    }
}

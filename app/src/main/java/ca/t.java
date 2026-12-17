package ca;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.ServiceLoader;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f7185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f7186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f7187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u f7188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final u f7189e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final u f7190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final u f7191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f7192h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u f7193i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Set f7194j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Map f7195k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final u f7196l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final sb.g f7197m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final sb.g f7198n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final sb.g f7199o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final fc.l f7200p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final Map f7201q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements sb.g {
        a() {
        }

        @Override // sb.g
        public yb.r0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b implements sb.g {
        b() {
        }

        @Override // sb.g
        public yb.r0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c implements sb.g {
        c() {
        }

        @Override // sb.g
        public yb.r0 getType() {
            throw new IllegalStateException("This method should not be called");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class d extends r {
        d(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "what";
            } else if (i10 != 2) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "isVisible";
            } else {
                objArr[2] = "hasContainingSourceFile";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private boolean h(m mVar) {
            if (mVar == null) {
                g(0);
            }
            return kb.i.j(mVar) != h1.f7162a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ca.u
        public boolean e(sb.g gVar, q qVar, m mVar, boolean z10) {
            if (qVar == null) {
                g(1);
            }
            if (mVar == null) {
                g(2);
            }
            if (kb.i.J(qVar) && h(mVar)) {
                return t.f(qVar, mVar);
            }
            if (qVar instanceof ca.l) {
                ca.i iVarB = ((ca.l) qVar).b();
                if (z10 && kb.i.G(iVarB) && kb.i.J(iVarB) && (mVar instanceof ca.l) && kb.i.J(mVar.b()) && t.f(qVar, mVar)) {
                    return true;
                }
            }
            ca.m mVar2 = qVar;
            while (mVar2 != null) {
                mVar2 = mVar2.b();
                if (((mVar2 instanceof ca.e) && !kb.i.x(mVar2)) || (mVar2 instanceof n0)) {
                    break;
                }
            }
            if (mVar2 == null) {
                return false;
            }
            while (mVar != null) {
                if (mVar2 == mVar) {
                    return true;
                }
                if (mVar instanceof n0) {
                    return (mVar2 instanceof n0) && ((n0) mVar2).e().equals(((n0) mVar).e()) && kb.i.b(mVar, mVar2);
                }
                mVar = mVar.b();
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class e extends r {
        e(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$2";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // ca.u
        public boolean e(sb.g gVar, q qVar, m mVar, boolean z10) {
            m mVarQ;
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            if (t.f7185a.e(gVar, qVar, mVar, z10)) {
                if (gVar == t.f7198n) {
                    return true;
                }
                if (gVar != t.f7197m && (mVarQ = kb.i.q(qVar, ca.e.class)) != null && (gVar instanceof sb.h)) {
                    return ((sb.h) gVar).v().a().equals(mVarQ.a());
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class f extends r {
        f(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "from";
            } else if (i10 == 2) {
                objArr[0] = "whatDeclaration";
            } else if (i10 != 3) {
                objArr[0] = "what";
            } else {
                objArr[0] = "fromClass";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
            if (i10 == 2 || i10 == 3) {
                objArr[2] = "doesReceiverFitForProtectedVisibility";
            } else {
                objArr[2] = "isVisible";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private boolean h(sb.g gVar, q qVar, ca.e eVar) {
            if (qVar == null) {
                g(2);
            }
            if (eVar == null) {
                g(3);
            }
            if (gVar == t.f7199o) {
                return false;
            }
            if (!(qVar instanceof ca.b) || (qVar instanceof ca.l) || gVar == t.f7198n) {
                return true;
            }
            if (gVar == t.f7197m || gVar == null) {
                return false;
            }
            yb.r0 type = gVar.getType();
            return kb.i.I(type, eVar) || yb.e0.a(type);
        }

        @Override // ca.u
        public boolean e(sb.g gVar, q qVar, m mVar, boolean z10) {
            ca.e eVar;
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            ca.e eVar2 = (ca.e) kb.i.q(qVar, ca.e.class);
            ca.e eVar3 = (ca.e) kb.i.r(mVar, ca.e.class, false);
            if (eVar3 == null) {
                return false;
            }
            if (eVar2 != null && kb.i.x(eVar2) && (eVar = (ca.e) kb.i.q(eVar2, ca.e.class)) != null && kb.i.H(eVar3, eVar)) {
                return true;
            }
            q qVarM = kb.i.M(qVar);
            ca.e eVar4 = (ca.e) kb.i.q(qVarM, ca.e.class);
            if (eVar4 == null) {
                return false;
            }
            if (kb.i.H(eVar3, eVar4) && h(gVar, qVarM, eVar3)) {
                return true;
            }
            return e(gVar, qVar, eVar3.b(), z10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class g extends r {
        g(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$4";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // ca.u
        public boolean e(sb.g gVar, q qVar, m mVar, boolean z10) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            if (kb.i.g(mVar).B0(kb.i.g(qVar))) {
                return t.f7200p.a(qVar, mVar);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class h extends r {
        h(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$5";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // ca.u
        public boolean e(sb.g gVar, q qVar, m mVar, boolean z10) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class i extends r {
        i(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$6";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // ca.u
        public boolean e(sb.g gVar, q qVar, m mVar, boolean z10) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            throw new IllegalStateException("This method shouldn't be invoked for LOCAL visibility");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class j extends r {
        j(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$7";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // ca.u
        public boolean e(sb.g gVar, q qVar, m mVar, boolean z10) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            throw new IllegalStateException("Visibility is unknown yet");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class k extends r {
        k(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$8";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // ca.u
        public boolean e(sb.g gVar, q qVar, m mVar, boolean z10) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class l extends r {
        l(w1 w1Var) {
            super(w1Var);
        }

        private static /* synthetic */ void g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "what";
            } else {
                objArr[0] = "from";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$9";
            objArr[2] = "isVisible";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // ca.u
        public boolean e(sb.g gVar, q qVar, m mVar, boolean z10) {
            if (qVar == null) {
                g(0);
            }
            if (mVar == null) {
                g(1);
            }
            return false;
        }
    }

    static {
        d dVar = new d(v1.e.f7210c);
        f7185a = dVar;
        e eVar = new e(v1.f.f7211c);
        f7186b = eVar;
        f fVar = new f(v1.g.f7212c);
        f7187c = fVar;
        g gVar = new g(v1.b.f7207c);
        f7188d = gVar;
        h hVar = new h(v1.h.f7213c);
        f7189e = hVar;
        i iVar = new i(v1.d.f7209c);
        f7190f = iVar;
        j jVar = new j(v1.a.f7206c);
        f7191g = jVar;
        k kVar = new k(v1.c.f7208c);
        f7192h = kVar;
        l lVar = new l(v1.i.f7214c);
        f7193i = lVar;
        f7194j = Collections.unmodifiableSet(z8.x0.g(dVar, eVar, gVar, iVar));
        HashMap mapE = ic.a.e(4);
        mapE.put(eVar, 0);
        mapE.put(dVar, 0);
        mapE.put(gVar, 1);
        mapE.put(fVar, 1);
        mapE.put(hVar, 2);
        f7195k = Collections.unmodifiableMap(mapE);
        f7196l = hVar;
        f7197m = new a();
        f7198n = new b();
        f7199o = new c();
        Iterator it = ServiceLoader.load(fc.l.class, fc.l.class.getClassLoader()).iterator();
        f7200p = it.hasNext() ? (fc.l) it.next() : fc.l.a.f10552a;
        f7201q = new HashMap();
        i(dVar);
        i(eVar);
        i(fVar);
        i(gVar);
        i(hVar);
        i(iVar);
        i(jVar);
        i(kVar);
        i(lVar);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003a  */
    private static /* synthetic */ void a(int i10) {
        String str = i10 != 16 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i10 != 16 ? 3 : 2];
        if (i10 != 1 && i10 != 3 && i10 != 5 && i10 != 7) {
            switch (i10) {
                case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                    objArr[0] = "from";
                    break;
                case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                case 12:
                    objArr[0] = "first";
                    break;
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                case 13:
                    objArr[0] = "second";
                    break;
                case 14:
                case 15:
                    objArr[0] = "visibility";
                    break;
                case 16:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
                    break;
                default:
                    objArr[0] = "what";
                    break;
            }
        } else {
            objArr[0] = "from";
        }
        if (i10 != 16) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities";
        } else {
            objArr[1] = "toDescriptorVisibility";
        }
        switch (i10) {
            case 2:
            case 3:
                objArr[2] = "isVisibleIgnoringReceiver";
                break;
            case 4:
            case 5:
                objArr[2] = "isVisibleWithAnyReceiver";
                break;
            case 6:
            case 7:
                objArr[2] = "inSameFile";
                break;
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[2] = "findInvisibleMember";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[2] = "compareLocal";
                break;
            case 12:
            case 13:
                objArr[2] = "compare";
                break;
            case 14:
                objArr[2] = "isPrivate";
                break;
            case 15:
                objArr[2] = "toDescriptorVisibility";
                break;
            case 16:
                break;
            default:
                objArr[2] = "isVisible";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 == 16) {
            throw new IllegalStateException(str2);
        }
    }

    public static Integer d(u uVar, u uVar2) {
        if (uVar == null) {
            a(12);
        }
        if (uVar2 == null) {
            a(13);
        }
        Integer numA = uVar.a(uVar2);
        if (numA != null) {
            return numA;
        }
        Integer numA2 = uVar2.a(uVar);
        if (numA2 != null) {
            return Integer.valueOf(-numA2.intValue());
        }
        return null;
    }

    public static q e(sb.g gVar, q qVar, m mVar, boolean z10) {
        q qVarE;
        if (qVar == null) {
            a(8);
        }
        if (mVar == null) {
            a(9);
        }
        for (q qVar2 = (q) qVar.a(); qVar2 != null && qVar2.h() != f7190f; qVar2 = (q) kb.i.q(qVar2, q.class)) {
            if (!qVar2.h().e(gVar, qVar2, mVar, z10)) {
                return qVar2;
            }
        }
        if (!(qVar instanceof fa.q0) || (qVarE = e(gVar, ((fa.q0) qVar).r0(), mVar, z10)) == null) {
            return null;
        }
        return qVarE;
    }

    public static boolean f(m mVar, m mVar2) {
        if (mVar == null) {
            a(6);
        }
        if (mVar2 == null) {
            a(7);
        }
        h1 h1VarJ = kb.i.j(mVar2);
        if (h1VarJ != h1.f7162a) {
            return h1VarJ.equals(kb.i.j(mVar));
        }
        return false;
    }

    public static boolean g(u uVar) {
        if (uVar == null) {
            a(14);
        }
        return uVar == f7185a || uVar == f7186b;
    }

    public static boolean h(q qVar, m mVar, boolean z10) {
        if (qVar == null) {
            a(2);
        }
        if (mVar == null) {
            a(3);
        }
        return e(f7198n, qVar, mVar, z10) == null;
    }

    private static void i(u uVar) {
        f7201q.put(uVar.b(), uVar);
    }

    public static u j(w1 w1Var) {
        if (w1Var == null) {
            a(15);
        }
        u uVar = (u) f7201q.get(w1Var);
        if (uVar != null) {
            return uVar;
        }
        throw new IllegalArgumentException("Inapplicable visibility: " + w1Var);
    }
}

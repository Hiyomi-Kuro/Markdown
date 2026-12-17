package kb;

import ca.b1;
import ca.d0;
import ca.e0;
import ca.l1;
import ca.s1;
import ca.x0;
import ca.y0;
import ca.z;
import fa.j0;
import fa.k0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.ServiceLoader;
import java.util.Set;
import y8.n0;
import yb.l0;
import yb.r0;
import yb.t1;
import yb.u1;
import yb.v0;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.Queue;
import java.util.ServiceLoader;
import java.util.Set;
import y8.n0;
import yb.l0;
import yb.r0;
import yb.t1;
import yb.u1;
import yb.v0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List f13408e = z8.u.J0(ServiceLoader.load(j.class, j.class.getClassLoader()));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final o f13409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final zb.e.a f13410g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zb.g f13411a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zb.f f13412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zb.e.a f13413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l9.p f13414d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements zb.e.a {
        a() {
        }

        private static /* synthetic */ void b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "a";
            } else {
                objArr[0] = "b";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
            objArr[2] = "equals";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // zb.e.a
        public boolean a(u1 u1Var, u1 u1Var2) {
            if (u1Var == null) {
                b(0);
            }
            if (u1Var2 == null) {
                b(1);
            }
            return u1Var.equals(u1Var2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b implements l9.p {
        b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public y8.v u(ca.a aVar, ca.a aVar2) {
            return new y8.v(aVar, aVar2);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((ca.a) codexArg1, (ca.a) codexArg2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c implements l9.l {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ ca.m f13415p;

        c(ca.m mVar) {
            this.f13415p = mVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean m(ca.b bVar) {
            return Boolean.valueOf(bVar.b() == this.f13415p);
        }

        @Override
        public Object m(Object codexArg1) {
            return m((ca.b) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class d implements l9.l {
        d() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ca.b m(ca.b bVar) {
            return bVar;
        }

        @Override
        public Object m(Object codexArg1) {
            return m((ca.b) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class e implements l9.l {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ ca.e f13416p;

        e(ca.e eVar) {
            this.f13416p = eVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean m(ca.b bVar) {
            boolean z10 = false;
            if (!ca.t.g(bVar.h()) && ca.t.h(bVar, this.f13416p, false)) {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }

        @Override
        public Object m(Object codexArg1) {
            return m((ca.b) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class f implements l9.l {
        f() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ca.a m(ca.b bVar) {
            return bVar;
        }

        @Override
        public Object m(Object codexArg1) {
            return m((ca.b) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class g implements l9.l {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ n f13417p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ ca.b f13418q;

        g(n nVar, ca.b bVar) {
            this.f13417p = nVar;
            this.f13418q = bVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public n0 m(ca.b bVar) {
            this.f13417p.b(this.f13418q, bVar);
            return n0.f23721a;
        }

        @Override
        public Object m(Object codexArg1) {
            return m((ca.b) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f13420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f13421c;

        static {
            int[] iArr = new int[e0.values().length];
            f13421c = iArr;
            try {
                iArr[e0.FINAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13421c[e0.SEALED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13421c[e0.OPEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13421c[e0.ABSTRACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[i.a.values().length];
            f13420b = iArr2;
            try {
                iArr2[i.a.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13420b[i.a.CONFLICT.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13420b[i.a.INCOMPATIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[j.b.values().length];
            f13419a = iArr3;
            try {
                iArr3[j.b.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13419a[j.b.INCOMPATIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13419a[j.b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final i f13422c = new i(a.OVERRIDABLE, "SUCCESS");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a f13423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f13424b;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public enum a {
            OVERRIDABLE,
            INCOMPATIBLE,
            CONFLICT
        }

        public i(a aVar, String str) {
            if (aVar == null) {
                a(3);
            }
            if (str == null) {
                a(4);
            }
            this.f13423a = aVar;
            this.f13424b = str;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0031  */
        private static /* synthetic */ void a(int i10) {
            String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 3 : 2];
            if (i10 == 1 || i10 == 2) {
                objArr[0] = "debugMessage";
            } else if (i10 == 3) {
                objArr[0] = "success";
            } else if (i10 != 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
            } else {
                objArr[0] = "debugMessage";
            }
            switch (i10) {
                case 1:
                case 2:
                case 3:
                case 4:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                    break;
                case 5:
                    objArr[1] = "getResult";
                    break;
                case 6:
                    objArr[1] = "getDebugMessage";
                    break;
                default:
                    objArr[1] = "success";
                    break;
            }
            if (i10 == 1) {
                objArr[2] = "incompatible";
            } else if (i10 == 2) {
                objArr[2] = "conflict";
            } else if (i10 == 3 || i10 == 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
                throw new IllegalStateException(str2);
            }
            throw new IllegalArgumentException(str2);
        }

        public static i b(String str) {
            if (str == null) {
                a(2);
            }
            return new i(a.CONFLICT, str);
        }

        public static i d(String str) {
            if (str == null) {
                a(1);
            }
            return new i(a.INCOMPATIBLE, str);
        }

        public static i e() {
            i iVar = f13422c;
            if (iVar == null) {
                a(0);
            }
            return iVar;
        }

        public a c() {
            a aVar = this.f13423a;
            if (aVar == null) {
                a(5);
            }
            return aVar;
        }

        public String toString() {
            return this.f13423a + ": " + this.f13424b;
        }
    }

    static {
        a aVar = new a();
        f13410g = aVar;
        f13409f = new o(aVar, zb.g.a.f24641a, zb.f.a.f24640a, null);
    }

    private o(zb.e.a aVar, zb.g gVar, zb.f fVar, l9.p pVar) {
        if (aVar == null) {
            a(5);
        }
        if (gVar == null) {
            a(6);
        }
        if (fVar == null) {
            a(7);
        }
        this.f13413c = aVar;
        this.f13411a = gVar;
        this.f13412b = fVar;
        this.f13414d = pVar;
    }

    private static boolean A(x0 x0Var, x0 x0Var2) {
        if (x0Var == null || x0Var2 == null) {
            return true;
        }
        return H(x0Var, x0Var2);
    }

    public static boolean B(ca.a aVar, ca.a aVar2) {
        if (aVar == null) {
            a(65);
        }
        if (aVar2 == null) {
            a(66);
        }
        r0 r0VarG = aVar.g();
        r0 r0VarG2 = aVar2.g();
        if (!H(aVar, aVar2)) {
            return false;
        }
        t1 t1VarL = f13409f.l(aVar.getTypeParameters(), aVar2.getTypeParameters());
        if (aVar instanceof z) {
            return G(aVar, r0VarG, aVar2, r0VarG2, t1VarL);
        }
        if (!(aVar instanceof y0)) {
            throw new IllegalArgumentException("Unexpected callable: " + aVar.getClass());
        }
        y0 y0Var = (y0) aVar;
        y0 y0Var2 = (y0) aVar2;
        if (!A(y0Var.j(), y0Var2.j())) {
            return false;
        }
        if (y0Var.l0() && y0Var2.l0()) {
            return yb.g.f23903a.m(t1VarL, r0VarG.W0(), r0VarG2.W0());
        }
        return (y0Var.l0() || !y0Var2.l0()) && G(aVar, r0VarG, aVar2, r0VarG2, t1VarL);
    }

    private static boolean C(ca.a aVar, Collection collection) {
        if (aVar == null) {
            a(69);
        }
        if (collection == null) {
            a(70);
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!B(aVar, (ca.a) it.next())) {
                return false;
            }
        }
        return true;
    }

    private static boolean G(ca.a aVar, r0 r0Var, ca.a aVar2, r0 r0Var2, t1 t1Var) {
        if (aVar == null) {
            a(71);
        }
        if (r0Var == null) {
            a(72);
        }
        if (aVar2 == null) {
            a(73);
        }
        if (r0Var2 == null) {
            a(74);
        }
        if (t1Var == null) {
            a(75);
        }
        return yb.g.f23903a.u(t1Var, r0Var.W0(), r0Var2.W0());
    }

    private static boolean H(ca.q qVar, ca.q qVar2) {
        if (qVar == null) {
            a(67);
        }
        if (qVar2 == null) {
            a(68);
        }
        Integer numD = ca.t.d(qVar.h(), qVar2.h());
        return numD == null || numD.intValue() >= 0;
    }

    public static boolean I(d0 d0Var, d0 d0Var2, boolean z10) {
        if (d0Var == null) {
            a(55);
        }
        if (d0Var2 == null) {
            a(56);
        }
        return !ca.t.g(d0Var2.h()) && ca.t.h(d0Var2, d0Var, z10);
    }

    public static boolean J(ca.a aVar, ca.a aVar2, boolean z10, boolean z11) {
        if (aVar == null) {
            a(13);
        }
        if (aVar2 == null) {
            a(14);
        }
        if (!aVar.equals(aVar2) && kb.g.f13394a.k(aVar.a(), aVar2.a(), z10, z11)) {
            return true;
        }
        ca.a aVarA = aVar2.a();
        Iterator it = kb.i.d(aVar).iterator();
        while (it.hasNext()) {
            if (kb.g.f13394a.k(aVarA, (ca.a) it.next(), z10, z11)) {
                return true;
            }
        }
        return false;
    }

    public static void K(ca.b bVar, l9.l lVar) {
        ca.u uVar;
        if (bVar == null) {
            a(105);
        }
        for (ca.b bVar2 : (java.lang.Iterable<ca.b>) bVar.f()) {
            if (bVar2.h() == ca.t.f7191g) {
                K(bVar2, lVar);
            }
        }
        if (bVar.h() != ca.t.f7191g) {
            return;
        }
        ca.u uVarH = h(bVar);
        if (uVarH == null) {
            if (lVar != null) {
                lVar.m(bVar);
            }
            uVar = ca.t.f7189e;
        } else {
            uVar = uVarH;
        }
        if (bVar instanceof k0) {
            ((k0) bVar).i1(uVar);
            Iterator it = ((y0) bVar).A().iterator();
            while (it.hasNext()) {
                K((x0) it.next(), uVarH == null ? null : lVar);
            }
            return;
        }
        if (bVar instanceof fa.s) {
            ((fa.s) bVar).p1(uVar);
            return;
        }
        j0 j0Var = (j0) bVar;
        j0Var.T0(uVar);
        if (uVar != j0Var.H0().h()) {
            j0Var.R0(false);
        }
    }

    public static Object L(Collection collection, l9.l lVar) {
        Object next;
        if (collection == null) {
            a(76);
        }
        if (lVar == null) {
            a(77);
        }
        if (collection.size() == 1) {
            Object objA0 = z8.u.a0(collection);
            if (objA0 == null) {
                a(78);
            }
            return objA0;
        }
        ArrayList arrayList = new ArrayList(2);
        List listP0 = z8.u.p0(collection, lVar);
        Object objA1 = z8.u.a0(collection);
        ca.a aVar = (ca.a) lVar.m(objA1);
        for (Object obj : collection) {
            ca.a aVar2 = (ca.a) lVar.m(obj);
            if (C(aVar2, listP0)) {
                arrayList.add(obj);
            }
            if (B(aVar2, aVar) && !B(aVar, aVar2)) {
                objA1 = obj;
            }
        }
        if (arrayList.isEmpty()) {
            if (objA1 == null) {
                a(79);
            }
            return objA1;
        }
        if (arrayList.size() == 1) {
            Object objA2 = z8.u.a0(arrayList);
            if (objA2 == null) {
                a(80);
            }
            return objA2;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (l0.b(((ca.a) lVar.m(next)).g()));
        if (next != null) {
            return next;
        }
        Object objA3 = z8.u.a0(arrayList);
        if (objA3 == null) {
            a(82);
        }
        return objA3;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:33:0x0058 A[FALL_THROUGH] */
    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 30 /* 30 */:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            i11 = 3;
                                            break;
                                    }
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    i11 = 2;
                                    break;
                            }
                        case 30 /* 30 */:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            i11 = 2;
                            break;
                    }
                case 24:
                case 25:
                case 26:
                case 27:
                    i11 = 2;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 7:
                objArr[0] = "kotlinTypePreparator";
                break;
            case 2:
                objArr[0] = "customSubtype";
                break;
            case 3:
            case 6:
            default:
                objArr[0] = "kotlinTypeRefiner";
                break;
            case 4:
                objArr[0] = "equalityAxioms";
                break;
            case 5:
                objArr[0] = "axioms";
                break;
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[0] = "candidateSet";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[0] = "transformFirst";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30 /* 30 */:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            case 13:
                objArr[0] = "f";
                break;
            case 14:
                objArr[0] = "g";
                break;
            case 15:
            case 17:
                objArr[0] = "descriptor";
                break;
            case 18:
                objArr[0] = "result";
                break;
            case 19:
            case 22:
            case 28:
            case 38:
                objArr[0] = "superDescriptor";
                break;
            case 20:
            case 23:
            case 29:
            case 39:
                objArr[0] = "subDescriptor";
                break;
            case 40:
                objArr[0] = "firstParameters";
                break;
            case 41:
                objArr[0] = "secondParameters";
                break;
            case 44:
                objArr[0] = "typeInSuper";
                break;
            case 45:
                objArr[0] = "typeInSub";
                break;
            case 46:
            case 49:
            case 75:
                objArr[0] = "typeCheckerState";
                break;
            case 47:
                objArr[0] = "superTypeParameter";
                break;
            case 48:
                objArr[0] = "subTypeParameter";
                break;
            case 50:
                objArr[0] = "name";
                break;
            case 51:
                objArr[0] = "membersFromSupertypes";
                break;
            case 52:
                objArr[0] = "membersFromCurrent";
                break;
            case 53:
            case 59:
            case 62:
            case 84:
            case 87:
            case 94:
                objArr[0] = "current";
                break;
            case 54:
            case 60:
            case 64:
            case 85:
            case 104:
                objArr[0] = "strategy";
                break;
            case 55:
                objArr[0] = "overriding";
                break;
            case 56:
                objArr[0] = "fromSuper";
                break;
            case 57:
                objArr[0] = "fromCurrent";
                break;
            case 58:
                objArr[0] = "descriptorsFromSuper";
                break;
            case 61:
            case 63:
                objArr[0] = "notOverridden";
                break;
            case 65:
            case 67:
            case 71:
                objArr[0] = "a";
                break;
            case 66:
            case 68:
            case 73:
                objArr[0] = "b";
                break;
            case 69:
                objArr[0] = "candidate";
                break;
            case 70:
            case 86:
            case 91:
            case 107:
                objArr[0] = "descriptors";
                break;
            case 72:
                objArr[0] = "aReturnType";
                break;
            case 74:
                objArr[0] = "bReturnType";
                break;
            case 76:
            case 83:
                objArr[0] = "overridables";
                break;
            case 77:
            case 99:
                objArr[0] = "descriptorByHandle";
                break;
            case 92:
                objArr[0] = "classModality";
                break;
            case 95:
                objArr[0] = "toFilter";
                break;
            case 97:
            case 102:
                objArr[0] = "overrider";
                break;
            case 98:
            case 103:
                objArr[0] = "extractFrom";
                break;
            case 100:
                objArr[0] = "onConflict";
                break;
            case 105:
            case 106:
                objArr[0] = "memberDescriptor";
                break;
        }
        if (i10 == 11 || i10 == 12) {
            objArr[1] = "filterOverrides";
        } else if (i10 == 16) {
            objArr[1] = "getOverriddenDeclarations";
        } else if (i10 == 21) {
            objArr[1] = "isOverridableBy";
        } else if (i10 == 93) {
            objArr[1] = "getMinimalModality";
        } else if (i10 == 96) {
            objArr[1] = "filterVisibleFakeOverrides";
        } else if (i10 == 101) {
            objArr[1] = "extractMembersOverridableInBothWays";
        } else if (i10 != 42 && i10 != 43) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                    objArr[1] = "isOverridableBy";
                    break;
                default:
                    switch (i10) {
                        case 30 /* 30 */:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            objArr[1] = "isOverridableByWithoutExternalConditions";
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    objArr[1] = "selectMostSpecificMember";
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            objArr[1] = "determineModalityForFakeOverride";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "createTypeCheckerState";
        }
        switch (i10) {
            case 1:
            case 2:
                objArr[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            case 3:
            case 4:
                objArr[2] = "create";
                break;
            case 5:
            case 6:
            case 7:
                objArr[2] = "<init>";
                break;
            case 8:
                objArr[2] = "filterOutOverridden";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[2] = "filterOverrides";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 16:
            case 21:
            case 24:
            case 25:
            case 26:
            case 27:
            case 30 /* 30 */:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 42:
            case 43:
            case 78:
            case 79:
            case 80:
            case 81:
            case 82:
            case 88:
            case 89:
            case 90:
            case 93:
            case 96:
            case 101:
                break;
            case 13:
            case 14:
                objArr[2] = "overrides";
                break;
            case 15:
                objArr[2] = "getOverriddenDeclarations";
                break;
            case 17:
            case 18:
                objArr[2] = "collectOverriddenDeclarations";
                break;
            case 19:
            case 20:
            case 22:
            case 23:
                objArr[2] = "isOverridableBy";
                break;
            case 28:
            case 29:
                objArr[2] = "isOverridableByWithoutExternalConditions";
                break;
            case 38:
            case 39:
                objArr[2] = "getBasicOverridabilityProblem";
                break;
            case 40:
            case 41:
                objArr[2] = "createTypeCheckerState";
                break;
            case 44:
            case 45:
            case 46:
                objArr[2] = "areTypesEquivalent";
                break;
            case 47:
            case 48:
            case 49:
                objArr[2] = "areTypeParametersEquivalent";
                break;
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
                objArr[2] = "generateOverridesInFunctionGroup";
                break;
            case 55:
            case 56:
                objArr[2] = "isVisibleForOverride";
                break;
            case 57:
            case 58:
            case 59:
            case 60:
                objArr[2] = "extractAndBindOverridesForMember";
                break;
            case 61:
                objArr[2] = "allHasSameContainingDeclaration";
                break;
            case 62:
            case 63:
            case 64:
                objArr[2] = "createAndBindFakeOverrides";
                break;
            case 65:
            case 66:
                objArr[2] = "isMoreSpecific";
                break;
            case 67:
            case 68:
                objArr[2] = "isVisibilityMoreSpecific";
                break;
            case 69:
            case 70:
                objArr[2] = "isMoreSpecificThenAllOf";
                break;
            case 71:
            case 72:
            case 73:
            case 74:
            case 75:
                objArr[2] = "isReturnTypeMoreSpecific";
                break;
            case 76:
            case 77:
                objArr[2] = "selectMostSpecificMember";
                break;
            case 83:
            case 84:
            case 85:
                objArr[2] = "createAndBindFakeOverride";
                break;
            case 86:
            case 87:
                objArr[2] = "determineModalityForFakeOverride";
                break;
            case 91:
            case 92:
                objArr[2] = "getMinimalModality";
                break;
            case 94:
            case 95:
                objArr[2] = "filterVisibleFakeOverrides";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
            case 102:
            case 103:
            case 104:
                objArr[2] = "extractMembersOverridableInBothWays";
                break;
            case 105:
                objArr[2] = "resolveUnknownVisibilityForMember";
                break;
            case 106:
                objArr[2] = "computeVisibilityToInherit";
                break;
            case 107:
                objArr[2] = "findMaxVisibility";
                break;
            default:
                objArr[2] = "createWithTypeRefiner";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 12 && i10 != 16 && i10 != 21 && i10 != 93 && i10 != 96 && i10 != 101 && i10 != 42 && i10 != 43) {
            switch (i10) {
                case 24:
                case 25:
                case 26:
                case 27:
                    break;
                default:
                    switch (i10) {
                        case 30 /* 30 */:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                            break;
                        default:
                            switch (i10) {
                                case 78:
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                    break;
                                default:
                                    switch (i10) {
                                        case 88:
                                        case 89:
                                        case 90:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    private static boolean b(Collection collection) {
        if (collection == null) {
            a(61);
        }
        if (collection.size() < 2) {
            return true;
        }
        return z8.u.T(collection, new c(((ca.b) collection.iterator().next()).b()));
    }

    private static boolean c(l1 l1Var, l1 l1Var2, t1 t1Var) {
        if (l1Var == null) {
            a(47);
        }
        if (l1Var2 == null) {
            a(48);
        }
        if (t1Var == null) {
            a(49);
        }
        List<r0> upperBounds = l1Var.getUpperBounds();
        ArrayList arrayList = new ArrayList(l1Var2.getUpperBounds());
        if (upperBounds.size() != arrayList.size()) {
            return false;
        }
        for (r0 r0Var : upperBounds) {
            ListIterator listIterator = arrayList.listIterator();
            while (listIterator.hasNext()) {
                if (d(r0Var, (r0) listIterator.next(), t1Var)) {
                    listIterator.remove();
                }
            }
            return false;
        }
        return true;
    }

    private static boolean d(r0 r0Var, r0 r0Var2, t1 t1Var) {
        if (r0Var == null) {
            a(44);
        }
        if (r0Var2 == null) {
            a(45);
        }
        if (t1Var == null) {
            a(46);
        }
        if (v0.a(r0Var) && v0.a(r0Var2)) {
            return true;
        }
        return yb.g.f23903a.m(t1Var, r0Var.W0(), r0Var2.W0());
    }

    private static i e(ca.a aVar, ca.a aVar2) {
        if ((aVar.n0() == null) != (aVar2.n0() == null)) {
            return i.d("Receiver presence mismatch");
        }
        if (aVar.l().size() != aVar2.l().size()) {
            return i.d("Value parameter number mismatch");
        }
        return null;
    }

    private static void f(ca.b bVar, Set set) {
        if (bVar == null) {
            a(17);
        }
        if (set == null) {
            a(18);
        }
        if (bVar.k().a()) {
            set.add(bVar);
            return;
        }
        if (bVar.f().isEmpty()) {
            throw new IllegalStateException("No overridden descriptors found for (fake override) " + bVar);
        }
        Iterator it = bVar.f().iterator();
        while (it.hasNext()) {
            f((ca.b) it.next(), set);
        }
    }

    private static List g(ca.a aVar) {
        b1 b1VarN0 = aVar.n0();
        ArrayList arrayList = new ArrayList();
        if (b1VarN0 != null) {
            arrayList.add(b1VarN0.getType());
        }
        Iterator it = aVar.l().iterator();
        while (it.hasNext()) {
            arrayList.add(((s1) it.next()).getType());
        }
        return arrayList;
    }

    private static ca.u h(ca.b bVar) {
        if (bVar == null) {
            a(106);
        }
        Collection<ca.b> collectionF = bVar.f();
        ca.u uVarU = u(collectionF);
        if (uVarU == null) {
            return null;
        }
        if (bVar.k() != ca.b.a.FAKE_OVERRIDE) {
            return uVarU.f();
        }
        for (ca.b bVar2 : collectionF) {
            if (bVar2.q() != e0.ABSTRACT && !bVar2.h().equals(uVarU)) {
                return null;
            }
        }
        return uVarU;
    }

    public static o i(zb.g gVar, zb.e.a aVar) {
        if (gVar == null) {
            a(3);
        }
        if (aVar == null) {
            a(4);
        }
        return new o(aVar, gVar, zb.f.a.f24640a, null);
    }

    private static void j(Collection collection, ca.e eVar, n nVar) {
        if (collection == null) {
            a(83);
        }
        if (eVar == null) {
            a(84);
        }
        if (nVar == null) {
            a(85);
        }
        Collection collectionT = t(eVar, collection);
        boolean zIsEmpty = collectionT.isEmpty();
        if (!zIsEmpty) {
            collection = collectionT;
        }
        ca.b bVarB = ((ca.b) L(collection, new d())).B(eVar, n(collection, eVar), zIsEmpty ? ca.t.f7192h : ca.t.f7191g, ca.b.a.FAKE_OVERRIDE, false);
        nVar.d(bVarB, collection);
        nVar.a(bVarB);
    }

    private static void k(ca.e eVar, Collection collection, n nVar) {
        if (eVar == null) {
            a(62);
        }
        if (collection == null) {
            a(63);
        }
        if (nVar == null) {
            a(64);
        }
        if (b(collection)) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                j(Collections.singleton((ca.b) it.next()), eVar, nVar);
            }
        } else {
            LinkedList linkedList = new LinkedList(collection);
            while (!linkedList.isEmpty()) {
                j(p(w.a(linkedList), linkedList, nVar), eVar, nVar);
            }
        }
    }

    private t1 l(List list, List list2) {
        if (list == null) {
            a(40);
        }
        if (list2 == null) {
            a(41);
        }
        if (list.isEmpty()) {
            t1 t1VarH0 = new __NativeAlias_p_46e6e9(null, this.f13413c, this.f13411a, this.f13412b, this.f13414d).H0(true, true, false);
            if (t1VarH0 == null) {
                a(42);
            }
            return t1VarH0;
        }
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < list.size(); i10++) {
            map.put(((l1) list.get(i10)).o(), ((l1) list2.get(i10)).o());
        }
        t1 t1VarH1 = new __NativeAlias_p_46e6e9(map, this.f13413c, this.f13411a, this.f13412b, this.f13414d).H0(true, true, false);
        if (t1VarH1 == null) {
            a(43);
        }
        return t1VarH1;
    }

    public static o m(zb.g gVar) {
        if (gVar == null) {
            a(0);
        }
        return new o(f13410g, gVar, zb.f.a.f24640a, null);
    }

    private static e0 n(Collection collection, ca.e eVar) {
        if (collection == null) {
            a(86);
        }
        if (eVar == null) {
            a(87);
        }
        Iterator it = collection.iterator();
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        while (it.hasNext()) {
            ca.b bVar = (ca.b) it.next();
            int i10 = h.f13421c[bVar.q().ordinal()];
            if (i10 == 1) {
                e0 e0Var = e0.FINAL;
                if (e0Var == null) {
                    a(88);
                }
                return e0Var;
            }
            if (i10 == 2) {
                throw new IllegalStateException("Member cannot have SEALED modality: " + bVar);
            }
            if (i10 == 3) {
                z11 = true;
            } else if (i10 == 4) {
                z12 = true;
            }
        }
        if (eVar.O() && eVar.q() != e0.ABSTRACT && eVar.q() != e0.SEALED) {
            z10 = true;
        }
        if (z11 && !z12) {
            e0 e0Var2 = e0.OPEN;
            if (e0Var2 == null) {
                a(89);
            }
            return e0Var2;
        }
        if (!z11 && z12) {
            e0 e0VarQ = z10 ? eVar.q() : e0.ABSTRACT;
            if (e0VarQ == null) {
                a(90);
            }
            return e0VarQ;
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            hashSet.addAll(z((ca.b) it2.next()));
        }
        return y(r(hashSet), z10, eVar.q());
    }

    private Collection o(ca.b bVar, Collection collection, ca.e eVar, n nVar) {
        if (bVar == null) {
            a(57);
        }
        if (collection == null) {
            a(58);
        }
        if (eVar == null) {
            a(59);
        }
        if (nVar == null) {
            a(60);
        }
        ArrayList arrayList = new ArrayList(collection.size());
        ic.k kVarH = ic.k.h();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ca.b bVar2 = (ca.b) it.next();
            i.a aVarC = D(bVar2, bVar, eVar).c();
            boolean zI = I(bVar, bVar2, false);
            int i10 = h.f13420b[aVarC.ordinal()];
            if (i10 == 1) {
                if (zI) {
                    kVarH.add(bVar2);
                }
                arrayList.add(bVar2);
            } else if (i10 == 2) {
                if (zI) {
                    nVar.c(bVar2, bVar);
                }
                arrayList.add(bVar2);
            }
        }
        nVar.d(bVar, kVarH);
        return arrayList;
    }

    private static Collection p(ca.b bVar, Queue queue, n nVar) {
        if (bVar == null) {
            a(102);
        }
        if (queue == null) {
            a(103);
        }
        if (nVar == null) {
            a(104);
        }
        return q(bVar, queue, new f(), new g(nVar, bVar));
    }

    public static Collection q(Object obj, Collection collection, l9.l lVar, l9.l lVar2) {
        if (obj == null) {
            a(97);
        }
        if (collection == null) {
            a(98);
        }
        if (lVar == null) {
            a(99);
        }
        if (lVar2 == null) {
            a(100);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(obj);
        ca.a aVar = (ca.a) lVar.m(obj);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            ca.a aVar2 = (ca.a) lVar.m(next);
            if (obj == next) {
                it.remove();
            } else {
                i.a aVarX = x(aVar, aVar2);
                if (aVarX == i.a.OVERRIDABLE) {
                    arrayList.add(next);
                    it.remove();
                } else if (aVarX == i.a.CONFLICT) {
                    lVar2.m(next);
                    it.remove();
                }
            }
        }
        return arrayList;
    }

    public static Set r(Set set) {
        if (set == null) {
            a(8);
        }
        return s(set, !set.isEmpty() && ob.e.y(ob.e.s((ca.m) set.iterator().next())), null, new b());
    }

    public static Set s(Set set, boolean z10, l9.a aVar, l9.p pVar) {
        if (set == null) {
            a(9);
        }
        if (pVar == null) {
            a(10);
        }
        if (set.size() <= 1) {
            return set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : set) {
            if (aVar != null) {
                aVar.b();
            }
            Iterator it = linkedHashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    linkedHashSet.add(obj);
                    break;
                }
                y8.v vVar = (y8.v) pVar.u(obj, it.next());
                ca.a aVar2 = (ca.a) vVar.a();
                ca.a aVar3 = (ca.a) vVar.b();
                if (!J(aVar2, aVar3, z10, true)) {
                    if (J(aVar3, aVar2, z10, true)) {
                        break;
                    }
                } else {
                    it.remove();
                }
            }
        }
        return linkedHashSet;
    }

    public static Collection t(ca.e eVar, Collection collection) {
        if (eVar == null) {
            a(94);
        }
        if (collection == null) {
            a(95);
        }
        List listZ = z8.u.Z(collection, new e(eVar));
        if (listZ == null) {
            a(96);
        }
        return listZ;
    }

    public static ca.u u(Collection collection) {
        ca.u uVar;
        if (collection == null) {
            a(107);
        }
        if (collection.isEmpty()) {
            return ca.t.f7196l;
        }
        Iterator it = collection.iterator();
        loop0: while (true) {
            uVar = null;
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                }
                ca.u uVarH = ((ca.b) it.next()).h();
                if (uVar != null) {
                    Integer numD = ca.t.d(uVarH, uVar);
                    if (numD == null) {
                        break;
                    }
                    if (numD.intValue() > 0) {
                    }
                }
                uVar = uVarH;
            }
        }
        if (uVar == null) {
            return null;
        }
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            Integer numD2 = ca.t.d(uVar, ((ca.b) it2.next()).h());
            if (numD2 == null || numD2.intValue() < 0) {
                return null;
            }
        }
        return uVar;
    }

    public static i w(ca.a aVar, ca.a aVar2) {
        boolean z10;
        if (aVar == null) {
            a(38);
        }
        if (aVar2 == null) {
            a(39);
        }
        boolean z11 = aVar instanceof z;
        if ((z11 && !(aVar2 instanceof z)) || (((z10 = aVar instanceof y0)) && !(aVar2 instanceof y0))) {
            return i.d("Member kind mismatch");
        }
        if (!z11 && !z10) {
            throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + aVar);
        }
        if (!aVar.getName().equals(aVar2.getName())) {
            return i.d("Name mismatch");
        }
        i iVarE = e(aVar, aVar2);
        if (iVarE != null) {
            return iVarE;
        }
        return null;
    }

    public static i.a x(ca.a aVar, ca.a aVar2) {
        o oVar = f13409f;
        i.a aVarC = oVar.D(aVar2, aVar, null).c();
        i.a aVarC2 = oVar.D(aVar, aVar2, null).c();
        i.a aVar3 = i.a.OVERRIDABLE;
        if (aVarC == aVar3 && aVarC2 == aVar3) {
            return aVar3;
        }
        i.a aVar4 = i.a.CONFLICT;
        return (aVarC == aVar4 || aVarC2 == aVar4) ? aVar4 : i.a.INCOMPATIBLE;
    }

    private static e0 y(Collection collection, boolean z10, e0 e0Var) {
        if (collection == null) {
            a(91);
        }
        if (e0Var == null) {
            a(92);
        }
        e0 e0Var2 = e0.ABSTRACT;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            ca.b bVar = (ca.b) it.next();
            e0 e0VarQ = (z10 && bVar.q() == e0.ABSTRACT) ? e0Var : bVar.q();
            if (e0VarQ.compareTo(e0Var2) < 0) {
                e0Var2 = e0VarQ;
            }
        }
        if (e0Var2 == null) {
            a(93);
        }
        return e0Var2;
    }

    public static Set z(ca.b bVar) {
        if (bVar == null) {
            a(15);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        f(bVar, linkedHashSet);
        return linkedHashSet;
    }

    public i D(ca.a aVar, ca.a aVar2, ca.e eVar) {
        if (aVar == null) {
            a(19);
        }
        if (aVar2 == null) {
            a(20);
        }
        i iVarE = E(aVar, aVar2, eVar, false);
        if (iVarE == null) {
            a(21);
        }
        return iVarE;
    }

    public i E(ca.a aVar, ca.a aVar2, ca.e eVar, boolean z10) {
        if (aVar == null) {
            a(22);
        }
        if (aVar2 == null) {
            a(23);
        }
        i iVarF = F(aVar, aVar2, z10);
        boolean z11 = iVarF.c() == i.a.OVERRIDABLE;
        for (j jVar : (java.lang.Iterable<j>) f13408e) {
            if (jVar.a() != j.a.CONFLICTS_ONLY && (!z11 || jVar.a() != j.a.SUCCESS_ONLY)) {
                int i10 = h.f13419a[jVar.b(aVar, aVar2, eVar).ordinal()];
                if (i10 == 1) {
                    z11 = true;
                } else if (i10 == 2) {
                    i iVarD = i.d("External condition");
                    if (iVarD == null) {
                        a(24);
                    }
                    return iVarD;
                }
            }
        }
        if (!z11) {
            return iVarF;
        }
        for (j jVar2 : (java.lang.Iterable<j>) f13408e) {
            if (jVar2.a() == j.a.CONFLICTS_ONLY) {
                int i11 = h.f13419a[jVar2.b(aVar, aVar2, eVar).ordinal()];
                if (i11 == 1) {
                    throw new IllegalStateException("Contract violation in " + jVar2.getClass().getName() + " condition. It's not supposed to end with success");
                }
                if (i11 == 2) {
                    i iVarD2 = i.d("External condition");
                    if (iVarD2 == null) {
                        a(26);
                    }
                    return iVarD2;
                }
            }
        }
        i iVarE = i.e();
        if (iVarE == null) {
            a(27);
        }
        return iVarE;
    }

    public i F(ca.a aVar, ca.a aVar2, boolean z10) {
        if (aVar == null) {
            a(28);
        }
        if (aVar2 == null) {
            a(29);
        }
        i iVarW = w(aVar, aVar2);
        if (iVarW != null) {
            return iVarW;
        }
        List listG = g(aVar);
        List listG2 = g(aVar2);
        List typeParameters = aVar.getTypeParameters();
        List typeParameters2 = aVar2.getTypeParameters();
        int i10 = 0;
        if (typeParameters.size() != typeParameters2.size()) {
            while (i10 < listG.size()) {
                if (!zb.e.f24639a.b((r0) listG.get(i10), (r0) listG2.get(i10))) {
                    i iVarD = i.d("Type parameter number mismatch");
                    if (iVarD == null) {
                        a(31);
                    }
                    return iVarD;
                }
                i10++;
            }
            i iVarB = i.b("Type parameter number mismatch");
            if (iVarB == null) {
                a(32);
            }
            return iVarB;
        }
        t1 t1VarL = l(typeParameters, typeParameters2);
        for (int i11 = 0; i11 < typeParameters.size(); i11++) {
            if (!c((l1) typeParameters.get(i11), (l1) typeParameters2.get(i11), t1VarL)) {
                i iVarD2 = i.d("Type parameter bounds mismatch");
                if (iVarD2 == null) {
                    a(33);
                }
                return iVarD2;
            }
        }
        while (i10 < listG.size()) {
            if (!d((r0) listG.get(i10), (r0) listG2.get(i10), t1VarL)) {
                i iVarD3 = i.d("Value parameter type mismatch");
                if (iVarD3 == null) {
                    a(34);
                }
                return iVarD3;
            }
            i10++;
        }
        if ((aVar instanceof z) && (aVar2 instanceof z) && ((z) aVar).x() != ((z) aVar2).x()) {
            i iVarB2 = i.b("Incompatible suspendability");
            if (iVarB2 == null) {
                a(35);
            }
            return iVarB2;
        }
        if (z10) {
            r0 r0VarG = aVar.g();
            r0 r0VarG2 = aVar2.g();
            if (r0VarG != null && r0VarG2 != null && ((!v0.a(r0VarG2) || !v0.a(r0VarG)) && !yb.g.f23903a.u(t1VarL, r0VarG2.W0(), r0VarG.W0()))) {
                i iVarB3 = i.b("Return type mismatch");
                if (iVarB3 == null) {
                    a(36);
                }
                return iVarB3;
            }
        }
        i iVarE = i.e();
        if (iVarE == null) {
            a(37);
        }
        return iVarE;
    }

    public void v(gb.f fVar, Collection collection, Collection collection2, ca.e eVar, n nVar) {
        if (fVar == null) {
            a(50);
        }
        if (collection == null) {
            a(51);
        }
        if (collection2 == null) {
            a(52);
        }
        if (eVar == null) {
            a(53);
        }
        if (nVar == null) {
            a(54);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(collection);
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            linkedHashSet.removeAll(o((ca.b) it.next(), collection, eVar, nVar));
        }
        k(eVar, linkedHashSet, nVar);
    }
}

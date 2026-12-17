package yb;



import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c1 f23921a = ac.l.d(ac.k.T, new String[0]);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c1 f23922b = ac.l.d(ac.k.M, new String[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c1 f23923c = new a("NO_EXPECTED_TYPE");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final c1 f23924d = new a("UNIT_EXPECTED_TYPE");

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a extends a0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final String f23925q;

        public a(String str) {
            this.f23925q = str;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0030  */
        private static /* synthetic */ void f1(int i10) {
            String str = (i10 == 1 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 1 || i10 == 4) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else if (i10 == 2) {
                objArr[0] = "delegate";
            } else if (i10 == 3) {
                objArr[0] = "kotlinTypeRefiner";
            } else if (i10 != 4) {
                objArr[0] = "newAttributes";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            }
            if (i10 == 1) {
                objArr[1] = "toString";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils$SpecialType";
            } else {
                objArr[1] = "refine";
            }
            if (i10 != 1) {
                if (i10 == 2) {
                    objArr[2] = "replaceDelegate";
                } else if (i10 == 3) {
                    objArr[2] = "refine";
                } else if (i10 != 4) {
                    objArr[2] = "replaceAttributes";
                }
            }
            String str2 = String.format(str, objArr);
            if (i10 != 1 && i10 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        @Override // yb.l2
        /* JADX INFO: renamed from: a1, reason: merged with bridge method [inline-methods] */
        public c1 X0(boolean z10) {
            throw new IllegalStateException(this.f23925q);
        }

    public yb.c1 a1(boolean z10) {
        return X0(z10);
    }

        @Override // yb.l2
        /* JADX INFO: renamed from: b1, reason: merged with bridge method [inline-methods] */
        public c1 Z0(q1 q1Var) {
            if (q1Var == null) {
                f1(0);
            }
            throw new IllegalStateException(this.f23925q);
        }

    public yb.c1 b1(yb.q1 q1Var) {
        return Z0(q1Var);
    }

        @Override // yb.a0
        protected c1 c1() {
            throw new IllegalStateException(this.f23925q);
        }

        @Override // yb.a0
        public a0 e1(c1 c1Var) {
            if (c1Var == null) {
                f1(2);
            }
            throw new IllegalStateException(this.f23925q);
        }

        @Override // yb.a0
        /* JADX INFO: renamed from: g1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public a d1(zb.g gVar) {
            if (gVar == null) {
                f1(3);
            }
            return this;
        }

    @Override
    public yb.r0 V0(zb.g gVar) {
        return d1(gVar);
    }

    @Override
    public yb.l2 Y0(zb.g gVar) {
        return d1(gVar);
    }

        @Override // yb.c1
        public String toString() {
            String str = this.f23925q;
            if (str == null) {
                f1(1);
            }
            return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    /* JADX WARN: Code duplicated, block: B:33:0x0055  */
    /* JADX WARN: Code duplicated, block: B:75:0x0105  */
    /* JADX WARN: Code duplicated, block: B:82:0x011c  */
    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 4:
            case 6:
            case 7:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                break;
            case 5:
            case 8:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case 18:
            case 23:
            case 25:
            case 27:
            case 28:
            case 29:
            case 30 /* 30 */:
            case 38:
            case 40:
            default:
                objArr[0] = "type";
                break;
            case 12:
                objArr[0] = "typeConstructor";
                break;
            case 13:
                objArr[0] = "unsubstitutedMemberScope";
                break;
            case 14:
                objArr[0] = "refinedTypeFactory";
                break;
            case 16:
                objArr[0] = "parameters";
                break;
            case 20:
                objArr[0] = "subType";
                break;
            case 21:
                objArr[0] = "superType";
                break;
            case 22:
                objArr[0] = "substitutor";
                break;
            case 24:
                objArr[0] = "result";
                break;
            case 31:
            case 33:
                objArr[0] = "clazz";
                break;
            case 32:
                objArr[0] = "typeArguments";
                break;
            case 34:
                objArr[0] = "projections";
                break;
            case 36:
                objArr[0] = "a";
                break;
            case 37:
                objArr[0] = "b";
                break;
            case 39:
                objArr[0] = "typeParameters";
                break;
            case 41:
                objArr[0] = "typeParameterConstructors";
                break;
            case 42:
                objArr[0] = "specialType";
                break;
            case 43:
            case 44:
                objArr[0] = "isSpecialType";
                break;
            case 45:
            case 46:
                objArr[0] = "parameterDescriptor";
                break;
            case 47:
            case 51:
                objArr[0] = "numberValueTypeConstructor";
                break;
            case 49:
            case 50:
                objArr[0] = "supertypes";
                break;
            case 52:
            case 55:
                objArr[0] = "expectedType";
                break;
            case 54:
                objArr[0] = "literalTypeConstructor";
                break;
        }
        if (i10 == 4) {
            objArr[1] = "makeNullableAsSpecified";
        } else if (i10 == 9) {
            objArr[1] = "makeNullableIfNeeded";
        } else if (i10 == 11 || i10 == 15) {
            objArr[1] = "makeUnsubstitutedType";
        } else if (i10 == 17) {
            objArr[1] = "getDefaultTypeProjections";
        } else if (i10 == 19) {
            objArr[1] = "getImmediateSupertypes";
        } else if (i10 == 26) {
            objArr[1] = "getAllSupertypes";
        } else if (i10 == 35) {
            objArr[1] = "substituteProjectionsForParameters";
        } else if (i10 == 48) {
            objArr[1] = "getDefaultPrimitiveNumberType";
        } else if (i10 != 53) {
            if (i10 != 6 && i10 != 7) {
                switch (i10) {
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                        objArr[1] = "getPrimitiveNumberType";
                        break;
                    default:
                        objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeUtils";
                        break;
                }
            } else {
                objArr[1] = "makeNullableIfNeeded";
            }
        } else {
            objArr[1] = "getPrimitiveNumberType";
        }
        switch (i10) {
            case 1:
                objArr[2] = "makeNullable";
                break;
            case 2:
                objArr[2] = "makeNotNullable";
                break;
            case 3:
                objArr[2] = "makeNullableAsSpecified";
                break;
            case 4:
            case 6:
            case 7:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 15:
            case 17:
            case 19:
            case 26:
            case 35:
            case 48:
            case 53:
            case 56:
            case 57:
            case 58:
            case 59:
                break;
            case 5:
            case 8:
                objArr[2] = "makeNullableIfNeeded";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[2] = "canHaveSubtypes";
                break;
            case 12:
            case 13:
            case 14:
                objArr[2] = "makeUnsubstitutedType";
                break;
            case 16:
                objArr[2] = "getDefaultTypeProjections";
                break;
            case 18:
                objArr[2] = "getImmediateSupertypes";
                break;
            case 20:
            case 21:
            case 22:
                objArr[2] = "createSubstitutedSupertype";
                break;
            case 23:
            case 24:
                objArr[2] = "collectAllSupertypes";
                break;
            case 25:
                objArr[2] = "getAllSupertypes";
                break;
            case 27:
                objArr[2] = "isNullableType";
                break;
            case 28:
                objArr[2] = "acceptsNullable";
                break;
            case 29:
                objArr[2] = "hasNullableSuperType";
                break;
            case 30 /* 30 */:
                objArr[2] = "getClassDescriptor";
                break;
            case 31:
            case 32:
                objArr[2] = "substituteParameters";
                break;
            case 33:
            case 34:
                objArr[2] = "substituteProjectionsForParameters";
                break;
            case 36:
            case 37:
                objArr[2] = "equalTypes";
                break;
            case 38:
            case 39:
                objArr[2] = "dependsOnTypeParameters";
                break;
            case 40:
            case 41:
                objArr[2] = "dependsOnTypeConstructors";
                break;
            case 42:
            case 43:
            case 44:
                objArr[2] = "contains";
                break;
            case 45:
            case 46:
                objArr[2] = "makeStarProjection";
                break;
            case 47:
            case 49:
                objArr[2] = "getDefaultPrimitiveNumberType";
                break;
            case 50:
                objArr[2] = "findByFqName";
                break;
            case 51:
            case 52:
            case 54:
            case 55:
                objArr[2] = "getPrimitiveNumberType";
                break;
            case 60:
                objArr[2] = "isTypeParameter";
                break;
            case 61:
                objArr[2] = "isReifiedTypeParameter";
                break;
            case 62:
                objArr[2] = "isNonReifiedTypeParameter";
                break;
            case 63:
                objArr[2] = "getTypeParameterDescriptorOrNull";
                break;
            default:
                objArr[2] = "noExpectedType";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 4 && i10 != 9 && i10 != 11 && i10 != 15 && i10 != 17 && i10 != 19 && i10 != 26 && i10 != 35 && i10 != 48 && i10 != 53 && i10 != 6 && i10 != 7) {
            switch (i10) {
                case 56:
                case 57:
                case 58:
                case 59:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    public static boolean b(r0 r0Var) {
        if (r0Var == null) {
            a(28);
        }
        if (r0Var.U0()) {
            return true;
        }
        return l0.b(r0Var) && b(l0.a(r0Var).c1());
    }

    public static boolean c(r0 r0Var, l9.l lVar) {
        if (lVar == null) {
            a(43);
        }
        return d(r0Var, lVar, null);
    }

    private static boolean d(r0 r0Var, l9.l lVar, ic.k kVar) {
        if (lVar == null) {
            a(44);
        }
        if (r0Var == null) {
            return false;
        }
        l2 l2VarW0 = r0Var.W0();
        if (w(r0Var)) {
            return ((Boolean) lVar.m(l2VarW0)).booleanValue();
        }
        if (kVar != null && kVar.contains(r0Var)) {
            return false;
        }
        if (((Boolean) lVar.m(l2VarW0)).booleanValue()) {
            return true;
        }
        if (kVar == null) {
            kVar = ic.k.h();
        }
        kVar.add(r0Var);
        i0 i0Var = l2VarW0 instanceof i0 ? (i0) l2VarW0 : null;
        if (i0Var != null && (d(i0Var.b1(), lVar, kVar) || d(i0Var.c1(), lVar, kVar))) {
            return true;
        }
        if ((l2VarW0 instanceof y) && d(((y) l2VarW0).f1(), lVar, kVar)) {
            return true;
        }
        u1 u1VarT0 = r0Var.T0();
        if (u1VarT0 instanceof q0) {
            Iterator it = ((q0) u1VarT0).c().iterator();
            while (it.hasNext()) {
                if (d((r0) it.next(), lVar, kVar)) {
                    return true;
                }
            }
            return false;
        }
        for (a2 a2Var : (java.lang.Iterable<a2>) r0Var.R0()) {
            if (!a2Var.c()) {
                if (d(a2Var.getType(), lVar, kVar)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static r0 e(r0 r0Var, r0 r0Var2, f2 f2Var) {
        if (r0Var == null) {
            a(20);
        }
        if (r0Var2 == null) {
            a(21);
        }
        if (f2Var == null) {
            a(22);
        }
        r0 r0VarQ = f2Var.q(r0Var2, m2.INVARIANT);
        if (r0VarQ != null) {
            return q(r0VarQ, r0Var.U0());
        }
        return null;
    }

    public static ca.e f(r0 r0Var) {
        if (r0Var == null) {
            a(30);
        }
        ca.h hVarD = r0Var.T0().d();
        if (hVarD instanceof ca.e) {
            return (ca.e) hVarD;
        }
        return null;
    }

    public static List g(List list) {
        if (list == null) {
            a(16);
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new c2(((ca.l1) it.next()).w()));
        }
        List listJ0 = z8.u.J0(arrayList);
        if (listJ0 == null) {
            a(17);
        }
        return listJ0;
    }

    public static List h(r0 r0Var) {
        if (r0Var == null) {
            a(18);
        }
        f2 f2VarG = f2.g(r0Var);
        Collection collectionC = r0Var.T0().c();
        ArrayList arrayList = new ArrayList(collectionC.size());
        Iterator it = collectionC.iterator();
        while (it.hasNext()) {
            r0 r0VarE = e(r0Var, (r0) it.next(), f2VarG);
            if (r0VarE != null) {
                arrayList.add(r0VarE);
            }
        }
        return arrayList;
    }

    public static ca.l1 i(r0 r0Var) {
        if (r0Var == null) {
            a(63);
        }
        if (r0Var.T0().d() instanceof ca.l1) {
            return (ca.l1) r0Var.T0().d();
        }
        return null;
    }

    public static boolean j(r0 r0Var) {
        if (r0Var == null) {
            a(29);
        }
        if (r0Var.T0().d() instanceof ca.e) {
            return false;
        }
        Iterator it = h(r0Var).iterator();
        while (it.hasNext()) {
            if (l((r0) it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean k(r0 r0Var) {
        return r0Var != null && r0Var.T0() == f23921a.T0();
    }

    public static boolean l(r0 r0Var) {
        if (r0Var == null) {
            a(27);
        }
        if (r0Var.U0()) {
            return true;
        }
        if (l0.b(r0Var) && l(l0.a(r0Var).c1())) {
            return true;
        }
        if (g1.c(r0Var)) {
            return false;
        }
        if (m(r0Var)) {
            return j(r0Var);
        }
        u1 u1VarT0 = r0Var.T0();
        if (u1VarT0 instanceof q0) {
            Iterator it = u1VarT0.c().iterator();
            while (it.hasNext()) {
                if (l((r0) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean m(r0 r0Var) {
        if (r0Var == null) {
            a(60);
        }
        if (i(r0Var) != null) {
            return true;
        }
        r0Var.T0();
        return false;
    }

    public static r0 n(r0 r0Var) {
        if (r0Var == null) {
            a(2);
        }
        return p(r0Var, false);
    }

    public static r0 o(r0 r0Var) {
        if (r0Var == null) {
            a(1);
        }
        return p(r0Var, true);
    }

    public static r0 p(r0 r0Var, boolean z10) {
        if (r0Var == null) {
            a(3);
        }
        l2 l2VarX0 = r0Var.W0().X0(z10);
        if (l2VarX0 == null) {
            a(4);
        }
        return l2VarX0;
    }

    public static r0 q(r0 r0Var, boolean z10) {
        if (r0Var == null) {
            a(8);
        }
        if (z10) {
            return o(r0Var);
        }
        if (r0Var == null) {
            a(9);
        }
        return r0Var;
    }

    public static c1 r(c1 c1Var, boolean z10) {
        if (c1Var == null) {
            a(5);
        }
        if (!z10) {
            if (c1Var == null) {
                a(7);
            }
            return c1Var;
        }
        c1 c1VarX0 = c1Var.a1(true);
        if (c1VarX0 == null) {
            a(6);
        }
        return c1VarX0;
    }

    public static a2 s(ca.l1 l1Var) {
        if (l1Var == null) {
            a(45);
        }
        return new j1(l1Var);
    }

    public static a2 t(ca.l1 l1Var, g0 g0Var) {
        if (l1Var == null) {
            a(46);
        }
        return g0Var.b() == h2.SUPERTYPE ? new c2(k1.b(l1Var)) : new j1(l1Var);
    }

    public static c1 u(ca.h hVar, rb.k kVar, l9.l lVar) {
        if (!ac.l.m(hVar)) {
            return v(hVar.o(), kVar, lVar);
        }
        ac.i iVarD = ac.l.d(ac.k.S, hVar.toString());
        if (iVarD == null) {
            a(11);
        }
        return iVarD;
    }

    public static c1 v(u1 u1Var, rb.k kVar, l9.l lVar) {
        if (u1Var == null) {
            a(12);
        }
        if (kVar == null) {
            a(13);
        }
        if (lVar == null) {
            a(14);
        }
        c1 c1VarN = u0.n(q1.f23977q.k(), u1Var, g(u1Var.a()), false, kVar, lVar);
        if (c1VarN == null) {
            a(15);
        }
        return c1VarN;
    }

    public static boolean w(r0 r0Var) {
        if (r0Var == null) {
            a(0);
        }
        return r0Var == f23923c || r0Var == f23924d;
    }
}

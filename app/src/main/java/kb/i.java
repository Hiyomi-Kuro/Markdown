package kb;

import ca.a1;
import ca.b1;
import ca.e0;
import ca.h0;
import ca.h1;
import ca.n0;
import ca.t1;
import ca.u0;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import yb.i2;
import yb.r0;
import yb.u1;
import yb.v0;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import yb.i2;
import yb.r0;
import yb.u1;
import yb.v0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final gb.c f13395a = new gb.c("kotlin.jvm.JvmName");

    public static boolean A(ca.m mVar) {
        return D(mVar, ca.f.ENUM_CLASS);
    }

    public static boolean B(ca.m mVar) {
        if (mVar == null) {
            a(36);
        }
        return D(mVar, ca.f.ENUM_ENTRY);
    }

    public static boolean C(ca.m mVar) {
        return D(mVar, ca.f.INTERFACE);
    }

    private static boolean D(ca.m mVar, ca.f fVar) {
        if (fVar == null) {
            a(37);
        }
        return (mVar instanceof ca.e) && ((ca.e) mVar).k() == fVar;
    }

    public static boolean E(ca.m mVar) {
        if (mVar == null) {
            a(1);
        }
        while (mVar != null) {
            if (u(mVar) || y(mVar)) {
                return true;
            }
            mVar = mVar.b();
        }
        return false;
    }

    private static boolean F(r0 r0Var, ca.m mVar) {
        if (r0Var == null) {
            a(30);
        }
        if (mVar == null) {
            a(31);
        }
        ca.h hVarD = r0Var.T0().d();
        if (hVarD == null) {
            return false;
        }
        ca.m mVarA = hVarD.a();
        return (mVarA instanceof ca.h) && (mVar instanceof ca.h) && ((ca.h) mVar).o().equals(((ca.h) mVarA).o());
    }

    public static boolean G(ca.m mVar) {
        return (D(mVar, ca.f.CLASS) || D(mVar, ca.f.INTERFACE)) && ((ca.e) mVar).q() == e0.SEALED;
    }

    public static boolean H(ca.e eVar, ca.e eVar2) {
        if (eVar == null) {
            a(28);
        }
        if (eVar2 == null) {
            a(29);
        }
        return I(eVar.w(), eVar2.a());
    }

    public static boolean I(r0 r0Var, ca.m mVar) {
        if (r0Var == null) {
            a(32);
        }
        if (mVar == null) {
            a(33);
        }
        if (F(r0Var, mVar)) {
            return true;
        }
        Iterator it = r0Var.T0().c().iterator();
        while (it.hasNext()) {
            if (I((r0) it.next(), mVar)) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(ca.m mVar) {
        return mVar != null && (mVar.b() instanceof n0);
    }

    public static boolean K(t1 t1Var, r0 r0Var) {
        if (t1Var == null) {
            a(65);
        }
        if (r0Var == null) {
            a(66);
        }
        if (t1Var.l0() || v0.a(r0Var)) {
            return false;
        }
        if (i2.b(r0Var)) {
            return true;
        }
        z9.i iVarM = ob.e.m(t1Var);
        if (!z9.i.t0(r0Var)) {
            zb.e eVar = zb.e.f24639a;
            if (!eVar.b(iVarM.X(), r0Var) && !eVar.b(iVarM.L().w(), r0Var) && !eVar.b(iVarM.i(), r0Var) && !z9.s.d(r0Var)) {
                return false;
            }
        }
        return true;
    }

    public static ca.b L(ca.b bVar) {
        if (bVar == null) {
            a(58);
        }
        while (bVar.k() == ca.b.a.FAKE_OVERRIDE) {
            Collection collectionF = bVar.f();
            if (collectionF.isEmpty()) {
                throw new IllegalStateException("Fake override should have at least one overridden descriptor: " + bVar);
            }
            bVar = (ca.b) collectionF.iterator().next();
        }
        return bVar;
    }

    public static ca.q M(ca.q qVar) {
        if (qVar == null) {
            a(63);
        }
        if (qVar instanceof ca.b) {
            return L((ca.b) qVar);
        }
        if (qVar == null) {
            a(64);
        }
        return qVar;
    }

    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 7:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                str = "@NotNull method %s.%s must not return null";
                break;
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 7:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                i11 = 2;
                break;
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 14:
            case 15:
            case 21:
            case 23:
            case 24:
            case 34:
            case 35:
            case 36:
            case 57:
            case 58:
            case 60:
            case 63:
            case 81:
            case 94:
                objArr[0] = "descriptor";
                break;
            case 4:
            case 7:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
            case 16:
                objArr[0] = "first";
                break;
            case 17:
                objArr[0] = "second";
                break;
            case 18:
            case 19:
                objArr[0] = "aClass";
                break;
            case 20:
                objArr[0] = "kotlinType";
                break;
            case 25:
                objArr[0] = "declarationDescriptor";
                break;
            case 26:
            case 28:
                objArr[0] = "subClass";
                break;
            case 27:
            case 29:
            case 33:
                objArr[0] = "superClass";
                break;
            case 30 /* 30 */:
            case 32:
            case 45:
            case 66:
                objArr[0] = "type";
                break;
            case 31:
                objArr[0] = "other";
                break;
            case 37:
                objArr[0] = "classKind";
                break;
            case 38:
            case 39:
            case 41:
            case 44:
            case 48:
            case 54:
            case 67:
            case 68:
            case 69:
            case 76:
            case 77:
                objArr[0] = "classDescriptor";
                break;
            case 46:
                objArr[0] = "typeConstructor";
                break;
            case 55:
                objArr[0] = "innerClassName";
                break;
            case 56:
                objArr[0] = "location";
                break;
            case 65:
                objArr[0] = "variable";
                break;
            case 70:
                objArr[0] = "f";
                break;
            case 72:
                objArr[0] = "current";
                break;
            case 73:
                objArr[0] = "result";
                break;
            case 74:
                objArr[0] = "memberDescriptor";
                break;
            case 78:
            case 79:
            case 80:
                objArr[0] = "annotated";
                break;
            case 84:
            case 86:
            case 89:
            case 91:
                objArr[0] = "scope";
                break;
            case 87:
            case 90:
            case 92:
                objArr[0] = "name";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "getFqNameSafe";
                break;
            case 7:
                objArr[1] = "getFqNameUnsafe";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[1] = "getFqNameFromTopLevelClass";
                break;
            case 12:
                objArr[1] = "getClassIdForNonLocalClass";
                break;
            case 22:
                objArr[1] = "getContainingModule";
                break;
            case 40:
                objArr[1] = "getSuperclassDescriptors";
                break;
            case 42:
            case 43:
                objArr[1] = "getSuperClassType";
                break;
            case 47:
                objArr[1] = "getClassDescriptorForTypeConstructor";
                break;
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
                objArr[1] = "getDefaultConstructorVisibility";
                break;
            case 59:
                objArr[1] = "unwrapFakeOverride";
                break;
            case 61:
            case 62:
                objArr[1] = "unwrapSubstitutionOverride";
                break;
            case 64:
                objArr[1] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 71:
                objArr[1] = "getAllOverriddenDescriptors";
                break;
            case 75:
                objArr[1] = "getAllOverriddenDeclarations";
                break;
            case 82:
            case 83:
                objArr[1] = "getContainingSourceFile";
                break;
            case 85:
                objArr[1] = "getAllDescriptors";
                break;
            case 88:
                objArr[1] = "getFunctionByName";
                break;
            case 93:
                objArr[1] = "getPropertyByName";
                break;
            case 95:
                objArr[1] = "getDirectMember";
                break;
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                break;
        }
        switch (i10) {
            case 1:
                objArr[2] = "isLocal";
                break;
            case 2:
                objArr[2] = "getFqName";
                break;
            case 3:
                objArr[2] = "getFqNameSafe";
                break;
            case 4:
            case 7:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                break;
            case 5:
                objArr[2] = "getFqNameSafeIfPossible";
                break;
            case 6:
                objArr[2] = "getFqNameUnsafe";
                break;
            case 8:
                objArr[2] = "getFqNameFromTopLevelClass";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[2] = "getClassIdForNonLocalClass";
                break;
            case 13:
                objArr[2] = "isExtension";
                break;
            case 14:
                objArr[2] = "isOverride";
                break;
            case 15:
                objArr[2] = "isStaticDeclaration";
                break;
            case 16:
            case 17:
                objArr[2] = "areInSameModule";
                break;
            case 18:
            case 19:
                objArr[2] = "getParentOfType";
                break;
            case 20:
            case 23:
                objArr[2] = "getContainingModuleOrNull";
                break;
            case 21:
                objArr[2] = "getContainingModule";
                break;
            case 24:
                objArr[2] = "getContainingClass";
                break;
            case 25:
                objArr[2] = "isAncestor";
                break;
            case 26:
            case 27:
                objArr[2] = "isDirectSubclass";
                break;
            case 28:
            case 29:
                objArr[2] = "isSubclass";
                break;
            case 30 /* 30 */:
            case 31:
                objArr[2] = "isSameClass";
                break;
            case 32:
            case 33:
                objArr[2] = "isSubtypeOfClass";
                break;
            case 34:
                objArr[2] = "isAnonymousObject";
                break;
            case 35:
                objArr[2] = "isAnonymousFunction";
                break;
            case 36:
                objArr[2] = "isEnumEntry";
                break;
            case 37:
                objArr[2] = "isKindOf";
                break;
            case 38:
                objArr[2] = "hasAbstractMembers";
                break;
            case 39:
                objArr[2] = "getSuperclassDescriptors";
                break;
            case 41:
                objArr[2] = "getSuperClassType";
                break;
            case 44:
                objArr[2] = "getSuperClassDescriptor";
                break;
            case 45:
                objArr[2] = "getClassDescriptorForType";
                break;
            case 46:
                objArr[2] = "getClassDescriptorForTypeConstructor";
                break;
            case 48:
                objArr[2] = "getDefaultConstructorVisibility";
                break;
            case 54:
            case 55:
            case 56:
                objArr[2] = "getInnerClassByName";
                break;
            case 57:
                objArr[2] = "isStaticNestedClass";
                break;
            case 58:
                objArr[2] = "unwrapFakeOverride";
                break;
            case 60:
                objArr[2] = "unwrapSubstitutionOverride";
                break;
            case 63:
                objArr[2] = "unwrapFakeOverrideToAnyDeclaration";
                break;
            case 65:
            case 66:
                objArr[2] = "shouldRecordInitializerForProperty";
                break;
            case 67:
                objArr[2] = "classCanHaveAbstractFakeOverride";
                break;
            case 68:
                objArr[2] = "classCanHaveAbstractDeclaration";
                break;
            case 69:
                objArr[2] = "classCanHaveOpenMembers";
                break;
            case 70:
                objArr[2] = "getAllOverriddenDescriptors";
                break;
            case 72:
            case 73:
                objArr[2] = "collectAllOverriddenDescriptors";
                break;
            case 74:
                objArr[2] = "getAllOverriddenDeclarations";
                break;
            case 76:
                objArr[2] = "isSingletonOrAnonymousObject";
                break;
            case 77:
                objArr[2] = "canHaveDeclaredConstructors";
                break;
            case 78:
                objArr[2] = "getJvmName";
                break;
            case 79:
                objArr[2] = "findJvmNameAnnotation";
                break;
            case 80:
                objArr[2] = "hasJvmNameAnnotation";
                break;
            case 81:
                objArr[2] = "getContainingSourceFile";
                break;
            case 84:
                objArr[2] = "getAllDescriptors";
                break;
            case 86:
            case 87:
                objArr[2] = "getFunctionByName";
                break;
            case 89:
            case 90:
                objArr[2] = "getFunctionByNameOrNull";
                break;
            case 91:
            case 92:
                objArr[2] = "getPropertyByName";
                break;
            case 94:
                objArr[2] = "getDirectMember";
                break;
            default:
                objArr[2] = "getDispatchReceiverParameterIfNeeded";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 7:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case 12:
            case 22:
            case 40:
            case 42:
            case 43:
            case 47:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 59:
            case 61:
            case 62:
            case 64:
            case 71:
            case 75:
            case 82:
            case 83:
            case 85:
            case 88:
            case 93:
            case 95:
                throw new IllegalStateException(str2);
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    public static boolean b(ca.m mVar, ca.m mVar2) {
        if (mVar == null) {
            a(16);
        }
        if (mVar2 == null) {
            a(17);
        }
        return g(mVar).equals(g(mVar2));
    }

    private static void c(ca.a aVar, Set set) {
        if (aVar == null) {
            a(72);
        }
        if (set == null) {
            a(73);
        }
        if (set.contains(aVar)) {
            return;
        }
        Iterator it = aVar.a().f().iterator();
        while (it.hasNext()) {
            ca.a aVarA = ((ca.a) it.next()).a();
            c(aVarA, set);
            set.add(aVarA);
        }
    }

    public static Set d(ca.a aVar) {
        if (aVar == null) {
            a(70);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        c(aVar.a(), linkedHashSet);
        return linkedHashSet;
    }

    public static ca.e e(r0 r0Var) {
        if (r0Var == null) {
            a(45);
        }
        return f(r0Var.T0());
    }

    public static ca.e f(u1 u1Var) {
        if (u1Var == null) {
            a(46);
        }
        ca.e eVar = (ca.e) u1Var.d();
        if (eVar == null) {
            a(47);
        }
        return eVar;
    }

    public static h0 g(ca.m mVar) {
        if (mVar == null) {
            a(21);
        }
        h0 h0VarH = h(mVar);
        if (h0VarH == null) {
            a(22);
        }
        return h0VarH;
    }

    public static h0 h(ca.m mVar) {
        if (mVar == null) {
            a(23);
        }
        while (mVar != null) {
            if (mVar instanceof h0) {
                return (h0) mVar;
            }
            if (mVar instanceof u0) {
                return ((u0) mVar).A0();
            }
            mVar = mVar.b();
        }
        return null;
    }

    public static h0 i(r0 r0Var) {
        if (r0Var == null) {
            a(20);
        }
        ca.h hVarD = r0Var.T0().d();
        if (hVarD == null) {
            return null;
        }
        return h(hVarD);
    }

    public static h1 j(ca.m mVar) {
        if (mVar == null) {
            a(81);
        }
        if (mVar instanceof a1) {
            mVar = ((a1) mVar).H0();
        }
        if (mVar instanceof ca.p) {
            h1 h1VarA = ((ca.p) mVar).n().a();
            if (h1VarA == null) {
                a(82);
            }
            return h1VarA;
        }
        h1 h1Var = h1.f7162a;
        if (h1Var == null) {
            a(83);
        }
        return h1Var;
    }

    public static ca.u k(ca.e eVar, boolean z10) {
        if (eVar == null) {
            a(48);
        }
        ca.f fVarK = eVar.k();
        if (fVarK == ca.f.ENUM_CLASS || fVarK.f()) {
            ca.u uVar = ca.t.f7185a;
            if (uVar == null) {
                a(49);
            }
            return uVar;
        }
        if (G(eVar)) {
            if (z10) {
                ca.u uVar2 = ca.t.f7187c;
                if (uVar2 == null) {
                    a(50);
                }
                return uVar2;
            }
            ca.u uVar3 = ca.t.f7185a;
            if (uVar3 == null) {
                a(51);
            }
            return uVar3;
        }
        if (u(eVar)) {
            ca.u uVar4 = ca.t.f7196l;
            if (uVar4 == null) {
                a(52);
            }
            return uVar4;
        }
        ca.u uVar5 = ca.t.f7189e;
        if (uVar5 == null) {
            a(53);
        }
        return uVar5;
    }

    public static b1 l(ca.m mVar) {
        if (mVar == null) {
            a(0);
        }
        if (mVar instanceof ca.e) {
            return ((ca.e) mVar).P0();
        }
        return null;
    }

    public static gb.d m(ca.m mVar) {
        if (mVar == null) {
            a(2);
        }
        gb.c cVarO = o(mVar);
        return cVarO != null ? cVarO.i() : p(mVar);
    }

    public static gb.c n(ca.m mVar) {
        if (mVar == null) {
            a(3);
        }
        gb.c cVarO = o(mVar);
        if (cVarO == null) {
            cVarO = p(mVar).m();
        }
        if (cVarO == null) {
            a(4);
        }
        return cVarO;
    }

    private static gb.c o(ca.m mVar) {
        if (mVar == null) {
            a(5);
        }
        if ((mVar instanceof h0) || ac.l.m(mVar)) {
            return gb.c.f10916d;
        }
        if (mVar instanceof u0) {
            return ((u0) mVar).e();
        }
        if (mVar instanceof n0) {
            return ((n0) mVar).e();
        }
        return null;
    }

    private static gb.d p(ca.m mVar) {
        if (mVar == null) {
            a(6);
        }
        gb.d dVarB = m(mVar.b()).b(mVar.getName());
        if (dVarB == null) {
            a(7);
        }
        return dVarB;
    }

    public static ca.m q(ca.m mVar, Class cls) {
        if (cls == null) {
            a(18);
        }
        return r(mVar, cls, true);
    }

    public static ca.m r(ca.m mVar, Class cls, boolean z10) {
        if (cls == null) {
            a(19);
        }
        if (mVar == null) {
            return null;
        }
        if (z10) {
            mVar = mVar.b();
        }
        while (mVar != null) {
            if (cls.isInstance(mVar)) {
                return mVar;
            }
            mVar = mVar.b();
        }
        return null;
    }

    public static ca.e s(ca.e eVar) {
        if (eVar == null) {
            a(44);
        }
        Iterator it = eVar.o().c().iterator();
        while (it.hasNext()) {
            ca.e eVarE = e((r0) it.next());
            if (eVarE.k() != ca.f.INTERFACE) {
                return eVarE;
            }
        }
        return null;
    }

    public static boolean t(ca.m mVar) {
        return D(mVar, ca.f.ANNOTATION_CLASS);
    }

    public static boolean u(ca.m mVar) {
        if (mVar == null) {
            a(34);
        }
        return v(mVar) && mVar.getName().equals(gb.h.f10933b);
    }

    public static boolean v(ca.m mVar) {
        return D(mVar, ca.f.CLASS);
    }

    public static boolean w(ca.m mVar) {
        return v(mVar) || A(mVar);
    }

    public static boolean x(ca.m mVar) {
        return D(mVar, ca.f.OBJECT) && ((ca.e) mVar).E();
    }

    public static boolean y(ca.m mVar) {
        return (mVar instanceof ca.q) && ((ca.q) mVar).h() == ca.t.f7190f;
    }

    public static boolean z(ca.e eVar, ca.e eVar2) {
        if (eVar == null) {
            a(26);
        }
        if (eVar2 == null) {
            a(27);
        }
        Iterator it = eVar.o().c().iterator();
        while (it.hasNext()) {
            if (F((r0) it.next(), eVar2.a())) {
                return true;
            }
        }
        return false;
    }
}

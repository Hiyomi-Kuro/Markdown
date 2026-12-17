package kb;

import ca.b1;
import ca.e0;
import ca.f1;
import ca.g1;
import ca.h0;
import ca.y0;
import ca.z;
import fa.k0;
import fa.l0;
import fa.m0;
import fa.n0;
import fa.o0;

import java.util.Collections;
import java.util.List;
import yb.c1;
import yb.c2;
import yb.m2;
import yb.q1;
import yb.r0;
import yb.u0;

import java.util.Collections;
import java.util.List;
import yb.c1;
import yb.c2;
import yb.m2;
import yb.q1;
import yb.r0;
import yb.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a extends fa.i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ca.e eVar, g1 g1Var, boolean z10) {
            super(eVar, null, da.h.f9348e.b(), true, ca.b.a.DECLARATION, g1Var);
            if (eVar == null) {
                M(0);
            }
            if (g1Var == null) {
                M(1);
            }
            w1(Collections.EMPTY_LIST, i.k(eVar, z10));
        }

        private static /* synthetic */ void M(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "containingClass";
            } else {
                objArr[0] = "source";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory$DefaultClassConstructorDescriptor";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }
    }

    private static /* synthetic */ void a(int i10) {
        String str = (i10 == 12 || i10 == 23 || i10 == 25) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 12 || i10 == 23 || i10 == 25) ? 2 : 3];
        switch (i10) {
            case 1:
            case 4:
            case 8:
            case 14:
            case 16:
            case 18:
            case 31:
            case 33:
            case 35:
                objArr[0] = "annotations";
                break;
            case 2:
            case 5:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[0] = "parameterAnnotations";
                break;
            case 3:
            case 7:
            case 13:
            case 15:
            case 17:
            default:
                objArr[0] = "propertyDescriptor";
                break;
            case 6:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 19:
                objArr[0] = "sourceElement";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[0] = "visibility";
                break;
            case 12:
            case 23:
            case 25:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                break;
            case 20:
                objArr[0] = "containingClass";
                break;
            case 21:
                objArr[0] = "source";
                break;
            case 22:
            case 24:
            case 26:
                objArr[0] = "enumClass";
                break;
            case 27:
            case 28:
            case 29:
                objArr[0] = "descriptor";
                break;
            case 30 /* 30 */:
            case 32:
            case 34:
                objArr[0] = "owner";
                break;
        }
        if (i10 == 12) {
            objArr[1] = "createSetter";
        } else if (i10 == 23) {
            objArr[1] = "createEnumValuesMethod";
        } else if (i10 != 25) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
        } else {
            objArr[1] = "createEnumValueOfMethod";
        }
        switch (i10) {
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[2] = "createSetter";
                break;
            case 12:
            case 23:
            case 25:
                break;
            case 13:
            case 14:
                objArr[2] = "createDefaultGetter";
                break;
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                objArr[2] = "createGetter";
                break;
            case 20:
            case 21:
                objArr[2] = "createPrimaryConstructorForObject";
                break;
            case 22:
                objArr[2] = "createEnumValuesMethod";
                break;
            case 24:
                objArr[2] = "createEnumValueOfMethod";
                break;
            case 26:
                objArr[2] = "createEnumEntriesProperty";
                break;
            case 27:
                objArr[2] = "isEnumValuesMethod";
                break;
            case 28:
                objArr[2] = "isEnumValueOfMethod";
                break;
            case 29:
                objArr[2] = "isEnumSpecialMethod";
                break;
            case 30 /* 30 */:
            case 31:
                objArr[2] = "createExtensionReceiverParameterForCallable";
                break;
            case 32:
            case 33:
                objArr[2] = "createContextReceiverParameterForCallable";
                break;
            case 34:
            case 35:
                objArr[2] = "createContextReceiverParameterForClass";
                break;
            default:
                objArr[2] = "createDefaultSetter";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 12 && i10 != 23 && i10 != 25) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static b1 b(ca.a aVar, r0 r0Var, gb.f fVar, da.h hVar, int i10) {
        if (aVar == null) {
            a(32);
        }
        if (hVar == null) {
            a(33);
        }
        if (r0Var == null) {
            return null;
        }
        return new n0(aVar, new sb.c(aVar, r0Var, fVar, null), hVar, gb.g.a(i10));
    }

    public static b1 c(ca.e eVar, r0 r0Var, gb.f fVar, da.h hVar, int i10) {
        if (eVar == null) {
            a(34);
        }
        if (hVar == null) {
            a(35);
        }
        if (r0Var == null) {
            return null;
        }
        return new n0(eVar, new sb.b(eVar, r0Var, fVar, null), hVar, gb.g.a(i10));
    }

    public static l0 d(y0 y0Var, da.h hVar) {
        if (y0Var == null) {
            a(13);
        }
        if (hVar == null) {
            a(14);
        }
        return j(y0Var, hVar, true, false, false);
    }

    public static m0 e(y0 y0Var, da.h hVar, da.h hVar2) {
        if (y0Var == null) {
            a(0);
        }
        if (hVar == null) {
            a(1);
        }
        if (hVar2 == null) {
            a(2);
        }
        return n(y0Var, hVar, hVar2, true, false, false, y0Var.n());
    }

    public static y0 f(ca.e eVar) {
        if (eVar == null) {
            a(26);
        }
        h0 h0VarG = i.g(eVar);
        ca.e eVarA = v.a(h0VarG).a(h0VarG);
        if (eVarA == null) {
            return null;
        }
        da.h.a aVar = da.h.f9348e;
        da.h hVarB = aVar.b();
        e0 e0Var = e0.FINAL;
        ca.u uVar = ca.t.f7189e;
        gb.f fVar = z9.o.f24412e;
        ca.b.a aVar2 = ca.b.a.SYNTHESIZED;
        k0 k0VarU0 = k0.U0(eVar, hVarB, e0Var, uVar, false, fVar, aVar2, eVar.n(), false, false, false, false, false, false);
        l0 l0Var = new l0(k0VarU0, aVar.b(), e0Var, uVar, false, false, false, aVar2, null, eVar.n());
        k0VarU0.a1(l0Var, null);
        c1 c1VarI = u0.i(q1.f23977q.k(), eVarA.o(), Collections.singletonList(new c2(eVar.w())), false);
        List list = Collections.EMPTY_LIST;
        k0VarU0.h1(c1VarI, list, null, null, list);
        l0Var.V0(k0VarU0.g());
        return k0VarU0;
    }

    public static f1 g(ca.e eVar) {
        if (eVar == null) {
            a(24);
        }
        da.h.a aVar = da.h.f9348e;
        o0 o0VarR1 = o0.r1(eVar, aVar.b(), z9.o.f24413f, ca.b.a.SYNTHESIZED, eVar.n());
        fa.u0 u0Var = new fa.u0(o0VarR1, null, 0, aVar.b(), gb.f.l("value"), ob.e.m(eVar).X(), false, false, false, null, eVar.n());
        List list = Collections.EMPTY_LIST;
        o0 o0VarT1 = o0VarR1.X0(null, null, list, list, Collections.singletonList(u0Var), eVar.w(), e0.FINAL, ca.t.f7189e);
        if (o0VarT1 == null) {
            a(25);
        }
        return o0VarT1;
    }

    public static f1 h(ca.e eVar) {
        if (eVar == null) {
            a(22);
        }
        o0 o0VarR1 = o0.r1(eVar, da.h.f9348e.b(), z9.o.f24411d, ca.b.a.SYNTHESIZED, eVar.n());
        List list = Collections.EMPTY_LIST;
        o0 o0VarT1 = o0VarR1.X0(null, null, list, list, list, ob.e.m(eVar).m(m2.INVARIANT, eVar.w()), e0.FINAL, ca.t.f7189e);
        if (o0VarT1 == null) {
            a(23);
        }
        return o0VarT1;
    }

    public static b1 i(ca.a aVar, r0 r0Var, da.h hVar) {
        if (aVar == null) {
            a(30);
        }
        if (hVar == null) {
            a(31);
        }
        if (r0Var == null) {
            return null;
        }
        return new n0(aVar, new sb.d(aVar, r0Var, null), hVar);
    }

    public static l0 j(y0 y0Var, da.h hVar, boolean z10, boolean z11, boolean z12) {
        if (y0Var == null) {
            a(15);
        }
        if (hVar == null) {
            a(16);
        }
        return k(y0Var, hVar, z10, z11, z12, y0Var.n());
    }

    public static l0 k(y0 y0Var, da.h hVar, boolean z10, boolean z11, boolean z12, g1 g1Var) {
        if (y0Var == null) {
            a(17);
        }
        if (hVar == null) {
            a(18);
        }
        if (g1Var == null) {
            a(19);
        }
        return new l0(y0Var, hVar, y0Var.q(), y0Var.h(), z10, z11, z12, ca.b.a.DECLARATION, null, g1Var);
    }

    public static fa.i l(ca.e eVar, g1 g1Var) {
        if (eVar == null) {
            a(20);
        }
        if (g1Var == null) {
            a(21);
        }
        return new a(eVar, g1Var, false);
    }

    public static m0 m(y0 y0Var, da.h hVar, da.h hVar2, boolean z10, boolean z11, boolean z12, ca.u uVar, g1 g1Var) {
        if (y0Var == null) {
            a(7);
        }
        if (hVar == null) {
            a(8);
        }
        if (hVar2 == null) {
            a(9);
        }
        if (uVar == null) {
            a(10);
        }
        if (g1Var == null) {
            a(11);
        }
        m0 m0Var = new m0(y0Var, hVar, y0Var.q(), uVar, z10, z11, z12, ca.b.a.DECLARATION, null, g1Var);
        m0Var.W0(m0.U0(m0Var, y0Var.getType(), hVar2));
        return m0Var;
    }

    public static m0 n(y0 y0Var, da.h hVar, da.h hVar2, boolean z10, boolean z11, boolean z12, g1 g1Var) {
        if (y0Var == null) {
            a(3);
        }
        if (hVar == null) {
            a(4);
        }
        if (hVar2 == null) {
            a(5);
        }
        if (g1Var == null) {
            a(6);
        }
        return m(y0Var, hVar, hVar2, z10, z11, z12, y0Var.h(), g1Var);
    }

    private static boolean o(z zVar) {
        if (zVar == null) {
            a(29);
        }
        return zVar.k() == ca.b.a.SYNTHESIZED && i.A(zVar.b());
    }

    public static boolean p(z zVar) {
        if (zVar == null) {
            a(28);
        }
        return zVar.getName().equals(z9.o.f24413f) && o(zVar);
    }

    public static boolean q(z zVar) {
        if (zVar == null) {
            a(27);
        }
        return zVar.getName().equals(z9.o.f24411d) && o(zVar);
    }
}

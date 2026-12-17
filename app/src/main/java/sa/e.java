package sa;

import ca.b1;
import ca.e0;
import ca.f1;
import ca.g1;
import ca.m;
import ca.u;
import ca.z;
import fa.o0;
import fc.s;
import java.util.List;
import java.util.Map;
import y8.v;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class e extends o0 implements sa.a {
    public static final ca.a.InterfaceC0120a V = new a();
    public static final ca.a.InterfaceC0120a W = new b();
    private c T;
    private final boolean U;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements ca.a.InterfaceC0120a {
        a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b implements ca.a.InterfaceC0120a {
        b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private enum c {
        NON_STABLE_DECLARED(false, false),
        STABLE_DECLARED(true, false),
        NON_STABLE_SYNTHESIZED(false, true),
        STABLE_SYNTHESIZED(true, true);


        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final boolean f18310p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final boolean f18311q;

        c(boolean z10, boolean z11) {
            this.f18310p = z10;
            this.f18311q = z11;
        }

        private static /* synthetic */ void a(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus", "get"));
        }

        public static c f(boolean z10, boolean z11) {
            c cVar;
            if (z10) {
                cVar = z11 ? STABLE_SYNTHESIZED : STABLE_DECLARED;
            } else {
                cVar = z11 ? NON_STABLE_SYNTHESIZED : NON_STABLE_DECLARED;
            }
            if (cVar == null) {
                a(0);
            }
            return cVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected e(m mVar, f1 f1Var, da.h hVar, gb.f fVar, ca.b.a aVar, g1 g1Var, boolean z10) {
        super(mVar, f1Var, hVar, fVar, aVar, g1Var);
        if (mVar == null) {
            M(0);
        }
        if (hVar == null) {
            M(1);
        }
        if (fVar == null) {
            M(2);
        }
        if (aVar == null) {
            M(3);
        }
        if (g1Var == null) {
            M(4);
        }
        this.T = null;
        this.U = z10;
    }

    private static /* synthetic */ void M(int i10) {
        String str = (i10 == 13 || i10 == 18 || i10 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 13 || i10 == 18 || i10 == 21) ? 2 : 3];
        switch (i10) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[0] = "contextReceiverParameters";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[0] = "typeParameters";
                break;
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i10 == 13) {
            objArr[1] = "initialize";
        } else if (i10 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i10 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i10) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 13 && i10 != 18 && i10 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public static e v1(m mVar, da.h hVar, gb.f fVar, g1 g1Var, boolean z10) {
        if (mVar == null) {
            M(5);
        }
        if (hVar == null) {
            M(6);
        }
        if (fVar == null) {
            M(7);
        }
        if (g1Var == null) {
            M(8);
        }
        return new e(mVar, null, hVar, fVar, ca.b.a.DECLARATION, g1Var, z10);
    }

    @Override // fa.s, ca.a
    public boolean L() {
        return this.T.f18311q;
    }

    @Override // fa.s
    public boolean W0() {
        return this.T.f18310p;
    }

    @Override // fa.o0
    public o0 u1(b1 b1Var, b1 b1Var2, List list, List list2, List list3, r0 r0Var, e0 e0Var, u uVar, Map map) {
        if (list == null) {
            M(9);
        }
        if (list2 == null) {
            M(10);
        }
        if (list3 == null) {
            M(11);
        }
        if (uVar == null) {
            M(12);
        }
        o0 o0VarU1 = super.u1(b1Var, b1Var2, list, list2, list3, r0Var, e0Var, uVar, map);
        l1(s.f10562a.a(o0VarU1).a());
        if (o0VarU1 == null) {
            M(13);
        }
        return o0VarU1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // fa.o0, fa.s
    /* JADX INFO: renamed from: w1, reason: merged with bridge method [inline-methods] */
    public e R0(m mVar, z zVar, ca.b.a aVar, gb.f fVar, da.h hVar, g1 g1Var) {
        if (mVar == null) {
            M(14);
        }
        if (aVar == null) {
            M(15);
        }
        if (hVar == null) {
            M(16);
        }
        if (g1Var == null) {
            M(17);
        }
        f1 f1Var = (f1) zVar;
        if (fVar == null) {
            fVar = getName();
        }
        e eVar = new e(mVar, f1Var, hVar, fVar, aVar, g1Var, this.U);
        eVar.y1(W0(), L());
        return eVar;
    }

    @Override // sa.a
    /* JADX INFO: renamed from: x1, reason: merged with bridge method [inline-methods] */
    public e o0(r0 r0Var, List list, r0 r0Var2, v vVar) {
        if (list == null) {
            M(19);
        }
        if (r0Var2 == null) {
            M(20);
        }
        e eVar = (e) y().d(h.a(list, l(), this)).o(r0Var2).h(r0Var == null ? null : kb.h.i(this, r0Var, da.h.f9348e.b())).a().g().build();
        if (vVar != null) {
            eVar.a1((ca.a.InterfaceC0120a) vVar.c(), vVar.d());
        }
        if (eVar == null) {
            M(21);
        }
        return eVar;
    }

    public void y1(boolean z10, boolean z11) {
        this.T = c.f(z10, z11);
    }
}

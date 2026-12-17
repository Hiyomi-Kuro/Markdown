package t0;

import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class g3 implements h2.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f18521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z2 f18522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u0.g f18523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final z.p0 f18524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f18525e;

    public /* synthetic */ g3(boolean z10, z2 z2Var, u0.g gVar, z.p0 p0Var, float f10, m9.k kVar) {
        this(z10, z2Var, gVar, p0Var, f10);
    }

    private final int k(f3.e eVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j10, boolean z10, float f10) {
        int iB1 = eVar.b1(f3.i.m(this.f18524d.c() + this.f18524d.a())) + ((i11 <= 0 || z10) ? 0 : Math.max(eVar.b1(f3.i.m(this.f18525e * 2)), h3.b.c(0, i11, w0.n.f21536a.a().a(f10)))) + b9.a.f(i10, i16, i14, i15, z10 ? 0 : h3.b.c(i11, 0, f10));
        if (!z10) {
            i11 = 0;
        }
        return f3.c.f(j10, i11 + Math.max(i12, Math.max(i13, iB1)) + i17);
    }

    private final int l(int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10) {
        int i17 = i12 + i13;
        return f3.c.g(j10, i10 + Math.max(i14 + i17, Math.max(i16 + i17, i15)) + i11);
    }

    private final int m(h2.m mVar, List list, int i10, l9.p pVar) {
        Object obj;
        Object obj2;
        int i11;
        int iD;
        int iIntValue;
        Object obj3;
        int iIntValue2;
        Object obj4;
        Object obj5;
        int i12;
        Object obj6;
        int i13;
        Object obj7;
        int size = list.size();
        int i14 = 0;
        while (true) {
            obj = null;
            if (i14 >= size) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i14);
            if (m9.t.a(u0.i.b((h2.l) obj2), "Leading")) {
                break;
            }
            i14++;
        }
        h2.l lVar = (h2.l) obj2;
        if (lVar != null) {
            i11 = i10;
            iD = u0.i.d(i11, lVar.S(IntCompanionObject.MAX_VALUE));
            iIntValue = ((Number) pVar.u(lVar, Integer.valueOf(i11))).intValue();
        } else {
            i11 = i10;
            iD = i11;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size2) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i15);
            if (m9.t.a(u0.i.b((h2.l) obj3), "Trailing")) {
                break;
            }
            i15++;
        }
        h2.l lVar2 = (h2.l) obj3;
        if (lVar2 != null) {
            iD = u0.i.d(iD, lVar2.S(IntCompanionObject.MAX_VALUE));
            iIntValue2 = ((Number) pVar.u(lVar2, Integer.valueOf(i11))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i16 = 0;
        while (true) {
            if (i16 >= size3) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i16);
            if (m9.t.a(u0.i.b((h2.l) obj4), "Label")) {
                break;
            }
            i16++;
        }
        Object obj8 = (h2.l) obj4;
        int iIntValue3 = obj8 != null ? ((Number) pVar.u(obj8, Integer.valueOf(iD))).intValue() : 0;
        int size4 = list.size();
        int i17 = 0;
        while (true) {
            if (i17 >= size4) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i17);
            if (m9.t.a(u0.i.b((h2.l) obj5), "Prefix")) {
                break;
            }
            i17++;
        }
        h2.l lVar3 = (h2.l) obj5;
        if (lVar3 != null) {
            int iIntValue4 = ((Number) pVar.u(lVar3, Integer.valueOf(iD))).intValue();
            iD = u0.i.d(iD, lVar3.S(IntCompanionObject.MAX_VALUE));
            i12 = iIntValue4;
        } else {
            i12 = 0;
        }
        int size5 = list.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size5) {
                obj6 = null;
                break;
            }
            obj6 = list.get(i18);
            if (m9.t.a(u0.i.b((h2.l) obj6), "Suffix")) {
                break;
            }
            i18++;
        }
        h2.l lVar4 = (h2.l) obj6;
        if (lVar4 != null) {
            int iIntValue5 = ((Number) pVar.u(lVar4, Integer.valueOf(iD))).intValue();
            iD = u0.i.d(iD, lVar4.S(IntCompanionObject.MAX_VALUE));
            i13 = iIntValue5;
        } else {
            i13 = 0;
        }
        int size6 = list.size();
        for (int i19 = 0; i19 < size6; i19++) {
            Object obj9 = list.get(i19);
            if (m9.t.a(u0.i.b((h2.l) obj9), "TextField")) {
                int iIntValue6 = ((Number) pVar.u(obj9, Integer.valueOf(iD))).intValue();
                int size7 = list.size();
                int i20 = 0;
                while (true) {
                    if (i20 >= size7) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i20);
                    if (m9.t.a(u0.i.b((h2.l) obj7), "Hint")) {
                        break;
                    }
                    i20++;
                }
                Object obj10 = (h2.l) obj7;
                int iIntValue7 = obj10 != null ? ((Number) pVar.u(obj10, Integer.valueOf(iD))).intValue() : 0;
                int size8 = list.size();
                for (int i21 = 0; i21 < size8; i21++) {
                    Object obj11 = list.get(i21);
                    if (m9.t.a(u0.i.b((h2.l) obj11), "Supporting")) {
                        obj = obj11;
                        break;
                    }
                }
                Object obj12 = (h2.l) obj;
                return k(mVar, iIntValue6, iIntValue3, iIntValue, iIntValue2, i12, i13, iIntValue7, obj12 != null ? ((Number) pVar.u(obj12, Integer.valueOf(i11))).intValue() : 0, f3.c.b(0, 0, 0, 0, 15, null), false, this.f18523c.b());
            }
        }
        h3.a.e("Collection contains no element matching the predicate.");
        throw new y8.k();
    }

    private final int n(List list, int i10, l9.p pVar) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            Object obj7 = list.get(i11);
            if (m9.t.a(u0.i.b((h2.l) obj7), "TextField")) {
                int iIntValue = ((Number) pVar.u(obj7, Integer.valueOf(i10))).intValue();
                int size2 = list.size();
                int i12 = 0;
                while (true) {
                    obj = null;
                    if (i12 >= size2) {
                        obj2 = null;
                        break;
                    }
                    obj2 = list.get(i12);
                    if (m9.t.a(u0.i.b((h2.l) obj2), "Label")) {
                        break;
                    }
                    i12++;
                }
                h2.l lVar = (h2.l) obj2;
                int iIntValue2 = lVar != null ? ((Number) pVar.u(lVar, Integer.valueOf(i10))).intValue() : 0;
                int size3 = list.size();
                int i13 = 0;
                while (true) {
                    if (i13 >= size3) {
                        obj3 = null;
                        break;
                    }
                    obj3 = list.get(i13);
                    if (m9.t.a(u0.i.b((h2.l) obj3), "Trailing")) {
                        break;
                    }
                    i13++;
                }
                h2.l lVar2 = (h2.l) obj3;
                int iIntValue3 = lVar2 != null ? ((Number) pVar.u(lVar2, Integer.valueOf(i10))).intValue() : 0;
                int size4 = list.size();
                int i14 = 0;
                while (true) {
                    if (i14 >= size4) {
                        obj4 = null;
                        break;
                    }
                    obj4 = list.get(i14);
                    if (m9.t.a(u0.i.b((h2.l) obj4), "Prefix")) {
                        break;
                    }
                    i14++;
                }
                h2.l lVar3 = (h2.l) obj4;
                int iIntValue4 = lVar3 != null ? ((Number) pVar.u(lVar3, Integer.valueOf(i10))).intValue() : 0;
                int size5 = list.size();
                int i15 = 0;
                while (true) {
                    if (i15 >= size5) {
                        obj5 = null;
                        break;
                    }
                    obj5 = list.get(i15);
                    if (m9.t.a(u0.i.b((h2.l) obj5), "Suffix")) {
                        break;
                    }
                    i15++;
                }
                h2.l lVar4 = (h2.l) obj5;
                int iIntValue5 = lVar4 != null ? ((Number) pVar.u(lVar4, Integer.valueOf(i10))).intValue() : 0;
                int size6 = list.size();
                int i16 = 0;
                while (true) {
                    if (i16 >= size6) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i16);
                    if (m9.t.a(u0.i.b((h2.l) obj6), "Leading")) {
                        break;
                    }
                    i16++;
                }
                h2.l lVar5 = (h2.l) obj6;
                int iIntValue6 = lVar5 != null ? ((Number) pVar.u(lVar5, Integer.valueOf(i10))).intValue() : 0;
                int size7 = list.size();
                for (int i17 = 0; i17 < size7; i17++) {
                    Object obj8 = list.get(i17);
                    if (m9.t.a(u0.i.b((h2.l) obj8), "Hint")) {
                        obj = obj8;
                        break;
                    }
                }
                h2.l lVar6 = (h2.l) obj;
                return l(iIntValue6, iIntValue3, iIntValue4, iIntValue5, iIntValue, iIntValue2, lVar6 != null ? ((Number) pVar.u(lVar6, Integer.valueOf(i10))).intValue() : 0, f3.c.b(0, 0, 0, 0, 15, null));
            }
        }
        h3.a.e("Collection contains no element matching the predicate.");
        throw new y8.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(h2.l lVar, int i10) {
        return lVar.B(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int p(h2.l lVar, int i10) {
        return lVar.S(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 q(m9.o0 o0Var, boolean z10, g3 g3Var, int i10, int i11, androidx.compose.ui.layout.l lVar, int i12, int i13, androidx.compose.ui.layout.s sVar, androidx.compose.ui.layout.s sVar2, androidx.compose.ui.layout.s sVar3, androidx.compose.ui.layout.s sVar4, androidx.compose.ui.layout.s sVar5, androidx.compose.ui.layout.s sVar6, androidx.compose.ui.layout.s sVar7, androidx.compose.ui.layout.s sVar8, float f10, androidx.compose.ui.layout.s.a aVar) {
        androidx.compose.ui.layout.l lVar2;
        int iB1;
        int i14;
        if (o0Var.f14422p != null) {
            if (z10) {
                lVar2 = lVar;
                i14 = 0;
            } else {
                if (g3Var.f18521a) {
                    iB1 = k1.e.f13092a.h().a(((androidx.compose.ui.layout.s) o0Var.f14422p).w0(), i10);
                    lVar2 = lVar;
                } else {
                    lVar2 = lVar;
                    iB1 = i11 + lVar2.b1(g3Var.f18525e);
                }
                i14 = iB1;
            }
            int i15 = z10 ? 0 : i11;
            Object obj = o0Var.f14422p;
            g3Var.t(aVar, i12, i13, sVar, (androidx.compose.ui.layout.s) obj, sVar2, sVar3, sVar4, sVar5, sVar6, sVar7, sVar8, i14, i15, z10, f10, i11 + (z10 ? 0 : ((androidx.compose.ui.layout.s) obj).w0()), lVar2.getLayoutDirection());
        } else {
            g3Var.u(aVar, i12, i13, sVar, sVar2, sVar3, sVar4, sVar5, sVar6, sVar7, sVar8, lVar.getDensity());
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int r(h2.l lVar, int i10) {
        return lVar.m0(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int s(h2.l lVar, int i10) {
        return lVar.R(i10);
    }

    private final void t(androidx.compose.ui.layout.s.a aVar, int i10, int i11, androidx.compose.ui.layout.s sVar, androidx.compose.ui.layout.s sVar2, androidx.compose.ui.layout.s sVar3, androidx.compose.ui.layout.s sVar4, androidx.compose.ui.layout.s sVar5, androidx.compose.ui.layout.s sVar6, androidx.compose.ui.layout.s sVar7, androidx.compose.ui.layout.s sVar8, androidx.compose.ui.layout.s sVar9, int i12, int i13, boolean z10, float f10, int i14, f3.v vVar) {
        int iW0 = z10 ? sVar2.w0() : 0;
        androidx.compose.ui.layout.s.a.K(aVar, sVar8, 0, iW0, 0.0f, 4, null);
        int iA = (i11 - u0.i.a(sVar9)) - (z10 ? sVar2.w0() : 0);
        if (sVar4 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar4, 0, iW0 + k1.e.f13092a.h().a(sVar4.w0(), iA), 0.0f, 4, null);
        }
        int iC = h3.b.c(i12, i13, f10);
        if (z10) {
            androidx.compose.ui.layout.s.a.K(aVar, sVar2, u0.c0.F(this.f18522b).a(sVar2.E0(), i10, vVar), iC, 0.0f, 4, null);
        } else {
            int iC2 = vVar == f3.v.Ltr ? u0.i.c(sVar4) : u0.i.c(sVar5);
            androidx.compose.ui.layout.s.a.K(aVar, sVar2, h3.b.c(u0.c0.B(this.f18522b).a(sVar2.E0(), (i10 - u0.i.c(sVar4)) - u0.i.c(sVar5), vVar) + iC2, u0.c0.F(this.f18522b).a(sVar2.E0(), (i10 - u0.i.c(sVar4)) - u0.i.c(sVar5), vVar) + iC2, f10), iC, 0.0f, 4, null);
        }
        if (sVar6 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar6, u0.i.c(sVar4), iW0 + i14, 0.0f, 4, null);
        }
        int iC3 = u0.i.c(sVar4) + u0.i.c(sVar6);
        int i15 = iW0 + i14;
        androidx.compose.ui.layout.s.a.P(aVar, sVar, iC3, i15, 0.0f, 4, null);
        if (sVar3 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar3, iC3, i15, 0.0f, 4, null);
        }
        if (sVar7 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar7, (i10 - u0.i.c(sVar5)) - sVar7.E0(), i15, 0.0f, 4, null);
        }
        if (sVar5 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar5, i10 - sVar5.E0(), iW0 + k1.e.f13092a.h().a(sVar5.w0(), iA), 0.0f, 4, null);
        }
        if (sVar9 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar9, 0, iW0 + iA, 0.0f, 4, null);
        }
    }

    private final void u(androidx.compose.ui.layout.s.a aVar, int i10, int i11, androidx.compose.ui.layout.s sVar, androidx.compose.ui.layout.s sVar2, androidx.compose.ui.layout.s sVar3, androidx.compose.ui.layout.s sVar4, androidx.compose.ui.layout.s sVar5, androidx.compose.ui.layout.s sVar6, androidx.compose.ui.layout.s sVar7, androidx.compose.ui.layout.s sVar8, float f10) {
        androidx.compose.ui.layout.s.a.M(aVar, sVar7, f3.p.f10005b.b(), 0.0f, 2, null);
        int iA = i11 - u0.i.a(sVar8);
        int iB = o9.a.b(this.f18524d.c() * f10);
        if (sVar3 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar3, 0, k1.e.f13092a.h().a(sVar3.w0(), iA), 0.0f, 4, null);
        }
        if (sVar5 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar5, u0.i.c(sVar3), v(this, iA, iB, sVar5), 0.0f, 4, null);
        }
        int iC = u0.i.c(sVar5) + u0.i.c(sVar3);
        androidx.compose.ui.layout.s.a.P(aVar, sVar, iC, v(this, iA, iB, sVar), 0.0f, 4, null);
        if (sVar2 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar2, iC, v(this, iA, iB, sVar2), 0.0f, 4, null);
        }
        if (sVar6 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar6, (i10 - u0.i.c(sVar4)) - sVar6.E0(), v(this, iA, iB, sVar6), 0.0f, 4, null);
        }
        if (sVar4 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar4, i10 - sVar4.E0(), k1.e.f13092a.h().a(sVar4.w0(), iA), 0.0f, 4, null);
        }
        if (sVar8 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar8, 0, iA, 0.0f, 4, null);
        }
    }

    private static final int v(g3 g3Var, int i10, int i11, androidx.compose.ui.layout.s sVar) {
        return g3Var.f18521a ? k1.e.f13092a.h().a(sVar.w0(), i10) : i11;
    }

    @Override // h2.d0
    public int b(h2.m mVar, List list, int i10) {
        return n(list, i10, new l9.p() { // from class: t0.f3
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return Integer.valueOf(g3.s((h2.l) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // h2.d0
    public h2.e0 c(final androidx.compose.ui.layout.l lVar, List list, long j10) {
        Object obj;
        Object obj2;
        long j11;
        androidx.compose.ui.layout.s sVarT;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        final float fB = this.f18523c.b();
        final int iB1 = lVar.b1(this.f18524d.c());
        int iB2 = lVar.b1(this.f18524d.a());
        long jD = f3.b.d(j10, 0, 0, 0, 0, 10, null);
        int size = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i10);
            if (m9.t.a(androidx.compose.ui.layout.h.a((h2.b0) obj), "Leading")) {
                break;
            }
            i10++;
        }
        h2.b0 b0Var = (h2.b0) obj;
        androidx.compose.ui.layout.s sVarT2 = b0Var != null ? b0Var.T(jD) : null;
        int iC = u0.i.c(sVarT2);
        int iMax = Math.max(0, u0.i.a(sVarT2));
        int size2 = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i11);
            if (m9.t.a(androidx.compose.ui.layout.h.a((h2.b0) obj2), "Trailing")) {
                break;
            }
            i11++;
        }
        h2.b0 b0Var2 = (h2.b0) obj2;
        if (b0Var2 != null) {
            j11 = jD;
            sVarT = b0Var2.T(f3.c.j(j11, -iC, 0, 2, null));
        } else {
            j11 = jD;
            sVarT = null;
        }
        int iC2 = iC + u0.i.c(sVarT);
        int iMax2 = Math.max(iMax, u0.i.a(sVarT));
        int size3 = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i12);
            if (m9.t.a(androidx.compose.ui.layout.h.a((h2.b0) obj3), "Prefix")) {
                break;
            }
            i12++;
        }
        h2.b0 b0Var3 = (h2.b0) obj3;
        androidx.compose.ui.layout.s sVarT3 = b0Var3 != null ? b0Var3.T(f3.c.j(j11, -iC2, 0, 2, null)) : null;
        int iC3 = iC2 + u0.i.c(sVarT3);
        int iMax3 = Math.max(iMax2, u0.i.a(sVarT3));
        int size4 = list.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size4) {
                obj4 = null;
                break;
            }
            obj4 = list.get(i13);
            if (m9.t.a(androidx.compose.ui.layout.h.a((h2.b0) obj4), "Suffix")) {
                break;
            }
            i13++;
        }
        h2.b0 b0Var4 = (h2.b0) obj4;
        androidx.compose.ui.layout.s sVarT4 = b0Var4 != null ? b0Var4.T(f3.c.j(j11, -iC3, 0, 2, null)) : null;
        int iC4 = iC3 + u0.i.c(sVarT4);
        int iMax4 = Math.max(iMax3, u0.i.a(sVarT4));
        int size5 = list.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size5) {
                obj5 = null;
                break;
            }
            obj5 = list.get(i14);
            if (m9.t.a(androidx.compose.ui.layout.h.a((h2.b0) obj5), "Label")) {
                break;
            }
            i14++;
        }
        h2.b0 b0Var5 = (h2.b0) obj5;
        m9.o0 o0Var = new m9.o0();
        o0Var.f14422p = b0Var5 != null ? b0Var5.T(f3.c.i(j11, -iC4, -iB2)) : null;
        int size6 = list.size();
        int i15 = 0;
        while (true) {
            if (i15 >= size6) {
                obj6 = null;
                break;
            }
            obj6 = list.get(i15);
            if (m9.t.a(androidx.compose.ui.layout.h.a((h2.b0) obj6), "Supporting")) {
                break;
            }
            i15++;
        }
        h2.b0 b0Var6 = (h2.b0) obj6;
        int iM0 = b0Var6 != null ? b0Var6.m0(f3.b.n(j10)) : 0;
        int iA = u0.i.a((androidx.compose.ui.layout.s) o0Var.f14422p) + iB1;
        long jI = f3.c.i(f3.b.d(j10, 0, 0, 0, 0, 11, null), -iC4, ((-iA) - iB2) - iM0);
        int size7 = list.size();
        int i16 = 0;
        while (i16 < size7) {
            h2.b0 b0Var7 = (h2.b0) list.get(i16);
            int i17 = size7;
            int i18 = i16;
            if (m9.t.a(androidx.compose.ui.layout.h.a(b0Var7), "TextField")) {
                final androidx.compose.ui.layout.s sVarT5 = b0Var7.T(jI);
                long jD2 = f3.b.d(jI, 0, 0, 0, 0, 14, null);
                int size8 = list.size();
                int i19 = 0;
                while (true) {
                    if (i19 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i19);
                    int i20 = size8;
                    int i21 = i19;
                    if (m9.t.a(androidx.compose.ui.layout.h.a((h2.b0) obj7), "Hint")) {
                        break;
                    }
                    i19 = i21 + 1;
                    size8 = i20;
                }
                h2.b0 b0Var8 = (h2.b0) obj7;
                androidx.compose.ui.layout.s sVarT6 = b0Var8 != null ? b0Var8.T(jD2) : null;
                int iMax5 = Math.max(iMax4, Math.max(u0.i.a(sVarT5), u0.i.a(sVarT6)) + iA + iB2);
                final int iL = l(u0.i.c(sVarT2), u0.i.c(sVarT), u0.i.c(sVarT3), u0.i.c(sVarT4), sVarT5.E0(), u0.i.c((androidx.compose.ui.layout.s) o0Var.f14422p), u0.i.c(sVarT6), j10);
                final androidx.compose.ui.layout.s sVarT7 = b0Var6 != null ? b0Var6.T(f3.b.d(f3.c.j(j11, 0, -iMax5, 1, null), 0, iL, 0, 0, 9, null)) : null;
                int iA2 = u0.i.a(sVarT7);
                final m9.o0 o0Var2 = o0Var;
                int iK = k(lVar, sVarT5.w0(), u0.i.a((androidx.compose.ui.layout.s) o0Var.f14422p), u0.i.a(sVarT2), u0.i.a(sVarT), u0.i.a(sVarT3), u0.i.a(sVarT4), u0.i.a(sVarT6), u0.i.a(sVarT7), j10, false, fB);
                final int i22 = iK - iA2;
                int size9 = list.size();
                int i23 = 0;
                while (i23 < size9) {
                    h2.b0 b0Var9 = (h2.b0) list.get(i23);
                    if (m9.t.a(androidx.compose.ui.layout.h.a(b0Var9), "Container")) {
                        final androidx.compose.ui.layout.s sVarT8 = b0Var9.T(f3.c.a(iL != Integer.MAX_VALUE ? iL : 0, iL, i22 != Integer.MAX_VALUE ? i22 : 0, i22));
                        final int i24 = iK;
                        final androidx.compose.ui.layout.s sVar = sVarT6;
                        final androidx.compose.ui.layout.s sVar2 = sVarT2;
                        final androidx.compose.ui.layout.s sVar3 = sVarT;
                        final androidx.compose.ui.layout.s sVar4 = sVarT3;
                        final androidx.compose.ui.layout.s sVar5 = sVarT4;
                        final boolean z10 = false;
                        return h2.f0.b(lVar, iL, i24, null, new l9.l() { // from class: t0.b3
                            @Override // l9.l
                            public final Object m(Object obj8) {
                                return g3.q(o0Var2, z10, g3.this, i22, iB1, lVar, iL, i24, sVarT5, sVar, sVar2, sVar3, sVar4, sVar5, sVarT8, sVarT7, fB, (androidx.compose.ui.layout.s.a) obj8);
                            }
                        }, 4, null);
                    }
                    i23++;
                }
                h3.a.e("Collection contains no element matching the predicate.");
                throw new y8.k();
            }
            j11 = j11;
            size7 = i17;
            i16 = i18 + 1;
            jI = jI;
            o0Var = o0Var;
        }
        h3.a.e("Collection contains no element matching the predicate.");
        throw new y8.k();
    }

    @Override // h2.d0
    public int d(h2.m mVar, List list, int i10) {
        return m(mVar, list, i10, new l9.p() { // from class: t0.d3
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return Integer.valueOf(g3.r((h2.l) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // h2.d0
    public int h(h2.m mVar, List list, int i10) {
        return m(mVar, list, i10, new l9.p() { // from class: t0.e3
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return Integer.valueOf(g3.o((h2.l) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // h2.d0
    public int i(h2.m mVar, List list, int i10) {
        return n(list, i10, new l9.p() { // from class: t0.c3
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return Integer.valueOf(g3.p((h2.l) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    private g3(boolean z10, z2 z2Var, u0.g gVar, z.p0 p0Var, float f10) {
        this.f18521a = z10;
        this.f18522b = z2Var;
        this.f18523c = gVar;
        this.f18524d = p0Var;
        this.f18525e = f10;
    }
}

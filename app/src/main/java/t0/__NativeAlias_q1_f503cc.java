package t0;

import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class __NativeAlias_q1_f503cc implements h2.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9.l f18902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f18903b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final z2 f18904c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final u0.g f18905d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final z.p0 f18906e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f18907f;

    public /* synthetic */ __NativeAlias_q1_f503cc(l9.l lVar, boolean z10, z2 z2Var, u0.g gVar, z.p0 p0Var, float f10, m9.k kVar) {
        this(lVar, z10, z2Var, gVar, p0Var, f10);
    }

    private final int k(f3.e eVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, long j10, boolean z10, float f10) {
        int iF = b9.a.f(i14, i16, i12, i13, z10 ? 0 : h3.b.c(i15, 0, f10));
        float fR0 = eVar.R0(this.f18906e.c());
        if (!z10) {
            fR0 = h3.b.b(fR0, Math.max(fR0, i15 / 2.0f), f10);
        }
        float fR1 = fR0 + iF + eVar.R0(this.f18906e.a());
        if (!z10) {
            i15 = 0;
        }
        return f3.c.f(j10, i15 + Math.max(i10, Math.max(i11, o9.a.b(fR1))) + i17);
    }

    private final int l(f3.e eVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, float f10) {
        int i17 = i12 + i13;
        int iMax = i10 + Math.max(i14 + i17, Math.max(i16 + i17, h3.b.c(i15, 0, f10))) + i11;
        z.p0 p0Var = this.f18906e;
        f3.v vVar = f3.v.Ltr;
        return f3.c.g(j10, Math.max(iMax, o9.a.b((i15 + eVar.R0(f3.i.m(p0Var.b(vVar) + this.f18906e.d(vVar)))) * f10)));
    }

    private final int m(h2.m mVar, List list, int i10, l9.p pVar) {
        Object obj;
        int iD;
        int iIntValue;
        Object obj2;
        int iIntValue2;
        Object obj3;
        Object obj4;
        int iIntValue3;
        Object obj5;
        int iIntValue4;
        Object obj6;
        Object obj7;
        __NativeAlias_q1_f503cc q1Var = this;
        float fB = q1Var.f18905d.b();
        int size = list.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i11);
            if (m9.t.a(u0.i.b((h2.l) obj), "Leading")) {
                break;
            }
            i11++;
        }
        h2.l lVar = (h2.l) obj;
        if (lVar != null) {
            iD = u0.i.d(i10, lVar.S(IntCompanionObject.MAX_VALUE));
            iIntValue = ((Number) pVar.u(lVar, Integer.valueOf(i10))).intValue();
        } else {
            iD = i10;
            iIntValue = 0;
        }
        int size2 = list.size();
        int i12 = 0;
        while (true) {
            if (i12 >= size2) {
                obj2 = null;
                break;
            }
            obj2 = list.get(i12);
            if (m9.t.a(u0.i.b((h2.l) obj2), "Trailing")) {
                break;
            }
            i12++;
        }
        h2.l lVar2 = (h2.l) obj2;
        if (lVar2 != null) {
            iD = u0.i.d(iD, lVar2.S(IntCompanionObject.MAX_VALUE));
            iIntValue2 = ((Number) pVar.u(lVar2, Integer.valueOf(i10))).intValue();
        } else {
            iIntValue2 = 0;
        }
        int size3 = list.size();
        int i13 = 0;
        while (true) {
            if (i13 >= size3) {
                obj3 = null;
                break;
            }
            obj3 = list.get(i13);
            if (m9.t.a(u0.i.b((h2.l) obj3), "Label")) {
                break;
            }
            i13++;
        }
        Object obj8 = (h2.l) obj3;
        int iIntValue5 = obj8 != null ? ((Number) pVar.u(obj8, Integer.valueOf(h3.b.c(iD, i10, fB)))).intValue() : 0;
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
        if (lVar3 != null) {
            iIntValue3 = ((Number) pVar.u(lVar3, Integer.valueOf(iD))).intValue();
            iD = u0.i.d(iD, lVar3.S(IntCompanionObject.MAX_VALUE));
        } else {
            iIntValue3 = 0;
        }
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
        if (lVar4 != null) {
            iIntValue4 = ((Number) pVar.u(lVar4, Integer.valueOf(iD))).intValue();
            iD = u0.i.d(iD, lVar4.S(IntCompanionObject.MAX_VALUE));
        } else {
            iIntValue4 = 0;
        }
        int size6 = list.size();
        int i16 = 0;
        while (i16 < size6) {
            Object obj9 = list.get(i16);
            if (m9.t.a(u0.i.b((h2.l) obj9), "TextField")) {
                int iIntValue6 = ((Number) pVar.u(obj9, Integer.valueOf(iD))).intValue();
                int size7 = list.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size7) {
                        obj6 = null;
                        break;
                    }
                    obj6 = list.get(i17);
                    if (m9.t.a(u0.i.b((h2.l) obj6), "Hint")) {
                        break;
                    }
                    i17++;
                }
                Object obj10 = (h2.l) obj6;
                int iIntValue7 = obj10 != null ? ((Number) pVar.u(obj10, Integer.valueOf(iD))).intValue() : 0;
                int size8 = list.size();
                int i18 = 0;
                while (true) {
                    if (i18 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i18);
                    if (m9.t.a(u0.i.b((h2.l) obj7), "Supporting")) {
                        break;
                    }
                    i18++;
                }
                Object obj11 = (h2.l) obj7;
                return q1Var.k(mVar, iIntValue, iIntValue2, iIntValue3, iIntValue4, iIntValue6, iIntValue5, iIntValue7, obj11 != null ? ((Number) pVar.u(obj11, Integer.valueOf(i10))).intValue() : 0, f3.c.b(0, 0, 0, 0, 15, null), false, fB);
            }
            i16++;
            iIntValue4 = iIntValue4;
            iIntValue3 = iIntValue3;
            iIntValue = iIntValue;
            q1Var = this;
        }
        h3.a.e("Collection contains no element matching the predicate.");
        throw new y8.k();
    }

    private final int n(h2.m mVar, List list, int i10, l9.p pVar) {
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
                    if (m9.t.a(u0.i.b((h2.l) obj4), "Leading")) {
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
                    if (m9.t.a(u0.i.b((h2.l) obj5), "Prefix")) {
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
                    if (m9.t.a(u0.i.b((h2.l) obj6), "Suffix")) {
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
                return l(mVar, iIntValue4, iIntValue3, iIntValue5, iIntValue6, iIntValue, iIntValue2, lVar6 != null ? ((Number) pVar.u(lVar6, Integer.valueOf(i10))).intValue() : 0, f3.c.b(0, 0, 0, 0, 15, null), this.f18905d.b());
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
    public static final y8.n0 q(__NativeAlias_q1_f503cc q1Var, int i10, int i11, androidx.compose.ui.layout.s sVar, androidx.compose.ui.layout.s sVar2, androidx.compose.ui.layout.s sVar3, androidx.compose.ui.layout.s sVar4, androidx.compose.ui.layout.s sVar5, m9.o0 o0Var, androidx.compose.ui.layout.s sVar6, androidx.compose.ui.layout.s sVar7, androidx.compose.ui.layout.s sVar8, androidx.compose.ui.layout.l lVar, boolean z10, float f10, androidx.compose.ui.layout.s.a aVar) {
        q1Var.t(aVar, i10, i11, sVar, sVar2, sVar3, sVar4, sVar5, (androidx.compose.ui.layout.s) o0Var.f14422p, sVar6, sVar7, sVar8, lVar.getDensity(), lVar.getLayoutDirection(), z10, f10, lVar.R0(q1Var.f18907f));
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

    private final void t(androidx.compose.ui.layout.s.a aVar, int i10, int i11, androidx.compose.ui.layout.s sVar, androidx.compose.ui.layout.s sVar2, androidx.compose.ui.layout.s sVar3, androidx.compose.ui.layout.s sVar4, androidx.compose.ui.layout.s sVar5, androidx.compose.ui.layout.s sVar6, androidx.compose.ui.layout.s sVar7, androidx.compose.ui.layout.s sVar8, androidx.compose.ui.layout.s sVar9, float f10, f3.v vVar, boolean z10, float f11, float f12) {
        int i12;
        int i13;
        int i14;
        int iA;
        int iA2 = z10 ? u0.i.a(sVar6) : 0;
        androidx.compose.ui.layout.s.a.K(aVar, sVar8, 0, iA2, 0.0f, 4, null);
        int iA3 = (i10 - u0.i.a(sVar9)) - (z10 ? u0.i.a(sVar6) : 0);
        int iB = o9.a.b(this.f18906e.c() * f10);
        if (sVar != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar, 0, iA2 + k1.e.f13092a.h().a(sVar.w0(), iA3), 0.0f, 4, null);
        }
        if (sVar6 != null) {
            if (z10) {
                iA = 0;
            } else {
                iA = this.f18903b ? k1.e.f13092a.h().a(sVar6.w0(), iA3) : iB;
            }
            int iC = h3.b.c(iA, z10 ? 0 : -(sVar6.w0() / 2), f11);
            if (z10) {
                androidx.compose.ui.layout.s.a.K(aVar, sVar6, u0.c0.F(this.f18904c).a(sVar6.E0(), i11, vVar), iC, 0.0f, 4, null);
            } else {
                float fJ = androidx.compose.foundation.layout.g.j(this.f18906e, vVar) * f10;
                float fI = androidx.compose.foundation.layout.g.i(this.f18906e, vVar) * f10;
                float fE0 = sVar == null ? fJ : sVar.E0() + s9.g.d(fJ - f12, 0.0f);
                float fE1 = sVar2 == null ? fI : sVar2.E0() + s9.g.d(fI - f12, 0.0f);
                f3.v vVar2 = f3.v.Ltr;
                androidx.compose.ui.layout.s.a.K(aVar, sVar6, o9.a.b(h3.b.b(u0.c0.B(this.f18904c).a(sVar6.E0(), i11 - o9.a.b(fE0 + fE1), vVar) + (vVar == vVar2 ? fE0 : fE1), u0.c0.F(this.f18904c).a(sVar6.E0(), i11 - o9.a.b(fJ + fI), vVar) + (vVar == vVar2 ? fJ : fI), f11)), iC, 0.0f, 4, null);
            }
        }
        if (sVar3 != null) {
            i12 = iA3;
            i13 = iB;
            i14 = iA2;
            androidx.compose.ui.layout.s.a.P(aVar, sVar3, u0.i.c(sVar), u(i14, this, i12, i13, sVar6, sVar3), 0.0f, 4, null);
        } else {
            i12 = iA3;
            i13 = iB;
            i14 = iA2;
        }
        int iC2 = u0.i.c(sVar) + u0.i.c(sVar3);
        androidx.compose.ui.layout.s.a.P(aVar, sVar5, iC2, u(i14, this, i12, i13, sVar6, sVar5), 0.0f, 4, null);
        if (sVar7 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar7, iC2, u(i14, this, i12, i13, sVar6, sVar7), 0.0f, 4, null);
        }
        if (sVar4 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar4, (i11 - u0.i.c(sVar2)) - sVar4.E0(), u(i14, this, i12, i13, sVar6, sVar4), 0.0f, 4, null);
        }
        if (sVar2 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar2, i11 - sVar2.E0(), i14 + k1.e.f13092a.h().a(sVar2.w0(), i12), 0.0f, 4, null);
        }
        if (sVar9 != null) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar9, 0, i14 + i12, 0.0f, 4, null);
        }
    }

    private static final int u(int i10, __NativeAlias_q1_f503cc q1Var, int i11, int i12, androidx.compose.ui.layout.s sVar, androidx.compose.ui.layout.s sVar2) {
        if (q1Var.f18903b) {
            i12 = k1.e.f13092a.h().a(sVar2.w0(), i11);
        }
        return Math.max(i10 + i12, u0.i.a(sVar) / 2);
    }

    @Override // h2.d0
    public int b(h2.m mVar, List list, int i10) {
        return n(mVar, list, i10, new l9.p() { // from class: t0.p1
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return Integer.valueOf(__NativeAlias_q1_f503cc.s((h2.l) obj, ((Integer) obj2).intValue()));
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
        long jB;
        Object obj6;
        Object obj7;
        final float fB = this.f18905d.b();
        int iB1 = lVar.b1(this.f18906e.a());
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
        int iB2 = lVar.b1(this.f18906e.b(lVar.getLayoutDirection())) + lVar.b1(this.f18906e.d(lVar.getLayoutDirection()));
        androidx.compose.ui.layout.s sVarT5 = b0Var5 != null ? b0Var5.T(f3.c.i(j11, -h3.b.c(iC4 + iB2, iB2, fB), -iB1)) : null;
        o0Var.f14422p = sVarT5;
        if (sVarT5 != null) {
            jB = q1.k.d((((long) Float.floatToRawIntBits(sVarT5.E0())) << 32) | (((long) Float.floatToRawIntBits(sVarT5.w0())) & 4294967295L));
        } else {
            jB = q1.k.f16627b.b();
        }
        this.f18902a.m(q1.k.c(jB));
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
        int iMax5 = Math.max(u0.i.a((androidx.compose.ui.layout.s) o0Var.f14422p) / 2, lVar.b1(this.f18906e.c()));
        long jD2 = f3.b.d(f3.c.i(j10, -iC4, ((-iB1) - iMax5) - iM0), 0, 0, 0, 0, 11, null);
        int size7 = list.size();
        int i16 = 0;
        while (i16 < size7) {
            h2.b0 b0Var7 = (h2.b0) list.get(i16);
            if (m9.t.a(androidx.compose.ui.layout.h.a(b0Var7), "TextField")) {
                final androidx.compose.ui.layout.s sVarT6 = b0Var7.T(jD2);
                long jD3 = f3.b.d(jD2, 0, 0, 0, 0, 14, null);
                int size8 = list.size();
                int i17 = 0;
                while (true) {
                    if (i17 >= size8) {
                        obj7 = null;
                        break;
                    }
                    obj7 = list.get(i17);
                    if (m9.t.a(androidx.compose.ui.layout.h.a((h2.b0) obj7), "Hint")) {
                        break;
                    }
                    i17++;
                }
                h2.b0 b0Var8 = (h2.b0) obj7;
                androidx.compose.ui.layout.s sVarT7 = b0Var8 != null ? b0Var8.T(jD3) : null;
                int iMax6 = Math.max(iMax4, Math.max(u0.i.a(sVarT6), u0.i.a(sVarT7)) + iMax5 + iB1);
                final int iL = l(lVar, u0.i.c(sVarT2), u0.i.c(sVarT), u0.i.c(sVarT3), u0.i.c(sVarT4), sVarT6.E0(), u0.i.c((androidx.compose.ui.layout.s) o0Var.f14422p), u0.i.c(sVarT7), j10, fB);
                final m9.o0 o0Var2 = o0Var;
                androidx.compose.ui.layout.s sVarT8 = b0Var6 != null ? b0Var6.T(f3.b.d(f3.c.j(j11, 0, -iMax6, 1, null), 0, iL, 0, 0, 9, null)) : null;
                int iA = u0.i.a(sVarT8);
                final int iK = k(lVar, u0.i.a(sVarT2), u0.i.a(sVarT), u0.i.a(sVarT3), u0.i.a(sVarT4), sVarT6.w0(), u0.i.a((androidx.compose.ui.layout.s) o0Var2.f14422p), u0.i.a(sVarT7), u0.i.a(sVarT8), j10, false, fB);
                int i18 = iK - iA;
                int size9 = list.size();
                int i19 = 0;
                while (i19 < size9) {
                    h2.b0 b0Var9 = (h2.b0) list.get(i19);
                    if (m9.t.a(androidx.compose.ui.layout.h.a(b0Var9), "Container")) {
                        final androidx.compose.ui.layout.s sVarT9 = b0Var9.T(f3.c.a(iL != Integer.MAX_VALUE ? iL : 0, iL, i18 != Integer.MAX_VALUE ? i18 : 0, i18));
                        final androidx.compose.ui.layout.s sVar = sVarT;
                        final androidx.compose.ui.layout.s sVar2 = sVarT3;
                        final androidx.compose.ui.layout.s sVar3 = sVarT4;
                        final androidx.compose.ui.layout.s sVar4 = sVarT8;
                        final androidx.compose.ui.layout.s sVar5 = sVarT7;
                        final boolean z10 = false;
                        final androidx.compose.ui.layout.s sVar6 = sVarT2;
                        return h2.f0.b(lVar, iL, iK, null, new l9.l() { // from class: t0.l1
                            @Override // l9.l
                            public final Object m(Object obj8) {
                                return __NativeAlias_q1_f503cc.q(__NativeAlias_q1_f503cc.this, iK, iL, sVar6, sVar, sVar2, sVar3, sVarT6, o0Var2, sVar5, sVarT9, sVar4, lVar, z10, fB, (androidx.compose.ui.layout.s.a) obj8);
                            }
                        }, 4, null);
                    }
                    i19++;
                }
                h3.a.e("Collection contains no element matching the predicate.");
                throw new y8.k();
            }
            i16++;
            j11 = j11;
            o0Var = o0Var;
        }
        h3.a.e("Collection contains no element matching the predicate.");
        throw new y8.k();
    }

    @Override // h2.d0
    public int d(h2.m mVar, List list, int i10) {
        return m(mVar, list, i10, new l9.p() { // from class: t0.m1
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return Integer.valueOf(__NativeAlias_q1_f503cc.r((h2.l) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // h2.d0
    public int h(h2.m mVar, List list, int i10) {
        return m(mVar, list, i10, new l9.p() { // from class: t0.o1
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return Integer.valueOf(__NativeAlias_q1_f503cc.o((h2.l) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    @Override // h2.d0
    public int i(h2.m mVar, List list, int i10) {
        return n(mVar, list, i10, new l9.p() { // from class: t0.n1
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return Integer.valueOf(__NativeAlias_q1_f503cc.p((h2.l) obj, ((Integer) obj2).intValue()));
            }
        });
    }

    private __NativeAlias_q1_f503cc(l9.l lVar, boolean z10, z2 z2Var, u0.g gVar, z.p0 p0Var, float f10) {
        this.f18902a = lVar;
        this.f18903b = z10;
        this.f18904c = z2Var;
        this.f18905d = gVar;
        this.f18906e = p0Var;
        this.f18907f = f10;
    }
}

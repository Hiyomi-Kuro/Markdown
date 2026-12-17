package t0;



import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import x0.g4;
import x0.r5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_y2_f503cc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f19076a = f3.i.m(8);

    public static final void c(final k1.n nVar, l9.p pVar, l9.p pVar2, l9.q qVar, final l9.p pVar3, final l9.p pVar4, final l9.p pVar5, final l9.p pVar6, final boolean z10, final z2 z2Var, u0.g gVar, final l9.p pVar7, l9.p pVar8, final z.p0 p0Var, x0.o oVar, final int i10, final int i11) {
        int i12;
        int i13;
        l9.p pVar9;
        l9.q qVar2;
        l9.p pVar10;
        l9.p pVar11;
        x0.o oVar2;
        Object g3Var;
        float f10;
        final u0.g gVar2 = gVar;
        x0.o oVarP = oVar.p(-1086465551);
        if ((i10 & 6) == 0) {
            i12 = i10 | (oVarP.U(nVar) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= oVarP.l(pVar) ? 32 : 16;
        }
        int i14 = i10 & 384;
        int i15 = Uuid.SIZE_BITS;
        if (i14 == 0) {
            i12 |= oVarP.l(pVar2) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        int i16 = i10 & 3072;
        int i17 = Spliterator.IMMUTABLE;
        if (i16 == 0) {
            i12 |= oVarP.l(qVar) ? 2048 : Spliterator.IMMUTABLE;
        }
        if ((i10 & 24576) == 0) {
            i12 |= oVarP.l(pVar3) ? Spliterator.SUBSIZED : ConstantsKt.DEFAULT_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i12 |= oVarP.l(pVar4) ? 131072 : Character.MIN_SUPPLEMENTARY_CODE_POINT;
        }
        if ((1572864 & i10) == 0) {
            i12 |= oVarP.l(pVar5) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i12 |= oVarP.l(pVar6) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i12 |= oVarP.c(z10) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= oVarP.U(z2Var) ? 536870912 : 268435456;
        }
        int i18 = i12;
        if ((i11 & 6) == 0) {
            i13 = i11 | (((i11 & 8) == 0 ? oVarP.U(gVar2) : oVarP.l(gVar2)) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= oVarP.l(pVar7) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            if (oVarP.l(pVar8)) {
                i15 = Spliterator.NONNULL;
            }
            i13 |= i15;
        }
        if ((i11 & 3072) == 0) {
            if (oVarP.U(p0Var)) {
                i17 = 2048;
            }
            i13 |= i17;
        }
        int i19 = i13;
        if (oVarP.C(((i18 & 306783379) == 306783378 && (i19 & 1171) == 1170) ? false : true, i18 & 1)) {
            if (x0.y.L()) {
                x0.y.U(-1086465551, i18, i19, "androidx.compose.material3.TextFieldLayout (TextField.kt:671)");
            }
            float fK = u0.c0.K(oVarP, 0);
            int i20 = i19 & 14;
            boolean zH = ((i19 & 7168) == 2048) | ((1879048192 & i18) == 536870912) | ((234881024 & i18) == 67108864) | (i20 == 4 || ((i19 & 8) != 0 && oVarP.U(gVar2))) | oVarP.h(fK);
            Object objG = oVarP.g();
            if (zH || objG == x0.o.f22761a.a()) {
                oVar2 = oVarP;
                g3Var = new g3(z10, z2Var, gVar2, p0Var, fK, null);
                oVar2.L(g3Var);
            } else {
                g3Var = objG;
                oVar2 = oVarP;
            }
            g3 g3Var2 = (g3) g3Var;
            f3.v vVar = (f3.v) oVar2.A(androidx.compose.ui.platform.c2.j());
            int iA = x0.i.a(oVar2, 0);
            x0.k0 k0VarG = oVar2.G();
            k1.n nVarE = k1.k.e(oVar2, nVar);
            j2.g.a aVar = j2.g.f12423f;
            l9.a aVarA = aVar.a();
            if (!c.j0.a(oVar2.u())) {
                x0.i.d();
            }
            oVar2.s();
            if (oVar2.m()) {
                oVar2.f(aVarA);
            } else {
                oVar2.I();
            }
            x0.o oVarA = r5.a(oVar2);
            r5.b(oVarA, g3Var2, aVar.c());
            r5.b(oVarA, k0VarG, aVar.e());
            l9.p pVarB = aVar.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE, aVar.d());
            pVar7.u(oVar2, Integer.valueOf((i19 >> 3) & 14));
            if (pVar3 != null) {
                oVar2.V(-1445181094);
                k1.n nVarH = r0.h(androidx.compose.ui.layout.h.b(k1.n.f13140a, "Leading"));
                h2.d0 d0VarI = z.j.i(k1.e.f13092a.d(), false);
                int iA2 = x0.i.a(oVar2, 0);
                x0.k0 k0VarG2 = oVar2.G();
                k1.n nVarE2 = k1.k.e(oVar2, nVarH);
                l9.a aVarA2 = aVar.a();
                if (!c.j0.a(oVar2.u())) {
                    x0.i.d();
                }
                oVar2.s();
                if (oVar2.m()) {
                    oVar2.f(aVarA2);
                } else {
                    oVar2.I();
                }
                x0.o oVarA2 = r5.a(oVar2);
                r5.b(oVarA2, d0VarI, aVar.c());
                r5.b(oVarA2, k0VarG2, aVar.e());
                l9.p pVarB2 = aVar.b();
                if (oVarA2.m() || !m9.t.a(oVarA2.g(), Integer.valueOf(iA2))) {
                    oVarA2.L(Integer.valueOf(iA2));
                    oVarA2.r(Integer.valueOf(iA2), pVarB2);
                }
                r5.b(oVarA2, nVarE2, aVar.d());
                z.o oVar3 = z.o.f24186a;
                pVar3.u(oVar2, Integer.valueOf((i18 >> 12) & 14));
                oVar2.R();
                oVar2.K();
            } else {
                oVar2.V(-1444935078);
                oVar2.K();
            }
            if (pVar4 != null) {
                oVar2.V(-1444892360);
                k1.n nVarH2 = r0.h(androidx.compose.ui.layout.h.b(k1.n.f13140a, "Trailing"));
                h2.d0 d0VarI2 = z.j.i(k1.e.f13092a.d(), false);
                int iA3 = x0.i.a(oVar2, 0);
                x0.k0 k0VarG3 = oVar2.G();
                k1.n nVarE3 = k1.k.e(oVar2, nVarH2);
                l9.a aVarA3 = aVar.a();
                if (!c.j0.a(oVar2.u())) {
                    x0.i.d();
                }
                oVar2.s();
                if (oVar2.m()) {
                    oVar2.f(aVarA3);
                } else {
                    oVar2.I();
                }
                x0.o oVarA3 = r5.a(oVar2);
                r5.b(oVarA3, d0VarI2, aVar.c());
                r5.b(oVarA3, k0VarG3, aVar.e());
                l9.p pVarB3 = aVar.b();
                if (oVarA3.m() || !m9.t.a(oVarA3.g(), Integer.valueOf(iA3))) {
                    oVarA3.L(Integer.valueOf(iA3));
                    oVarA3.r(Integer.valueOf(iA3), pVarB3);
                }
                r5.b(oVarA3, nVarE3, aVar.d());
                z.o oVar4 = z.o.f24186a;
                pVar4.u(oVar2, Integer.valueOf((i18 >> 15) & 14));
                oVar2.R();
                oVar2.K();
            } else {
                oVar2.V(-1444644422);
                oVar2.K();
            }
            float fJ = androidx.compose.foundation.layout.g.j(p0Var, vVar);
            float fI = androidx.compose.foundation.layout.g.i(p0Var, vVar);
            float fO = u0.c0.O(oVar2, 0);
            if (pVar3 != null) {
                fJ = f3.i.m(s9.g.d(f3.i.m(fJ - fO), f3.i.m(0)));
            }
            float fM = fJ;
            if (pVar4 != null) {
                fI = f3.i.m(s9.g.d(f3.i.m(fI - fO), f3.i.m(0)));
            }
            if (pVar5 != null) {
                oVar2.V(-1443868027);
                k1.n nVarQ = androidx.compose.foundation.layout.g.q(androidx.compose.foundation.layout.l.r(androidx.compose.foundation.layout.l.h(androidx.compose.ui.layout.h.b(k1.n.f13140a, "Prefix"), u0.c0.E(), 0.0f, 2, null), null, false, 3, null), fM, 0.0f, u0.c0.G(), 0.0f, 10, null);
                h2.d0 d0VarI3 = z.j.i(k1.e.f13092a.m(), false);
                int iA4 = x0.i.a(oVar2, 0);
                x0.k0 k0VarG4 = oVar2.G();
                k1.n nVarE4 = k1.k.e(oVar2, nVarQ);
                l9.a aVarA4 = aVar.a();
                if (!c.j0.a(oVar2.u())) {
                    x0.i.d();
                }
                oVar2.s();
                if (oVar2.m()) {
                    oVar2.f(aVarA4);
                } else {
                    oVar2.I();
                }
                x0.o oVarA4 = r5.a(oVar2);
                r5.b(oVarA4, d0VarI3, aVar.c());
                r5.b(oVarA4, k0VarG4, aVar.e());
                l9.p pVarB4 = aVar.b();
                if (oVarA4.m() || !m9.t.a(oVarA4.g(), Integer.valueOf(iA4))) {
                    oVarA4.L(Integer.valueOf(iA4));
                    oVarA4.r(Integer.valueOf(iA4), pVarB4);
                }
                r5.b(oVarA4, nVarE4, aVar.d());
                z.o oVar5 = z.o.f24186a;
                pVar5.u(oVar2, Integer.valueOf((i18 >> 18) & 14));
                oVar2.R();
                oVar2.K();
            } else {
                oVar2.V(-1443540326);
                oVar2.K();
            }
            if (pVar6 != null) {
                oVar2.V(-1443497081);
                float f11 = fI;
                k1.n nVarQ2 = androidx.compose.foundation.layout.g.q(androidx.compose.foundation.layout.l.r(androidx.compose.foundation.layout.l.h(androidx.compose.ui.layout.h.b(k1.n.f13140a, "Suffix"), u0.c0.E(), 0.0f, 2, null), null, false, 3, null), u0.c0.G(), 0.0f, f11, 0.0f, 10, null);
                f10 = f11;
                h2.d0 d0VarI4 = z.j.i(k1.e.f13092a.m(), false);
                int iA5 = x0.i.a(oVar2, 0);
                x0.k0 k0VarG5 = oVar2.G();
                k1.n nVarE5 = k1.k.e(oVar2, nVarQ2);
                l9.a aVarA5 = aVar.a();
                if (!c.j0.a(oVar2.u())) {
                    x0.i.d();
                }
                oVar2.s();
                if (oVar2.m()) {
                    oVar2.f(aVarA5);
                } else {
                    oVar2.I();
                }
                x0.o oVarA5 = r5.a(oVar2);
                r5.b(oVarA5, d0VarI4, aVar.c());
                r5.b(oVarA5, k0VarG5, aVar.e());
                l9.p pVarB5 = aVar.b();
                if (oVarA5.m() || !m9.t.a(oVarA5.g(), Integer.valueOf(iA5))) {
                    oVarA5.L(Integer.valueOf(iA5));
                    oVarA5.r(Integer.valueOf(iA5), pVarB5);
                }
                r5.b(oVarA5, nVarE5, aVar.d());
                z.o oVar6 = z.o.f24186a;
                pVar6.u(oVar2, Integer.valueOf((i18 >> 21) & 14));
                oVar2.R();
                oVar2.K();
            } else {
                f10 = fI;
                oVar2.V(-1443171302);
                oVar2.K();
            }
            k1.n.a aVar2 = k1.n.f13140a;
            k1.n nVarQ3 = androidx.compose.foundation.layout.g.q(aVar2, fM, 0.0f, f10, 0.0f, 10, null);
            if (pVar2 != null) {
                oVar2.V(-1442671489);
                k1.n nVarB = androidx.compose.ui.layout.h.b(aVar2, "Label");
                boolean z11 = i20 == 4 || ((i19 & 8) != 0 && oVar2.l(gVar2));
                Object objG2 = oVar2.g();
                if (z11 || objG2 == x0.o.f22761a.a()) {
                    objG2 = new l9.a() { // from class: t0.w2
                        @Override // l9.a
                        public final Object b() {
                            return __NativeAlias_y2_f503cc.d(gVar2);
                        }
                    };
                    oVar2.L(objG2);
                }
                k1.n nVarE6 = androidx.compose.foundation.layout.l.r(u0.c0.P(nVarB, (l9.a) objG2), null, false, 3, null).e(nVarQ3);
                h2.d0 d0VarI5 = z.j.i(k1.e.f13092a.m(), false);
                int iA6 = x0.i.a(oVar2, 0);
                x0.k0 k0VarG6 = oVar2.G();
                k1.n nVarE7 = k1.k.e(oVar2, nVarE6);
                l9.a aVarA6 = aVar.a();
                if (!c.j0.a(oVar2.u())) {
                    x0.i.d();
                }
                oVar2.s();
                if (oVar2.m()) {
                    oVar2.f(aVarA6);
                } else {
                    oVar2.I();
                }
                x0.o oVarA6 = r5.a(oVar2);
                r5.b(oVarA6, d0VarI5, aVar.c());
                r5.b(oVarA6, k0VarG6, aVar.e());
                l9.p pVarB6 = aVar.b();
                if (oVarA6.m() || !m9.t.a(oVarA6.g(), Integer.valueOf(iA6))) {
                    oVarA6.L(Integer.valueOf(iA6));
                    oVarA6.r(Integer.valueOf(iA6), pVarB6);
                }
                r5.b(oVarA6, nVarE7, aVar.d());
                z.o oVar7 = z.o.f24186a;
                Integer numValueOf = Integer.valueOf((i18 >> 6) & 14);
                pVar11 = pVar2;
                pVar11.u(oVar2, numValueOf);
                oVar2.R();
                oVar2.K();
            } else {
                pVar11 = pVar2;
                oVar2.V(-1442276518);
                oVar2.K();
            }
            k1.n nVarR = androidx.compose.foundation.layout.l.r(androidx.compose.foundation.layout.l.h(aVar2, u0.c0.E(), 0.0f, 2, null), null, false, 3, null);
            if (pVar5 != null) {
                fM = f3.i.m(0);
            }
            k1.n nVarQ4 = androidx.compose.foundation.layout.g.q(nVarR, fM, 0.0f, pVar6 == null ? f10 : f3.i.m(0), 0.0f, 10, null);
            if (qVar != null) {
                oVar2.V(-1441906533);
                qVar2 = qVar;
                qVar2.l(androidx.compose.ui.layout.h.b(aVar2, "Hint").e(nVarQ4), oVar2, Integer.valueOf((i18 >> 6) & 112));
                oVar2.K();
            } else {
                qVar2 = qVar;
                oVar2.V(-1441815238);
                oVar2.K();
            }
            k1.n nVarE8 = androidx.compose.ui.layout.h.b(aVar2, "TextField").e(nVarQ4);
            k1.e.a aVar3 = k1.e.f13092a;
            h2.d0 d0VarI6 = z.j.i(aVar3.m(), true);
            int iA7 = x0.i.a(oVar2, 0);
            x0.k0 k0VarG7 = oVar2.G();
            k1.n nVarE9 = k1.k.e(oVar2, nVarE8);
            l9.a aVarA7 = aVar.a();
            if (!c.j0.a(oVar2.u())) {
                x0.i.d();
            }
            oVar2.s();
            if (oVar2.m()) {
                oVar2.f(aVarA7);
            } else {
                oVar2.I();
            }
            x0.o oVarA7 = r5.a(oVar2);
            r5.b(oVarA7, d0VarI6, aVar.c());
            r5.b(oVarA7, k0VarG7, aVar.e());
            l9.p pVarB7 = aVar.b();
            if (oVarA7.m() || !m9.t.a(oVarA7.g(), Integer.valueOf(iA7))) {
                oVarA7.L(Integer.valueOf(iA7));
                oVarA7.r(Integer.valueOf(iA7), pVarB7);
            }
            r5.b(oVarA7, nVarE9, aVar.d());
            z.o oVar8 = z.o.f24186a;
            pVar9 = pVar;
            pVar9.u(oVar2, Integer.valueOf((i18 >> 3) & 14));
            oVar2.R();
            if (pVar8 != null) {
                oVar2.V(-1441566587);
                k1.n nVarK = androidx.compose.foundation.layout.g.k(androidx.compose.foundation.layout.l.r(androidx.compose.foundation.layout.l.h(androidx.compose.ui.layout.h.b(aVar2, "Supporting"), u0.c0.D(), 0.0f, 2, null), null, false, 3, null), v2.b(v2.f19023a, 0.0f, 0.0f, 0.0f, 0.0f, 15, null));
                h2.d0 d0VarI7 = z.j.i(aVar3.m(), false);
                int iA8 = x0.i.a(oVar2, 0);
                x0.k0 k0VarG8 = oVar2.G();
                k1.n nVarE10 = k1.k.e(oVar2, nVarK);
                l9.a aVarA8 = aVar.a();
                if (!c.j0.a(oVar2.u())) {
                    x0.i.d();
                }
                oVar2.s();
                if (oVar2.m()) {
                    oVar2.f(aVarA8);
                } else {
                    oVar2.I();
                }
                x0.o oVarA8 = r5.a(oVar2);
                r5.b(oVarA8, d0VarI7, aVar.c());
                r5.b(oVarA8, k0VarG8, aVar.e());
                l9.p pVarB8 = aVar.b();
                if (oVarA8.m() || !m9.t.a(oVarA8.g(), Integer.valueOf(iA8))) {
                    oVarA8.L(Integer.valueOf(iA8));
                    oVarA8.r(Integer.valueOf(iA8), pVarB8);
                }
                r5.b(oVarA8, nVarE10, aVar.d());
                pVar10 = pVar8;
                pVar10.u(oVar2, Integer.valueOf((i19 >> 6) & 14));
                oVar2.R();
                oVar2.K();
            } else {
                pVar10 = pVar8;
                oVar2.V(-1441177382);
                oVar2.K();
            }
            oVar2.R();
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            pVar9 = pVar;
            qVar2 = qVar;
            pVar10 = pVar8;
            pVar11 = pVar2;
            oVar2 = oVarP;
            oVar2.z();
        }
        g4 g4VarW = oVar2.w();
        if (g4VarW != null) {
            final l9.q qVar3 = qVar2;
            final l9.p pVar12 = pVar11;
            final l9.p pVar13 = pVar9;
            final l9.p pVar14 = pVar10;
            g4VarW.a(new l9.p() { // from class: t0.x2
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return __NativeAlias_y2_f503cc.e(nVar, pVar13, pVar12, qVar3, pVar3, pVar4, pVar5, pVar6, z10, z2Var, gVar2, pVar7, pVar14, p0Var, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f3.i d(u0.g gVar) {
        return f3.i.i(f3.j.b(u0.c0.E(), u0.c0.C(), gVar.b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 e(k1.n nVar, l9.p pVar, l9.p pVar2, l9.q qVar, l9.p pVar3, l9.p pVar4, l9.p pVar5, l9.p pVar6, boolean z10, z2 z2Var, u0.g gVar, l9.p pVar7, l9.p pVar8, z.p0 p0Var, int i10, int i11, x0.o oVar, int i12) {
        c(nVar, pVar, pVar2, qVar, pVar3, pVar4, pVar5, pVar6, z10, z2Var, gVar, pVar7, pVar8, p0Var, oVar, x0.l3.a(i10 | 1), x0.l3.a(i11));
        return y8.n0.f23721a;
    }
}

package i0;

import f1.g; import x0.a5;
import x0.g2;
import x0.g4;
import x0.h3;
import x0.l3;
import x0.r5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k1.n f11730p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ g2 f11731q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l9.p f11732r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k0.c f11733s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ l9.a f11734t;

        a(k1.n nVar, g2 g2Var, l9.p pVar, k0.c cVar, l9.a aVar) {
            this.f11730p = nVar;
            this.f11731q = g2Var;
            this.f11732r = pVar;
            this.f11733s = cVar;
            this.f11734t = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 f(g2 g2Var, h2.q qVar) {
            j0.f(g2Var, qVar);
            return y8.n0.f23721a;
        }

        public final void c(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(1070596993, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideBothDefaultProviders.<anonymous> (PlatformDefaultTextContextMenuProviders.android.kt:76)");
            }
            k1.n nVar = this.f11730p;
            final g2 g2Var = this.f11731q;
            Object objG = oVar.g();
            if (objG == x0.o.f22761a.a()) {
                objG = new l9.l() { // from class: i0.i0
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return j0.a.f(g2Var, (h2.q) obj);
                    }
                };
                oVar.L(objG);
            }
            k1.n nVarA = androidx.compose.ui.layout.n.a(nVar, (l9.l) objG);
            l9.p pVar = this.f11732r;
            k0.c cVar = this.f11733s;
            l9.a aVar = this.f11734t;
            h2.d0 d0VarI = z.j.i(k1.e.f13092a.m(), true);
            int iA = p.r.a(x0.i.b(oVar, 0));
            x0.k0 k0VarG = oVar.G();
            k1.n nVarE = k1.k.e(oVar, nVarA);
            j2.g.a aVar2 = j2.g.f12423f;
            l9.a aVarA = aVar2.a();
            if (!c.j0.a(oVar.u())) {
                x0.i.d();
            }
            oVar.s();
            if (oVar.m()) {
                oVar.f(aVarA);
            } else {
                oVar.I();
            }
            x0.o oVarA = r5.a(oVar);
            r5.b(oVarA, d0VarI, aVar2.c());
            r5.b(oVarA, k0VarG, aVar2.e());
            l9.p pVarB = aVar2.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE, aVar2.d());
            z.o oVar2 = z.o.f24186a;
            pVar.u(oVar, 0);
            cVar.d(aVar, oVar, 6);
            oVar.R();
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            c((x0.o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    private static final void d(final k1.n nVar, final l9.p pVar, x0.o oVar, final int i10) {
        int i11;
        x0.o oVarP = oVar.p(790527681);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.U(nVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.l(pVar) ? 32 : 16;
        }
        if (oVarP.C((i11 & 19) != 18, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(790527681, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideBothDefaultProviders (PlatformDefaultTextContextMenuProviders.android.kt:58)");
            }
            Object objG = oVarP.g();
            x0.o.a aVar = x0.o.f22761a;
            if (objG == aVar.a()) {
                objG = a5.f(null, a5.h());
                oVarP.L(objG);
            }
            final g2 g2Var = (g2) objG;
            Object objG2 = oVarP.g();
            if (objG2 == aVar.a()) {
                objG2 = new l9.a() { // from class: i0.g0
                    @Override // l9.a
                    public final Object b() {
                        return j0.g(g2Var);
                    }
                };
                oVarP.L(objG2);
            }
            l9.a aVar2 = (l9.a) objG2;
            k0.c cVarZ = c0.z(oVarP, 0);
            x0.j0.d(new h3[]{k0.m.f().d(r.m(aVar2, null, oVarP, 6, 2)), k0.m.e().d(cVarZ)}, g.e(1070596993, true, new a(nVar, g2Var, pVar, cVarZ, aVar2), oVarP, 54), oVarP, h3.f22623i | 48);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: i0.h0
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return j0.h(nVar, pVar, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final h2.q e(g2 g2Var) {
        return (h2.q) g2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(g2 g2Var, h2.q qVar) {
        g2Var.setValue(qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h2.q g(g2 g2Var) {
        h2.q qVarE = e(g2Var);
        if (qVarE != null) {
            return qVarE;
        }
        y.e.d("Required value was null.");
        throw new y8.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 h(k1.n nVar, l9.p pVar, int i10, x0.o oVar, int i11) {
        d(nVar, pVar, oVar, l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    public static final void i(final k1.n nVar, final l9.p pVar, x0.o oVar, final int i10, final int i11) {
        int i12;
        x0.o oVarP = oVar.p(155925518);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (oVarP.U(nVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= oVarP.l(pVar) ? 32 : 16;
        }
        k1.n resolved = nVar;
        if (oVarP.C((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                resolved = k1.n.f13140a;
            }
            if (x0.y.L()) {
                x0.y.U(155925518, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultPlatformTextContextMenuProviders (PlatformDefaultTextContextMenuProviders.android.kt:37)");
            }
            boolean z10 = oVarP.A(k0.m.e()) != null;
            boolean z11 = oVarP.A(k0.m.f()) != null;
            if (z10 && z11) {
                oVarP.V(-1977156178);
                h2.d0 d0VarI = z.j.i(k1.e.f13092a.m(), true);
                int iA = p.r.a(x0.i.b(oVarP, 0));
                x0.k0 k0VarG = oVarP.G();
                k1.n nVarE = k1.k.e(oVarP, resolved);
                j2.g.a aVar = j2.g.f12423f;
                l9.a aVarA = aVar.a();
                if (!c.j0.a(oVarP.u())) {
                    x0.i.d();
                }
                oVarP.s();
                if (oVarP.m()) {
                    oVarP.f(aVarA);
                } else {
                    oVarP.I();
                }
                x0.o oVarA = r5.a(oVarP);
                r5.b(oVarA, d0VarI, aVar.c());
                r5.b(oVarA, k0VarG, aVar.e());
                l9.p pVarB = aVar.b();
                if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                    oVarA.L(Integer.valueOf(iA));
                    oVarA.r(Integer.valueOf(iA), pVarB);
                }
                r5.b(oVarA, nVarE, aVar.d());
                z.o oVar2 = z.o.f24186a;
                pVar.u(oVarP, Integer.valueOf((i12 >> 3) & 14));
                oVarP.R();
                oVarP.K();
            } else if (z10) {
                oVarP.V(-1976965962);
                r.f(resolved, pVar, oVarP, i12 & 126, 0);
                oVarP.K();
            } else if (z11) {
                oVarP.V(-1976815178);
                c0.u(resolved, pVar, oVarP, i12 & 126);
                oVarP.K();
            } else {
                oVarP.V(-1976684761);
                d(resolved, pVar, oVarP, i12 & 126);
                oVarP.K();
            }
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        final k1.n captured = resolved;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: i0.f0
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return j0.j(captured, pVar, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 j(k1.n nVar, l9.p pVar, int i10, int i11, x0.o oVar, int i12) {
        i(nVar, pVar, oVar, l3.a(i10 | 1), i11);
        return y8.n0.f23721a;
    }
}

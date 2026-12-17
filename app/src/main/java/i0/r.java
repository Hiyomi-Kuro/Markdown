package i0;
import f1.g;
import android.view.View;
import java.util.Spliterator;
import kotlin.uuid.Uuid;
import x0.a5;
import x0.g2;
import x0.g4;
import x0.h3;
import x0.l3;
import x0.r5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k1.n f11776p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ g2 f11777q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l9.p f11778r;

        a(k1.n nVar, g2 g2Var, l9.p pVar) {
            this.f11776p = nVar;
            this.f11777q = g2Var;
            this.f11778r = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 f(g2 g2Var, h2.q qVar) {
            r.i(g2Var, qVar);
            return y8.n0.f23721a;
        }

        public final void c(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-291176396, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar.<anonymous> (AndroidTextContextMenuToolbarProvider.android.kt:97)");
            }
            k1.n nVar = this.f11776p;
            final g2 g2Var = this.f11777q;
            Object objG = oVar.g();
            if (objG == x0.o.f22761a.a()) {
                objG = new l9.l() { // from class: i0.q
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return r.a.f(g2Var, (h2.q) obj);
                    }
                };
                oVar.L(objG);
            }
            k1.n nVarA = androidx.compose.ui.layout.n.a(nVar, (l9.l) objG);
            l9.p pVar = this.f11778r;
            h2.d0 d0VarI = z.j.i(k1.e.f13092a.m(), true);
            int iA = p.r.a(x0.i.b(oVar, 0));
            x0.k0 k0VarG = oVar.G();
            k1.n nVarE = k1.k.e(oVar, nVarA);
            j2.g.a aVar = j2.g.f12423f;
            l9.a aVarA = aVar.a();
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
            r5.b(oVarA, d0VarI, aVar.c());
            r5.b(oVarA, k0VarG, aVar.e());
            l9.p pVarB = aVar.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE, aVar.d());
            z.o oVar2 = z.o.f24186a;
            pVar.u(oVar, 0);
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

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements x0.__NativeAlias_x0_2c7c1a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ k f11779a;

        public b(k kVar) {
            this.f11779a = kVar;
        }

        @Override // x0.x0
        public void a() {
            this.f11779a.v();
        }
    }

    public static final void e(k1.n nVar, final l9.l lVar, final l9.p pVar, x0.o oVar, final int i10, final int i11) {
        int i12;
        x0.o oVarP = oVar.p(771959668);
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
            i12 |= oVarP.l(lVar) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= oVarP.l(pVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if (oVarP.C((i12 & 147) != 146, i12 & 1)) {
            if (i13 != 0) {
                nVar = k1.n.f13140a;
            }
            if (x0.y.L()) {
                x0.y.U(771959668, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar (AndroidTextContextMenuToolbarProvider.android.kt:83)");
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
                objG2 = new l9.a() { // from class: i0.o
                    @Override // l9.a
                    public final Object b() {
                        return r.j(g2Var);
                    }
                };
                oVarP.L(objG2);
            }
            x0.j0.c(k0.m.f().d(m((l9.a) objG2, lVar, oVarP, (i12 & 112) | 6, 0)), g.e(-291176396, true, new a(nVar, g2Var, pVar), oVarP, 54), oVarP, h3.f22623i | 48);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        final k1.n nVar2 = nVar;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: i0.p
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return r.k(nVar2, lVar, pVar, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void f(final k1.n nVar, l9.p pVar, x0.o oVar, final int i10, final int i11) {
        int i12;
        final l9.p pVar2;
        x0.o oVarP = oVar.p(2064964257);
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
                x0.y.U(2064964257, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvidePlatformTextContextMenuToolbar (AndroidTextContextMenuToolbarProvider.android.kt:66)");
            }
            int i14 = (i12 & 14) | 48 | ((i12 << 3) & 896);
            k1.n nVar2 = resolved;
            pVar2 = pVar;
            e(nVar2, null, pVar2, oVarP, i14, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            pVar2 = pVar;
            oVarP.z();
        }
        final k1.n captured = resolved;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: i0.m
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return r.g(captured, pVar2, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 g(k1.n nVar, l9.p pVar, int i10, int i11, x0.o oVar, int i12) {
        f(nVar, pVar, oVar, l3.a(i10 | 1), i11);
        return y8.n0.f23721a;
    }

    private static final h2.q h(g2 g2Var) {
        return (h2.q) g2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(g2 g2Var, h2.q qVar) {
        g2Var.setValue(qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h2.q j(g2 g2Var) {
        h2.q qVarH = h(g2Var);
        if (qVarH != null) {
            return qVarH;
        }
        y.e.d("Required value was null.");
        throw new y8.k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 k(k1.n nVar, l9.l lVar, l9.p pVar, int i10, int i11, x0.o oVar, int i12) {
        e(nVar, lVar, pVar, oVar, l3.a(i10 | 1), i11);
        return y8.n0.f23721a;
    }

    public static final k0.j m(l9.a aVar, l9.l lVar, x0.o oVar, int i10, int i11) {
        if ((i11 & 2) != 0) {
            lVar = null;
        }
        if (x0.y.L()) {
            x0.y.U(549805508, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.platformTextContextMenuToolbarProvider (AndroidTextContextMenuToolbarProvider.android.kt:110)");
        }
        View view = (View) oVar.A(androidx.compose.ui.platform.r0.k());
        boolean zU = oVar.U(view);
        Object objG = oVar.g();
        if (zU || objG == x0.o.f22761a.a()) {
            objG = new k(view, lVar, aVar);
            oVar.L(objG);
        }
        final k kVar = (k) objG;
        boolean zL = oVar.l(kVar);
        Object objG2 = oVar.g();
        if (zL || objG2 == x0.o.f22761a.a()) {
            objG2 = new l9.l() { // from class: i0.n
                @Override // l9.l
                public final Object m(Object obj) {
                    return r.n(kVar, (x0.__NativeAlias_y0_2c7c1a) obj);
                }
            };
            oVar.L(objG2);
        }
        x0.b1.b(kVar, (l9.l) objG2, oVar, 0);
        if (x0.y.L()) {
            x0.y.T();
        }
        return kVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0.__NativeAlias_x0_2c7c1a n(k kVar, x0.__NativeAlias_y0_2c7c1a y0Var) {
        kVar.G();
        return new b(kVar);
    }
}

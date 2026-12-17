package k0;

import c.j0;
import h2.d0;
import h2.q;
import java.util.Spliterator;
import k1.n;
import kotlin.uuid.Uuid;
import l9.p;
import l9.s;
import m9.t;
import p.r;
import x0.a5;
import x0.b1;
import x0.g2;
import x0.g3;
import x0.g4;
import x0.h3;
import x0.k0;
import x0.l3;
import x0.o;
import x0.r5;
import x0.__NativeAlias_x0_2c7c1a;
import x0.y;
import x0.__NativeAlias_y0_2c7c1a;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ n f13074p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ g2 f13075q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p f13076r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ c f13077s;

        a(n nVar, g2 g2Var, p pVar, c cVar) {
            this.f13074p = nVar;
            this.f13075q = g2Var;
            this.f13076r = pVar;
            this.f13077s = cVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final n0 g(g2 g2Var, q qVar) {
            h.e(g2Var, qVar);
            return n0.f23721a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final q h(g2 g2Var) {
            q qVarD = h.d(g2Var);
            if (qVarD != null) {
                return qVarD;
            }
            migration.probe.alias.__NativeAliasRootY.c("Required value was null.");
            throw new y8.k();
        }

        public final void f(o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (y.L()) {
                y.U(274270255, i10, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu.<anonymous> (BasicTextContextMenuProvider.kt:87)");
            }
            n nVar = this.f13074p;
            final g2 g2Var = this.f13075q;
            Object objG = oVar.g();
            o.a aVar = o.f22761a;
            if (objG == aVar.a()) {
                objG = new l9.l() { // from class: k0.f
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return h.a.g(g2Var, (q) obj);
                    }
                };
                oVar.L(objG);
            }
            n nVarA = androidx.compose.ui.layout.n.a(nVar, (l9.l) objG);
            p pVar = this.f13076r;
            c cVar = this.f13077s;
            final g2 g2Var2 = this.f13075q;
            d0 d0VarI = z.j.i(k1.e.f13092a.m(), true);
            int iA = r.a(x0.i.b(oVar, 0));
            k0 k0VarG = oVar.G();
            n nVarE = k1.k.e(oVar, nVarA);
            j2.g.a aVar2 = j2.g.f12423f;
            l9.a aVarA = aVar2.a();
            if (!j0.a(oVar.u())) {
                x0.i.d();
            }
            oVar.s();
            if (oVar.m()) {
                oVar.f(aVarA);
            } else {
                oVar.I();
            }
            o oVarA = r5.a(oVar);
            r5.b(oVarA, d0VarI, aVar2.c());
            r5.b(oVarA, k0VarG, aVar2.e());
            p pVarB = aVar2.b();
            if (oVarA.m() || !t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE, aVar2.d());
            z.o oVar2 = z.o.f24186a;
            pVar.u(oVar, 0);
            Object objG2 = oVar.g();
            if (objG2 == aVar.a()) {
                objG2 = new l9.a() { // from class: k0.g
                    @Override // l9.a
                    public final Object b() {
                        return h.a.h(g2Var2);
                    }
                };
                oVar.L(objG2);
            }
            cVar.d((l9.a) objG2, oVar, 6);
            oVar.R();
            if (y.L()) {
                y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            f((o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements __NativeAlias_x0_2c7c1a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f13078a;

        public b(c cVar) {
            this.f13078a = cVar;
        }


        public void a() {
            this.f13078a.h();
        }
    }

    public static final void c(final n nVar, final g3 g3Var, final s sVar, final p pVar, o oVar, final int i10) {
        int i11;
        o oVarP = oVar.p(-714464401);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.U(nVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.U(g3Var) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= oVarP.l(sVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if ((i10 & 3072) == 0) {
            i11 |= oVarP.l(pVar) ? 2048 : Spliterator.IMMUTABLE;
        }
        if (oVarP.C((i11 & 1171) != 1170, i11 & 1)) {
            if (y.L()) {
                y.U(-714464401, i11, -1, "androidx.compose.foundation.text.contextmenu.provider.ProvideBasicTextContextMenu (BasicTextContextMenuProvider.kt:80)");
            }
            Object objG = oVarP.g();
            if (objG == o.f22761a.a()) {
                objG = a5.f(null, a5.h());
                oVarP.L(objG);
            }
            c cVarI = i(sVar, oVarP, (i11 >> 6) & 14);
            x0.j0.c(g3Var.d(cVarI), f1.g.e(274270255, true, new a(nVar, (g2) objG, pVar, cVarI), oVarP, 54), oVarP, h3.f22623i | 48);
            if (y.L()) {
                y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new p() { // from class: k0.e
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return h.f(nVar, g3Var, sVar, pVar, i10, (o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q d(g2 g2Var) {
        return (q) g2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(g2 g2Var, q qVar) {
        g2Var.setValue(qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 f(n nVar, g3 g3Var, s sVar, p pVar, int i10, o oVar, int i11) {
        c(nVar, g3Var, sVar, pVar, oVar, l3.a(i10 | 1));
        return n0.f23721a;
    }

    public static final c i(s sVar, o oVar, int i10) {
        if (y.L()) {
            y.U(100861460, i10, -1, "androidx.compose.foundation.text.contextmenu.provider.basicTextContextMenuProvider (BasicTextContextMenuProvider.kt:106)");
        }
        boolean z10 = (((i10 & 14) ^ 6) > 4 && oVar.U(sVar)) || (i10 & 6) == 4;
        Object objG = oVar.g();
        if (z10 || objG == o.f22761a.a()) {
            objG = new c(sVar);
            oVar.L(objG);
        }
        final c cVar = (c) objG;
        boolean zU = oVar.U(cVar);
        Object objG2 = oVar.g();
        if (zU || objG2 == o.f22761a.a()) {
            objG2 = new l9.l() { // from class: k0.d
                @Override // l9.l
                public final Object m(Object obj) {
                    return h.j(cVar, (__NativeAlias_y0_2c7c1a) obj);
                }
            };
            oVar.L(objG2);
        }
        b1.b(cVar, (l9.l) objG2, oVar, 0);
        if (y.L()) {
            y.T();
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final __NativeAlias_x0_2c7c1a j(c cVar, __NativeAlias_y0_2c7c1a y0Var) {
        return new b(cVar);
    }
}

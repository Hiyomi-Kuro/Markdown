package i0;
import f1.g;
import android.content.Context;
import android.os.Build;
import java.util.Spliterator;
import java.util.List;
import kotlin.uuid.Uuid;
import x0.a5;
import x0.g4;
import x0.l3;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final androidx.compose.ui.window.m f11688a = new androidx.compose.ui.window.m(true, false, false, false, 14, (m9.k) null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ g0.b f11689p;

        a(g0.b bVar) {
            this.f11689p = bVar;
        }

        public final String a(x0.o oVar, int i10) {
            oVar.V(666084174);
            if (x0.y.L()) {
                x0.y.U(666084174, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:145)");
            }
            String strB = ((g0.d) this.f11689p).b();
            if (x0.y.L()) {
                x0.y.T();
            }
            oVar.K();
            return strB;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return a((x0.o) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ g0.b f11690p;

        b(g0.b bVar) {
            this.f11690p = bVar;
        }

        public final void a(long j10, x0.o oVar, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= oVar.j(j10) ? 4 : 2;
            }
            if (!oVar.C((i10 & 19) != 18, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-1930700965, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:150)");
            }
            c0.n(((g0.d) this.f11690p).c(), j10, oVar, (i10 << 3) & 112);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            a(((r1.o1) obj).u(), (x0.o) obj2, ((Number) obj3).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k0.i f11691p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ g0.g f11692q;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        /* synthetic */ class a extends m9.q implements l9.a {
            a(Object obj) {
                super(0, obj, k0.i.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0);
            }

            @Override // l9.a
            /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
            public final g0.c b() {
                return ((k0.i) this.f14404q).B0();
            }
        }

        c(k0.i iVar, g0.g gVar) {
            this.f11691p = iVar;
            this.f11692q = gVar;
        }

        private static final g0.c c(n5 n5Var) {
            return (g0.c) n5Var.getValue();
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(1315155414, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.OpenContextMenu.<anonymous> (DefaultTextContextMenuDropdownProvider.android.kt:124)");
            }
            boolean zU = oVar.U(this.f11691p);
            k0.i iVar = this.f11691p;
            Object objG = oVar.g();
            if (zU || objG == x0.o.f22761a.a()) {
                objG = a5.c(new a(iVar));
                oVar.L(objG);
            }
            c0.j(this.f11692q, c((n5) objG), oVar, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(final g0.g gVar, final g0.c cVar, x0.o oVar, final int i10) {
        int i11;
        final Context context;
        x0.o oVarP = oVar.p(1904307118);
        if ((i10 & 6) == 0) {
            i11 = (((i10 & 8) == 0 ? oVarP.U(gVar) : oVarP.l(gVar)) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.l(cVar) ? 32 : 16;
        }
        boolean z10 = false;
        if (oVarP.C((i11 & 19) != 18, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(1904307118, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.DefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:133)");
            }
            if (Build.VERSION.SDK_INT >= 28) {
                oVarP.V(-1009462744);
                context = (Context) oVarP.A(androidx.compose.ui.platform.r0.g());
                oVarP.K();
            } else {
                oVarP.V(-1009413640);
                oVarP.K();
                context = null;
            }
            boolean zL = oVarP.l(cVar);
            if ((i11 & 14) == 4 || ((i11 & 8) != 0 && oVarP.l(gVar))) {
                z10 = true;
            }
            boolean zL2 = zL | z10 | oVarP.l(context);
            Object objG = oVarP.g();
            if (zL2 || objG == x0.o.f22761a.a()) {
                objG = new l9.l() { // from class: i0.x
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return c0.k(cVar, context, gVar, (v.o) obj);
                    }
                };
                oVarP.L(objG);
            }
            v.y.i(null, null, (l9.l) objG, oVarP, 0, 3);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: i0.y
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return c0.m(gVar, cVar, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 k(g0.c cVar, Context context, final g0.g gVar, v.o oVar) {
        v.o oVar2;
        List listB = cVar.b();
        int size = listB.size();
        int i10 = 0;
        while (i10 < size) {
            final g0.b bVar = (g0.b) listB.get(i10);
            if (bVar instanceof g0.d) {
                oVar2 = oVar;
                v.o.f(oVar2, new a(bVar), null, false, ((g0.d) bVar).c() == 0 ? null : g.c(-1930700965, true, new b(bVar)), new l9.a() { // from class: i0.z
                    @Override // l9.a
                    public final Object b() {
                        return c0.l(bVar, gVar);
                    }
                }, 6, null);
            } else {
                oVar2 = oVar;
                if (bVar instanceof g0.h) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        g1.f11715a.o(oVar2, context, (g0.h) bVar);
                    }
                } else if (bVar instanceof g0.f) {
                    oVar2.g();
                }
            }
            i10++;
            oVar = oVar2;
        }
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 l(g0.b bVar, g0.g gVar) {
        ((g0.d) bVar).d().m(gVar);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 m(g0.g gVar, g0.c cVar, int i10, x0.o oVar, int i11) {
        j(gVar, cVar, oVar, l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(final int i10, final long j10, x0.o oVar, final int i11) {
        int i12;
        g4 g4VarW;
        l9.p pVar;
        x0.o oVarP = oVar.p(-1240244237);
        if ((i11 & 6) == 0) {
            i12 = (oVarP.i(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= oVarP.j(j10) ? 32 : 16;
        }
        if (oVarP.C((i12 & 19) != 18, i12 & 1)) {
            if (x0.y.L()) {
                x0.y.U(-1240244237, i12, -1, "androidx.compose.foundation.text.contextmenu.internal.IconBox (DefaultTextContextMenuDropdownProvider.android.kt:166)");
            }
            Context context = (Context) oVarP.A(androidx.compose.ui.platform.r0.g());
            boolean zU = ((i12 & 14) == 4) | oVarP.U(context);
            Object objG = oVarP.g();
            if (zU || objG == x0.o.f22761a.a()) {
                objG = Integer.valueOf(context.obtainStyledAttributes(new int[]{i10}).getResourceId(0, -1));
                oVarP.L(objG);
            }
            int iIntValue = ((Number) objG).intValue();
            if (iIntValue == -1) {
                if (x0.y.L()) {
                    x0.y.T();
                }
                g4VarW = oVarP.w();
                if (g4VarW == null) {
                    return;
                } else {
                    pVar = new l9.p() { // from class: i0.a0
                        @Override // l9.p
                        public final Object u(Object obj, Object obj2) {
                            return c0.o(i10, j10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                        }
                    };
                    g4VarW.a(pVar);
                    return;
                }
            } else {
                v1.b bVarC = o2.c.c(iIntValue, oVarP, 0);
                boolean z10 = (i12 & 112) == 32;
                Object objG2 = oVarP.g();
                if (z10 || objG2 == x0.o.f22761a.a()) {
                    objG2 = j10 == 16 ? null : androidx.compose.ui.graphics.d.a.b(androidx.compose.ui.graphics.d.f2452b, j10, 0, 2, null);
                    oVarP.L(objG2);
                }
                z.j.b(androidx.compose.ui.draw.d.b(androidx.compose.foundation.layout.l.k(k1.n.f13140a, v.p.f20680a.g()), bVarC, false, null, h2.f.f11493a.a(), 0.0f, (androidx.compose.ui.graphics.d) objG2, 22, null), oVarP, 0);
                if (x0.y.L()) {
                    x0.y.T();
                }
            }
        }
        oVarP.z();
        g4VarW = oVarP.w();
        if (g4VarW != null) {
            pVar = new l9.p() { // from class: i0.b0
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return c0.p(i10, j10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            };
            g4VarW.a(pVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 o(int i10, long j10, int i11, x0.o oVar, int i12) {
        n(i10, j10, oVar, l3.a(i11 | 1));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 p(int i10, long j10, int i11, x0.o oVar, int i12) {
        n(i10, j10, oVar, l3.a(i11 | 1));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(final g0.g gVar, final k0.i iVar, final l9.a aVar, x0.o oVar, final int i10) {
        int i11;
        x0.o oVarP = oVar.p(-2040393164);
        if ((i10 & 6) == 0) {
            i11 = (((i10 & 8) == 0 ? oVarP.U(gVar) : oVarP.l(gVar)) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= ((i10 & 64) == 0 ? oVarP.U(iVar) : oVarP.l(iVar)) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= oVarP.l(aVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        boolean z10 = false;
        if (oVarP.C((i11 & 147) != 146, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(-2040393164, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.OpenContextMenu (DefaultTextContextMenuDropdownProvider.android.kt:109)");
            }
            boolean z11 = (i11 & 112) == 32 || ((i11 & 64) != 0 && oVarP.U(iVar));
            Object objG = oVarP.g();
            if (z11 || objG == x0.o.f22761a.a()) {
                objG = new e0(new v.l(new l9.a() { // from class: i0.u
                    @Override // l9.a
                    public final Object b() {
                        return c0.r(iVar, aVar);
                    }
                }, (l9.p) null, 2, (m9.k) null));
                oVarP.L(objG);
            }
            e0 e0Var = (e0) objG;
            if ((i11 & 14) == 4 || ((i11 & 8) != 0 && oVarP.l(gVar))) {
                z10 = true;
            }
            Object objG2 = oVarP.g();
            if (z10 || objG2 == x0.o.f22761a.a()) {
                objG2 = new l9.a() { // from class: i0.v
                    @Override // l9.a
                    public final Object b() {
                        return c0.s(gVar);
                    }
                };
                oVarP.L(objG2);
            }
            androidx.compose.ui.window.a.a(e0Var, (l9.a) objG2, f11688a, g.e(1315155414, true, new c(iVar, gVar), oVarP, 54), oVarP, 3456, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: i0.w
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return c0.t(gVar, iVar, aVar, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f3.p r(k0.i iVar, l9.a aVar) {
        return f3.p.c(f3.q.c(iVar.h0((h2.q) aVar.b())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 s(g0.g gVar) {
        gVar.close();
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 t(g0.g gVar, k0.i iVar, l9.a aVar, int i10, x0.o oVar, int i11) {
        q(gVar, iVar, aVar, oVar, l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    public static final void u(k1.n nVar, l9.p pVar, x0.o oVar, final int i10) {
        int i11;
        final k1.n nVar2;
        final l9.p pVar2;
        x0.o oVarP = oVar.p(1392105195);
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
                x0.y.U(1392105195, i11, -1, "androidx.compose.foundation.text.contextmenu.internal.ProvideDefaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:85)");
            }
            nVar2 = nVar;
            pVar2 = pVar;
            k0.h.c(nVar2, k0.m.e(), s.f11780a.b(), pVar2, oVarP, (i11 & 14) | 432 | ((i11 << 6) & 7168));
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            nVar2 = nVar;
            pVar2 = pVar;
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: i0.t
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return c0.v(nVar2, pVar2, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 v(k1.n nVar, l9.p pVar, int i10, x0.o oVar, int i11) {
        u(nVar, pVar, oVar, l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    public static final k0.c z(x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(1197778906, i10, -1, "androidx.compose.foundation.text.contextmenu.internal.defaultTextContextMenuDropdown (DefaultTextContextMenuDropdownProvider.android.kt:98)");
        }
        k0.c cVarI = k0.h.i(s.f11780a.a(), oVar, 6);
        if (x0.y.L()) {
            x0.y.T();
        }
        return cVarI;
    }
}

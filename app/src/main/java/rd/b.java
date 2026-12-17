package rd;

import android.content.Context;
import f1.g;
import l9.p;
import m9.t;
import td.j;
import td.l;
import x0.o;
import x0.y;
import y4.h;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f17577a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static p f17578b = g.c(-213658743, false, new p() { // from class: rd.a
        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return b.c((o) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 c(o oVar, int i10) {
        if (oVar.C((i10 & 3) != 2, i10 & 1)) {
            if (y.L()) {
                y.U(-213658743, i10, -1, "md.obsidian.entrypoints.ui.appwidget.base.ComposableSingletons$QuickActionWidgetKt.lambda$-213658743.<anonymous> (QuickActionWidget.kt:28)");
            }
            oVar.e(-534706435);
            Object objA = oVar.A(h.e());
            if (objA == null) {
                throw new NullPointerException("null cannot be cast to non-null type md.obsidian.entrypoints.appwidget.base.domain.QuickActionWidgetState");
            }
            hd.b bVar = (hd.b) objA;
            oVar.Q();
            if (t.a(bVar, hd.b.a.INSTANCE)) {
                oVar.V(458936773);
                l.b(null, oVar, 0, 1);
                oVar.K();
            } else {
                if (!(bVar instanceof hd.b.Loaded)) {
                    oVar.V(458935044);
                    oVar.K();
                    throw new y8.t();
                }
                oVar.V(1342360874);
                hd.b.Loaded loaded = (hd.b.Loaded) bVar;
                kd.b bVarB = ld.b.b(kd.g.f13518p.a(loaded.getQuickAction()), loaded.getVaultName(), loaded.getFileOrPath(), loaded.getQuery());
                Context applicationContext = ((Context) oVar.A(h.b())).getApplicationContext();
                t.d(applicationContext, "getApplicationContext(...)");
                j.j(bVarB, b5.g.b(md.a.c(bVarB, applicationContext), null, 2, null), null, oVar, 0, 4);
                oVar.K();
            }
            if (y.L()) {
                y.T();
            }
        } else {
            oVar.z();
        }
        return n0.f23721a;
    }

    public final p b() {
        return f17578b;
    }
}

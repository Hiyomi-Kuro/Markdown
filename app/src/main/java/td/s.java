package td;

import android.content.Context;
import m9.t;
import x0.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final s f19651a = new s();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static l9.q f19652b = f1.g.c(-1129907865, false, new l9.q() { // from class: td.q
        @Override // l9.q
        public final Object l(Object obj, Object obj2, Object obj3) {
            return s.e((h5.d) obj, (x0.o) obj2, ((Integer) obj3).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static l9.p f19653c = f1.g.c(1955347057, false, new l9.p() { // from class: td.r
        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return s.d((x0.o) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 d(x0.o oVar, int i10) {
        if (oVar.C((i10 & 3) != 2, i10 & 1)) {
            if (y.L()) {
                y.U(1955347057, i10, -1, "md.obsidian.entrypoints.ui.compose.glance.ComposableSingletons$BlankWidgetViewKt.lambda$1955347057.<anonymous> (BlankWidgetView.kt:20)");
            }
            h5.a.C0201a c0201a = h5.a.f11544c;
            h5.c.a(h5.s.b(y4.p.f23596a), c0201a.b(), c0201a.a(), f19652b, oVar, 3072, 0);
            if (y.L()) {
                y.T();
            }
        } else {
            oVar.z();
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 e(h5.d dVar, x0.o oVar, int i10) {
        t.e(dVar, "$this$Column");
        if (y.L()) {
            y.U(-1129907865, i10, -1, "md.obsidian.entrypoints.ui.compose.glance.ComposableSingletons$BlankWidgetViewKt.lambda$-1129907865.<anonymous> (BlankWidgetView.kt:26)");
        }
        y4.t.a(new y4.a(gd.j.f11055d), ((Context) oVar.A(y4.h.b())).getString(gd.k.f11057a), h5.s.e(y4.p.f23596a, f3.i.m(36)), 0, y4.e.f23570b.a(y4.s.f23599a.a(oVar, y4.s.f23600b).b()), oVar, y4.a.f23566b | (y4.e.f23571c << 12), 8);
        if (y.L()) {
            y.T();
        }
        return n0.f23721a;
    }

    public final l9.p c() {
        return f19653c;
    }
}

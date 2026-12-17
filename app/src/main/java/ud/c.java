package ud;

import android.R;
import t0.o0;
import x0.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f20579a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static l9.p f20580b = f1.g.c(-274550687, false, new l9.p() { // from class: ud.a
        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return c.e((x0.o) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static l9.p f20581c = f1.g.c(-528956780, false, new l9.p() { // from class: ud.b
        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return c.f((x0.o) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 e(x0.o oVar, int i10) {
        if (oVar.C((i10 & 3) != 2, i10 & 1)) {
            if (y.L()) {
                y.U(-274550687, i10, -1, "md.obsidian.entrypoints.ui.compose.setup_quick_action.ComposableSingletons$SetupQuickActionViewTopAppBarKt.lambda$-274550687.<anonymous> (SetupQuickActionViewTopAppBar.kt:33)");
            }
            o0.e(r0.a.a(q0.a.f16597a.a()), o2.f.a(R.string.cancel, oVar, 6), null, 0L, oVar, 0, 12);
            if (y.L()) {
                y.T();
            }
        } else {
            oVar.z();
        }
        return n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n0 f(x0.o oVar, int i10) {
        if (oVar.C((i10 & 3) != 2, i10 & 1)) {
            if (y.L()) {
                y.U(-528956780, i10, -1, "md.obsidian.entrypoints.ui.compose.setup_quick_action.ComposableSingletons$SetupQuickActionViewTopAppBarKt.lambda$-528956780.<anonymous> (SetupQuickActionViewTopAppBar.kt:43)");
            }
            o0.e(r0.b.a(q0.a.f16597a.a()), o2.f.a(R.string.ok, oVar, 6), null, 0L, oVar, 0, 12);
            if (y.L()) {
                y.T();
            }
        } else {
            oVar.z();
        }
        return n0.f23721a;
    }

    public final l9.p c() {
        return f20580b;
    }

    public final l9.p d() {
        return f20581c;
    }
}

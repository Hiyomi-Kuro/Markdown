package androidx.compose.ui.window;

import l9.p;
import m9.v;
import x0.o;
import x0.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f3271a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static p f3272b = f1.g.c(-1131826196, false, a.f3273q);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f3273q = new a();

        a() {
            super(2);
        }

        public final void a(o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (y.L()) {
                y.U(-1131826196, i10, -1, "androidx.compose.ui.window.ComposableSingletons$AndroidPopup_androidKt.lambda$-1131826196.<anonymous> (AndroidPopup.android.kt:555)");
            }
            if (y.L()) {
                y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((o) obj, ((Number) obj2).intValue());
            return n0.f23721a;
        }
    }

    public final p a() {
        return f3272b;
    }
}

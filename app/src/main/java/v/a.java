package v;

import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f20635a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static l9.q f20636b = f1.g.c(-355168742, false, C0363a.f20637p);

    /* JADX INFO: renamed from: v.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0363a implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final C0363a f20637p = new C0363a();

        C0363a() {
        }

        public final void a(h hVar, x0.o oVar, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= oVar.U(hVar) ? 4 : 2;
            }
            if (!oVar.C((i10 & 19) != 18, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-355168742, i10, -1, "androidx.compose.foundation.contextmenu.ComposableSingletons$ContextMenuUi_androidKt.lambda$-355168742.<anonymous> (ContextMenuUi.android.kt:305)");
            }
            k1.n.a aVar = k1.n.f13140a;
            p pVar = p.f20680a;
            z.j.b(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.l.f(androidx.compose.foundation.layout.l.e(androidx.compose.foundation.layout.g.o(aVar, 0.0f, pVar.e(), 1, null), 0.0f, 1, null), pVar.d()), hVar.d(), null, 2, null), oVar, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            a((h) obj, (x0.o) obj2, ((Number) obj3).intValue());
            return n0.f23721a;
        }
    }

    public final l9.q a() {
        return f20636b;
    }
}

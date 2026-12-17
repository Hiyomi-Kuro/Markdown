package d0;

import migration.probe.alias.__NativeAliasF1G;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f8919a = new t();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static l9.q f8920b = __NativeAliasF1G.c(559628295, false, a.f8921p);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f8921p = new a();

        a() {
        }

        public final void a(l9.p pVar, x0.o oVar, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= oVar.l(pVar) ? 4 : 2;
            }
            if (!oVar.C((i10 & 19) != 18, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(559628295, i10, -1, "androidx.compose.foundation.text.ComposableSingletons$CoreTextFieldKt.lambda$559628295.<anonymous> (CoreTextField.kt:209)");
            }
            pVar.u(oVar, Integer.valueOf(i10 & 14));
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            a((l9.p) obj, (x0.o) obj2, ((Number) obj3).intValue());
            return y8.n0.f23721a;
        }
    }

    public final l9.q a() {
        return f8920b;
    }
}

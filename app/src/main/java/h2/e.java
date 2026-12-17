package h2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f11490a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static l9.p f11491b = f1.g.c(641200809, false, a.f11492q);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f11492q = new a();

        a() {
            super(2);
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(641200809, i10, -1, "androidx.compose.ui.layout.ComposableSingletons$SubcomposeLayoutKt.lambda$641200809.<anonymous> (SubcomposeLayout.kt:623)");
            }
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

    public final l9.p a() {
        return f11491b;
    }
}

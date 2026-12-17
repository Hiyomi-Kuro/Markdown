package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f22614a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static l9.p f22615b = f1.g.c(954879418, false, b.f22618p);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static l9.p f22616c = f1.g.c(1918065384, false, a.f22617p);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final a f22617p = new a();

        a() {
        }

        public final void a(o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (y.L()) {
                y.U(1918065384, i10, -1, "androidx.compose.runtime.ComposableSingletons$CompositionKt.lambda$1918065384.<anonymous> (Composition.kt:854)");
            }
            if (y.L()) {
                y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final b f22618p = new b();

        b() {
        }

        public final void a(o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (y.L()) {
                y.U(954879418, i10, -1, "androidx.compose.runtime.ComposableSingletons$CompositionKt.lambda$954879418.<anonymous> (Composition.kt:620)");
            }
            if (y.L()) {
                y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    public final l9.p a() {
        return f22616c;
    }

    public final l9.p b() {
        return f22615b;
    }
}

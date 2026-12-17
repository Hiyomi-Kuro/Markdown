package ca;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum e0 {
    FINAL,
    SEALED,
    OPEN,
    ABSTRACT;


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ f9.a f7144v = f9.b.a(a());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final a f7138p = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final e0 a(boolean z10, boolean z11, boolean z12) {
            if (z10) {
                return e0.SEALED;
            }
            if (z11) {
                return e0.ABSTRACT;
            }
            return z12 ? e0.OPEN : e0.FINAL;
        }

        private a() {
        }
    }

    /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Lca/e0; */
    private static final /* synthetic */ e0[] a() {
        return new e0[]{FINAL, SEALED, OPEN, ABSTRACT};
    }
}

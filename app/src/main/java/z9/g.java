package z9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f24364h = new a(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final y8.o f24365i = y8.p.a(f.f24363p);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final g a() {
            return (g) g.f24365i.getValue();
        }

        private a() {
        }
    }

    public g(boolean z10) {
        super(new xb.f("DefaultBuiltIns"));
        if (z10) {
            f(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g G0() {
        return new g(false, 1, null);
    }

    public /* synthetic */ g(boolean z10, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? true : z10);
    }
}

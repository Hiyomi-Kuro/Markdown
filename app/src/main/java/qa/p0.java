package qa;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum p0 {
    IGNORE("ignore"),
    WARN("warn"),
    STRICT("strict");


    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f16984p;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ f9.a f16983v = f9.b.a(a());

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f16978q = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    p0(String str) {
        this.f16984p = str;
    }

    public final String f() {
        return this.f16984p;
    }

    public final boolean g() {
        return this == IGNORE;
    }

    public final boolean i() {
        return this == WARN;
    }

    /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Lqa/p0; */
    private static final /* synthetic */ p0[] a() {
        return new p0[]{IGNORE, WARN, STRICT};
    }
}

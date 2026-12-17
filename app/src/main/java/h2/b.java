package h2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final k f11484a = new k(a.f11486y);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final k f11485b = new k(C0197b.f11487y);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a extends m9.q implements l9.p {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f11486y = new a();

        a() {
            super(2, o9.a.class, "min", "min(II)I", 1);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return y(((Number) obj).intValue(), ((Number) obj2).intValue());
        }

        public final Integer y(int i10, int i11) {
            return Integer.valueOf(Math.min(i10, i11));
        }
    }

    /* JADX INFO: renamed from: h2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class C0197b extends m9.q implements l9.p {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final C0197b f11487y = new C0197b();

        C0197b() {
            super(2, o9.a.class, "max", "max(II)I", 1);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return y(((Number) obj).intValue(), ((Number) obj2).intValue());
        }

        public final Integer y(int i10, int i11) {
            return Integer.valueOf(Math.max(i10, i11));
        }
    }

    public static final k a() {
        return f11484a;
    }

    public static final k b() {
        return f11485b;
    }

    public static final int c(h2.a aVar, int i10, int i11) {
        return ((Number) aVar.a().u(Integer.valueOf(i10), Integer.valueOf(i11))).intValue();
    }
}

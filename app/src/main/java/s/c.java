package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final __NativeAlias_p_a0f149 f17633a = u.a(Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final q f17634b = u.b(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final r f17635c = u.c(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final s f17636d = u.d(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final __NativeAlias_p_a0f149 f17637e = u.a(Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final q f17638f = u.b(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final r f17639g = u.c(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final s f17640h = u.d(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static final b a(float f10, float f11) {
        return new b(Float.valueOf(f10), k3.P(m9.m.f14419a), Float.valueOf(f11), null, 8, null);
    }

    public static /* synthetic */ b b(float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f11 = 0.01f;
        }
        return a(f10, f11);
    }

    public static final __NativeAlias_p_a0f149 c() {
        return f17633a;
    }

    public static final q d() {
        return f17634b;
    }

    public static final r e() {
        return f17635c;
    }

    public static final s f() {
        return f17636d;
    }

    public static final __NativeAlias_p_a0f149 g() {
        return f17637e;
    }

    public static final q h() {
        return f17638f;
    }

    public static final r i() {
        return f17639g;
    }

    public static final s j() {
        return f17640h;
    }

}

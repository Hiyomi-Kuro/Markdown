package androidx.datastore.preferences.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 't' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public enum w {
    /* JADX INFO: renamed from: s, reason: collision with root package name */
    f4186s(Void.class, Void.class, null),
    /* JADX INFO: renamed from: t, reason: collision with root package name */
    f4187t(Integer.TYPE, Integer.class, 0),
    /* JADX INFO: renamed from: u, reason: collision with root package name */
    f4188u(Long.TYPE, Long.class, 0L),
    /* JADX INFO: renamed from: v, reason: collision with root package name */
    f4189v(Float.TYPE, Float.class, Float.valueOf(0.0f)),
    /* JADX INFO: renamed from: w, reason: collision with root package name */
    f4190w(Double.TYPE, Double.class, Double.valueOf(0.0d)),
    /* JADX INFO: renamed from: x, reason: collision with root package name */
    f4191x(Boolean.TYPE, Boolean.class, Boolean.FALSE),
    /* JADX INFO: renamed from: y, reason: collision with root package name */
    f4192y(String.class, String.class, ""),
    /* JADX INFO: renamed from: z, reason: collision with root package name */
    f4193z(f.class, f.class, f.f3964q),
    A(Integer.TYPE, Integer.class, null),
    B(Object.class, Object.class, null);

    private static final /* synthetic */ w[] C;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Class f4194p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Class f4195q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final Object f4196r;

    static {
        C = new w[]{f4186s, f4187t, f4188u, f4189v, f4190w, f4191x, f4192y, f4193z, A, B};
    }

    private w(Class cls, Class cls2, Object obj) {
        this.f4194p = cls;
        this.f4195q = cls2;
        this.f4196r = obj;
    }
    public Class a() {
        return this.f4195q;
    }
}

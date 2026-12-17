package da;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum e {
    ALL(null, 1, null),
    FIELD(null, 1, null),
    FILE(null, 1, null),
    PROPERTY(null, 1, null),
    PROPERTY_GETTER("get"),
    PROPERTY_SETTER("set"),
    RECEIVER(null, 1, null),
    CONSTRUCTOR_PARAMETER("param"),
    SETTER_PARAMETER("setparam"),
    PROPERTY_DELEGATE_FIELD("delegate");

    private static final /* synthetic */ f9.a B = f9.b.a(a());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f9341p;

    e(String str) {
        this.f9341p = str == null ? gc.a.f(name()) : str;
    }

    public final String f() {
        return this.f9341p;
    }

    /* synthetic */ e(String str, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? null : str);
    }

    /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Lda/e; */
    private static final /* synthetic */ e[] a() {
        return new e[]{ALL, FIELD, FILE, PROPERTY, PROPERTY_GETTER, PROPERTY_SETTER, RECEIVER, CONSTRUCTOR_PARAMETER, SETTER_PARAMETER, PROPERTY_DELEGATE_FIELD};
    }
}

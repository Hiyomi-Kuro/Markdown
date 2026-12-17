package ca;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum f {
    CLASS("class"),
    INTERFACE("interface"),
    ENUM_CLASS("enum class"),
    ENUM_ENTRY(null),
    ANNOTATION_CLASS("annotation class"),
    OBJECT("object");


    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ f9.a f7158x = f9.b.a(a());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f7159p;

    f(String str) {
        this.f7159p = str;
    }

    public final boolean f() {
        return this == OBJECT || this == ENUM_ENTRY;
    }

    /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Lca/f; */
    private static final /* synthetic */ f[] a() {
        return new f[]{CLASS, INTERFACE, ENUM_CLASS, ENUM_ENTRY, ANNOTATION_CLASS, OBJECT};
    }
}

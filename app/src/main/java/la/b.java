package la;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum b {
    CLASS(0),
    INTERFACE(1),
    ENUM_CLASS(2),
    ENUM_ENTRY(3),
    ANNOTATION_CLASS(4),
    OBJECT(5),
    COMPANION_OBJECT(6);


    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final /* synthetic */ f9.a f13956y = f9.b.a(a());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ma.d f13957p;

    b(int i10) {
        db.b.d dVar = db.b.f9417f;
        m9.t.d(dVar, "CLASS_KIND");
        this.f13957p = new ma.d(dVar, i10);
    }

    public static f9.a f() {
        return f13956y;
    }

    public final ma.d g() {
        return this.f13957p;
    }

    /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Lla/b; */
    private static final /* synthetic */ b[] a() {
        return new b[]{CLASS, INTERFACE, ENUM_CLASS, ENUM_ENTRY, ANNOTATION_CLASS, OBJECT, COMPANION_OBJECT};
    }
}

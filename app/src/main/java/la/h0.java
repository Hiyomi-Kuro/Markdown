package la;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum h0 {
    INTERNAL(0),
    PRIVATE(1),
    PROTECTED(2),
    PUBLIC(3),
    PRIVATE_TO_THIS(4),
    LOCAL(5);


    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ f9.a f14044x = f9.b.a(a());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ma.d f14045p;

    h0(int i10) {
        db.b.d dVar = db.b.f9415d;
        m9.t.d(dVar, "VISIBILITY");
        this.f14045p = new ma.d(dVar, i10);
    }

    public static f9.a f() {
        return f14044x;
    }

    public final ma.d g() {
        return this.f14045p;
    }

    /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Lla/h0; */
    private static final /* synthetic */ h0[] a() {
        return new h0[]{INTERNAL, PRIVATE, PROTECTED, PUBLIC, PRIVATE_TO_THIS, LOCAL};
    }
}

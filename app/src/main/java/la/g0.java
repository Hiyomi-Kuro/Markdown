package la;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum g0 {
    FINAL(0),
    OPEN(1),
    ABSTRACT(2),
    SEALED(3);


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ f9.a f14032v = f9.b.a(a());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ma.d f14033p;

    g0(int i10) {
        db.b.d dVar = db.b.f9416e;
        m9.t.d(dVar, "MODALITY");
        this.f14033p = new ma.d(dVar, i10);
    }

    public static f9.a f() {
        return f14032v;
    }

    public final ma.d g() {
        return this.f14033p;
    }

    /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Lla/g0; */
    private static final /* synthetic */ g0[] a() {
        return new g0[]{FINAL, OPEN, ABSTRACT, SEALED};
    }
}

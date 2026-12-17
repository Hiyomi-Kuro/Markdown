package la;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum f0 {
    DECLARATION(0),
    FAKE_OVERRIDE(1),
    DELEGATION(2),
    SYNTHESIZED(3);


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ f9.a f14006v = f9.b.a(a());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final ma.d f14007p;

    f0(int i10) {
        db.b.d dVar = db.b.f9428q;
        m9.t.d(dVar, "MEMBER_KIND");
        this.f14007p = new ma.d(dVar, i10);
    }

    public static f9.a f() {
        return f14006v;
    }

    public final ma.d g() {
        return this.f14007p;
    }

    /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Lla/f0; */
    private static final /* synthetic */ f0[] a() {
        return new f0[]{DECLARATION, FAKE_OVERRIDE, DELEGATION, SYNTHESIZED};
    }
}

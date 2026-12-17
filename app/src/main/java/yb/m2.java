package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum m2 {
    INVARIANT("", true, true, 0),
    IN_VARIANCE("in", true, false, -1),
    OUT_VARIANCE("out", false, true, 1);


    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final /* synthetic */ f9.a f23954x = f9.b.a(a());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f23955p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f23956q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f23957r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f23958s;

    m2(String str, boolean z10, boolean z11, int i10) {
        this.f23955p = str;
        this.f23956q = z10;
        this.f23957r = z11;
        this.f23958s = i10;
    }

    public final boolean f() {
        return this.f23957r;
    }

    public final String g() {
        return this.f23955p;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f23955p;
    }

    /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Lyb/m2; */
    private static final /* synthetic */ m2[] a() {
        return new m2[]{INVARIANT, IN_VARIANCE, OUT_VARIANCE};
    }
}

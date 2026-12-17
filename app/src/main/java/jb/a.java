package jb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum a {
    NO_ARGUMENTS(false, false, 3, null),
    UNLESS_EMPTY(true, false, 2, null),
    ALWAYS_PARENTHESIZED(true, true);


    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ f9.a f12919v = f9.b.a(a());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final boolean f12920p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f12921q;

    a(boolean z10, boolean z11) {
        this.f12920p = z10;
        this.f12921q = z11;
    }

    public final boolean f() {
        return this.f12920p;
    }

    public final boolean g() {
        return this.f12921q;
    }

    /* synthetic */ a(boolean z10, boolean z11, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? false : z11);
    }

    /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Ljb/a; */
    private static final /* synthetic */ a[] a() {
        return new a[]{NO_ARGUMENTS, UNLESS_EMPTY, ALWAYS_PARENTHESIZED};
    }
}

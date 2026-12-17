package cc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum x {
    IN("in"),
    OUT("out"),
    INV("");


    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final /* synthetic */ f9.a f7247u = f9.b.a(a());

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f7248p;

    x(String str) {
        this.f7248p = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f7248p;
    }

    /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Lcc/x; */
    private static final /* synthetic */ x[] a() {
        return new x[]{IN, OUT, INV};
    }
}

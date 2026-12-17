package p4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends d0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f15925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f15926c;

    public f(Object obj, int i10, int i11) {
        super(i11, null);
        this.f15925b = obj;
        this.f15926c = i10;
    }

    public final void b() {
        Object obj = this.f15925b;
        if ((obj != null ? obj.hashCode() : 0) != this.f15926c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    public final Object c() {
        return this.f15925b;
    }
}

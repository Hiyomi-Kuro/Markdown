package p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class o3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f15687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f15688b;

    public /* synthetic */ o3(long j10, long j11, m9.k kVar) {
        this(j10, j11);
    }

    public final long a() {
        return this.f15688b;
    }

    public final long b() {
        return this.f15687a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3)) {
            return false;
        }
        o3 o3Var = (o3) obj;
        return r1.o1.m(this.f15687a, o3Var.f15687a) && r1.o1.m(this.f15688b, o3Var.f15688b);
    }

    public int hashCode() {
        return (r1.o1.s(this.f15687a) * 31) + r1.o1.s(this.f15688b);
    }

    public String toString() {
        return "SelectionColors(selectionHandleColor=" + ((Object) r1.o1.t(this.f15687a)) + ", selectionBackgroundColor=" + ((Object) r1.o1.t(this.f15688b)) + ')';
    }

    private o3(long j10, long j11) {
        this.f15687a = j10;
        this.f15688b = j11;
    }
}

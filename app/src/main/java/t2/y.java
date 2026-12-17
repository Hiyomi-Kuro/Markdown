package t2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z f19297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19299c;

    public y(z zVar, int i10, int i11) {
        this.f19297a = zVar;
        this.f19298b = i10;
        this.f19299c = i11;
    }

    public final int a() {
        return this.f19299c;
    }

    public final z b() {
        return this.f19297a;
    }

    public final int c() {
        return this.f19298b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return m9.t.a(this.f19297a, yVar.f19297a) && this.f19298b == yVar.f19298b && this.f19299c == yVar.f19299c;
    }

    public int hashCode() {
        return (((this.f19297a.hashCode() * 31) + this.f19298b) * 31) + this.f19299c;
    }

    public String toString() {
        return "ParagraphIntrinsicInfo(intrinsics=" + this.f19297a + ", startIndex=" + this.f19298b + ", endIndex=" + this.f19299c + ')';
    }
}

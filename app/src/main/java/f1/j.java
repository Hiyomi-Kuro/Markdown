package f1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9950a;

    public j(int i10) {
        this.f9950a = i10;
    }

    public final int a() {
        return this.f9950a;
    }

    public final void b(int i10) {
        this.f9950a = i10;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("IntRef(element = ");
        sb2.append(this.f9950a);
        sb2.append(")@");
        String string = Integer.toString(hashCode(), lc.a.a(16));
        m9.t.d(string, "toString(...)");
        sb2.append(string);
        return sb2.toString();
    }

    public /* synthetic */ j(int i10, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? 0 : i10);
    }
}

package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f22529a;

    public b(int i10) {
        this.f22529a = i10;
    }

    public final int a() {
        return this.f22529a;
    }

    public final boolean b() {
        return this.f22529a != Integer.MIN_VALUE;
    }

    public final void c(int i10) {
        this.f22529a = i10;
    }

    public final int d(j4 j4Var) {
        return j4Var.h(this);
    }

    public final int e(m4 m4Var) {
        return m4Var.C(this);
    }

    public String toString() {
        return super.toString() + "{ location = " + this.f22529a + " }";
    }
}

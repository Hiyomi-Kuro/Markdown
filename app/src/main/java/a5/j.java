package a5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f276c;

    public /* synthetic */ j(k0 k0Var, int i10, int i11, m9.k kVar) {
        this(k0Var, i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f274a == jVar.f274a && h5.a.b.g(this.f275b, jVar.f275b) && h5.a.c.g(this.f276c, jVar.f276c);
    }

    public int hashCode() {
        return (((this.f274a.hashCode() * 31) + h5.a.b.h(this.f275b)) * 31) + h5.a.c.h(this.f276c);
    }

    public String toString() {
        return "BoxChildSelector(type=" + this.f274a + ", horizontalAlignment=" + ((Object) h5.a.b.i(this.f275b)) + ", verticalAlignment=" + ((Object) h5.a.c.i(this.f276c)) + ')';
    }

    private j(k0 k0Var, int i10, int i11) {
        this.f274a = k0Var;
        this.f275b = i10;
        this.f276c = i11;
    }
}

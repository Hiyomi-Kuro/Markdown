package a5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k0 f310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f311b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final h5.a.b f312c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final h5.a.c f313d;

    public /* synthetic */ m(k0 k0Var, int i10, h5.a.b bVar, h5.a.c cVar, m9.k kVar) {
        this(k0Var, i10, bVar, cVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f310a == mVar.f310a && this.f311b == mVar.f311b && m9.t.a(this.f312c, mVar.f312c) && m9.t.a(this.f313d, mVar.f313d);
    }

    public int hashCode() {
        int iHashCode = ((this.f310a.hashCode() * 31) + this.f311b) * 31;
        h5.a.b bVar = this.f312c;
        int iH = (iHashCode + (bVar == null ? 0 : h5.a.b.h(bVar.j()))) * 31;
        h5.a.c cVar = this.f313d;
        return iH + (cVar != null ? h5.a.c.h(cVar.j()) : 0);
    }

    public String toString() {
        return "ContainerSelector(type=" + this.f310a + ", numChildren=" + this.f311b + ", horizontalAlignment=" + this.f312c + ", verticalAlignment=" + this.f313d + ')';
    }

    private m(k0 k0Var, int i10, h5.a.b bVar, h5.a.c cVar) {
        this.f310a = k0Var;
        this.f311b = i10;
        this.f312c = bVar;
        this.f313d = cVar;
    }

    public /* synthetic */ m(k0 k0Var, int i10, h5.a.b bVar, h5.a.c cVar, int i11, m9.k kVar) {
        this(k0Var, i10, (i11 & 4) != 0 ? null : bVar, (i11 & 8) != 0 ? null : cVar, null);
    }
}

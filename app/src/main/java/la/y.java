package la;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f14134c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final y f14135d = new y(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a0 f14136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private v f14137b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public y(a0 a0Var, v vVar) {
        this.f14136a = a0Var;
        this.f14137b = vVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return this.f14136a == yVar.f14136a && m9.t.a(this.f14137b, yVar.f14137b);
    }

    public int hashCode() {
        a0 a0Var = this.f14136a;
        int iHashCode = (a0Var == null ? 0 : a0Var.hashCode()) * 31;
        v vVar = this.f14137b;
        return iHashCode + (vVar != null ? vVar.hashCode() : 0);
    }

    public String toString() {
        return "KmTypeProjection(variance=" + this.f14136a + ", type=" + this.f14137b + ')';
    }
}

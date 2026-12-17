package la;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f14076c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private v f14077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14078b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public r(v vVar, String str) {
        m9.t.e(vVar, "type");
        this.f14077a = vVar;
        this.f14078b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return m9.t.a(this.f14077a, rVar.f14077a) && m9.t.a(this.f14078b, rVar.f14078b);
    }

    public int hashCode() {
        int iHashCode = this.f14077a.hashCode() * 31;
        String str = this.f14078b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "KmFlexibleTypeUpperBound(type=" + this.f14077a + ", typeFlexibilityId=" + this.f14078b + ')';
    }
}

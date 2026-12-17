package y8;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements Comparable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f23714t = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final m f23715u = n.a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f23716p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f23717q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f23718r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f23719s;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public m(int i10, int i11, int i12) {
        this.f23716p = i10;
        this.f23717q = i11;
        this.f23718r = i12;
        this.f23719s = f(i10, i11, i12);
    }

    private final int f(int i10, int i11, int i12) {
        if (i10 >= 0 && i10 < 256 && i11 >= 0 && i11 < 256 && i12 >= 0 && i12 < 256) {
            return (i10 << 16) + (i11 << 8) + i12;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i10 + '.' + i11 + '.' + i12).toString());
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int a(m mVar) {
        m9.t.e(mVar, "other");
        return this.f23719s - mVar.f23719s;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return a((m) obj);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        m mVar = obj instanceof m ? (m) obj : null;
        return mVar != null && this.f23719s == mVar.f23719s;
    }

    public int hashCode() {
        return this.f23719s;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f23716p);
        sb2.append('.');
        sb2.append(this.f23717q);
        sb2.append('.');
        sb2.append(this.f23718r);
        return sb2.toString();
    }

    public m(int i10, int i11) {
        this(i10, i11, 0);
    }
}

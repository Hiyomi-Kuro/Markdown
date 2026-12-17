package f3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f10009e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final r f10010f = new r(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f10012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f10013c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f10014d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final r a() {
            return r.f10010f;
        }

        private a() {
        }
    }

    public r(int i10, int i11, int i12, int i13) {
        this.f10011a = i10;
        this.f10012b = i11;
        this.f10013c = i12;
        this.f10014d = i13;
    }

    public static /* synthetic */ r c(r rVar, int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = rVar.f10011a;
        }
        if ((i14 & 2) != 0) {
            i11 = rVar.f10012b;
        }
        if ((i14 & 4) != 0) {
            i12 = rVar.f10013c;
        }
        if ((i14 & 8) != 0) {
            i13 = rVar.f10014d;
        }
        return rVar.b(i10, i11, i12, i13);
    }

    public final r b(int i10, int i11, int i12, int i13) {
        return new r(i10, i11, i12, i13);
    }

    public final int d() {
        return this.f10014d;
    }

    public final int e() {
        return this.f10014d - this.f10012b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f10011a == rVar.f10011a && this.f10012b == rVar.f10012b && this.f10013c == rVar.f10013c && this.f10014d == rVar.f10014d;
    }

    public final int f() {
        return this.f10011a;
    }

    public final int g() {
        return this.f10013c;
    }

    public final int h() {
        return this.f10012b;
    }

    public int hashCode() {
        return (((((this.f10011a * 31) + this.f10012b) * 31) + this.f10013c) * 31) + this.f10014d;
    }

    public final long i() {
        return p.d((((long) this.f10012b) & 4294967295L) | (((long) this.f10011a) << 32));
    }

    public final int j() {
        return this.f10013c - this.f10011a;
    }

    public final boolean k() {
        return this.f10011a >= this.f10013c || this.f10012b >= this.f10014d;
    }

    public final r l(int i10, int i11) {
        return new r(this.f10011a + i10, this.f10012b + i11, this.f10013c + i10, this.f10014d + i11);
    }

    public String toString() {
        return "IntRect.fromLTRB(" + this.f10011a + ", " + this.f10012b + ", " + this.f10013c + ", " + this.f10014d + ')';
    }
}

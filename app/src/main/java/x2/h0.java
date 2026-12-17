package x2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h f23038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s f23039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f23040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f23041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f23042e;

    public /* synthetic */ h0(h hVar, s sVar, int i10, int i11, Object obj, m9.k kVar) {
        this(hVar, sVar, i10, i11, obj);
    }

    public static /* synthetic */ h0 b(h0 h0Var, h hVar, s sVar, int i10, int i11, Object obj, int i12, Object obj2) {
        if ((i12 & 1) != 0) {
            hVar = h0Var.f23038a;
        }
        if ((i12 & 2) != 0) {
            sVar = h0Var.f23039b;
        }
        if ((i12 & 4) != 0) {
            i10 = h0Var.f23040c;
        }
        if ((i12 & 8) != 0) {
            i11 = h0Var.f23041d;
        }
        if ((i12 & 16) != 0) {
            obj = h0Var.f23042e;
        }
        Object obj3 = obj;
        int i13 = i10;
        return h0Var.a(hVar, sVar, i13, i11, obj3);
    }

    public final h0 a(h hVar, s sVar, int i10, int i11, Object obj) {
        return new h0(hVar, sVar, i10, i11, obj, null);
    }

    public final h c() {
        return this.f23038a;
    }

    public final int d() {
        return this.f23040c;
    }

    public final s e() {
        return this.f23039b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return m9.t.a(this.f23038a, h0Var.f23038a) && m9.t.a(this.f23039b, h0Var.f23039b) && q.f(this.f23040c, h0Var.f23040c) && r.h(this.f23041d, h0Var.f23041d) && m9.t.a(this.f23042e, h0Var.f23042e);
    }

    public int hashCode() {
        h hVar = this.f23038a;
        int iHashCode = (((((((hVar == null ? 0 : hVar.hashCode()) * 31) + this.f23039b.hashCode()) * 31) + q.g(this.f23040c)) * 31) + r.i(this.f23041d)) * 31;
        Object obj = this.f23042e;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "TypefaceRequest(fontFamily=" + this.f23038a + ", fontWeight=" + this.f23039b + ", fontStyle=" + ((Object) q.h(this.f23040c)) + ", fontSynthesis=" + ((Object) r.j(this.f23041d)) + ", resourceLoaderCacheKey=" + this.f23042e + ')';
    }

    private h0(h hVar, s sVar, int i10, int i11, Object obj) {
        this.f23038a = hVar;
        this.f23039b = sVar;
        this.f23040c = i10;
        this.f23041d = i11;
        this.f23042e = obj;
    }
}

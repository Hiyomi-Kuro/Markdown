package m9;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements o, Serializable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected final Object f14389p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final Class f14390q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final String f14391r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f14392s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f14393t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final int f14394u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final int f14395v;

    public a(int i10, Object obj, Class cls, String str, String str2, int i11) {
        this.f14389p = obj;
        this.f14390q = cls;
        this.f14391r = str;
        this.f14392s = str2;
        this.f14393t = (i11 & 1) == 1;
        this.f14394u = i10;
        this.f14395v = i11 >> 1;
    }

    @Override // m9.o
    public int e() {
        return this.f14394u;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f14393t == aVar.f14393t && this.f14394u == aVar.f14394u && this.f14395v == aVar.f14395v && t.a(this.f14389p, aVar.f14389p) && t.a(this.f14390q, aVar.f14390q) && this.f14391r.equals(aVar.f14391r) && this.f14392s.equals(aVar.f14392s);
    }

    public int hashCode() {
        Object obj = this.f14389p;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Class cls = this.f14390q;
        return ((((((((((iHashCode + (cls != null ? cls.hashCode() : 0)) * 31) + this.f14391r.hashCode()) * 31) + this.f14392s.hashCode()) * 31) + (this.f14393t ? 1231 : 1237)) * 31) + this.f14394u) * 31) + this.f14395v;
    }

    public String toString() {
        return p0.i(this);
    }
}

package k6;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final b f13271i = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private l f13272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f13273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f13275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f13276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f13277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f13278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c f13279h;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f13280a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f13281b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        l f13282c = l.NOT_REQUIRED;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f13283d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f13284e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        long f13285f = -1;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        long f13286g = -1;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        c f13287h = new c();

        public b a() {
            return new b(this);
        }

        public a b(boolean z10) {
            this.f13280a = z10;
            return this;
        }
    }

    public b() {
        this.f13272a = l.NOT_REQUIRED;
        this.f13277f = -1L;
        this.f13278g = -1L;
        this.f13279h = new c();
    }

    public c a() {
        return this.f13279h;
    }

    public l b() {
        return this.f13272a;
    }

    public long c() {
        return this.f13277f;
    }

    public long d() {
        return this.f13278g;
    }

    public boolean e() {
        return this.f13279h.c() > 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f13273b == bVar.f13273b && this.f13274c == bVar.f13274c && this.f13275d == bVar.f13275d && this.f13276e == bVar.f13276e && this.f13277f == bVar.f13277f && this.f13278g == bVar.f13278g && this.f13272a == bVar.f13272a) {
            return this.f13279h.equals(bVar.f13279h);
        }
        return false;
    }

    public boolean f() {
        return this.f13275d;
    }

    public boolean g() {
        return this.f13273b;
    }

    public boolean h() {
        return this.f13274c;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f13272a.hashCode() * 31) + (this.f13273b ? 1 : 0)) * 31) + (this.f13274c ? 1 : 0)) * 31) + (this.f13275d ? 1 : 0)) * 31) + (this.f13276e ? 1 : 0)) * 31;
        long j10 = this.f13277f;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f13278g;
        return ((i10 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + this.f13279h.hashCode();
    }

    public boolean i() {
        return this.f13276e;
    }

    public void j(c cVar) {
        this.f13279h = cVar;
    }

    public void k(l lVar) {
        this.f13272a = lVar;
    }

    public void l(boolean z10) {
        this.f13275d = z10;
    }

    public void m(boolean z10) {
        this.f13273b = z10;
    }

    public void n(boolean z10) {
        this.f13274c = z10;
    }

    public void o(boolean z10) {
        this.f13276e = z10;
    }

    public void p(long j10) {
        this.f13277f = j10;
    }

    public void q(long j10) {
        this.f13278g = j10;
    }

    b(a aVar) {
        this.f13272a = l.NOT_REQUIRED;
        this.f13277f = -1L;
        this.f13278g = -1L;
        this.f13279h = new c();
        this.f13273b = aVar.f13280a;
        int i10 = Build.VERSION.SDK_INT;
        this.f13274c = i10 >= 23 && aVar.f13281b;
        this.f13272a = aVar.f13282c;
        this.f13275d = aVar.f13283d;
        this.f13276e = aVar.f13284e;
        if (i10 >= 24) {
            this.f13279h = aVar.f13287h;
            this.f13277f = aVar.f13285f;
            this.f13278g = aVar.f13286g;
        }
    }

    public b(b bVar) {
        this.f13272a = l.NOT_REQUIRED;
        this.f13277f = -1L;
        this.f13278g = -1L;
        this.f13279h = new c();
        this.f13273b = bVar.f13273b;
        this.f13274c = bVar.f13274c;
        this.f13272a = bVar.f13272a;
        this.f13275d = bVar.f13275d;
        this.f13276e = bVar.f13276e;
        this.f13279h = bVar.f13279h;
    }
}

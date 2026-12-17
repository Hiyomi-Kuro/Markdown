package d2;

import u.__NativeAlias_w_51e698;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f9095c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f9096d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f9097e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f9098f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f9099g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f9100h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f9101i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f9102j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f9103k;

    public /* synthetic */ g0(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, List list, long j14, long j15, m9.k kVar) {
        this(j10, j11, j12, j13, z10, f10, i10, z11, list, j14, j15);
    }

    public final boolean a() {
        return this.f9100h;
    }

    public final boolean b() {
        return this.f9097e;
    }

    public final List c() {
        return this.f9101i;
    }

    public final long d() {
        return this.f9093a;
    }

    public final long e() {
        return this.f9103k;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return c0.b(this.f9093a, g0Var.f9093a) && this.f9094b == g0Var.f9094b && q1.e.j(this.f9095c, g0Var.f9095c) && q1.e.j(this.f9096d, g0Var.f9096d) && this.f9097e == g0Var.f9097e && Float.compare(this.f9098f, g0Var.f9098f) == 0 && m0.g(this.f9099g, g0Var.f9099g) && this.f9100h == g0Var.f9100h && m9.t.a(this.f9101i, g0Var.f9101i) && q1.e.j(this.f9102j, g0Var.f9102j) && q1.e.j(this.f9103k, g0Var.f9103k);
    }

    public final long f() {
        return this.f9096d;
    }

    public final long g() {
        return this.f9095c;
    }

    public final float h() {
        return this.f9098f;
    }

    public int hashCode() {
        return (((((((((((((((((((c0.c(this.f9093a) * 31) + p.r.a(this.f9094b)) * 31) + q1.e.o(this.f9095c)) * 31) + q1.e.o(this.f9096d)) * 31) + __NativeAlias_w_51e698.a(this.f9097e)) * 31) + Float.floatToIntBits(this.f9098f)) * 31) + m0.h(this.f9099g)) * 31) + __NativeAlias_w_51e698.a(this.f9100h)) * 31) + this.f9101i.hashCode()) * 31) + q1.e.o(this.f9102j)) * 31) + q1.e.o(this.f9103k);
    }

    public final long i() {
        return this.f9102j;
    }

    public final int j() {
        return this.f9099g;
    }

    public final long k() {
        return this.f9094b;
    }

    public String toString() {
        return "PointerInputEventData(id=" + ((Object) c0.d(this.f9093a)) + ", uptime=" + this.f9094b + ", positionOnScreen=" + ((Object) q1.e.s(this.f9095c)) + ", position=" + ((Object) q1.e.s(this.f9096d)) + ", down=" + this.f9097e + ", pressure=" + this.f9098f + ", type=" + ((Object) m0.i(this.f9099g)) + ", activeHover=" + this.f9100h + ", historical=" + this.f9101i + ", scrollDelta=" + ((Object) q1.e.s(this.f9102j)) + ", originalEventPosition=" + ((Object) q1.e.s(this.f9103k)) + ')';
    }

    private g0(long j10, long j11, long j12, long j13, boolean z10, float f10, int i10, boolean z11, List list, long j14, long j15) {
        this.f9093a = j10;
        this.f9094b = j11;
        this.f9095c = j12;
        this.f9096d = j13;
        this.f9097e = z10;
        this.f9098f = f10;
        this.f9099g = i10;
        this.f9100h = z11;
        this.f9101i = list;
        this.f9102j = j14;
        this.f9103k = j15;
    }
}

package t2;

import r1.j3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w f19285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f19288d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f19289e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f19290f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f19291g;

    public x(w wVar, int i10, int i11, int i12, int i13, float f10, float f11) {
        this.f19285a = wVar;
        this.f19286b = i10;
        this.f19287c = i11;
        this.f19288d = i12;
        this.f19289e = i13;
        this.f19290f = f10;
        this.f19291g = f11;
    }

    public static /* synthetic */ long l(x xVar, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return xVar.k(j10, z10);
    }

    public final float a() {
        return this.f19291g;
    }

    public final int b() {
        return this.f19287c;
    }

    public final int c() {
        return this.f19289e;
    }

    public final int d() {
        return this.f19287c - this.f19286b;
    }

    public final w e() {
        return this.f19285a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        return m9.t.a(this.f19285a, xVar.f19285a) && this.f19286b == xVar.f19286b && this.f19287c == xVar.f19287c && this.f19288d == xVar.f19288d && this.f19289e == xVar.f19289e && Float.compare(this.f19290f, xVar.f19290f) == 0 && Float.compare(this.f19291g, xVar.f19291g) == 0;
    }

    public final int f() {
        return this.f19286b;
    }

    public final int g() {
        return this.f19288d;
    }

    public final float h() {
        return this.f19290f;
    }

    public int hashCode() {
        return (((((((((((this.f19285a.hashCode() * 31) + this.f19286b) * 31) + this.f19287c) * 31) + this.f19288d) * 31) + this.f19289e) * 31) + Float.floatToIntBits(this.f19290f)) * 31) + Float.floatToIntBits(this.f19291g);
    }

    public final q1.g i(q1.g gVar) {
        float f10 = this.f19290f;
        return gVar.r(q1.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)));
    }

    public final j3 j(j3 j3Var) {
        float f10 = this.f19290f;
        j3Var.n(q1.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)));
        return j3Var;
    }

    public final long k(long j10, boolean z10) {
        if (z10) {
            t2.v2.a aVar = t2.v2.f19282b;
            if (t2.v2.g(j10, aVar.a())) {
                return aVar.a();
            }
        }
        return t2.w2.b(m(t2.v2.n(j10)), m(t2.v2.i(j10)));
    }

    public final int m(int i10) {
        return i10 + this.f19286b;
    }

    public final int n(int i10) {
        return i10 + this.f19288d;
    }

    public final float o(float f10) {
        return f10 + this.f19290f;
    }

    public final q1.g p(q1.g gVar) {
        float f10 = -this.f19290f;
        return gVar.r(q1.e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)));
    }

    public final long q(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        return q1.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) - this.f19290f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    public final int r(int i10) {
        return s9.g.l(i10, this.f19286b, this.f19287c) - this.f19286b;
    }

    public final int s(int i10) {
        return i10 - this.f19288d;
    }

    public final float t(float f10) {
        return f10 - this.f19290f;
    }

    public String toString() {
        return "ParagraphInfo(paragraph=" + this.f19285a + ", startIndex=" + this.f19286b + ", endIndex=" + this.f19287c + ", startLineIndex=" + this.f19288d + ", endLineIndex=" + this.f19289e + ", top=" + this.f19290f + ", bottom=" + this.f19291g + ')';
    }
}

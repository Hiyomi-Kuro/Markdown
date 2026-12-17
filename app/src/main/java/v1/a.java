package v1;

import androidx.compose.ui.graphics.d;
import f3.p;
import f3.u;
import m9.k;
import m9.t;
import r1.u2;
import r1.y2;
import t1.f;
import t1.g;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final y2 f20776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f20777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f20778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f20779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f20780k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f20781l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private d f20782m;

    public /* synthetic */ a(y2 y2Var, long j10, long j11, k kVar) {
        this(y2Var, j10, j11);
    }

    private final long k(long j10, long j11) {
        int i10;
        int i11;
        if (p.g(j10) < 0 || p.h(j10) < 0 || (i10 = (int) (j11 >> 32)) < 0 || (i11 = (int) (4294967295L & j11)) < 0 || i10 > this.f20776g.c() || i11 > this.f20776g.a()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return j11;
    }

    @Override // v1.b
    protected boolean a(float f10) {
        this.f20781l = f10;
        return true;
    }

    @Override // v1.b
    protected boolean b(d dVar) {
        this.f20782m = dVar;
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v1.a)) {
            return false;
        }
        v1.a aVar = (v1.a) obj;
        return t.a(this.f20776g, aVar.f20776g) && p.f(this.f20777h, aVar.f20777h) && f3.t.e(this.f20778i, aVar.f20778i) && u2.d(this.f20779j, aVar.f20779j);
    }

    @Override // v1.b
    public long h() {
        return u.c(this.f20780k);
    }

    public int hashCode() {
        return (((((this.f20776g.hashCode() * 31) + p.i(this.f20777h)) * 31) + f3.t.f(this.f20778i)) * 31) + u2.e(this.f20779j);
    }

    @Override // v1.b
    protected void j(g gVar) {
        f.f(gVar, this.f20776g, this.f20777h, this.f20778i, 0L, f3.t.c((((long) Math.round(Float.intBitsToFloat((int) (gVar.c() & 4294967295L)))) & 4294967295L) | (((long) Math.round(Float.intBitsToFloat((int) (gVar.c() >> 32)))) << 32)), this.f20781l, null, this.f20782m, 0, this.f20779j, 328, null);
    }

    public String toString() {
        return "BitmapPainter(image=" + this.f20776g + ", srcOffset=" + ((Object) p.l(this.f20777h)) + ", srcSize=" + ((Object) f3.t.g(this.f20778i)) + ", filterQuality=" + ((Object) u2.f(this.f20779j)) + ')';
    }

    public /* synthetic */ a(y2 y2Var, long j10, long j11, int i10, k kVar) {
        this(y2Var, (i10 & 2) != 0 ? p.f10005b.b() : j10, (i10 & 4) != 0 ? f3.t.c((((long) y2Var.a()) & 4294967295L) | (((long) y2Var.c()) << 32)) : j11, null);
    }

    private a(y2 y2Var, long j10, long j11) {
        this.f20776g = y2Var;
        this.f20777h = j10;
        this.f20778i = j11;
        this.f20779j = u2.f17220a.a();
        this.f20780k = k(j10, j11);
        this.f20781l = 1.0f;
    }
}

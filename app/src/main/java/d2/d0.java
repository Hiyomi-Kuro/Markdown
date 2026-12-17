package d2;

import java.util.Spliterator;
import java.util.List;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9054a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9055b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f9056c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f9057d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f9058e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f9059f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f9060g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f9061h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f9062i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f9063j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f9064k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f9065l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f9066m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f9067n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private d0 f9068o;

    public /* synthetic */ d0(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, m9.k kVar) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, j15);
    }

    public static /* synthetic */ d0 c(d0 d0Var, long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, int i10, List list, long j15, int i11, Object obj) {
        long j16;
        long j17 = (i11 & 1) != 0 ? d0Var.f9054a : j10;
        long j18 = (i11 & 2) != 0 ? d0Var.f9055b : j11;
        long j19 = (i11 & 4) != 0 ? d0Var.f9056c : j12;
        boolean z12 = (i11 & 8) != 0 ? d0Var.f9057d : z10;
        long j20 = (i11 & 16) != 0 ? d0Var.f9059f : j13;
        long j21 = (i11 & 32) != 0 ? d0Var.f9060g : j14;
        boolean z13 = (i11 & 64) != 0 ? d0Var.f9061h : z11;
        int i12 = (i11 & Uuid.SIZE_BITS) != 0 ? d0Var.f9062i : i10;
        if ((i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            j16 = d0Var.f9063j;
            j17 = j17;
        } else {
            j16 = j15;
        }
        return d0Var.b(j17, j18, j19, z12, j20, j21, z13, i12, list, j16);
    }

    public final void a() {
        d0 d0Var = this.f9068o;
        if (d0Var == null) {
            this.f9066m = true;
            this.f9067n = true;
        } else if (d0Var != null) {
            d0Var.a();
        }
    }

    public final d0 b(long j10, long j11, long j12, boolean z10, long j13, long j14, boolean z11, int i10, List list, long j15) {
        d0 d0VarD = d(j10, j11, j12, z10, this.f9058e, j13, j14, z11, i10, list, j15);
        d0 d0Var = this.f9068o;
        if (d0Var == null) {
            d0Var = this;
        }
        d0VarD.f9068o = d0Var;
        return d0VarD;
    }

    public final d0 d(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, int i10, List list, long j15) {
        d0 d0Var = new d0(j10, j11, j12, z10, f10, j13, j14, z11, false, i10, list, j15, this.f9065l, null);
        d0 d0Var2 = this.f9068o;
        if (d0Var2 == null) {
            d0Var2 = this;
        }
        d0Var.f9068o = d0Var2;
        return d0Var;
    }

    public final List e() {
        List list = this.f9064k;
        return list == null ? z8.u.l() : list;
    }

    public final long f() {
        return this.f9054a;
    }

    public final long g() {
        return this.f9065l;
    }

    public final long h() {
        return this.f9056c;
    }

    public final boolean i() {
        return this.f9057d;
    }

    public final float j() {
        return this.f9058e;
    }

    public final long k() {
        return this.f9060g;
    }

    public final boolean l() {
        return this.f9061h;
    }

    public final long m() {
        return this.f9063j;
    }

    public final int n() {
        return this.f9062i;
    }

    public final long o() {
        return this.f9055b;
    }

    public final boolean p() {
        d0 d0Var = this.f9068o;
        if (d0Var != null) {
            return d0Var.p();
        }
        return this.f9066m || this.f9067n;
    }

    public String toString() {
        return "PointerInputChange(id=" + ((Object) c0.d(this.f9054a)) + ", uptimeMillis=" + this.f9055b + ", position=" + ((Object) q1.e.s(this.f9056c)) + ", pressed=" + this.f9057d + ", pressure=" + this.f9058e + ", previousUptimeMillis=" + this.f9059f + ", previousPosition=" + ((Object) q1.e.s(this.f9060g)) + ", previousPressed=" + this.f9061h + ", isConsumed=" + p() + ", type=" + ((Object) m0.i(this.f9062i)) + ", historical=" + e() + ",scrollDelta=" + ((Object) q1.e.s(this.f9063j)) + ')';
    }

    public /* synthetic */ d0(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, List list, long j15, long j16, m9.k kVar) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, list, j15, j16);
    }

    private d0(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15) {
        this.f9054a = j10;
        this.f9055b = j11;
        this.f9056c = j12;
        this.f9057d = z10;
        this.f9058e = f10;
        this.f9059f = j13;
        this.f9060g = j14;
        this.f9061h = z11;
        this.f9062i = i10;
        this.f9063j = j15;
        this.f9065l = q1.e.f16606b.c();
        this.f9066m = z12;
        this.f9067n = z12;
    }

    public /* synthetic */ d0(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15, int i11, m9.k kVar) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, (i11 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? m0.f9120a.d() : i10, (i11 & Spliterator.IMMUTABLE) != 0 ? q1.e.f16606b.c() : j15, null);
    }

    private d0(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, List list, long j15, long j16) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, z12, i10, j15, null);
        this.f9064k = list;
        this.f9065l = j16;
    }
}

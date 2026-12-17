package t0;

import u.__NativeAlias_w_51e698;
import u.p0;
import u.r0;
import u.t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class b2 implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f18414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f18415b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r1.__NativeAlias_q1_5573e3 f18416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f18417d;

    public /* synthetic */ b2(boolean z10, float f10, long j10, m9.k kVar) {
        this(z10, f10, j10);
    }

    @Override // u.t0
    public j2.k a(x.j jVar) {
        final class a implements r1.__NativeAlias_q1_5573e3 {
            @Override // r1.q1
            public final long a() {
                return b2.c(b2.this);
            }
        }

        r1.__NativeAlias_q1_5573e3 aVar = this.f18416c;
        if (aVar == null) {
            aVar = new a();
        }
        return new __NativeAlias_c0_f503cc(jVar, this.f18414a, this.f18415b, aVar, null);
    }

    @Override // u.q0
    public /* synthetic */ r0 b(x.j jVar, x0.o oVar, int i10) {
        return p0.a(this, jVar, oVar, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b2)) {
            return false;
        }
        b2 b2Var = (b2) obj;
        if (this.f18414a == b2Var.f18414a && f3.i.o(this.f18415b, b2Var.f18415b) && m9.t.a(this.f18416c, b2Var.f18416c)) {
            return r1.o1.m(this.f18417d, b2Var.f18417d);
        }
        return false;
    }

    @Override // u.t0
    public int hashCode() {
        int iA = ((__NativeAlias_w_51e698.a(this.f18414a) * 31) + f3.i.p(this.f18415b)) * 31;
        r1.__NativeAlias_q1_5573e3 q1Var = this.f18416c;
        return ((iA + (q1Var != null ? q1Var.hashCode() : 0)) * 31) + r1.o1.s(this.f18417d);
    }

    public static final long c(b2 owner) {
        return owner.f18417d;
    }

    private b2(boolean z10, float f10, r1.__NativeAlias_q1_5573e3 q1Var, long j10) {
        this.f18414a = z10;
        this.f18415b = f10;
        this.f18416c = q1Var;
        this.f18417d = j10;
    }

    private b2(boolean z10, float f10, long j10) {
        this(z10, f10, (r1.__NativeAlias_q1_5573e3) null, j10);
    }
}

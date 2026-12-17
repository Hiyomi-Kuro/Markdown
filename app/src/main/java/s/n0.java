package s;



/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */

/* JADX INFO: loaded from: classes.dex */

public final class n0 implements k0 {



    /* JADX INFO: renamed from: a, reason: collision with root package name */

    private final int f17775a;



    /* JADX INFO: renamed from: b, reason: collision with root package name */

    private final int f17776b;



    /* JADX INFO: renamed from: c, reason: collision with root package name */

    private final f0 f17777c;



    /* JADX INFO: renamed from: d, reason: collision with root package name */

    private final long f17778d;



    /* JADX INFO: renamed from: e, reason: collision with root package name */

    private final long f17779e;



    public n0(int i10, int i11, f0 f0Var) {

        this.f17775a = i10;

        this.f17776b = i11;

        this.f17777c = f0Var;

        this.f17778d = ((long) i10) * 1000000;

        this.f17779e = ((long) i11) * 1000000;

    }





    @Override // s.k0

    public float b(long j10, float f10, float f11, float f12) {

        long j11 = j10 - this.f17779e;

        long j12 = this.f17778d;

        if (j11 < 0) {

            j11 = 0;

        }

        long j13 = j11 > j12 ? j12 : j11;

        if (j13 == 0) {

            return f12;

        }

        return (e(j13, f10, f11, f12) - e(j13 - 1000000, f10, f11, f12)) * 1000.0f;

    }



    @Override // s.k0

    public long c(float f10, float f11, float f12) {

        return this.f17779e + this.f17778d;

    }



    @Override // s.k0

    public /* synthetic */ float d(float f10, float f11, float f12) {

        return j0.a(this, f10, f11, f12);

    }



    @Override // s.k0

    public float e(long j10, float f10, float f11, float f12) {

        long j11 = j10 - this.f17779e;

        long j12 = this.f17778d;

        if (j11 < 0) {

            j11 = 0;

        }

        if (j11 > j12) {

            j11 = j12;

        }

        float fA = this.f17777c.a(this.f17775a == 0 ? 1.0f : j11 / j12);

        return (f10 * (1 - fA)) + (f11 * fA);

    }



    @Override // s.k0, s.l

    public /* synthetic */ t3 a(q2 q2Var) {

        return j0.c(this, q2Var);

    }

}


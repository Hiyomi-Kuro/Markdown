package s;



/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */

/* JADX INFO: loaded from: classes.dex */

public final class m0 implements k0 {



    /* JADX INFO: renamed from: a, reason: collision with root package name */

    private final float f17757a;



    /* JADX INFO: renamed from: b, reason: collision with root package name */

    private final float f17758b;



    /* JADX INFO: renamed from: c, reason: collision with root package name */

    private final float f17759c;



    /* JADX INFO: renamed from: d, reason: collision with root package name */

    private final __NativeAlias_k1_a0f149 f17760d;



    public m0(float f10, float f11, float f12) {

        this.f17757a = f10;

        this.f17758b = f11;

        this.f17759c = f12;

        __NativeAlias_k1_a0f149 k1Var = new __NativeAlias_k1_a0f149(1.0f);

        k1Var.c(f10);

        k1Var.e(f11);

        this.f17760d = k1Var;

    }





    @Override // s.k0

    public float b(long j10, float f10, float f11, float f12) {

        this.f17760d.d(f11);

        return Float.intBitsToFloat((int) (this.f17760d.f(f10, f12, j10 / 1000000) & 4294967295L));

    }



    @Override // s.k0

    public long c(float f10, float f11, float f12) {

        float fB = this.f17760d.b();

        float fA = this.f17760d.a();

        float f13 = f10 - f11;

        float f14 = this.f17759c;

        return j1.b(fB, fA, f12 / f14, f13 / f14, 1.0f) * 1000000;

    }



    @Override // s.k0

    public float d(float f10, float f11, float f12) {

        return 0.0f;

    }



    @Override // s.k0

    public float e(long j10, float f10, float f11, float f12) {

        this.f17760d.d(f11);

        return Float.intBitsToFloat((int) (this.f17760d.f(f10, f12, j10 / 1000000) >> 32));

    }



    @Override // s.k0, s.l

    public /* synthetic */ t3 a(q2 q2Var) {

        return j0.c(this, q2Var);

    }



    public /* synthetic */ m0(float f10, float f11, float f12, int i10, m9.k kVar) {

        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 1500.0f : f11, (i10 & 4) != 0 ? 0.01f : f12);

    }

}


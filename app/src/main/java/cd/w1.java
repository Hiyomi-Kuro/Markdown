package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class w1 extends j1 implements yc.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w1 f7375c = new w1();

    private w1() {
        super(zc.a.B(y8.d0.f23687q));
    }

    protected int A(byte[] bArr) {
        m9.t.e(bArr, "$this$collectionSize");
        return y8.e0.v(bArr);
    }

    protected byte[] B() {
        return y8.e0.h(0);
    }

    protected void C(bd.d dVar, int i10, v1 v1Var, boolean z10) {
        m9.t.e(dVar, "decoder");
        m9.t.e(v1Var, "builder");
        v1Var.e(y8.d0.f(dVar.C(a(), i10).B()));
    }

    @Override
    public void m(bd.d decoder, int index, Object builder, boolean flag) {
        C(decoder, index, (v1) builder, flag);
    }

    protected v1 D(byte[] bArr) {
        m9.t.e(bArr, "$this$toBuilder");
        return new v1(bArr, null);
    }

    protected void E(bd.f fVar, byte[] bArr, int i10) {
        m9.t.e(fVar, "encoder");
        m9.t.e(bArr, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            fVar.n(a(), i11).k(y8.e0.t(bArr, i11));
        }
    }

    @Override // cd.a
    public /* bridge */ /* synthetic */ int j(Object obj) {
        return A(((y8.e0) obj).B());
    }

    @Override // cd.a
    public /* bridge */ /* synthetic */ Object p(Object obj) {
        return D(((y8.e0) obj).B());
    }

    @Override // cd.j1
    public /* bridge */ /* synthetic */ Object w() {
        return y8.e0.e(B());
    }

    @Override // cd.j1
    public /* bridge */ /* synthetic */ void z(bd.f fVar, Object obj, int i10) {
        E(fVar, ((y8.e0) obj).B(), i10);
    }
}

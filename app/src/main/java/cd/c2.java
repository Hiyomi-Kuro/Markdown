package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c2 extends j1 implements yc.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c2 f7258c = new c2();

    private c2() {
        super(zc.a.D(y8.h0.f23702q));
    }

    protected int A(long[] jArr) {
        m9.t.e(jArr, "$this$collectionSize");
        return y8.i0.v(jArr);
    }

    protected long[] B() {
        return y8.i0.h(0);
    }

    protected void C(bd.d dVar, int i10, b2 b2Var, boolean z10) {
        m9.t.e(dVar, "decoder");
        m9.t.e(b2Var, "builder");
        b2Var.e(y8.h0.f(dVar.C(a(), i10).s()));
    }

    @Override
    public void m(bd.d decoder, int index, Object builder, boolean flag) {
        C(decoder, index, (b2) builder, flag);
    }

    protected b2 D(long[] jArr) {
        m9.t.e(jArr, "$this$toBuilder");
        return new b2(jArr, null);
    }

    protected void E(bd.f fVar, long[] jArr, int i10) {
        m9.t.e(fVar, "encoder");
        m9.t.e(jArr, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            fVar.n(a(), i11).B(y8.i0.t(jArr, i11));
        }
    }

    @Override // cd.a
    public /* bridge */ /* synthetic */ int j(Object obj) {
        return A(((y8.i0) obj).B());
    }

    @Override // cd.a
    public /* bridge */ /* synthetic */ Object p(Object obj) {
        return D(((y8.i0) obj).B());
    }

    @Override // cd.j1
    public /* bridge */ /* synthetic */ Object w() {
        return y8.i0.e(B());
    }

    @Override // cd.j1
    public /* bridge */ /* synthetic */ void z(bd.f fVar, Object obj, int i10) {
        E(fVar, ((y8.i0) obj).B(), i10);
    }
}

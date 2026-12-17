package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class z1 extends j1 implements yc.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final z1 f7384c = new z1();

    private z1() {
        super(zc.a.C(y8.f0.f23697q));
    }

    protected int A(int[] iArr) {
        m9.t.e(iArr, "$this$collectionSize");
        return y8.g0.v(iArr);
    }

    protected int[] B() {
        return y8.g0.h(0);
    }

    protected void C(bd.d dVar, int i10, y1 y1Var, boolean z10) {
        m9.t.e(dVar, "decoder");
        m9.t.e(y1Var, "builder");
        y1Var.e(y8.f0.f(dVar.C(a(), i10).j()));
    }

    @Override
    public void m(bd.d decoder, int index, Object builder, boolean flag) {
        C(decoder, index, (y1) builder, flag);
    }

    protected y1 D(int[] iArr) {
        m9.t.e(iArr, "$this$toBuilder");
        return new y1(iArr, null);
    }

    protected void E(bd.f fVar, int[] iArr, int i10) {
        m9.t.e(fVar, "encoder");
        m9.t.e(iArr, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            fVar.n(a(), i11).A(y8.g0.t(iArr, i11));
        }
    }

    @Override // cd.a
    public /* bridge */ /* synthetic */ int j(Object obj) {
        return A(((y8.g0) obj).B());
    }

    @Override // cd.a
    public /* bridge */ /* synthetic */ Object p(Object obj) {
        return D(((y8.g0) obj).B());
    }

    @Override // cd.j1
    public /* bridge */ /* synthetic */ Object w() {
        return y8.g0.e(B());
    }

    @Override // cd.j1
    public /* bridge */ /* synthetic */ void z(bd.f fVar, Object obj, int i10) {
        E(fVar, ((y8.g0) obj).B(), i10);
    }
}

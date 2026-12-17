package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f2 extends j1 implements yc.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f2 f7284c = new f2();

    private f2() {
        super(zc.a.E(y8.k0.f23709q));
    }

    protected int A(short[] sArr) {
        m9.t.e(sArr, "$this$collectionSize");
        return y8.l0.v(sArr);
    }

    protected short[] B() {
        return y8.l0.h(0);
    }

    protected void C(bd.d dVar, int i10, e2 e2Var, boolean z10) {
        m9.t.e(dVar, "decoder");
        m9.t.e(e2Var, "builder");
        e2Var.e(y8.k0.f(dVar.C(a(), i10).D()));
    }

    @Override
    public void m(bd.d decoder, int index, Object builder, boolean flag) {
        C(decoder, index, (e2) builder, flag);
    }

    protected e2 D(short[] sArr) {
        m9.t.e(sArr, "$this$toBuilder");
        return new e2(sArr, null);
    }

    protected void E(bd.f fVar, short[] sArr, int i10) {
        m9.t.e(fVar, "encoder");
        m9.t.e(sArr, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            fVar.n(a(), i11).i(y8.l0.t(sArr, i11));
        }
    }

    @Override // cd.a
    public /* bridge */ /* synthetic */ int j(Object obj) {
        return A(((y8.l0) obj).B());
    }

    @Override // cd.a
    public /* bridge */ /* synthetic */ Object p(Object obj) {
        return D(((y8.l0) obj).B());
    }

    @Override // cd.j1
    public /* bridge */ /* synthetic */ Object w() {
        return y8.l0.e(B());
    }

    @Override // cd.j1
    public /* bridge */ /* synthetic */ void z(bd.f fVar, Object obj, int i10) {
        E(fVar, ((y8.l0) obj).B(), i10);
    }
}

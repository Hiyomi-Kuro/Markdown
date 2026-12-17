package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class s extends j1 implements yc.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f7342c = new s();

    private s() {
        super(zc.a.t(m9.l.f14417a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected int A(double[] dArr) {
        m9.t.e(dArr, "<this>");
        return dArr.length;
    }

    @Override
    public int j(Object value) {
        return A((double[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cd.j1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public double[] w() {
        return new double[0];
    }

    protected void C(bd.d dVar, int i10, r rVar, boolean z10) {
        m9.t.e(dVar, "decoder");
        m9.t.e(rVar, "builder");
        rVar.e(dVar.f(a(), i10));
    }

    @Override
    public void m(bd.d decoder, int index, Object builder, boolean flag) {
        C(decoder, index, (r) builder, flag);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected r D(double[] dArr) {
        m9.t.e(dArr, "<this>");
        return new r(dArr);
    }

    @Override
    public Object p(Object value) {
        return D((double[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    
    
    protected void E(bd.f fVar, double[] dArr, int i10) {
        m9.t.e(fVar, "encoder");
        m9.t.e(dArr, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            fVar.w(a(), i11, dArr[i11]);
        }
    }

    public void z(bd.f fVar, Object value, int i10) {
        E(fVar, (double[]) value, i10);
    }
}

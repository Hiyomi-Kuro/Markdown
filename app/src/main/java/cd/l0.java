package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class l0 extends j1 implements yc.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l0 f7309c = new l0();

    private l0() {
        super(zc.a.w(m9.w.f14432a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected int A(long[] jArr) {
        m9.t.e(jArr, "<this>");
        return jArr.length;
    }

    @Override
    public int j(Object value) {
        return A((long[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cd.j1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public long[] w() {
        return new long[0];
    }

    protected void C(bd.d dVar, int i10, k0 k0Var, boolean z10) {
        m9.t.e(dVar, "decoder");
        m9.t.e(k0Var, "builder");
        k0Var.e(dVar.l(a(), i10));
    }

    @Override
    public void m(bd.d decoder, int index, Object builder, boolean flag) {
        C(decoder, index, (k0) builder, flag);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected k0 D(long[] jArr) {
        m9.t.e(jArr, "<this>");
        return new k0(jArr);
    }

    @Override
    public Object p(Object value) {
        return D((long[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    
    
    protected void E(bd.f fVar, long[] jArr, int i10) {
        m9.t.e(fVar, "encoder");
        m9.t.e(jArr, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            fVar.z(a(), i11, jArr[i11]);
        }
    }

    public void z(bd.f fVar, Object value, int i10) {
        E(fVar, (long[]) value, i10);
    }
}

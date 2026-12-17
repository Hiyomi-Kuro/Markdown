package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends j1 implements yc.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e0 f7276c = new e0();

    private e0() {
        super(zc.a.v(m9.s.f14427a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected int A(int[] iArr) {
        m9.t.e(iArr, "<this>");
        return iArr.length;
    }

    @Override
    public int j(Object value) {
        return A((int[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cd.j1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int[] w() {
        return new int[0];
    }

    protected void C(bd.d dVar, int i10, d0 d0Var, boolean z10) {
        m9.t.e(dVar, "decoder");
        m9.t.e(d0Var, "builder");
        d0Var.e(dVar.x(a(), i10));
    }

    @Override
    public void m(bd.d decoder, int index, Object builder, boolean flag) {
        C(decoder, index, (d0) builder, flag);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected d0 D(int[] iArr) {
        m9.t.e(iArr, "<this>");
        return new d0(iArr);
    }

    @Override
    public Object p(Object value) {
        return D((int[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    
    
    protected void E(bd.f fVar, int[] iArr, int i10) {
        m9.t.e(fVar, "encoder");
        m9.t.e(iArr, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            fVar.v(a(), i11, iArr[i11]);
        }
    }

    public void z(bd.f fVar, Object value, int i10) {
        E(fVar, (int[]) value, i10);
    }
}

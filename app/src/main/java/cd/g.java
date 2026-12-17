package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends j1 implements yc.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f7285c = new g();

    private g() {
        super(zc.a.q(m9.d.f14400a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected int A(boolean[] zArr) {
        m9.t.e(zArr, "<this>");
        return zArr.length;
    }

    @Override
    public int j(Object value) {
        return A((boolean[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cd.j1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public boolean[] w() {
        return new boolean[0];
    }

    protected void C(bd.d dVar, int i10, f fVar, boolean z10) {
        m9.t.e(dVar, "decoder");
        m9.t.e(fVar, "builder");
        fVar.e(dVar.p(a(), i10));
    }

    @Override
    public void m(bd.d decoder, int index, Object builder, boolean flag) {
        C(decoder, index, (f) builder, flag);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected f D(boolean[] zArr) {
        m9.t.e(zArr, "<this>");
        return new f(zArr);
    }

    @Override
    public Object p(Object value) {
        return D((boolean[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    
    
    protected void E(bd.f fVar, boolean[] zArr, int i10) {
        m9.t.e(fVar, "encoder");
        m9.t.e(zArr, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            fVar.q(a(), i11, zArr[i11]);
        }
    }

    public void z(bd.f fVar, Object value, int i10) {
        E(fVar, (boolean[]) value, i10);
    }
}

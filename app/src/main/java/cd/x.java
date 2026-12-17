package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class x extends j1 implements yc.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final x f7376c = new x();

    private x() {
        super(zc.a.u(m9.m.f14419a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected int A(float[] fArr) {
        m9.t.e(fArr, "<this>");
        return fArr.length;
    }

    @Override
    public int j(Object value) {
        return A((float[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cd.j1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public float[] w() {
        return new float[0];
    }

    protected void C(bd.d dVar, int i10, w wVar, boolean z10) {
        m9.t.e(dVar, "decoder");
        m9.t.e(wVar, "builder");
        wVar.e(dVar.y(a(), i10));
    }

    @Override
    public void m(bd.d decoder, int index, Object builder, boolean flag) {
        C(decoder, index, (w) builder, flag);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected w D(float[] fArr) {
        m9.t.e(fArr, "<this>");
        return new w(fArr);
    }

    @Override
    public Object p(Object value) {
        return D((float[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    
    
    protected void E(bd.f fVar, float[] fArr, int i10) {
        m9.t.e(fVar, "encoder");
        m9.t.e(fArr, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            fVar.g(a(), i11, fArr[i11]);
        }
    }

    public void z(bd.f fVar, Object value, int i10) {
        E(fVar, (float[]) value, i10);
    }
}

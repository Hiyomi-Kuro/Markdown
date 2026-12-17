package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class n extends j1 implements yc.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f7318c = new n();

    private n() {
        super(zc.a.s(m9.g.f14410a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected int A(char[] cArr) {
        m9.t.e(cArr, "<this>");
        return cArr.length;
    }

    @Override
    public int j(Object value) {
        return A((char[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cd.j1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public char[] w() {
        return new char[0];
    }

    protected void C(bd.d dVar, int i10, m mVar, boolean z10) {
        m9.t.e(dVar, "decoder");
        m9.t.e(mVar, "builder");
        mVar.e(dVar.i(a(), i10));
    }

    @Override
    public void m(bd.d decoder, int index, Object builder, boolean flag) {
        C(decoder, index, (m) builder, flag);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected m D(char[] cArr) {
        m9.t.e(cArr, "<this>");
        return new m(cArr);
    }

    @Override
    public Object p(Object value) {
        return D((char[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    
    
    protected void E(bd.f fVar, char[] cArr, int i10) {
        m9.t.e(fVar, "encoder");
        m9.t.e(cArr, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            fVar.j(a(), i11, cArr[i11]);
        }
    }

    public void z(bd.f fVar, Object value, int i10) {
        E(fVar, (char[]) value, i10);
    }
}

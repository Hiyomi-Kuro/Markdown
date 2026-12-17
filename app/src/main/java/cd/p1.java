package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class p1 extends j1 implements yc.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p1 f7330c = new p1();

    private p1() {
        super(zc.a.x(m9.s0.f14428a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected int A(short[] sArr) {
        m9.t.e(sArr, "<this>");
        return sArr.length;
    }

    @Override
    public int j(Object value) {
        return A((short[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cd.j1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public short[] w() {
        return new short[0];
    }

    protected void C(bd.d dVar, int i10, o1 o1Var, boolean z10) {
        m9.t.e(dVar, "decoder");
        m9.t.e(o1Var, "builder");
        o1Var.e(dVar.z(a(), i10));
    }

    @Override
    public void m(bd.d decoder, int index, Object builder, boolean flag) {
        C(decoder, index, (o1) builder, flag);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected o1 D(short[] sArr) {
        m9.t.e(sArr, "<this>");
        return new o1(sArr);
    }

    @Override
    public Object p(Object value) {
        return D((short[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    
    
    protected void E(bd.f fVar, short[] sArr, int i10) {
        m9.t.e(fVar, "encoder");
        m9.t.e(sArr, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            fVar.C(a(), i11, sArr[i11]);
        }
    }

    public void z(bd.f fVar, Object value, int i10) {
        E(fVar, (short[]) value, i10);
    }
}

package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends j1 implements yc.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f7299c = new j();

    private j() {
        super(zc.a.r(m9.e.f14401a));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected int A(byte[] bArr) {
        m9.t.e(bArr, "<this>");
        return bArr.length;
    }

    @Override
    public int j(Object value) {
        return A((byte[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cd.j1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public byte[] w() {
        return new byte[0];
    }

    protected void C(bd.d dVar, int i10, i iVar, boolean z10) {
        m9.t.e(dVar, "decoder");
        m9.t.e(iVar, "builder");
        iVar.e(dVar.F(a(), i10));
    }

    @Override
    public void m(bd.d decoder, int index, Object builder, boolean flag) {
        C(decoder, index, (i) builder, flag);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    protected i D(byte[] bArr) {
        m9.t.e(bArr, "<this>");
        return new i(bArr);
    }

    @Override
    public Object p(Object value) {
        return D((byte[]) value);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    
    
    protected void E(bd.f fVar, byte[] bArr, int i10) {
        m9.t.e(fVar, "encoder");
        m9.t.e(bArr, "content");
        for (int i11 = 0; i11 < i10; i11++) {
            fVar.f(a(), i11, bArr[i11]);
        }
    }

    public void z(bd.f fVar, Object value, int i10) {
        E(fVar, (byte[]) value, i10);
    }
}

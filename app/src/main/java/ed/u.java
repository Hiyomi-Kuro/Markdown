package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class u extends bd.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ed.a f9891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final fd.b f9892c;

    public u(ed.a aVar, dd.b bVar) {
        m9.t.e(aVar, "lexer");
        m9.t.e(bVar, "json");
        this.f9891b = aVar;
        this.f9892c = bVar.d();
    }

    @Override // bd.a, bd.h
    public byte B() {
        ed.a aVar = this.f9891b;
        String strS = aVar.s();
        try {
            return lc.i0.a(strS);
        } catch (IllegalArgumentException unused) {
            ed.a.z(aVar, "Failed to parse type 'UByte' for input '" + strS + '\'', 0, null, 6, null);
            throw new y8.k();
        }
    }

    @Override // bd.a, bd.h
    public short D() {
        ed.a aVar = this.f9891b;
        String strS = aVar.s();
        try {
            return lc.i0.j(strS);
        } catch (IllegalArgumentException unused) {
            ed.a.z(aVar, "Failed to parse type 'UShort' for input '" + strS + '\'', 0, null, 6, null);
            throw new y8.k();
        }
    }

    @Override // bd.d
    public fd.b b() {
        return this.f9892c;
    }

    @Override // bd.a, bd.h
    public int j() {
        ed.a aVar = this.f9891b;
        String strS = aVar.s();
        try {
            return lc.i0.d(strS);
        } catch (IllegalArgumentException unused) {
            ed.a.z(aVar, "Failed to parse type 'UInt' for input '" + strS + '\'', 0, null, 6, null);
            throw new y8.k();
        }
    }

    @Override // bd.d
    public int r(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override // bd.a, bd.h
    public long s() {
        ed.a aVar = this.f9891b;
        String strS = aVar.s();
        try {
            return lc.i0.g(strS);
        } catch (IllegalArgumentException unused) {
            ed.a.z(aVar, "Failed to parse type 'ULong' for input '" + strS + '\'', 0, null, 6, null);
            throw new y8.k();
        }
    }
}

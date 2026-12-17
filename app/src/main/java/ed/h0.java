package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class h0 extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dd.c f9832h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f9833i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9834j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(dd.b bVar, dd.c cVar) {
        super(bVar, cVar, null, 4, null);
        m9.t.e(bVar, "json");
        m9.t.e(cVar, "value");
        this.f9832h = cVar;
        this.f9833i = w0().size();
        this.f9834j = -1;
    }

    @Override // cd.p0
    protected String d0(ad.f fVar, int i10) {
        m9.t.e(fVar, "descriptor");
        return String.valueOf(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ed.c
    public dd.h j0(String str) {
        m9.t.e(str, "tag");
        return w0().get(Integer.parseInt(str));
    }

    @Override // bd.d
    public int r(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        int i10 = this.f9834j;
        if (i10 >= this.f9833i - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f9834j = i11;
        return i11;
    }

    @Override // ed.c
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public dd.c w0() {
        return this.f9832h;
    }
}

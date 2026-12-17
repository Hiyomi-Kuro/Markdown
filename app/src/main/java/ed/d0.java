package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class d0 extends c {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dd.h f9817h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(dd.b bVar, dd.h hVar, String str) {
        super(bVar, hVar, str, null);
        m9.t.e(bVar, "json");
        m9.t.e(hVar, "value");
        this.f9817h = hVar;
        a0("primitive");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ed.c
    public dd.h j0(String str) {
        m9.t.e(str, "tag");
        if (str == "primitive") {
            return w0();
        }
        throw new IllegalArgumentException("This input can only handle primitives with 'primitive' tag");
    }

    @Override // bd.d
    public int r(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        return 0;
    }

    @Override // ed.c
    public dd.h w0() {
        return this.f9817h;
    }
}

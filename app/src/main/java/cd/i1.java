package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i1 extends j0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7296c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(ad.f fVar) {
        super(fVar, null);
        m9.t.e(fVar, "primitive");
        this.f7296c = fVar.n() + "Array";
    }

    @Override // ad.f
    public String n() {
        return this.f7296c;
    }
}

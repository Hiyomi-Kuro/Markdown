package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9835c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(t tVar, boolean z10) {
        super(tVar);
        m9.t.e(tVar, "writer");
        this.f9835c = z10;
    }

    @Override // ed.h
    public void n(String str) {
        m9.t.e(str, "value");
        if (this.f9835c) {
            super.n(str);
        } else {
            super.k(str);
        }
    }
}

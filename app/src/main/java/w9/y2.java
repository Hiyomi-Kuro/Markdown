package w9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class y2 implements t9.d, b1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final gb.c f22360p;

    public y2(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        this.f22360p = cVar;
    }

    @Override // w9.b1
    public ca.h a() {
        throw new IllegalStateException(("Cannot load descriptor of a type alias: " + this.f22360p).toString());
    }

    public final gb.c e() {
        return this.f22360p;
    }
}

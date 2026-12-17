package ia;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class r extends h implements xa.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f12007c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(gb.f fVar, Class cls) {
        super(fVar, null);
        m9.t.e(cls, "klass");
        this.f12007c = cls;
    }

    @Override // xa.h
    public xa.x c() {
        return e0.f11976a.a(this.f12007c);
    }
}

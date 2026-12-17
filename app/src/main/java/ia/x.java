package ia;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class x extends h implements xa.o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f12013c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(gb.f fVar, Object obj) {
        super(fVar, null);
        m9.t.e(obj, "value");
        this.f12013c = obj;
    }

    @Override // xa.o
    public Object getValue() {
        return this.f12013c;
    }
}

package ia;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class v extends h implements xa.m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Enum f12011c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(gb.f fVar, Enum r10) {
        super(fVar, null);
        m9.t.e(r10, "value");
        this.f12011c = r10;
    }

    @Override // xa.m
    public gb.b b() {
        Class<?> enclosingClass = this.f12011c.getClass();
        if (!enclosingClass.isEnum()) {
            enclosingClass = enclosingClass.getEnclosingClass();
        }
        m9.t.b(enclosingClass);
        return f.e(enclosingClass);
    }

    @Override // xa.m
    public gb.f d() {
        return gb.f.l(this.f12011c.name());
    }
}

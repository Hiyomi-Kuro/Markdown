package za;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements ub.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final v f24605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f24606b;

    public o(v vVar, n nVar) {
        m9.t.e(vVar, "kotlinClassFinder");
        m9.t.e(nVar, "deserializedDescriptorResolver");
        this.f24605a = vVar;
        this.f24606b = nVar;
    }

    @Override // ub.j
    public ub.i a(gb.b bVar) {
        m9.t.e(bVar, "classId");
        x xVarA = w.a(this.f24605a, bVar, this.f24606b.f().g().g());
        if (xVarA == null) {
            return null;
        }
        m9.t.a(xVarA.i(), bVar);
        return this.f24606b.l(xVarA);
    }
}

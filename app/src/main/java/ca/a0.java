package ca;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 extends q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gb.f f7124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final cc.j f7125b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(gb.f fVar, cc.j jVar) {
        super(null);
        m9.t.e(fVar, "underlyingPropertyName");
        m9.t.e(jVar, "underlyingType");
        this.f7124a = fVar;
        this.f7125b = jVar;
    }

    @Override // ca.q1
    public boolean a(gb.f fVar) {
        m9.t.e(fVar, "name");
        return m9.t.a(this.f7124a, fVar);
    }

    public final gb.f c() {
        return this.f7124a;
    }

    public final cc.j d() {
        return this.f7125b;
    }

    public String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f7124a + ", underlyingType=" + this.f7125b + ')';
    }
}

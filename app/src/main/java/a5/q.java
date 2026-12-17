package a5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q implements y4.p.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m5.d f684b;

    public q(m5.d dVar) {
        this.f684b = dVar;
    }

    @Override // y4.p
    public /* synthetic */ boolean a(l9.l lVar) {
        return y4.q.a(this, lVar);
    }

    @Override // y4.p
    public /* synthetic */ Object b(Object obj, l9.p pVar) {
        return y4.q.c(this, obj, pVar);
    }

    @Override // y4.p
    public /* synthetic */ boolean c(l9.l lVar) {
        return y4.q.b(this, lVar);
    }

    @Override // y4.p
    public /* synthetic */ y4.p d(y4.p pVar) {
        return y4.o.a(this, pVar);
    }

    public final m5.d e() {
        return this.f684b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && m9.t.a(this.f684b, ((q) obj).f684b);
    }

    public int hashCode() {
        return this.f684b.hashCode();
    }

    public String toString() {
        return "CornerRadiusModifier(radius=" + this.f684b + ')';
    }
}

package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class p2 implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f0 f17804c;

    public p2(int i10, int i11, f0 f0Var) {
        this.f17802a = i10;
        this.f17803b = i11;
        this.f17804c = f0Var;
    }

    public boolean equals(Object obj) {
        if (obj instanceof p2) {
            p2 p2Var = (p2) obj;
            if (p2Var.f17802a == this.f17802a && p2Var.f17803b == this.f17803b && m9.t.a(p2Var.f17804c, this.f17804c)) {
                return true;
            }
        }
        return false;
    }

    @Override // s.e0, s.l
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public z3 a(q2 q2Var) {
        return new z3(this.f17802a, this.f17803b, this.f17804c);
    }

    public int hashCode() {
        return (((this.f17802a * 31) + this.f17804c.hashCode()) * 31) + this.f17803b;
    }

    public /* synthetic */ p2(int i10, int i11, f0 f0Var, int i12, m9.k kVar) {
        this((i12 & 1) != 0 ? 300 : i10, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? h0.d() : f0Var);
    }
}

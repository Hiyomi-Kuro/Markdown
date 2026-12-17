package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class m1 implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f17761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f17762b;

    public m1(l lVar, long j10) {
        this.f17761a = lVar;
        this.f17762b = j10;
    }

    @Override // s.l
    public m3 a(q2 q2Var) {
        return new n1(this.f17761a.a(q2Var), this.f17762b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        return m1Var.f17762b == this.f17762b && m9.t.a(m1Var.f17761a, this.f17761a);
    }

    public int hashCode() {
        return (this.f17761a.hashCode() * 31) + p.r.a(this.f17762b);
    }
}

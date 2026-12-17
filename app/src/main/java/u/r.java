package u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f19847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r1.d1 f19848b;

    public /* synthetic */ r(float f10, r1.d1 d1Var, m9.k kVar) {
        this(f10, d1Var);
    }

    public final r1.d1 a() {
        return this.f19848b;
    }

    public final float b() {
        return this.f19847a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return f3.i.o(this.f19847a, rVar.f19847a) && m9.t.a(this.f19848b, rVar.f19848b);
    }

    public int hashCode() {
        return (f3.i.p(this.f19847a) * 31) + this.f19848b.hashCode();
    }

    public String toString() {
        return "BorderStroke(width=" + ((Object) f3.i.q(this.f19847a)) + ", brush=" + this.f19848b + ')';
    }

    private r(float f10, r1.d1 d1Var) {
        this.f19847a = f10;
        this.f19848b = d1Var;
    }
}

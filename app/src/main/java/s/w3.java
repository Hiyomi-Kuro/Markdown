package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class w3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final __NativeAlias_t_a0f149 f17891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f0 f17892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f17893c;

    public /* synthetic */ w3(__NativeAlias_t_a0f149 tVar, f0 f0Var, int i10, m9.k kVar) {
        this(tVar, f0Var, i10);
    }

    public final int a() {
        return this.f17893c;
    }

    public final f0 b() {
        return this.f17892b;
    }

    public final __NativeAlias_t_a0f149 c() {
        return this.f17891a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3)) {
            return false;
        }
        w3 w3Var = (w3) obj;
        return m9.t.a(this.f17891a, w3Var.f17891a) && m9.t.a(this.f17892b, w3Var.f17892b) && w.c(this.f17893c, w3Var.f17893c);
    }

    public int hashCode() {
        return (((this.f17891a.hashCode() * 31) + this.f17892b.hashCode()) * 31) + w.d(this.f17893c);
    }

    public String toString() {
        return "VectorizedKeyframeSpecElementInfo(vectorValue=" + this.f17891a + ", easing=" + this.f17892b + ", arcMode=" + ((Object) w.e(this.f17893c)) + ')';
    }

    private w3(__NativeAlias_t_a0f149 tVar, f0 f0Var, int i10) {
        this.f17891a = tVar;
        this.f17892b = f0Var;
        this.f17893c = i10;
    }
}

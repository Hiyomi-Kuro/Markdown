package t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c0.a f18706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c0.a f18707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c0.a f18708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c0.a f18709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final c0.a f18710e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c0.a f18711f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c0.a f18712g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c0.a f18713h;

    public l2(c0.a aVar, c0.a aVar2, c0.a aVar3, c0.a aVar4, c0.a aVar5, c0.a aVar6, c0.a aVar7, c0.a aVar8) {
        this.f18706a = aVar;
        this.f18707b = aVar2;
        this.f18708c = aVar3;
        this.f18709d = aVar4;
        this.f18710e = aVar5;
        this.f18711f = aVar6;
        this.f18712g = aVar7;
        this.f18713h = aVar8;
    }

    public final c0.a a() {
        return this.f18713h;
    }

    public final c0.a b() {
        return this.f18710e;
    }

    public final c0.a c() {
        return this.f18712g;
    }

    public final c0.a d() {
        return this.f18706a;
    }

    public final c0.a e() {
        return this.f18709d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) obj;
        return m9.t.a(this.f18706a, l2Var.f18706a) && m9.t.a(this.f18707b, l2Var.f18707b) && m9.t.a(this.f18708c, l2Var.f18708c) && m9.t.a(this.f18709d, l2Var.f18709d) && m9.t.a(this.f18710e, l2Var.f18710e) && m9.t.a(this.f18711f, l2Var.f18711f) && m9.t.a(this.f18712g, l2Var.f18712g) && m9.t.a(this.f18713h, l2Var.f18713h);
    }

    public final c0.a f() {
        return this.f18711f;
    }

    public final c0.a g() {
        return this.f18708c;
    }

    public final c0.a h() {
        return this.f18707b;
    }

    public int hashCode() {
        return (((((((((((((this.f18706a.hashCode() * 31) + this.f18707b.hashCode()) * 31) + this.f18708c.hashCode()) * 31) + this.f18709d.hashCode()) * 31) + this.f18710e.hashCode()) * 31) + this.f18711f.hashCode()) * 31) + this.f18712g.hashCode()) * 31) + this.f18713h.hashCode();
    }

    public String toString() {
        return "Shapes(extraSmall=" + this.f18706a + ", small=" + this.f18707b + ", medium=" + this.f18708c + ", large=" + this.f18709d + ", largeIncreased=" + this.f18711f + ", extraLarge=" + this.f18710e + ", extralargeIncreased=" + this.f18712g + ", extraExtraLarge=" + this.f18713h + ')';
    }

    public /* synthetic */ l2(c0.a aVar, c0.a aVar2, c0.a aVar3, c0.a aVar4, c0.a aVar5, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? k2.f18668a.e() : aVar, (i10 & 2) != 0 ? k2.f18668a.i() : aVar2, (i10 & 4) != 0 ? k2.f18668a.h() : aVar3, (i10 & 8) != 0 ? k2.f18668a.f() : aVar4, (i10 & 16) != 0 ? k2.f18668a.c() : aVar5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public l2(c0.a aVar, c0.a aVar2, c0.a aVar3, c0.a aVar4, c0.a aVar5) {
        this(aVar, aVar2, aVar3, aVar4, aVar5, k2.f18668a.g(), k2.f18668a.d(), k2.f18668a.b());
    }
}

package x2;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements Comparable {
    private static final s A;
    private static final s B;
    private static final s C;
    private static final s D;
    private static final s E;
    private static final s F;
    private static final s G;
    private static final s H;
    private static final s I;
    private static final List J;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final a f23076q = new a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final s f23077r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final s f23078s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final s f23079t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final s f23080u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final s f23081v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final s f23082w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final s f23083x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final s f23084y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final s f23085z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f23086p;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final s a() {
            return s.G;
        }

        public final s b() {
            return s.E;
        }

        public final s c() {
            return s.D;
        }

        public final s d() {
            return s.f23082w;
        }

        private a() {
        }
    }

    static {
        s sVar = new s(100);
        f23077r = sVar;
        s sVar2 = new s(200);
        f23078s = sVar2;
        s sVar3 = new s(300);
        f23079t = sVar3;
        s sVar4 = new s(400);
        f23080u = sVar4;
        s sVar5 = new s(500);
        f23081v = sVar5;
        s sVar6 = new s(600);
        f23082w = sVar6;
        s sVar7 = new s(700);
        f23083x = sVar7;
        s sVar8 = new s(800);
        f23084y = sVar8;
        s sVar9 = new s(900);
        f23085z = sVar9;
        A = sVar;
        B = sVar2;
        C = sVar3;
        D = sVar4;
        E = sVar5;
        F = sVar6;
        G = sVar7;
        H = sVar8;
        I = sVar9;
        J = z8.u.o(sVar, sVar2, sVar3, sVar4, sVar5, sVar6, sVar7, sVar8, sVar9);
    }

    public s(int i10) {
        this.f23086p = i10;
        boolean z10 = false;
        if (1 <= i10 && i10 < 1001) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        z2.a.a("Font weight can be in range [1, 1000]. Current value: " + i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof s) && this.f23086p == ((s) obj).f23086p;
    }

    public int hashCode() {
        return this.f23086p;
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public int j(s sVar) {
        return m9.t.g(this.f23086p, sVar.f23086p);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return j((s) obj);
    }

    public final int l() {
        return this.f23086p;
    }

    public String toString() {
        return "FontWeight(weight=" + this.f23086p + ')';
    }
}

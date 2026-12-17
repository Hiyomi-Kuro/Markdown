package d0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j1 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f8697g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final j1 f8698h = new j1(null, null, null, null, null, null, 63, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9.l f8699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.l f8700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l9.l f8701c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l9.l f8702d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l9.l f8703e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final l9.l f8704f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final j1 a() {
            return j1.f8698h;
        }

        private a() {
        }
    }

    public j1(l9.l lVar, l9.l lVar2, l9.l lVar3, l9.l lVar4, l9.l lVar5, l9.l lVar6) {
        this.f8699a = lVar;
        this.f8700b = lVar2;
        this.f8701c = lVar3;
        this.f8702d = lVar4;
        this.f8703e = lVar5;
        this.f8704f = lVar6;
    }

    public final l9.l b() {
        return this.f8699a;
    }

    public final l9.l c() {
        return this.f8700b;
    }

    public final l9.l d() {
        return this.f8701c;
    }

    public final l9.l e() {
        return this.f8702d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1)) {
            return false;
        }
        j1 j1Var = (j1) obj;
        return this.f8699a == j1Var.f8699a && this.f8700b == j1Var.f8700b && this.f8701c == j1Var.f8701c && this.f8702d == j1Var.f8702d && this.f8703e == j1Var.f8703e && this.f8704f == j1Var.f8704f;
    }

    public final l9.l f() {
        return this.f8703e;
    }

    public final l9.l g() {
        return this.f8704f;
    }

    public int hashCode() {
        l9.l lVar = this.f8699a;
        int iHashCode = (lVar != null ? lVar.hashCode() : 0) * 31;
        l9.l lVar2 = this.f8700b;
        int iHashCode2 = (iHashCode + (lVar2 != null ? lVar2.hashCode() : 0)) * 31;
        l9.l lVar3 = this.f8701c;
        int iHashCode3 = (iHashCode2 + (lVar3 != null ? lVar3.hashCode() : 0)) * 31;
        l9.l lVar4 = this.f8702d;
        int iHashCode4 = (iHashCode3 + (lVar4 != null ? lVar4.hashCode() : 0)) * 31;
        l9.l lVar5 = this.f8703e;
        int iHashCode5 = (iHashCode4 + (lVar5 != null ? lVar5.hashCode() : 0)) * 31;
        l9.l lVar6 = this.f8704f;
        return iHashCode5 + (lVar6 != null ? lVar6.hashCode() : 0);
    }

    public /* synthetic */ j1(l9.l lVar, l9.l lVar2, l9.l lVar3, l9.l lVar4, l9.l lVar5, l9.l lVar6, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? null : lVar, (i10 & 2) != 0 ? null : lVar2, (i10 & 4) != 0 ? null : lVar3, (i10 & 8) != 0 ? null : lVar4, (i10 & 16) != 0 ? null : lVar5, (i10 & 32) != 0 ? null : lVar6);
    }
}

package ya;

import u.__NativeAlias_w_51e698;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f23789e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final i f23790f = new i(null, null, false, false, 8, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f23791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f23792b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f23793c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f23794d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final i a() {
            return i.f23790f;
        }

        private a() {
        }
    }

    public i(l lVar, j jVar, boolean z10, boolean z11) {
        this.f23791a = lVar;
        this.f23792b = jVar;
        this.f23793c = z10;
        this.f23794d = z11;
    }

    public static /* synthetic */ i c(i iVar, l lVar, j jVar, boolean z10, boolean z11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = iVar.f23791a;
        }
        if ((i10 & 2) != 0) {
            jVar = iVar.f23792b;
        }
        if ((i10 & 4) != 0) {
            z10 = iVar.f23793c;
        }
        if ((i10 & 8) != 0) {
            z11 = iVar.f23794d;
        }
        return iVar.b(lVar, jVar, z10, z11);
    }

    public final i b(l lVar, j jVar, boolean z10, boolean z11) {
        return new i(lVar, jVar, z10, z11);
    }

    public final boolean d() {
        return this.f23793c;
    }

    public final j e() {
        return this.f23792b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f23791a == iVar.f23791a && this.f23792b == iVar.f23792b && this.f23793c == iVar.f23793c && this.f23794d == iVar.f23794d;
    }

    public final l f() {
        return this.f23791a;
    }

    public final boolean g() {
        return this.f23794d;
    }

    public int hashCode() {
        l lVar = this.f23791a;
        int iHashCode = (lVar == null ? 0 : lVar.hashCode()) * 31;
        j jVar = this.f23792b;
        return ((((iHashCode + (jVar != null ? jVar.hashCode() : 0)) * 31) + __NativeAlias_w_51e698.a(this.f23793c)) * 31) + __NativeAlias_w_51e698.a(this.f23794d);
    }

    public String toString() {
        return "JavaTypeQualifiers(nullability=" + this.f23791a + ", mutability=" + this.f23792b + ", definitelyNotNull=" + this.f23793c + ", isNullabilityQualifierForWarning=" + this.f23794d + ')';
    }

    public /* synthetic */ i(l lVar, j jVar, boolean z10, boolean z11, int i10, m9.k kVar) {
        this(lVar, jVar, z10, (i10 & 8) != 0 ? false : z11);
    }
}

package ya;

import u.__NativeAlias_w_51e698;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f23813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f23814b;

    public m(l lVar, boolean z10) {
        m9.t.e(lVar, "qualifier");
        this.f23813a = lVar;
        this.f23814b = z10;
    }

    public static /* synthetic */ m b(m mVar, l lVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            lVar = mVar.f23813a;
        }
        if ((i10 & 2) != 0) {
            z10 = mVar.f23814b;
        }
        return mVar.a(lVar, z10);
    }

    public final m a(l lVar, boolean z10) {
        m9.t.e(lVar, "qualifier");
        return new m(lVar, z10);
    }

    public final l c() {
        return this.f23813a;
    }

    public final boolean d() {
        return this.f23814b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f23813a == mVar.f23813a && this.f23814b == mVar.f23814b;
    }

    public int hashCode() {
        return (this.f23813a.hashCode() * 31) + __NativeAlias_w_51e698.a(this.f23814b);
    }

    public String toString() {
        return "NullabilityQualifierWithMigrationStatus(qualifier=" + this.f23813a + ", isForWarningOnly=" + this.f23814b + ')';
    }

    public /* synthetic */ m(l lVar, boolean z10, int i10, m9.k kVar) {
        this(lVar, (i10 & 2) != 0 ? false : z10);
    }
}

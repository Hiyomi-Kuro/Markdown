package wb;

import u.__NativeAlias_w_51e698;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class t0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f22431c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final t0 f22432d = new t0(false, null, 2, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f22433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f22434b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public t0(boolean z10, List list) {
        m9.t.e(list, "poisoningFeatures");
        this.f22433a = z10;
        this.f22434b = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f22433a == t0Var.f22433a && m9.t.a(this.f22434b, t0Var.f22434b);
    }

    public int hashCode() {
        return (__NativeAlias_w_51e698.a(this.f22433a) * 31) + this.f22434b.hashCode();
    }

    public String toString() {
        return "PreReleaseInfo(isInvisible=" + this.f22433a + ", poisoningFeatures=" + this.f22434b + ')';
    }

    public /* synthetic */ t0(boolean z10, List list, int i10, m9.k kVar) {
        this(z10, (i10 & 2) != 0 ? z8.u.l() : list);
    }
}

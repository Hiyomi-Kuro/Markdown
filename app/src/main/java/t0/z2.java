package t0;

import u.__NativeAlias_w_51e698;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z2 {
    public /* synthetic */ z2(m9.k kVar) {
        this();
    }

    private z2() {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends z2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f19078a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k1.e.b f19079b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final k1.e.b f19080c;

        public /* synthetic */ a(boolean z10, k1.e.b bVar, k1.e.b bVar2, int i10, m9.k kVar) {
            this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? k1.e.f13092a.i() : bVar, (i10 & 4) != 0 ? k1.e.f13092a.i() : bVar2);
        }

        public final boolean a() {
            return this.f19078a;
        }

        public final k1.e.b b() {
            return this.f19080c;
        }

        public final k1.e.b c() {
            return this.f19079b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f19078a == aVar.f19078a && m9.t.a(this.f19079b, aVar.f19079b) && m9.t.a(this.f19080c, aVar.f19080c);
        }

        public int hashCode() {
            return (((__NativeAlias_w_51e698.a(this.f19078a) * 31) + this.f19079b.hashCode()) * 31) + this.f19080c.hashCode();
        }

        public String toString() {
            return "Attached(alwaysMinimize=" + this.f19078a + ", minimizedAlignment=" + this.f19079b + ", expandedAlignment=" + this.f19080c + ')';
        }

        public a(boolean z10, k1.e.b bVar, k1.e.b bVar2) {
            super(null);
            this.f19078a = z10;
            this.f19079b = bVar;
            this.f19080c = bVar2;
        }
    }
}

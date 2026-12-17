package la;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14034a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(null);
            m9.t.e(str, "name");
            this.f14034a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && m9.t.a(this.f14034a, ((a) obj).f14034a);
        }

        public int hashCode() {
            return this.f14034a.hashCode();
        }

        public String toString() {
            return "Class(name=" + this.f14034a + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f14035a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(null);
            m9.t.e(str, "name");
            this.f14035a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && m9.t.a(this.f14035a, ((b) obj).f14035a);
        }

        public int hashCode() {
            return this.f14035a.hashCode();
        }

        public String toString() {
            return "TypeAlias(name=" + this.f14035a + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f14036a;

        public c(int i10) {
            super(null);
            this.f14036a = i10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof c) && this.f14036a == ((c) obj).f14036a;
        }

        public int hashCode() {
            return this.f14036a;
        }

        public String toString() {
            return "TypeParameter(id=" + this.f14036a + ')';
        }
    }

    public /* synthetic */ h(m9.k kVar) {
        this();
    }

    private h() {
    }
}

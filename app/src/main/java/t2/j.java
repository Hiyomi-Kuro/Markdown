package t2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j implements e.a {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f19219a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final __NativeAlias_t2_2a5bd0 f19220b;

        public a(String str, __NativeAlias_t2_2a5bd0 t2Var, k kVar) {
            super(null);
            this.f19219a = str;
            this.f19220b = t2Var;
        }

        @Override // t2.j
        public k a() {
            return null;
        }

        public __NativeAlias_t2_2a5bd0 b() {
            return this.f19220b;
        }

        public final String c() {
            return this.f19219a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!m9.t.a(this.f19219a, aVar.f19219a) || !m9.t.a(b(), aVar.b())) {
                return false;
            }
            a();
            aVar.a();
            return m9.t.a(null, null);
        }

        public int hashCode() {
            int iHashCode = this.f19219a.hashCode() * 31;
            __NativeAlias_t2_2a5bd0 t2VarB = b();
            int iHashCode2 = (iHashCode + (t2VarB != null ? t2VarB.hashCode() : 0)) * 31;
            a();
            return iHashCode2;
        }

        public String toString() {
            return "LinkAnnotation.Clickable(tag=" + this.f19219a + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f19221a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final __NativeAlias_t2_2a5bd0 f19222b;

        public /* synthetic */ b(String str, __NativeAlias_t2_2a5bd0 t2Var, k kVar, int i10, m9.k kVar2) {
            this(str, (i10 & 2) != 0 ? null : t2Var, (i10 & 4) != 0 ? null : kVar);
        }

        @Override // t2.j
        public k a() {
            return null;
        }

        public __NativeAlias_t2_2a5bd0 b() {
            return this.f19222b;
        }

        public final String c() {
            return this.f19221a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!m9.t.a(this.f19221a, bVar.f19221a) || !m9.t.a(b(), bVar.b())) {
                return false;
            }
            a();
            bVar.a();
            return m9.t.a(null, null);
        }

        public int hashCode() {
            int iHashCode = this.f19221a.hashCode() * 31;
            __NativeAlias_t2_2a5bd0 t2VarB = b();
            int iHashCode2 = (iHashCode + (t2VarB != null ? t2VarB.hashCode() : 0)) * 31;
            a();
            return iHashCode2;
        }

        public String toString() {
            return "LinkAnnotation.Url(url=" + this.f19221a + ')';
        }

        public b(String str, __NativeAlias_t2_2a5bd0 t2Var, k kVar) {
            super(null);
            this.f19221a = str;
            this.f19222b = t2Var;
        }
    }

    public /* synthetic */ j(m9.k kVar) {
        this();
    }

    public abstract k a();

    private j() {
    }
}

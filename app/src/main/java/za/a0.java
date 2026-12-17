package za;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f24512b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f24513a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final a0 a(String str, String str2) {
            m9.t.e(str, "name");
            m9.t.e(str2, "desc");
            return new a0(str + '#' + str2, null);
        }

        public final a0 b(fb.d dVar) {
            m9.t.e(dVar, "signature");
            if (dVar instanceof fb.d.b) {
                fb.d.b bVar = (fb.d.b) dVar;
                return d(bVar.e(), bVar.d());
            }
            if (!(dVar instanceof fb.d.a)) {
                throw new y8.t();
            }
            fb.d.a aVar = (fb.d.a) dVar;
            return a(aVar.e(), aVar.d());
        }

        public final a0 c(db.d dVar, eb.a.c cVar) {
            m9.t.e(dVar, "nameResolver");
            m9.t.e(cVar, "signature");
            return d(dVar.getString(cVar.x()), dVar.getString(cVar.w()));
        }

        public final a0 d(String str, String str2) {
            m9.t.e(str, "name");
            m9.t.e(str2, "desc");
            return new a0(str + str2, null);
        }

        public final a0 e(a0 a0Var, int i10) {
            m9.t.e(a0Var, "signature");
            return new a0(a0Var.a() + '@' + i10, null);
        }

        private a() {
        }
    }

    public /* synthetic */ a0(String str, m9.k kVar) {
        this(str);
    }

    public final String a() {
        return this.f24513a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a0) && m9.t.a(this.f24513a, ((a0) obj).f24513a);
    }

    public int hashCode() {
        return this.f24513a.hashCode();
    }

    public String toString() {
        return "MemberSignature(signature=" + this.f24513a + ')';
    }

    private a0(String str) {
        this.f24513a = str;
    }
}

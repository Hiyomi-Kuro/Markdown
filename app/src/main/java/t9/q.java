package t9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f19464c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final q f19465d = new q(null, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f19466a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o f19467b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final q a(o oVar) {
            m9.t.e(oVar, "type");
            return new q(r.IN, oVar);
        }

        public final q b(o oVar) {
            m9.t.e(oVar, "type");
            return new q(r.OUT, oVar);
        }

        public final q c() {
            return q.f19465d;
        }

        public final q d(o oVar) {
            m9.t.e(oVar, "type");
            return new q(r.INVARIANT, oVar);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f19468a;

        static {
            int[] iArr = new int[r.values().length];
            try {
                iArr[r.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[r.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[r.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f19468a = iArr;
        }
    }

    public q(r rVar, o oVar) {
        String str;
        this.f19466a = rVar;
        this.f19467b = oVar;
        if ((rVar == null) == (oVar == null)) {
            return;
        }
        if (rVar == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + rVar + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public final r a() {
        return this.f19466a;
    }

    public final o b() {
        return this.f19467b;
    }

    public final o c() {
        return this.f19467b;
    }

    public final r d() {
        return this.f19466a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f19466a == qVar.f19466a && m9.t.a(this.f19467b, qVar.f19467b);
    }

    public int hashCode() {
        r rVar = this.f19466a;
        int iHashCode = (rVar == null ? 0 : rVar.hashCode()) * 31;
        o oVar = this.f19467b;
        return iHashCode + (oVar != null ? oVar.hashCode() : 0);
    }

    public String toString() {
        r rVar = this.f19466a;
        int i10 = rVar == null ? -1 : b.f19468a[rVar.ordinal()];
        if (i10 == -1) {
            return "*";
        }
        if (i10 == 1) {
            return String.valueOf(this.f19467b);
        }
        if (i10 == 2) {
            return "in " + this.f19467b;
        }
        if (i10 != 3) {
            throw new y8.t();
        }
        return "out " + this.f19467b;
    }
}

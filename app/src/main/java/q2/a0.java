package q2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f16633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.p f16634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f16635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f16636d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public static final a f16637q = new a();

        a() {
            super(2);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return obj == null ? obj2 : obj;
        }
    }

    public a0(String str, l9.p pVar) {
        this.f16633a = str;
        this.f16634b = pVar;
    }

    public final String a() {
        return this.f16636d;
    }

    public final String b() {
        return this.f16633a;
    }

    public final boolean c() {
        return this.f16635c;
    }

    public final Object d(Object obj, Object obj2) {
        return this.f16634b.u(obj, obj2);
    }

    public final void e(b0 b0Var, t9.k kVar, Object obj) {
        b0Var.e(this, obj);
    }

    public String toString() {
        return "AccessibilityKey: " + this.f16633a;
    }

    public /* synthetic */ a0(String str, l9.p pVar, int i10, m9.k kVar) {
        this(str, (i10 & 2) != 0 ? a.f16637q : pVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a0(String str, boolean z10) {
        this(str, (l9.p) null, 2, null);
        this.f16635c = z10;
    }

    public /* synthetic */ a0(String str, boolean z10, l9.p pVar, String str2, int i10, m9.k kVar) {
        this(str, z10, pVar, (i10 & 8) != 0 ? null : str2);
    }

    public a0(String str, boolean z10, l9.p pVar, String str2) {
        this(str, pVar);
        this.f16635c = z10;
        this.f16636d = str2;
    }
}

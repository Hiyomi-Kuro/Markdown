package qa;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f16893d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h0 f16894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.l f16895b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f16896c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p0 c(y8.m mVar, gb.c cVar) {
            m9.t.e(cVar, "it");
            return b0.c(cVar, mVar);
        }

        public final e0 b(y8.m mVar) {
            m9.t.e(mVar, "kotlinVersion");
            return new e0(b0.a(mVar), new d0(mVar));
        }

        private a() {
        }
    }

    public e0(h0 h0Var, l9.l lVar) {
        m9.t.e(h0Var, "jsr305");
        m9.t.e(lVar, "getReportLevelForAnnotation");
        this.f16894a = h0Var;
        this.f16895b = lVar;
        this.f16896c = h0Var.f() || lVar.m(b0.d()) == p0.IGNORE;
    }

    public final boolean a() {
        return this.f16896c;
    }

    public final l9.l b() {
        return this.f16895b;
    }

    public final h0 c() {
        return this.f16894a;
    }

    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f16894a + ", getReportLevelForAnnotation=" + this.f16895b + ')';
    }
}

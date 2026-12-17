package p4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j0 implements c9.i.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f15949r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f15950s = "Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final j0 f15951p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final k f15952q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: p4.j0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0303a implements c9.i.c {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public static final C0303a f15953p = new C0303a();

            private C0303a() {
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public j0(j0 j0Var, k kVar) {
        m9.t.e(kVar, "instance");
        this.f15951p = j0Var;
        this.f15952q = kVar;
    }

    @Override // c9.i
    public c9.i R(c9.i.c cVar) {
        return c9.i.b.a.c(this, cVar);
    }

    @Override // c9.i
    public Object U(Object obj, l9.p pVar) {
        return c9.i.b.a.a(this, obj, pVar);
    }

    @Override // c9.i.b, c9.i
    public c9.i.b c(c9.i.c cVar) {
        return c9.i.b.a.b(this, cVar);
    }

    public final void e(i iVar) {
        m9.t.e(iVar, "candidate");
        if (this.f15952q == iVar) {
            throw new IllegalStateException(f15950s.toString());
        }
        j0 j0Var = this.f15951p;
        if (j0Var != null) {
            j0Var.e(iVar);
        }
    }

    @Override // c9.i.b
    public c9.i.c getKey() {
        return a.C0303a.f15953p;
    }

    @Override // c9.i
    public c9.i y(c9.i iVar) {
        return c9.i.b.a.d(this, iVar);
    }
}

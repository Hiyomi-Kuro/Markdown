package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface n1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements n1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f23961a = new a();

        private a() {
        }

        @Override // yb.n1
        public void a(ca.k1 k1Var) {
            m9.t.e(k1Var, "typeAlias");
        }

        @Override // yb.n1
        public void b(ca.k1 k1Var, ca.l1 l1Var, r0 r0Var) {
            m9.t.e(k1Var, "typeAlias");
            m9.t.e(r0Var, "substitutedArgument");
        }

        @Override // yb.n1
        public void c(da.c cVar) {
            m9.t.e(cVar, "annotation");
        }

        @Override // yb.n1
        public void d(f2 f2Var, r0 r0Var, r0 r0Var2, ca.l1 l1Var) {
            m9.t.e(f2Var, "substitutor");
            m9.t.e(r0Var, "unsubstitutedArgument");
            m9.t.e(r0Var2, "argument");
            m9.t.e(l1Var, "typeParameter");
        }
    }

    void a(ca.k1 k1Var);

    void b(ca.k1 k1Var, ca.l1 l1Var, r0 r0Var);

    void c(da.c cVar);

    void d(f2 f2Var, r0 r0Var, r0 r0Var2, ca.l1 l1Var);
}

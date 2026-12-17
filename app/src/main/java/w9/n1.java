package w9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class n1 extends h2 implements t9.h {
    private final y8.o G;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends q2.d implements t9.h.a {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final n1 f22279z;

        public a(n1 n1Var) {
            m9.t.e(n1Var, "property");
            this.f22279z = n1Var;
        }

        @Override // t9.k.a
        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
        public n1 f() {
            return this.f22279z;
        }

        public void j0(Object obj) throws u9.a {
            f().u0(obj);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            try {
                j0(obj);
                return y8.n0.f23721a;
            } catch (u9.a failure) {
                throw n1.a.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }
        @SuppressWarnings("unchecked")
        private static <E extends Throwable> RuntimeException __nativeRethrow$R967(Throwable failure) throws E {
            throw (E) failure;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(g1 g1Var, ca.y0 y0Var) {
        super(g1Var, y0Var);
        m9.t.e(g1Var, "container");
        m9.t.e(y0Var, "descriptor");
        this.G = y8.p.b(y8.s.PUBLICATION, new m1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a r0(n1 n1Var) {
        return new a(n1Var);
    }

    @Override // t9.h, t9.g
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public a j() {
        return (a) this.G.getValue();
    }

    public void u0(Object obj) throws u9.a {
        j().c(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(g1 g1Var, String str, String str2, Object obj) {
        super(g1Var, str, str2, obj);
        m9.t.e(g1Var, "container");
        m9.t.e(str, "name");
        m9.t.e(str2, "signature");
        this.G = y8.p.b(y8.s.PUBLICATION, new m1(this));
    }
}

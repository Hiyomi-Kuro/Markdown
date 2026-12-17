package w9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class p1 extends k2 implements t9.i {
    private final y8.o G;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends q2.d implements t9.i.a {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final p1 f22299z;

        public a(p1 p1Var) {
            m9.t.e(p1Var, "property");
            this.f22299z = p1Var;
        }

        @Override // t9.k.a
        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
        public p1 f() {
            return this.f22299z;
        }

        public void j0(Object obj, Object obj2) throws u9.a {
            f().t(obj, obj2);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            try {
                j0(obj, obj2);
                return y8.n0.f23721a;
            } catch (u9.a failure) {
                throw p1.a.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }
        @SuppressWarnings("unchecked")
        private static <E extends Throwable> RuntimeException __nativeRethrow$R967(Throwable failure) throws E {
            throw (E) failure;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(g1 g1Var, String str, String str2, Object obj) {
        super(g1Var, str, str2, obj);
        m9.t.e(g1Var, "container");
        m9.t.e(str, "name");
        m9.t.e(str2, "signature");
        this.G = y8.p.b(y8.s.PUBLICATION, new o1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a r0(p1 p1Var) {
        return new a(p1Var);
    }

    @Override // t9.i
    public void t(Object obj, Object obj2) {
        j().c(obj, obj2);
    }

    @Override // t9.i, t9.g
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public a j() {
        return (a) this.G.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(g1 g1Var, ca.y0 y0Var) {
        super(g1Var, y0Var);
        m9.t.e(g1Var, "container");
        m9.t.e(y0Var, "descriptor");
        this.G = y8.p.b(y8.s.PUBLICATION, new o1(this));
    }



}

package w9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class r1 extends n2 implements t9.n, t9.g {
    private final y8.o G;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends q2.d implements t9.g.a, l9.q {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final r1 f22321z;

        public a(r1 r1Var) {
            m9.t.e(r1Var, "property");
            this.f22321z = r1Var;
        }

        @Override // t9.k.a
        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
        public r1 f() {
            return this.f22321z;
        }

        public void j0(Object obj, Object obj2, Object obj3) throws u9.a {
            f().u0(obj, obj2, obj3);
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            try {
                j0(obj, obj2, obj3);
                return y8.n0.f23721a;
            } catch (u9.a failure) {
                throw r1.a.<RuntimeException>__nativeRethrow$R967(failure);
            }
        }
        @SuppressWarnings("unchecked")
        private static <E extends Throwable> RuntimeException __nativeRethrow$R967(Throwable failure) throws E {
            throw (E) failure;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(g1 g1Var, ca.y0 y0Var) {
        super(g1Var, y0Var);
        m9.t.e(g1Var, "container");
        m9.t.e(y0Var, "descriptor");
        this.G = y8.p.b(y8.s.PUBLICATION, new q1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a r0(r1 r1Var) {
        return new a(r1Var);
    }

    @Override // t9.g
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public a j() {
        return (a) this.G.getValue();
    }

    public void u0(Object obj, Object obj2, Object obj3) throws u9.a {
        j().c(obj, obj2, obj3);
    }
}

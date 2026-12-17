package w9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class h2 extends q2 implements t9.l {
    private final y8.o E;
    private final y8.o F;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends q2.c implements t9.l.a {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final h2 f22236z;

        public a(h2 h2Var) {
            m9.t.e(h2Var, "property");
            this.f22236z = h2Var;
        }

        @Override // l9.a
        public Object b() {
            return f().get();
        }

        @Override // t9.k.a
        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
        public h2 f() {
            return this.f22236z;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(g1 g1Var, ca.y0 y0Var) {
        super(g1Var, y0Var);
        m9.t.e(g1Var, "container");
        m9.t.e(y0Var, "descriptor");
        y8.s sVar = y8.s.PUBLICATION;
        this.E = y8.p.b(sVar, new f2(this));
        this.F = y8.p.b(sVar, new g2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a m0(h2 h2Var) {
        return new a(h2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object p0(h2 h2Var) {
        try {
            return h2Var.h0(h2Var.f0(), null, null);
        } catch (u9.b failure) {
            throw throwUnchecked(failure);
        }
    }

    @Override // l9.a
    public Object b() {
        return get();
    }

    @Override // t9.l
    public Object get() {
        return j0().c(new Object[0]);
    }

    @Override // w9.q2
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public a j0() {
        return (a) this.E.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(g1 g1Var, String str, String str2, Object obj) {
        super(g1Var, str, str2, obj);
        m9.t.e(g1Var, "container");
        m9.t.e(str, "name");
        m9.t.e(str2, "signature");
        y8.s sVar = y8.s.PUBLICATION;
        this.E = y8.p.b(sVar, new f2(this));
        this.F = y8.p.b(sVar, new g2(this));
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException throwUnchecked(Throwable failure) throws T {
        throw (T) failure;
    }
    @Override // t9.l
    public t9.l.a d() {
        return j0();
    }
}

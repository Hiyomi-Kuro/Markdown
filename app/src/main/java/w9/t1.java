package w9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class t1 extends x2 implements t9.g {
    private final y8.o F;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends q2.d {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final t1 f22331z;

        public a(t1 t1Var) {
            m9.t.e(t1Var, "property");
            this.f22331z = t1Var;
        }

        @Override // t9.k.a
        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
        public t1 f() {
            return this.f22331z;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(g1 g1Var, ca.y0 y0Var) {
        super(g1Var, y0Var);
        m9.t.e(g1Var, "container");
        m9.t.e(y0Var, "descriptor");
        this.F = y8.p.b(y8.s.PUBLICATION, new s1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a p0(t1 t1Var) {
        return new a(t1Var);
    }

    @Override // t9.g
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public a j() {
        return (a) this.F.getValue();
    }
}

package w9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class x2 extends q2 {
    private final y8.o E;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends q2.c {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final x2 f22354z;

        public a(x2 x2Var) {
            m9.t.e(x2Var, "property");
            this.f22354z = x2Var;
        }

        @Override // t9.k.a
        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public x2 f() {
            return this.f22354z;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(g1 g1Var, ca.y0 y0Var) {
        super(g1Var, y0Var);
        m9.t.e(g1Var, "container");
        m9.t.e(y0Var, "descriptor");
        this.E = y8.p.b(y8.s.PUBLICATION, new w2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a m0(x2 x2Var) {
        return new a(x2Var);
    }

    @Override // w9.q2
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a j0() {
        return (a) this.E.getValue();
    }

    @Override // t9.k
    public t9.k.b d() {
        return j0();
    }
}

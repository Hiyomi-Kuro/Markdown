package w9;

import java.lang.reflect.Member;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class n2 extends q2 implements t9.n {
    private final y8.o E;
    private final y8.o F;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends q2.c implements t9.n.a {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final n2 f22280z;

        public a(n2 n2Var) {
            m9.t.e(n2Var, "property");
            this.f22280z = n2Var;
        }

        @Override // t9.k.a
        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
        public n2 f() {
            return this.f22280z;
        }

        @Override // l9.p
        public Object u(Object obj, Object obj2) {
            return f().w(obj, obj2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(g1 g1Var, String str, String str2) {
        super(g1Var, str, str2, m9.f.f14402v);
        m9.t.e(g1Var, "container");
        m9.t.e(str, "name");
        m9.t.e(str2, "signature");
        y8.s sVar = y8.s.PUBLICATION;
        this.E = y8.p.b(sVar, new l2(this));
        this.F = y8.p.b(sVar, new m2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a m0(n2 n2Var) {
        return new a(n2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Member p0(n2 n2Var) {
        return n2Var.f0();
    }

    @Override // w9.q2
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public a j0() {
        return (a) this.E.getValue();
    }

    @Override // t9.n
    public t9.n.a d() {
        return j0();
    }

    @Override // l9.p
    public Object u(Object obj, Object obj2) {
        return w(obj, obj2);
    }

    @Override // t9.n
    public Object w(Object obj, Object obj2) {
        return j0().c(obj, obj2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n2(g1 g1Var, ca.y0 y0Var) {
        super(g1Var, y0Var);
        m9.t.e(g1Var, "container");
        m9.t.e(y0Var, "descriptor");
        y8.s sVar = y8.s.PUBLICATION;
        this.E = y8.p.b(sVar, new l2(this));
        this.F = y8.p.b(sVar, new m2(this));
    }
}

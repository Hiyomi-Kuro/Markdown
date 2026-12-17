package w9;

import java.lang.reflect.Member;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class k2 extends q2 implements t9.m {
    private final y8.o E;
    private final y8.o F;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends q2.c implements t9.m.a {

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final k2 f22254z;

        public a(k2 k2Var) {
            m9.t.e(k2Var, "property");
            this.f22254z = k2Var;
        }

        @Override // t9.k.a
        /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
        public k2 f() {
            return this.f22254z;
        }

        @Override // l9.l
        public Object m(Object obj) {
            return f().get(obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(g1 g1Var, String str, String str2, Object obj) {
        super(g1Var, str, str2, obj);
        m9.t.e(g1Var, "container");
        m9.t.e(str, "name");
        m9.t.e(str2, "signature");
        y8.s sVar = y8.s.PUBLICATION;
        this.E = y8.p.b(sVar, new i2(this));
        this.F = y8.p.b(sVar, new j2(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a m0(k2 k2Var) {
        return new a(k2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Member p0(k2 k2Var) {
        return k2Var.f0();
    }

    @Override // t9.m
    public Object get(Object obj) {
        return j0().c(obj);
    }

    @Override // l9.l
    public Object m(Object obj) {
        return get(obj);
    }

    @Override // w9.q2
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    public a j0() {
        return (a) this.E.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(g1 g1Var, ca.y0 y0Var) {
        super(g1Var, y0Var);
        m9.t.e(g1Var, "container");
        m9.t.e(y0Var, "descriptor");
        y8.s sVar = y8.s.PUBLICATION;
        this.E = y8.p.b(sVar, new i2(this));
        this.F = y8.p.b(sVar, new j2(this));
    }

    @Override // t9.m
    public t9.m.a d() {
        return j0();
    }
}

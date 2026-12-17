package mb;

import ca.h0;
import ca.l1;
import yb.a2;
import yb.c1;
import yb.c2;
import yb.m2;
import yb.q1;
import yb.r0;
import yb.u0;
import yb.v0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class s extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f14492b = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final g a(r0 r0Var) {
            m9.t.e(r0Var, "argumentType");
            if (v0.a(r0Var)) {
                return null;
            }
            r0 type = r0Var;
            int i10 = 0;
            while (z9.i.d0(type)) {
                type = ((a2) z8.u.x0(type.R0())).getType();
                m9.t.d(type, "getType(...)");
                i10++;
            }
            ca.h hVarD = type.T0().d();
            if (hVarD instanceof ca.e) {
                gb.b bVarN = ob.e.n(hVarD);
                return bVarN == null ? new s(new b.a(r0Var)) : new s(bVarN, i10);
            }
            if (hVarD instanceof l1) {
                return new s(gb.b.f10911d.c(z9.o.a.f24436b.m()), 0);
            }
            return null;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class b {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final r0 f14493a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(r0 r0Var) {
                super(null);
                m9.t.e(r0Var, "type");
                this.f14493a = r0Var;
            }

            public final r0 a() {
                return this.f14493a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof a) && m9.t.a(this.f14493a, ((a) obj).f14493a);
            }

            public int hashCode() {
                return this.f14493a.hashCode();
            }

            public String toString() {
                return "LocalClass(type=" + this.f14493a + ')';
            }
        }

        /* JADX INFO: renamed from: mb.s$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0272b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final f f14494a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0272b(f fVar) {
                super(null);
                m9.t.e(fVar, "value");
                this.f14494a = fVar;
            }

            public final int a() {
                return this.f14494a.c();
            }

            public final gb.b b() {
                return this.f14494a.d();
            }

            public final f c() {
                return this.f14494a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0272b) && m9.t.a(this.f14494a, ((C0272b) obj).f14494a);
            }

            public int hashCode() {
                return this.f14494a.hashCode();
            }

            public String toString() {
                return "NormalClass(value=" + this.f14494a + ')';
            }
        }

        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(b bVar) {
        super(bVar);
        m9.t.e(bVar, "value");
    }

    @Override // mb.g
    public r0 a(h0 h0Var) {
        m9.t.e(h0Var, "module");
        q1 q1VarK = q1.f23977q.k();
        ca.e eVarF = h0Var.i().F();
        m9.t.d(eVarF, "getKClass(...)");
        return u0.h(q1VarK, eVarF, z8.u.e(new c2(c(h0Var))));
    }

    public final r0 c(h0 h0Var) {
        m9.t.e(h0Var, "module");
        b bVar = (b) b();
        if (bVar instanceof b.a) {
            return ((b.a) b()).a();
        }
        if (!(bVar instanceof b.C0272b)) {
            throw new y8.t();
        }
        f fVarC = ((b.C0272b) b()).c();
        gb.b bVarA = fVarC.a();
        int iB = fVarC.b();
        ca.e eVarB = ca.y.b(h0Var, bVarA);
        if (eVarB == null) {
            return ac.l.d(ac.k.f973w, bVarA.toString(), String.valueOf(iB));
        }
        c1 c1VarW = eVarB.w();
        m9.t.d(c1VarW, "getDefaultType(...)");
        r0 r0VarD = dc.d.D(c1VarW);
        for (int i10 = 0; i10 < iB; i10++) {
            r0VarD = h0Var.i().m(m2.INVARIANT, r0VarD);
            m9.t.d(r0VarD, "getArrayType(...)");
        }
        return r0VarD;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(f fVar) {
        this(new b.C0272b(fVar));
        m9.t.e(fVar, "value");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public s(gb.b bVar, int i10) {
        this(new f(bVar, i10));
        m9.t.e(bVar, "classId");
    }
}

package p0;

import x0.a5;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s.q f15696a = new s.q(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s.q2 f15697b = s.k3.K(new l9.l() { // from class: p0.m1
        @Override // l9.l
        public final Object m(Object obj) {
            return p1.c((q1.e) obj);
        }
    }, new l9.l() { // from class: p0.n1
        @Override // l9.l
        public final Object m(Object obj) {
            return p1.d((s.q) obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f15698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final s.l1 f15699d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l9.a f15700p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.l f15701q;

        a(l9.a aVar, l9.l lVar) {
            this.f15700p = aVar;
            this.f15701q = lVar;
        }

        private static final long f(n5 n5Var) {
            return ((q1.e) n5Var.getValue()).t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final q1.e g(n5 n5Var) {
            return q1.e.d(f(n5Var));
        }

        public final k1.n c(k1.n nVar, x0.o oVar, int i10) {
            oVar.V(759876635);
            if (x0.y.L()) {
                x0.y.U(759876635, i10, -1, "androidx.compose.foundation.text.selection.animatedSelectionMagnifier.<anonymous> (SelectionMagnifier.kt:64)");
            }
            final n5 n5VarI = p1.i(this.f15700p, oVar, 0);
            l9.l lVar = this.f15701q;
            boolean zU = oVar.U(n5VarI);
            Object objG = oVar.g();
            if (zU || objG == x0.o.f22761a.a()) {
                objG = new l9.a() { // from class: p0.o1
                    @Override // l9.a
                    public final Object b() {
                        return p1.a.g(n5VarI);
                    }
                };
                oVar.L(objG);
            }
            k1.n nVar2 = (k1.n) lVar.m((l9.a) objG);
            if (x0.y.L()) {
                x0.y.T();
            }
            oVar.K();
            return nVar2;
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return c((k1.n) obj, (x0.o) obj2, ((Number) obj3).intValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15702t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f15703u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ n5 f15704v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ s.b f15705w;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a implements rc.e {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ s.b f15706p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ oc.j0 f15707q;

            /* JADX INFO: renamed from: p0.p1$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0298a extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f15708t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ s.b f15709u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ long f15710v;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0298a(s.b bVar, long j10, c9.e eVar) {
                    super(2, eVar);
                    this.f15709u = bVar;
                    this.f15710v = j10;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(oc.j0 j0Var, c9.e eVar) {
                    return ((C0298a) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new C0298a(this.f15709u, this.f15710v, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    Object objF = d9.b.f();
                    int i10 = this.f15708t;
                    if (i10 == 0) {
                        y8.y.b(obj);
                        s.b bVar = this.f15709u;
                        q1.e eVarD = q1.e.d(this.f15710v);
                        s.l1 l1VarH = p1.h();
                        this.f15708t = 1;
                        if (s.b.f(bVar, eVarD, l1VarH, null, null, this, 12, null) == objF) {
                            return objF;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        y8.y.b(obj);
                    }
                    return y8.n0.f23721a;
                }
            }

            a(s.b bVar, oc.j0 j0Var) {
                this.f15706p = bVar;
                this.f15707q = j0Var;
            }

            public final Object a(long j10, c9.e eVar) {
                if ((((q1.e) this.f15706p.m()).t() & 9223372034707292159L) == 9205357640488583168L || (j10 & 9223372034707292159L) == 9205357640488583168L || Float.intBitsToFloat((int) (((q1.e) this.f15706p.m()).t() & 4294967295L)) == Float.intBitsToFloat((int) (4294967295L & j10))) {
                    Object objS = this.f15706p.s(q1.e.d(j10), eVar);
                    return objS == d9.b.f() ? objS : y8.n0.f23721a;
                }
                oc.k.d(this.f15707q, null, null, new C0298a(this.f15706p, j10, null), 3, null);
                return y8.n0.f23721a;
            }

            @Override // rc.e
            public /* bridge */ /* synthetic */ Object c(Object obj, c9.e eVar) {
                return a(((q1.e) obj).t(), eVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(n5 n5Var, s.b bVar, c9.e eVar) {
            super(2, eVar);
            this.f15704v = n5Var;
            this.f15705w = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final q1.e F(n5 n5Var) {
            return q1.e.d(p1.j(n5Var));
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object E(oc.j0 j0Var, c9.e eVar) {
            return ((b) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return E((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = new b(this.f15704v, this.f15705w, eVar);
            bVar.f15703u = obj;
            return bVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f15702t;
            if (i10 == 0) {
                y8.y.b(obj);
                oc.j0 j0Var = (oc.j0) this.f15703u;
                final n5 n5Var = this.f15704v;
                rc.d dVarM = a5.m(new l9.a() { // from class: p0.q1
                    @Override // l9.a
                    public final Object b() {
                        return p1.b.F(n5Var);
                    }
                });
                a aVar = new a(this.f15705w, j0Var);
                this.f15702t = 1;
                if (dVarM.a(aVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            return y8.n0.f23721a;
        }
    }

    static {
        long jE = q1.e.e((((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L));
        f15698c = jE;
        f15699d = new s.l1(0.0f, 0.0f, q1.e.d(jE), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final s.q c(q1.e eVar) {
        return (eVar.t() & 9223372034707292159L) != 9205357640488583168L ? new s.q(Float.intBitsToFloat((int) (eVar.t() >> 32)), Float.intBitsToFloat((int) (eVar.t() & 4294967295L))) : f15696a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q1.e d(s.q qVar) {
        float f10 = qVar.f();
        float fG = qVar.g();
        return q1.e.d(q1.e.e((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fG)) & 4294967295L)));
    }

    public static final k1.n g(k1.n nVar, l9.a aVar, l9.l lVar) {
        return k1.k.c(nVar, null, new a(aVar, lVar), 1, null);
    }

    public static final s.l1 h() {
        return f15699d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n5 i(l9.a aVar, x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-1589795249, i10, -1, "androidx.compose.foundation.text.selection.rememberAnimatedMagnifierPosition (SelectionMagnifier.kt:73)");
        }
        Object objG = oVar.g();
        x0.o.a aVar2 = x0.o.f22761a;
        if (objG == aVar2.a()) {
            objG = a5.c(aVar);
            oVar.L(objG);
        }
        n5 n5Var = (n5) objG;
        Object objG2 = oVar.g();
        if (objG2 == aVar2.a()) {
            Object bVar = new s.b(q1.e.d(j(n5Var)), f15697b, q1.e.d(f15698c), null, 8, null);
            oVar.L(bVar);
            objG2 = bVar;
        }
        s.b bVar2 = (s.b) objG2;
        y8.n0 n0Var = y8.n0.f23721a;
        boolean zL = oVar.l(bVar2);
        Object objG3 = oVar.g();
        if (zL || objG3 == aVar2.a()) {
            objG3 = new b(n5Var, bVar2, null);
            oVar.L(objG3);
        }
        x0.b1.d(n0Var, (l9.p) objG3, oVar, 6);
        n5 n5VarG = bVar2.g();
        if (x0.y.L()) {
            x0.y.T();
        }
        return n5VarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(n5 n5Var) {
        return ((q1.e) n5Var.getValue()).t();
    }
}

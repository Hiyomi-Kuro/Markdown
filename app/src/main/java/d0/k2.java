package d0;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8728a = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: d0.k2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0139a implements l9.l {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ h2.q f8729p;

            C0139a(h2.q qVar) {
                this.f8729p = qVar;
            }

            public final void a(float[] fArr) {
                if (this.f8729p.f()) {
                    h2.r.d(this.f8729p).g0(this.f8729p, fArr);
                }
            }

            @Override // l9.l
            public /* bridge */ /* synthetic */ Object m(Object obj) {
                a(((r1.c3) obj).p());
                return y8.n0.f23721a;
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private final void e(r1.g1 g1Var, long j10, y2.m0 m0Var, t2.s2 s2Var, r1.g3 g3Var) {
            int iB = m0Var.b(t2.v2.l(j10));
            int iB2 = m0Var.b(t2.v2.k(j10));
            if (iB != iB2) {
                g1Var.j(s2Var.z(iB, iB2), g3Var);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final f3.t h(c2 c2Var) {
            return f3.t.b(l2.b(c2Var.j(), c2Var.a(), c2Var.b(), null, 0, 24, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 m(y2.l lVar, l9.l lVar2, m9.o0 o0Var, List list) {
            k2.f8728a.j(list, lVar, lVar2, (y2.e1) o0Var.f14422p);
            return y8.n0.f23721a;
        }

        public final y2.f1 c(long j10, y2.f1 f1Var) {
            int iB = f1Var.a().b(t2.v2.n(j10));
            int iB2 = f1Var.a().b(t2.v2.i(j10));
            int iMin = Math.min(iB, iB2);
            int iMax = Math.max(iB, iB2);
            t2.e.b bVar = new t2.e.b(f1Var.b());
            bVar.a(new t2.i2(0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, e3.k.f9625b.d(), null, null, null, 61439, null), iMin, iMax);
            return new y2.f1(bVar.g(), f1Var.a());
        }

        public final void d(r1.g1 g1Var, y2.w0 w0Var, long j10, long j11, y2.m0 m0Var, t2.s2 s2Var, r1.g3 g3Var, long j12) {
            if (!t2.v2.h(j10)) {
                g3Var.v(j12);
                e(g1Var, j10, m0Var, s2Var, g3Var);
            } else if (!t2.v2.h(j11)) {
                r1.o1 o1VarG = r1.o1.g(s2Var.l().i().h());
                if (o1VarG.u() == 16) {
                    o1VarG = null;
                }
                long jU = o1VarG != null ? o1VarG.u() : r1.o1.f17182b.a();
                g3Var.v(r1.o1.k(jU, r1.o1.n(jU) * 0.2f, 0.0f, 0.0f, 0.0f, 14, null));
                e(g1Var, j11, m0Var, s2Var, g3Var);
            } else if (!t2.v2.h(w0Var.k())) {
                g3Var.v(j12);
                e(g1Var, w0Var.k(), m0Var, s2Var, g3Var);
            }
            t2.__NativeAlias_u2_2a5bd0.f19281a.a(g1Var, s2Var);
        }

        public final y8.b0 f(c2 c2Var, long j10, f3.v vVar, t2.s2 s2Var) {
            t2.s2 s2VarL = c2Var.l(j10, vVar, s2Var);
            return new y8.b0(Integer.valueOf((int) (s2VarL.B() >> 32)), Integer.valueOf((int) (s2VarL.B() & 4294967295L)), s2VarL);
        }

        public final void g(y2.w0 w0Var, final c2 c2Var, t2.s2 s2Var, h2.q qVar, y2.e1 e1Var, boolean z10, y2.m0 m0Var) {
            if (z10) {
                e1Var.c(l2.c(s2Var, qVar, m0Var.b(t2.v2.k(w0Var.k())), new l9.a() { // from class: d0.j2
                    @Override // l9.a
                    public final Object b() {
                        return k2.a.h(c2Var);
                    }
                }));
            }
        }

        public final void i(y2.e1 e1Var, y2.l lVar, l9.l lVar2) {
            lVar2.m(y2.w0.h(lVar.g(), null, 0L, null, 3, null));
            e1Var.a();
        }

        public final void j(List list, y2.l lVar, l9.l lVar2, y2.e1 e1Var) {
            y2.w0 w0VarB = lVar.b(list);
            if (e1Var != null) {
                e1Var.d(null, w0VarB);
            }
            lVar2.m(w0VarB);
        }

        public final y2.e1 k(y2.y0 y0Var, y2.w0 w0Var, y2.l lVar, y2.t tVar, l9.l lVar2, l9.l lVar3) {
            return l(y0Var, w0Var, lVar, tVar, lVar2, lVar3);
        }

        public final y2.e1 l(y2.y0 y0Var, y2.w0 w0Var, final y2.l lVar, y2.t tVar, final l9.l lVar2, l9.l lVar3) {
            final m9.o0 o0Var = new m9.o0();
            y2.e1 e1VarD = y0Var.d(w0Var, tVar, new l9.l() { // from class: d0.i2
                @Override // l9.l
                public final Object m(Object obj) {
                    return k2.a.m(lVar, lVar2, o0Var, (List) obj);
                }
            }, lVar3);
            o0Var.f14422p = e1VarD;
            return e1VarD;
        }

        public final void n(long j10, r3 r3Var, y2.l lVar, y2.m0 m0Var, l9.l lVar2) {
            lVar2.m(y2.w0.h(lVar.g(), null, t2.w2.a(m0Var.a(r3.e(r3Var, j10, false, 2, null))), null, 5, null));
        }

        public final void o(y2.e1 e1Var, y2.w0 w0Var, y2.m0 m0Var, r3 r3Var) {
            h2.q qVarB;
            h2.q qVarC = r3Var.c();
            if (qVarC == null || !qVarC.f() || (qVarB = r3Var.b()) == null) {
                return;
            }
            e1Var.e(w0Var, m0Var, r3Var.f(), new C0139a(qVarC), p0.__NativeAlias_r1_f187ce.b(qVarC), qVarC.X(qVarB, false));
        }

        private a() {
        }
    }
}

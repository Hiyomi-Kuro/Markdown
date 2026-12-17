package d0;

import h2.d0;

import migration.probe.alias.__NativeAliasF1G;

import java.util.Spliterator;
import kotlin.uuid.Uuid;
import x0.g4;
import x0.r5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f8574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f8575b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ long f8576p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ k1.n f8577q;

        a(long j10, k1.n nVar) {
            this.f8576p = j10;
            this.f8577q = nVar;
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-1653527038, i10, -1, "androidx.compose.foundation.text.CursorHandle.<anonymous> (AndroidCursorHandle.android.kt:63)");
            }
            if (this.f8576p != 9205357640488583168L) {
                oVar.V(-1244013944);
                k1.n nVarJ = androidx.compose.foundation.layout.l.j(this.f8577q, f3.l.h(this.f8576p), f3.l.g(this.f8576p), 0.0f, 0.0f, 12, null);
                d0 d0VarI = z.j.i(k1.e.f13092a.k(), false);
                int iA = p.r.a(x0.i.b(oVar, 0));
                x0.k0 k0VarG = oVar.G();
                k1.n nVarE = k1.k.e(oVar, nVarJ);
                j2.g.a aVar = j2.g.f12423f;
                l9.a aVarA = aVar.a();
                if (!c.j0.a(oVar.u())) {
                    x0.i.d();
                }
                oVar.s();
                if (oVar.m()) {
                    oVar.f(aVarA);
                } else {
                    oVar.I();
                }
                x0.o oVarA = r5.a(oVar);
                r5.b(oVarA, d0VarI, aVar.c());
                r5.b(oVarA, k0VarG, aVar.e());
                l9.p pVarB = aVar.b();
                if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                    oVarA.L(Integer.valueOf(iA));
                    oVarA.r(Integer.valueOf(iA), pVarB);
                }
                r5.b(oVarA, nVarE, aVar.d());
                z.o oVar2 = z.o.f24186a;
                d.g(null, oVar, 0, 1);
                oVar.R();
                oVar.K();
            } else {
                oVar.V(-1243644858);
                d.g(this.f8577q, oVar, 0, 0);
                oVar.K();
            }
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public static final b f8578p = new b();

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final o1.h g(long j10, o1.d dVar) {
            final float fIntBitsToFloat = Float.intBitsToFloat((int) (dVar.c() >> 32)) / 2.0f;
            final r1.y2 y2VarL = p0.g.l(dVar, fIntBitsToFloat);
            final androidx.compose.ui.graphics.d dVarB = androidx.compose.ui.graphics.d.a.b(androidx.compose.ui.graphics.d.f2452b, j10, 0, 2, null);
            return dVar.o(new l9.l() { // from class: d0.f
                @Override // l9.l
                public final Object m(Object obj) {
                    return d.b.h(fIntBitsToFloat, y2VarL, dVarB, (t1.c) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 h(float f10, r1.y2 y2Var, androidx.compose.ui.graphics.d dVar, t1.c cVar) {
            cVar.u1();
            t1.d dVarU0 = cVar.U0();
            long jC = dVarU0.c();
            dVarU0.i().i();
            try {
                t1.j jVarF = dVarU0.f();
                t1.i.b(jVarF, f10, 0.0f, 2, null);
                jVarF.g(45.0f, q1.e.f16606b.c());
                t1.f.g(cVar, y2Var, 0L, 0.0f, null, dVar, 0, 46, null);
                return y8.n0.f23721a;
            } finally {
                dVarU0.i().q();
                dVarU0.g(jC);
            }
        }

        public final k1.n f(k1.n nVar, x0.o oVar, int i10) {
            oVar.V(-2126899193);
            if (x0.y.L()) {
                x0.y.U(-2126899193, i10, -1, "androidx.compose.foundation.text.drawCursorHandle.<anonymous> (AndroidCursorHandle.android.kt:87)");
            }
            final long jB = ((p0.o3) oVar.A(p0.q3.c())).b();
            k1.n.a aVar = k1.n.f13140a;
            boolean zJ = oVar.j(jB);
            Object objG = oVar.g();
            if (zJ || objG == x0.o.f22761a.a()) {
                objG = new l9.l() { // from class: d0.e
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return d.b.g(jB, (o1.d) obj);
                    }
                };
                oVar.L(objG);
            }
            k1.n nVarE = nVar.e(androidx.compose.ui.draw.b.c(aVar, (l9.l) objG));
            if (x0.y.L()) {
                x0.y.T();
            }
            oVar.K();
            return nVarE;
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return f((k1.n) obj, (x0.o) obj2, ((Number) obj3).intValue());
        }
    }

    static {
        float fM = f3.i.m(25);
        f8574a = fM;
        f8575b = f3.i.m(f3.i.m(fM * 2.0f) / 2.4142137f);
    }

    public static final void d(final p0.q qVar, final k1.n nVar, long j10, x0.o oVar, final int i10, final int i11) {
        int i12;
        x0.o oVarP = oVar.p(1776202187);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (((i10 & 8) == 0 ? oVarP.U(qVar) : oVarP.l(qVar)) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= oVarP.U(nVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= ((i11 & 4) == 0 && oVarP.j(j10)) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if (oVarP.C((i12 & 147) != 146, i12 & 1)) {
            oVarP.o();
            if ((i10 & 1) != 0 && !oVarP.H()) {
                oVarP.z();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            } else if ((i11 & 4) != 0) {
                j10 = f3.l.f10001b.a();
                i12 &= -897;
            }
            oVarP.T();
            if (x0.y.L()) {
                x0.y.U(1776202187, i12, -1, "androidx.compose.foundation.text.CursorHandle (AndroidCursorHandle.android.kt:51)");
            }
            int i13 = i12 & 14;
            boolean z10 = i13 == 4 || ((i12 & 8) != 0 && oVarP.l(qVar));
            Object objG = oVarP.g();
            if (z10 || objG == x0.o.f22761a.a()) {
                objG = new l9.l() { // from class: d0.a
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return d.e(qVar, (q2.b0) obj);
                    }
                };
                oVarP.L(objG);
            }
            p0.g.e(qVar, k1.e.f13092a.k(), __NativeAliasF1G.e(-1653527038, true, new a(j10, q2.q.d(nVar, false, (l9.l) objG, 1, null)), oVarP, 54), oVarP, i13 | 432);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        final long j11 = j10;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: d0.b
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return d.f(qVar, nVar, j11, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 e(p0.q qVar, q2.b0 b0Var) {
        b0Var.e(p0.__NativeAlias_h1_f187ce.d(), new p0.g1(y0.Cursor, qVar.a(), p0.f1.Middle, true, null));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 f(p0.q qVar, k1.n nVar, long j10, int i10, int i11, x0.o oVar, int i12) {
        d(qVar, nVar, j10, oVar, x0.l3.a(i10 | 1), i11);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(final k1.n nVar, x0.o oVar, final int i10, final int i11) {
        int i12;
        x0.o oVarP = oVar.p(694251107);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (oVarP.U(nVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        k1.n resolved = nVar;
        if (oVarP.C((i12 & 3) != 2, i12 & 1)) {
            if (i13 != 0) {
                resolved = k1.n.f13140a;
            }
            if (x0.y.L()) {
                x0.y.U(694251107, i12, -1, "androidx.compose.foundation.text.DefaultCursorHandle (AndroidCursorHandle.android.kt:82)");
            }
            z.d1.a(j(androidx.compose.foundation.layout.l.m(resolved, f8575b, f8574a)), oVarP, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        final k1.n captured = resolved;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: d0.c
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return d.h(captured, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 h(k1.n nVar, int i10, int i11, x0.o oVar, int i12) {
        g(nVar, oVar, x0.l3.a(i10 | 1), i11);
        return y8.n0.f23721a;
    }

    private static final k1.n j(k1.n nVar) {
        return k1.k.c(nVar, null, b.f8578p, 1, null);
    }
}

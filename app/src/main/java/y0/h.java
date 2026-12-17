package y0;

import java.util.List;
import x0.m4;
import x0.y;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements f {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ f f23383p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ m4 f23384q;

        a(f fVar, m4 m4Var) {
            this.f23383p = fVar;
            this.f23384q = m4Var;
        }

        @Override // y0.f
        public List g(Integer num) {
            List listG = this.f23383p.g(null);
            int iA0 = this.f23384q.a0();
            if (iA0 < 0) {
                return listG;
            }
            m4 m4Var = this.f23384q;
            return u.u0(j1.b.b(m4Var, num, iA0, Integer.valueOf(m4Var.C0(iA0))), listG);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable f(Throwable th, final f fVar, final m4 m4Var, final x0.b bVar) {
        return fVar == null ? th : j1.d.b(th, new l9.a() { // from class: y0.g
            @Override // l9.a
            public final Object b() {
                return h.g(bVar, m4Var, fVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List g(x0.b bVar, m4 m4Var, f fVar) {
        if (bVar != null) {
            m4Var.P0(bVar);
        }
        List listC = j1.b.c(m4Var, null, 0, null, 7, null);
        j1.c cVar = (j1.c) u.o0(listC);
        Integer numC = cVar != null ? cVar.c() : null;
        List listG = fVar.g(numC);
        if (numC != null && !listG.isEmpty()) {
            listG = u.u0(u.e(j1.c.b((j1.c) u.b0(listG), null, numC, 1, null)), u.X(listG, 1));
        }
        return u.u0(listC, listG);
    }

    private static final int h(m4 m4Var) {
        int iZ = m4Var.Z();
        int iA0 = m4Var.a0();
        while (iA0 >= 0 && !m4Var.p0(iA0)) {
            iA0 = m4Var.C0(iA0);
        }
        int iH0 = iA0 + 1;
        int iA1 = 0;
        while (iH0 < iZ) {
            if (m4Var.k0(iZ, iH0)) {
                if (m4Var.p0(iH0)) {
                    iA1 = 0;
                }
                iH0++;
            } else {
                iA1 += m4Var.p0(iH0) ? 1 : m4Var.A0(iH0);
                iH0 += m4Var.h0(iH0);
            }
        }
        return iA1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(m4 m4Var, x0.b bVar, x0.e eVar) {
        int iC = m4Var.C(bVar);
        if (!(m4Var.Z() < iC)) {
            y.t("Check failed");
        }
        j(m4Var, eVar, iC);
        int iH = h(m4Var);
        while (m4Var.Z() < iC) {
            if (m4Var.j0(iC)) {
                if (m4Var.o0()) {
                    eVar.d(m4Var.y0(m4Var.Z()));
                    iH = 0;
                }
                m4Var.d1();
            } else {
                iH += m4Var.T0();
            }
        }
        if (!(m4Var.Z() == iC)) {
            y.t("Check failed");
        }
        return iH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void j(m4 m4Var, x0.e eVar, int i10) {
        while (!m4Var.l0(i10)) {
            m4Var.U0();
            if (m4Var.p0(m4Var.a0())) {
                eVar.i();
            }
            m4Var.R();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f k(f fVar, m4 m4Var) {
        return new a(fVar, m4Var);
    }
}

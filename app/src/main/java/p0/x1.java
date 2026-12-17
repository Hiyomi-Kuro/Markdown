package p0;
import p.r;

import java.util.ArrayList;
import java.util.List;
import x0.g4;
import x0.r5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class x1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements h2.d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f15756a = new a();

        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 e(List list, androidx.compose.ui.layout.s.a aVar) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.layout.s.a.K(aVar, (androidx.compose.ui.layout.s) list.get(i10), 0, 0, 0.0f, 4, null);
            }
            return y8.n0.f23721a;
        }

        @Override // h2.d0
        public /* synthetic */ int b(h2.m mVar, List list, int i10) {
            return h2.c0.d(this, mVar, list, i10);
        }

        @Override // h2.d0
        public final h2.e0 c(androidx.compose.ui.layout.l lVar, List list, long j10) {
            final ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            int iMax = 0;
            int iMax2 = 0;
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.layout.s sVarT = ((h2.b0) list.get(i10)).T(j10);
                iMax = Math.max(iMax, sVarT.E0());
                iMax2 = Math.max(iMax2, sVarT.w0());
                arrayList.add(sVarT);
            }
            return h2.f0.b(lVar, iMax, iMax2, null, new l9.l() { // from class: p0.w1
                @Override // l9.l
                public final Object m(Object obj) {
                    return x1.a.e(arrayList, (androidx.compose.ui.layout.s.a) obj);
                }
            }, 4, null);
        }

        @Override // h2.d0
        public /* synthetic */ int d(h2.m mVar, List list, int i10) {
            return h2.c0.c(this, mVar, list, i10);
        }

        @Override // h2.d0
        public /* synthetic */ int h(h2.m mVar, List list, int i10) {
            return h2.c0.a(this, mVar, list, i10);
        }

        @Override // h2.d0
        public /* synthetic */ int i(h2.m mVar, List list, int i10) {
            return h2.c0.b(this, mVar, list, i10);
        }
    }

    public static final void b(final k1.n nVar, final l9.p pVar, x0.o oVar, final int i10, final int i11) {
        int i12;
        x0.o oVarP = oVar.p(-1854833411);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (oVarP.U(nVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= oVarP.l(pVar) ? 32 : 16;
        }
        k1.n resolved = nVar;
        if (oVarP.C((i12 & 19) != 18, i12 & 1)) {
            if (i13 != 0) {
                resolved = k1.n.f13140a;
            }
            if (x0.y.L()) {
                x0.y.U(-1854833411, i12, -1, "androidx.compose.foundation.text.selection.SimpleLayout (SimpleLayout.kt:30)");
            }
            Object objG = oVarP.g();
            if (objG == x0.o.f22761a.a()) {
                objG = a.f15756a;
                oVarP.L(objG);
            }
            h2.d0 d0Var = (h2.d0) objG;
            int i14 = ((i12 >> 3) & 14) | 384 | ((i12 << 3) & 112);
            int iA = r.a(x0.i.b(oVarP, 0));
            x0.k0 k0VarG = oVarP.G();
            k1.n nVarE = k1.k.e(oVarP, resolved);
            j2.g.a aVar = j2.g.f12423f;
            l9.a aVarA = aVar.a();
            int i15 = ((i14 << 6) & 896) | 6;
            if (!c.j0.a(oVarP.u())) {
                x0.i.d();
            }
            oVarP.s();
            if (oVarP.m()) {
                oVarP.f(aVarA);
            } else {
                oVarP.I();
            }
            x0.o oVarA = r5.a(oVarP);
            r5.b(oVarA, d0Var, aVar.c());
            r5.b(oVarA, k0VarG, aVar.e());
            l9.p pVarB = aVar.b();
            if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                oVarA.L(Integer.valueOf(iA));
                oVarA.r(Integer.valueOf(iA), pVarB);
            }
            r5.b(oVarA, nVarE, aVar.d());
            pVar.u(oVarP, Integer.valueOf((i15 >> 6) & 14));
            oVarP.R();
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        final k1.n captured = resolved;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: p0.v1
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return x1.c(captured, pVar, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 c(k1.n nVar, l9.p pVar, int i10, int i11, x0.o oVar, int i12) {
        b(nVar, pVar, oVar, x0.l3.a(i10 | 1), i11);
        return y8.n0.f23721a;
    }
}

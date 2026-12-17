package d0;

import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p3 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ t2.__NativeAlias_x2_2a5bd0 f8823p;

        a(t2.__NativeAlias_x2_2a5bd0 x2Var) {
            this.f8823p = x2Var;
        }

        private static final Object g(n5 n5Var) {
            return n5Var.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final h2.e0 h(m3 m3Var, androidx.compose.ui.layout.l lVar, h2.b0 b0Var, f3.b bVar) {
            long jB = m3Var.b();
            final androidx.compose.ui.layout.s sVarT = b0Var.T(f3.b.d(bVar.q(), s9.g.l((int) (jB >> 32), f3.b.n(bVar.q()), f3.b.l(bVar.q())), 0, s9.g.l((int) (jB & 4294967295L), f3.b.m(bVar.q()), f3.b.k(bVar.q())), 0, 10, null));
            return h2.f0.b(lVar, sVarT.E0(), sVarT.w0(), null, new l9.l() { // from class: d0.o3
                @Override // l9.l
                public final Object m(Object obj) {
                    return p3.a.i(sVarT, (androidx.compose.ui.layout.s.a) obj);
                }
            }, 4, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 i(androidx.compose.ui.layout.s sVar, androidx.compose.ui.layout.s.a aVar) {
            androidx.compose.ui.layout.s.a.P(aVar, sVar, 0, 0, 0.0f, 4, null);
            return y8.n0.f23721a;
        }

        public final k1.n f(k1.n nVar, x0.o oVar, int i10) {
            oVar.V(1582736677);
            if (x0.y.L()) {
                x0.y.U(1582736677, i10, -1, "androidx.compose.foundation.text.textFieldMinSize.<anonymous> (TextFieldSize.kt:37)");
            }
            f3.e eVar = (f3.e) oVar.A(androidx.compose.ui.platform.c2.e());
            x2.h.b bVar = (x2.h.b) oVar.A(androidx.compose.ui.platform.c2.g());
            f3.v vVar = (f3.v) oVar.A(androidx.compose.ui.platform.c2.j());
            boolean zU = oVar.U(this.f8823p) | oVar.i(vVar.ordinal());
            t2.__NativeAlias_x2_2a5bd0 x2Var = this.f8823p;
            Object objG = oVar.g();
            if (zU || objG == x0.o.f22761a.a()) {
                objG = t2.y2.d(x2Var, vVar);
                oVar.L(objG);
            }
            t2.__NativeAlias_x2_2a5bd0 x2Var2 = (t2.__NativeAlias_x2_2a5bd0) objG;
            boolean zU2 = oVar.U(bVar) | oVar.U(x2Var2);
            Object objG2 = oVar.g();
            if (zU2 || objG2 == x0.o.f22761a.a()) {
                x2.h hVarJ = x2Var2.j();
                x2.s sVarO = x2Var2.o();
                if (sVarO == null) {
                    sVarO = x2.s.f23076q.c();
                }
                x2.q qVarM = x2Var2.m();
                int i11 = qVarM != null ? qVarM.i() : x2.q.f23066b.b();
                x2.r rVarN = x2Var2.n();
                objG2 = bVar.a(hVarJ, sVarO, i11, rVarN != null ? rVarN.k() : x2.r.f23070b.a());
                oVar.L(objG2);
            }
            n5 n5Var = (n5) objG2;
            t2.__NativeAlias_x2_2a5bd0 x2Var3 = this.f8823p;
            Object objG3 = oVar.g();
            x0.o.a aVar = x0.o.f22761a;
            if (objG3 == aVar.a()) {
                objG3 = new m3(vVar, eVar, bVar, x2Var3, g(n5Var));
                oVar.L(objG3);
            }
            final m3 m3Var = (m3) objG3;
            m3Var.c(vVar, eVar, bVar, x2Var2, g(n5Var));
            k1.n.a aVar2 = k1.n.f13140a;
            boolean zL = oVar.l(m3Var);
            Object objG4 = oVar.g();
            if (zL || objG4 == aVar.a()) {
                objG4 = new l9.q() { // from class: d0.n3
                    @Override // l9.q
                    public final Object l(Object obj, Object obj2, Object obj3) {
                        return p3.a.h(m3Var, (androidx.compose.ui.layout.l) obj, (h2.b0) obj2, (f3.b) obj3);
                    }
                };
                oVar.L(objG4);
            }
            k1.n nVarA = androidx.compose.ui.layout.i.a(aVar2, (l9.q) objG4);
            if (x0.y.L()) {
                x0.y.T();
            }
            oVar.K();
            return nVarA;
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return f((k1.n) obj, (x0.o) obj2, ((Number) obj3).intValue());
        }
    }

    public static final k1.n a(k1.n nVar, t2.__NativeAlias_x2_2a5bd0 x2Var) {
        return k1.k.c(nVar, null, new a(x2Var), 1, null);
    }
}

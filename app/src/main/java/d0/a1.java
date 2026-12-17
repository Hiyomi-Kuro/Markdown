package d0;

import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f8517q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ int f8518r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ t2.__NativeAlias_x2_2a5bd0 f8519s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10, int i11, t2.__NativeAlias_x2_2a5bd0 x2Var) {
            super(1);
            this.f8517q = i10;
            this.f8518r = i11;
            this.f8519s = x2Var;
        }

        public final void a(androidx.compose.ui.platform.y2 y2Var) {
            throw null;
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            androidx.appcompat.app.g0.a(obj);
            a(null);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ int f8520p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int f8521q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ t2.__NativeAlias_x2_2a5bd0 f8522r;

        b(int i10, int i11, t2.__NativeAlias_x2_2a5bd0 x2Var) {
            this.f8520p = i10;
            this.f8521q = i11;
            this.f8522r = x2Var;
        }

        private static final Object c(n5 n5Var) {
            return n5Var.getValue();
        }

        public final k1.n a(k1.n nVar, x0.o oVar, int i10) {
            oVar.V(408240218);
            if (x0.y.L()) {
                x0.y.U(408240218, i10, -1, "androidx.compose.foundation.text.heightInLines.<anonymous> (HeightInLinesModifier.kt:62)");
            }
            a1.b(this.f8520p, this.f8521q);
            if (this.f8520p == 1 && this.f8521q == Integer.MAX_VALUE) {
                k1.n.a aVar = k1.n.f13140a;
                if (x0.y.L()) {
                    x0.y.T();
                }
                oVar.K();
                return aVar;
            }
            f3.e eVar = (f3.e) oVar.A(androidx.compose.ui.platform.c2.e());
            x2.h.b bVar = (x2.h.b) oVar.A(androidx.compose.ui.platform.c2.g());
            f3.v vVar = (f3.v) oVar.A(androidx.compose.ui.platform.c2.j());
            boolean zU = oVar.U(this.f8522r) | oVar.i(vVar.ordinal());
            t2.__NativeAlias_x2_2a5bd0 x2Var = this.f8522r;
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
            boolean zU3 = oVar.U(c(n5Var)) | oVar.U(eVar) | oVar.U(bVar) | oVar.U(this.f8522r) | oVar.i(vVar.ordinal());
            Object objG3 = oVar.g();
            if (zU3 || objG3 == x0.o.f22761a.a()) {
                objG3 = Integer.valueOf((int) (l2.a(x2Var2, eVar, bVar, l2.d(), 1) & 4294967295L));
                oVar.L(objG3);
            }
            int iIntValue = ((Number) objG3).intValue();
            boolean zI = oVar.i(vVar.ordinal()) | oVar.U(eVar) | oVar.U(bVar) | oVar.U(this.f8522r) | oVar.U(c(n5Var));
            Object objG4 = oVar.g();
            if (zI || objG4 == x0.o.f22761a.a()) {
                objG4 = Integer.valueOf((int) (l2.a(x2Var2, eVar, bVar, l2.d() + '\n' + l2.d(), 2) & 4294967295L));
                oVar.L(objG4);
            }
            int iIntValue2 = ((Number) objG4).intValue() - iIntValue;
            int i12 = this.f8520p;
            Integer numValueOf = i12 == 1 ? null : Integer.valueOf(((i12 - 1) * iIntValue2) + iIntValue);
            int i13 = this.f8521q;
            Integer numValueOf2 = i13 != Integer.MAX_VALUE ? Integer.valueOf(iIntValue + (iIntValue2 * (i13 - 1))) : null;
            k1.n nVarG = androidx.compose.foundation.layout.l.g(k1.n.f13140a, numValueOf != null ? eVar.A0(numValueOf.intValue()) : f3.i.f9992q.c(), numValueOf2 != null ? eVar.A0(numValueOf2.intValue()) : f3.i.f9992q.c());
            if (x0.y.L()) {
                x0.y.T();
            }
            oVar.K();
            return nVarG;
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return a((k1.n) obj, (x0.o) obj2, ((Number) obj3).intValue());
        }
    }

    public static final k1.n a(k1.n nVar, t2.__NativeAlias_x2_2a5bd0 x2Var, int i10, int i11) {
        return k1.k.b(nVar, androidx.compose.ui.platform.__NativeProbePlatformX2.b() ? new a(i10, i11, x2Var) : androidx.compose.ui.platform.__NativeProbePlatformX2.a(), new b(i10, i11, x2Var));
    }

    public static final void b(int i10, int i11) {
        if (!(i10 > 0 && i11 > 0)) {
            migration.probe.alias.__NativeAliasRootY.a("both minLines " + i10 + " and maxLines " + i11 + " must be greater than zero");
        }
        if (i10 <= i11) {
            return;
        }
        migration.probe.alias.__NativeAliasRootY.a("minLines " + i10 + " must be less than or equal to maxLines " + i11);
    }
}

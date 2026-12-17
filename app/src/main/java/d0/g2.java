package d0;

import androidx.compose.ui.platform.c5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g2 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ r1.d1 f8665p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_p1_98c4c2 f8666q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ y2.w0 f8667r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ y2.m0 f8668s;

        /* JADX INFO: renamed from: d0.g2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0138a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f8669t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ n0.f0 f8670u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0138a(n0.f0 f0Var, c9.e eVar) {
                super(2, eVar);
                this.f8670u = f0Var;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(oc.j0 j0Var, c9.e eVar) {
                return ((C0138a) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override
            public Object u(Object codexArg1, Object codexArg2) {
                return u((oc.j0) codexArg1, (c9.e) codexArg2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new C0138a(this.f8670u, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f8669t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    n0.f0 f0Var = this.f8670u;
                    this.f8669t = 1;
                    if (f0Var.f(this) == objF) {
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

        a(r1.d1 d1Var, __NativeAlias_p1_98c4c2 p1Var, y2.w0 w0Var, y2.m0 m0Var) {
            this.f8665p = d1Var;
            this.f8666q = p1Var;
            this.f8667r = w0Var;
            this.f8668s = m0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 f(n0.f0 f0Var, y2.m0 m0Var, y2.w0 w0Var, __NativeAlias_p1_98c4c2 p1Var, r1.d1 d1Var, t1.c cVar) {
            q1.g gVar;
            t2.s2 s2VarF;
            cVar.u1();
            float fD = f0Var.d();
            if (fD != 0.0f) {
                int iB = m0Var.b(t2.v2.n(w0Var.k()));
                r3 r3VarN = p1Var.n();
                if (r3VarN == null || (s2VarF = r3VarN.f()) == null || (gVar = s2VarF.e(iB)) == null) {
                    gVar = new q1.g(0.0f, 0.0f, 0.0f, 0.0f);
                }
                float fD2 = s9.g.d((float) Math.floor(cVar.R0(__NativeAlias_h2_98c4c2.a())), 1.0f);
                float f10 = fD2 / 2;
                float fD3 = s9.g.d(s9.g.g(gVar.h() + f10, Float.intBitsToFloat((int) (cVar.c() >> 32)) - f10), f10);
                float fFloor = ((int) fD2) % 2 == 1 ? ((float) Math.floor(fD3)) + 0.5f : (float) Math.rint(fD3);
                t1.f.h(cVar, d1Var, q1.e.e((((long) Float.floatToRawIntBits(gVar.k())) & 4294967295L) | (((long) Float.floatToRawIntBits(fFloor)) << 32)), q1.e.e((((long) Float.floatToRawIntBits(gVar.e())) & 4294967295L) | (((long) Float.floatToRawIntBits(fFloor)) << 32)), fD2, 0, null, fD, null, 0, 432, null);
            }
            return y8.n0.f23721a;
        }

        public final k1.n c(k1.n nVar, x0.o oVar, int i10) {
            k1.n nVarD;
            oVar.V(-84507373);
            if (x0.y.L()) {
                x0.y.U(-84507373, i10, -1, "androidx.compose.foundation.text.cursor.<anonymous> (TextFieldCursor.kt:46)");
            }
            boolean zBooleanValue = ((Boolean) oVar.A(androidx.compose.ui.platform.c2.d())).booleanValue();
            boolean zC = oVar.c(zBooleanValue);
            Object objG = oVar.g();
            if (zC || objG == x0.o.f22761a.a()) {
                objG = new n0.f0(zBooleanValue);
                oVar.L(objG);
            }
            final n0.f0 f0Var = (n0.f0) objG;
            r1.d1 d1Var = this.f8665p;
            boolean z10 = ((d1Var instanceof r1.w3) && ((r1.w3) d1Var).b() == 16) ? false : true;
            if (((c5) oVar.A(androidx.compose.ui.platform.c2.q())).a() && this.f8666q.h() && t2.v2.h(this.f8667r.k()) && z10) {
                oVar.V(-707487962);
                t2.e eVarI = this.f8667r.i();
                t2.v2 v2VarB = t2.v2.b(this.f8667r.k());
                boolean zL = oVar.l(f0Var);
                Object objG2 = oVar.g();
                if (zL || objG2 == x0.o.f22761a.a()) {
                    objG2 = new C0138a(f0Var, null);
                    oVar.L(objG2);
                }
                x0.b1.c(eVarI, v2VarB, (l9.p) objG2, oVar, 0);
                boolean zL2 = oVar.l(f0Var) | oVar.l(this.f8668s) | oVar.U(this.f8667r) | oVar.l(this.f8666q) | oVar.U(this.f8665p);
                final y2.m0 m0Var = this.f8668s;
                final y2.w0 w0Var = this.f8667r;
                final __NativeAlias_p1_98c4c2 p1Var = this.f8666q;
                final r1.d1 d1Var2 = this.f8665p;
                Object objG3 = oVar.g();
                if (zL2 || objG3 == x0.o.f22761a.a()) {
                    Object obj = new l9.l() { // from class: d0.f2
                        @Override // l9.l
                        public final Object m(Object obj2) {
                            return g2.a.f(f0Var, m0Var, w0Var, p1Var, d1Var2, (t1.c) obj2);
                        }
                    };
                    oVar.L(obj);
                    objG3 = obj;
                }
                nVarD = androidx.compose.ui.draw.b.d(nVar, (l9.l) objG3);
                oVar.K();
            } else {
                oVar.V(-705473241);
                oVar.K();
                nVarD = k1.n.f13140a;
            }
            if (x0.y.L()) {
                x0.y.T();
            }
            oVar.K();
            return nVarD;
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return c((k1.n) obj, (x0.o) obj2, ((Number) obj3).intValue());
        }
    }

    public static final k1.n a(k1.n nVar, __NativeAlias_p1_98c4c2 p1Var, y2.w0 w0Var, y2.m0 m0Var, r1.d1 d1Var, boolean z10) {
        return z10 ? k1.k.c(nVar, null, new a(d1Var, p1Var, w0Var, m0Var), 1, null) : nVar;
    }
}

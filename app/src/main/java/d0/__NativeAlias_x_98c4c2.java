package d0;

import android.content.res.Resources;
import kotlin.jvm.internal.IntCompanionObject;
import x0.g4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_x_98c4c2 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f8985t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f8986u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ x0.g2 f8987v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ p0.n2 f8988w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(x0.g2 g2Var, p0.n2 n2Var, c9.e eVar) {
            super(2, eVar);
            this.f8987v = g2Var;
            this.f8988w = n2Var;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new a(this.f8987v, this.f8988w, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            x0.g2 g2Var;
            Object objF = d9.b.f();
            int i10 = this.f8986u;
            if (i10 == 0) {
                y8.y.b(obj);
                x0.g2 g2Var2 = this.f8987v;
                p0.n2 n2Var = this.f8988w;
                this.f8985t = g2Var2;
                this.f8986u = 1;
                Object objH = __NativeAlias_x_98c4c2.h(n2Var, this);
                if (objH == objF) {
                    return objF;
                }
                g2Var = g2Var2;
                obj = objH;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                g2Var = (x0.g2) this.f8985t;
                y8.y.b(obj);
            }
            g2Var.setValue(obj);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f8989s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f8990t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f8991u;

        b(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f8990t = obj;
            this.f8991u |= IntCompanionObject.MIN_VALUE;
            return __NativeAlias_x_98c4c2.h(null, this);
        }
    }

    public static final void d(final p0.n2 n2Var, l9.p pVar, x0.o oVar, final int i10) {
        int i11;
        final l9.p pVar2;
        x0.o oVarP = oVar.p(2080741862);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.l(n2Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.l(pVar) ? 32 : 16;
        }
        if (oVarP.C((i11 & 19) != 18, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(2080741862, i11, -1, "androidx.compose.foundation.text.ContextMenuArea (ContextMenu.android.kt:52)");
            }
            if (u.c0.f19718d) {
                oVarP.V(-1881943916);
                i0.j0.i(n2Var.N(), pVar, oVarP, i11 & 112, 0);
                oVarP.K();
                pVar2 = pVar;
            } else {
                oVarP.V(-1881814801);
                Object objG = oVarP.g();
                x0.o.a aVar = x0.o.f22761a;
                if (objG == aVar.a()) {
                    objG = new v.q(null, 1, null);
                    oVarP.L(objG);
                }
                final v.q qVar = (v.q) objG;
                Object objG2 = oVarP.g();
                if (objG2 == aVar.a()) {
                    objG2 = x0.b1.g(c9.j.f7120p, oVarP);
                    oVarP.L(objG2);
                }
                final oc.j0 j0Var = (oc.j0) objG2;
                Object objG3 = oVarP.g();
                if (objG3 == aVar.a()) {
                    objG3 = x0.a5.f(w1.b(w1.f8982b.a()), x0.a5.n());
                    oVarP.L(objG3);
                }
                final x0.g2 g2Var = (x0.g2) objG3;
                Object objG4 = oVarP.g();
                if (objG4 == aVar.a()) {
                    objG4 = new l9.a() { // from class: d0.u
                        @Override // l9.a
                        public final Object b() {
                            return __NativeAlias_x_98c4c2.e(qVar);
                        }
                    };
                    oVarP.L(objG4);
                }
                l9.a aVar2 = (l9.a) objG4;
                l9.l lVarY = p0.i3.y(n2Var, qVar, g2Var);
                boolean zT = n2Var.T();
                boolean zL = oVarP.l(j0Var) | oVarP.l(n2Var);
                Object objG5 = oVarP.g();
                if (zL || objG5 == aVar.a()) {
                    objG5 = new l9.a() { // from class: d0.v
                        @Override // l9.a
                        public final Object b() {
                            return __NativeAlias_x_98c4c2.f(j0Var, g2Var, n2Var);
                        }
                    };
                    oVarP.L(objG5);
                }
                pVar2 = pVar;
                v.g.i(qVar, aVar2, lVarY, null, zT, (l9.a) objG5, pVar2, oVarP, ((i11 << 15) & 3670016) | 54, 8);
                oVarP.K();
            }
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            pVar2 = pVar;
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: d0.w
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return __NativeAlias_x_98c4c2.g(n2Var, pVar2, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 e(v.q qVar) {
        v.r.a(qVar);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 f(oc.j0 j0Var, x0.g2 g2Var, p0.n2 n2Var) {
        oc.k.d(j0Var, null, oc.l0.UNDISPATCHED, new a(g2Var, n2Var, null), 1, null);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 g(p0.n2 n2Var, l9.p pVar, int i10, x0.o oVar, int i11) {
        d(n2Var, pVar, oVar, x0.l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object h(p0.n2 n2Var, c9.e eVar) {
        b bVar;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f8991u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                bVar.f8991u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.f8990t;
        Object objF = d9.b.f();
        int i11 = bVar.f8991u;
        if (i11 == 0) {
            y8.y.b(obj);
            bVar.f8989s = n2Var;
            bVar.f8991u = 1;
            if (n2Var.S0(bVar) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n2Var = (p0.n2) bVar.f8989s;
            y8.y.b(obj);
        }
        return w1.b(w1.d(n2Var.v(), n2Var.x(), n2Var.w(), n2Var.y(), n2Var.u()));
    }

    public static final void i(f0.a aVar, Resources resources, __NativeAlias_b2_98c4c2 b2Var, boolean z10, l9.l lVar) {
        if (z10) {
            f0.c.a(aVar, b2Var.g(), b2Var.i(resources), b2Var.f(), lVar);
        }
    }
}

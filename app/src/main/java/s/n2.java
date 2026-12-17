package s;

import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import s.f2.c;
import x0.g4;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l9.l f17782a = new l9.l() { // from class: s.h2
        @Override // l9.l
        public final Object m(Object obj) {
            androidx.appcompat.app.g0.a(obj);
            return n2.i(null);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final y8.o f17783b = y8.p.b(y8.s.NONE, new l9.a() { // from class: s.i2
        @Override // l9.a
        public final Object b() {
            return n2.g();
        }
    });

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements x0.__NativeAlias_x0_2c7c1a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f2 f17784a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f2.c f17785b;

        public a(f2 f2Var, f2.c cVar) {
            this.f17784a = f2Var;
            this.f17785b = cVar;
        }


        public void a() {
            this.f17784a.C(this.f17785b);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements x0.__NativeAlias_x0_2c7c1a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ f2 f17786a;

        public b(f2 f2Var) {
            this.f17786a = f2Var;
        }


        public void a() {
            this.f17786a.x();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h1.h0 g() {
        h1.h0 h0Var = new h1.h0(new l9.l() { // from class: s.l2
            @Override // l9.l
            public final Object m(Object obj) {
                return n2.h((l9.a) obj);
            }
        });
        h0Var.p();
        return h0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 h(l9.a aVar) {
        aVar.b();
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 i(i1 i1Var) {
        throw null;
    }

    private static final void j(final f2 f2Var, final f2.c cVar, final Object obj, final Object obj2, final i0 i0Var, x0.o oVar, final int i10) {
        int i11;
        x0.o oVarP = oVar.p(867041821);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.U(f2Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.U(cVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= ((i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? oVarP.U(obj) : oVarP.l(obj)) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if ((i10 & 3072) == 0) {
            i11 |= ((i10 & 4096) == 0 ? oVarP.U(obj2) : oVarP.l(obj2)) ? 2048 : Spliterator.IMMUTABLE;
        }
        if ((i10 & 24576) == 0) {
            i11 |= ((32768 & i10) == 0 ? oVarP.U(i0Var) : oVarP.l(i0Var)) ? Spliterator.SUBSIZED : ConstantsKt.DEFAULT_BUFFER_SIZE;
        }
        if (oVarP.C((i11 & 9363) != 9362, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(867041821, i11, -1, "androidx.compose.animation.core.UpdateInitialAndTargetValues (Transition.kt:1907)");
            }
            if (f2Var.v()) {
                cVar.E(obj, obj2, i0Var);
            } else {
                cVar.F(obj2, i0Var);
            }
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: s.m2
                @Override // l9.p
                public final Object u(Object obj3, Object obj4) {
                    return n2.k(f2Var, cVar, obj, obj2, i0Var, i10, (x0.o) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 k(f2 f2Var, f2.c cVar, Object obj, Object obj2, i0 i0Var, int i10, x0.o oVar, int i11) {
        j(f2Var, cVar, obj, obj2, i0Var, oVar, x0.l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    public static final n5 l(final f2 f2Var, Object obj, Object obj2, i0 i0Var, q2 q2Var, String str, x0.o oVar, int i10) {
        h1.l lVar;
        if (x0.y.L()) {
            x0.y.U(-304821198, i10, -1, "androidx.compose.animation.core.createTransitionAnimation (Transition.kt:1869)");
        }
        int i11 = i10 & 14;
        int i12 = i11 ^ 6;
        boolean z10 = (i12 > 4 && oVar.U(f2Var)) || (i10 & 6) == 4;
        Object objG = oVar.g();
        if (z10 || objG == x0.o.f22761a.a()) {
            h1.l.a aVar = h1.l.f11412e;
            h1.l lVarD = aVar.d();
            l9.l lVarG = lVarD != null ? lVarD.g() : null;
            h1.l lVarE = aVar.e(lVarD);
            lVar = lVarE;
            Object cVar;
            try {
                cVar = f2Var.new c(obj, o.g(q2Var, obj2), q2Var, str);
            } finally {
                aVar.l(lVarD, lVar, lVarG);
            }
            oVar.L(cVar);
            objG = cVar;
        }
        final f2.c cVar2 = (f2.c) objG;
        int i13 = (i10 >> 3) & 8;
        int i14 = i10 << 3;
        j(f2Var, cVar2, obj, obj2, i0Var, oVar, (i13 << 9) | (i13 << 6) | i11 | (i14 & 896) | (i14 & 7168) | (57344 & i14));
        boolean zU = oVar.U(cVar2) | ((i12 > 4 && oVar.U(f2Var)) || (i10 & 6) == 4);
        Object objG2 = oVar.g();
        if (zU || objG2 == x0.o.f22761a.a()) {
            objG2 = new l9.l() { // from class: s.j2
                @Override // l9.l
                public final Object m(Object obj3) {
                    return n2.m(f2Var, cVar2, (x0.__NativeAlias_y0_2c7c1a) obj3);
                }
            };
            oVar.L(objG2);
        }
        x0.b1.b(cVar2, (l9.l) objG2, oVar, 0);
        if (x0.y.L()) {
            x0.y.T();
        }
        return cVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0.__NativeAlias_x0_2c7c1a m(f2 f2Var, f2.c cVar, x0.__NativeAlias_y0_2c7c1a y0Var) {
        f2Var.f(cVar);
        return new a(f2Var, cVar);
    }

    public static final f2 n(Object obj, String str, x0.o oVar, int i10, int i11) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        if (x0.y.L()) {
            x0.y.U(2029166765, i10, -1, "androidx.compose.animation.core.updateTransition (Transition.kt:87)");
        }
        Object objG = oVar.g();
        x0.o.a aVar = x0.o.f22761a;
        if (objG == aVar.a()) {
            objG = new f2(obj, str);
            oVar.L(objG);
        }
        final f2 f2Var = (f2) objG;
        f2Var.g(obj, oVar, (i10 & 8) | 48 | (i10 & 14));
        Object objG2 = oVar.g();
        if (objG2 == aVar.a()) {
            objG2 = new l9.l() { // from class: s.k2
                @Override // l9.l
                public final Object m(Object obj2) {
                    return n2.o(f2Var, (x0.__NativeAlias_y0_2c7c1a) obj2);
                }
            };
            oVar.L(objG2);
        }
        x0.b1.b(f2Var, (l9.l) objG2, oVar, 54);
        if (x0.y.L()) {
            x0.y.T();
        }
        return f2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0.__NativeAlias_x0_2c7c1a o(f2 f2Var, x0.__NativeAlias_y0_2c7c1a y0Var) {
        return new b(f2Var);
    }
}

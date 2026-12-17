package t0;

import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import x0.g4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_x0_f503cc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x0.g3 f19050a = x0.j0.j(new l9.a() { // from class: t0.u0
        @Override // l9.a
        public final Object b() {
            return Boolean.valueOf(__NativeAlias_x0_f503cc.e());
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final x0.g3 f19051b = x0.j0.j(new l9.a() { // from class: t0.v0
        @Override // l9.a
        public final Object b() {
            return __NativeAlias_x0_f503cc.j();
        }
    });

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ t3 f19052p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.p f19053q;

        a(t3 t3Var, l9.p pVar) {
            this.f19052p = t3Var;
            this.f19053q = pVar;
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(-1750539308, i10, -1, "androidx.compose.material3.MaterialTheme.<anonymous> (MaterialTheme.kt:106)");
            }
            k3.e(this.f19052p.a(), this.f19053q, oVar, 0);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e() {
        return false;
    }

    public static final void f(m mVar, a1 a1Var, l2 l2Var, t3 t3Var, final l9.p pVar, x0.o oVar, final int i10, final int i11) {
        m mVarA;
        int i12;
        a1 a1VarC;
        l2 l2VarD;
        t3 t3VarE;
        int i13;
        int i14;
        x0.o oVarP = oVar.p(904511636);
        if ((i10 & 6) == 0) {
            if ((i11 & 1) == 0) {
                mVarA = mVar;
                int i15 = oVarP.U(mVarA) ? 4 : 2;
                i12 = i15 | i10;
            } else {
                mVarA = mVar;
            }
            i12 = i10;
        } else {
            mVarA = mVar;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                a1VarC = a1Var;
                int i16 = oVarP.U(a1VarC) ? 32 : 16;
                i12 |= i16;
            } else {
                a1VarC = a1Var;
            }
        } else {
            a1VarC = a1Var;
        }
        if ((i10 & 384) == 0) {
            if ((i11 & 4) == 0) {
                l2VarD = l2Var;
                i14 = oVarP.U(l2VarD) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
                i12 |= i14;
            } else {
                l2VarD = l2Var;
                i12 |= Uuid.SIZE_BITS;
            }
        } else {
            l2VarD = l2Var;
        }
        if ((i10 & 3072) == 0) {
            if ((i11 & 8) == 0) {
                t3VarE = t3Var;
                i13 = oVarP.U(t3VarE) ? 2048 : 1024;
                i12 |= i13;
            } else {
                t3VarE = t3Var;
                i12 |= 1024;
            }
        } else {
            t3VarE = t3Var;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= oVarP.l(pVar) ? Spliterator.SUBSIZED : ConstantsKt.DEFAULT_BUFFER_SIZE;
        }
        if (oVarP.C((i12 & 9363) != 9362, i12 & 1)) {
            oVarP.o();
            if ((i10 & 1) == 0 || oVarP.H()) {
                if ((i11 & 1) != 0) {
                    mVarA = __NativeAlias_s0_f503cc.f18934a.a(oVarP, 6);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    a1VarC = __NativeAlias_s0_f503cc.f18934a.c(oVarP, 6);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    l2VarD = __NativeAlias_s0_f503cc.f18934a.d(oVarP, 6);
                    i12 &= -897;
                }
                if ((i11 & 8) != 0) {
                    t3VarE = __NativeAlias_s0_f503cc.f18934a.e(oVarP, 6);
                    i12 &= -7169;
                }
            } else {
                oVarP.z();
                if ((i11 & 1) != 0) {
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
                if ((i11 & 8) != 0) {
                    i12 &= -7169;
                }
            }
            oVarP.T();
            if (x0.y.L()) {
                x0.y.U(904511636, i12, -1, "androidx.compose.material3.MaterialTheme (MaterialTheme.kt:95)");
            }
            x0.j0.d(new x0.h3[]{p.k().d(mVarA), f19051b.d(a1VarC), androidx.compose.foundation.g.c().d(a2.e(false, 0.0f, 0L, 7, null)), n2.f().d(l2VarD), p0.q3.c().d(l(mVarA, oVarP, i12 & 14)), v3.d().d(t3VarE)}, f1.g.e(-1750539308, true, new a(t3VarE, pVar), oVarP, 54), oVarP, x0.h3.f22623i | 48);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        final l2 l2Var2 = l2VarD;
        final t3 t3Var2 = t3VarE;
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            final m mVar2 = mVarA;
            final a1 a1Var2 = a1VarC;
            g4VarW.a(new l9.p() { // from class: t0.w0
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return __NativeAlias_x0_f503cc.i(mVar2, a1Var2, l2Var2, t3Var2, pVar, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void g(m mVar, l2 l2Var, t3 t3Var, l9.p pVar, x0.o oVar, final int i10, final int i11) {
        int i12;
        final l9.p pVar2;
        final t3 t3Var2;
        final l2 l2Var2;
        final m mVar2;
        x0.o oVarP = oVar.p(-449719819);
        if ((i10 & 6) == 0) {
            i12 = (((i11 & 1) == 0 && oVarP.U(mVar)) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= ((i11 & 2) == 0 && oVarP.U(l2Var)) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= ((i11 & 4) == 0 && oVarP.U(t3Var)) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= oVarP.l(pVar) ? 2048 : Spliterator.IMMUTABLE;
        }
        if (oVarP.C((i12 & 1171) != 1170, i12 & 1)) {
            oVarP.o();
            if ((i10 & 1) == 0 || oVarP.H()) {
                if ((i11 & 1) != 0) {
                    mVar = __NativeAlias_s0_f503cc.f18934a.a(oVarP, 6);
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    l2Var = __NativeAlias_s0_f503cc.f18934a.d(oVarP, 6);
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    t3Var = __NativeAlias_s0_f503cc.f18934a.e(oVarP, 6);
                    i12 &= -897;
                }
            } else {
                oVarP.z();
                if ((i11 & 1) != 0) {
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            }
            m mVar3 = mVar;
            l2 l2Var3 = l2Var;
            t3 t3Var3 = t3Var;
            oVarP.T();
            if (x0.y.L()) {
                x0.y.U(-449719819, i12, -1, "androidx.compose.material3.MaterialTheme (MaterialTheme.kt:59)");
            }
            int i13 = i12 << 3;
            f(mVar3, __NativeAlias_s0_f503cc.f18934a.c(oVarP, 6), l2Var3, t3Var3, pVar, oVarP, (i12 & 14) | (i13 & 896) | (i13 & 7168) | (i13 & 57344), 0);
            pVar2 = pVar;
            if (x0.y.L()) {
                x0.y.T();
            }
            mVar2 = mVar3;
            l2Var2 = l2Var3;
            t3Var2 = t3Var3;
        } else {
            pVar2 = pVar;
            oVarP.z();
            t3Var2 = t3Var;
            l2Var2 = l2Var;
            mVar2 = mVar;
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: t0.t0
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return __NativeAlias_x0_f503cc.h(mVar2, l2Var2, t3Var2, pVar2, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 h(m mVar, l2 l2Var, t3 t3Var, l9.p pVar, int i10, int i11, x0.o oVar, int i12) {
        g(mVar, l2Var, t3Var, pVar, oVar, x0.l3.a(i10 | 1), i11);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 i(m mVar, a1 a1Var, l2 l2Var, t3 t3Var, l9.p pVar, int i10, int i11, x0.o oVar, int i12) {
        f(mVar, a1Var, l2Var, t3Var, pVar, oVar, x0.l3.a(i10 | 1), i11);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a1 j() {
        return a1.f18400a.a();
    }

    public static final p0.o3 l(m mVar, x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(1866455512, i10, -1, "androidx.compose.material3.rememberTextSelectionColors (MaterialTheme.kt:217)");
        }
        long jC = mVar.C();
        boolean zJ = oVar.j(jC);
        Object objG = oVar.g();
        if (zJ || objG == x0.o.f22761a.a()) {
            p0.o3 o3Var = new p0.o3(jC, r1.o1.k(jC, 0.4f, 0.0f, 0.0f, 0.0f, 14, null), null);
            oVar.L(o3Var);
            objG = o3Var;
        }
        p0.o3 o3Var2 = (p0.o3) objG;
        if (x0.y.L()) {
            x0.y.T();
        }
        return o3Var2;
    }

    public static final x0.g3 k() {
        return f19051b;
    }

}

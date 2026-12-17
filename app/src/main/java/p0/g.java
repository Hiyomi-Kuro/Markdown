package p0;
import p.r;

import androidx.compose.ui.platform.t4;
import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import x0.g4;
import x0.r5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.p {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ t4 f15535p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ long f15536q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f15537r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k1.n f15538s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ q f15539t;

        /* JADX INFO: renamed from: p0.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0297a implements l9.p {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ long f15540p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ boolean f15541q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ k1.n f15542r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ q f15543s;

            C0297a(long j10, boolean z10, k1.n nVar, q qVar) {
                this.f15540p = j10;
                this.f15541q = z10;
                this.f15542r = nVar;
                this.f15543s = qVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean g(q qVar) {
                return (qVar.a() & 9223372034707292159L) != 9205357640488583168L;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean h(q qVar) {
                return (qVar.a() & 9223372034707292159L) != 9205357640488583168L;
            }

            public final void f(x0.o oVar, int i10) {
                if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                    oVar.z();
                    return;
                }
                if (x0.y.L()) {
                    x0.y.U(1260045569, i10, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous>.<anonymous> (AndroidSelectionHandles.android.kt:86)");
                }
                if (this.f15540p != 9205357640488583168L) {
                    oVar.V(3458246);
                    k1.n nVarJ = androidx.compose.foundation.layout.l.j(this.f15542r, f3.l.h(this.f15540p), f3.l.g(this.f15540p), 0.0f, 0.0f, 12, null);
                    final q qVar = this.f15543s;
                    boolean z10 = this.f15541q;
                    h2.d0 d0VarB = migration.probe.alias.__NativeAliasP0RootZ.rowMeasurePolicy(this.f15541q, oVar, 0);
                    int iA = r.a(x0.i.b(oVar, 0));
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
                    r5.b(oVarA, d0VarB, aVar.c());
                    r5.b(oVarA, k0VarG, aVar.e());
                    l9.p pVarB = aVar.b();
                    if (oVarA.m() || !m9.t.a(oVarA.g(), Integer.valueOf(iA))) {
                        oVarA.L(Integer.valueOf(iA));
                        oVarA.r(Integer.valueOf(iA), pVarB);
                    }
                    r5.b(oVarA, nVarE, aVar.d());
                    k1.n.a aVar2 = k1.n.f13140a;
                    boolean zL = oVar.l(qVar);
                    Object objG = oVar.g();
                    if (zL || objG == x0.o.f22761a.a()) {
                        objG = new l9.a() { // from class: p0.e
                            @Override // l9.a
                            public final Object b() {
                                return Boolean.valueOf(g.a.C0297a.g(qVar));
                            }
                        };
                        oVar.L(objG);
                    }
                    g.h(aVar2, (l9.a) objG, z10, oVar, 6);
                    oVar.R();
                    oVar.K();
                } else {
                    oVar.V(4389176);
                    k1.n nVar = this.f15542r;
                    boolean zL2 = oVar.l(this.f15543s);
                    final q qVar2 = this.f15543s;
                    Object objG2 = oVar.g();
                    if (zL2 || objG2 == x0.o.f22761a.a()) {
                        objG2 = new l9.a() { // from class: p0.f
                            @Override // l9.a
                            public final Object b() {
                                return Boolean.valueOf(g.a.C0297a.h(qVar2));
                            }
                        };
                        oVar.L(objG2);
                    }
                    g.h(nVar, (l9.a) objG2, this.f15541q, oVar, 0);
                    oVar.K();
                }
                if (x0.y.L()) {
                    x0.y.T();
                }
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                f((x0.o) obj, ((Number) obj2).intValue());
                return y8.n0.f23721a;
            }
        }

        a(t4 t4Var, long j10, boolean z10, k1.n nVar, q qVar) {
            this.f15535p = t4Var;
            this.f15536q = j10;
            this.f15537r = z10;
            this.f15538s = nVar;
            this.f15539t = qVar;
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(1365123137, i10, -1, "androidx.compose.foundation.text.selection.SelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:85)");
            }
            x0.j0.c(androidx.compose.ui.platform.c2.p().d(this.f15535p), migration.probe.alias.__NativeAliasF1G.e(1260045569, true, new C0297a(this.f15536q, this.f15537r, this.f15538s, this.f15539t), oVar, 54), oVar, x0.h3.f22623i | 48);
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
        final /* synthetic */ l9.a f15544p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f15545q;

        b(l9.a aVar, boolean z10) {
            this.f15544p = aVar;
            this.f15545q = z10;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final o1.h g(long j10, final l9.a aVar, final boolean z10, o1.d dVar) {
            final r1.y2 y2VarL = g.l(dVar, Float.intBitsToFloat((int) (dVar.c() >> 32)) / 2.0f);
            final androidx.compose.ui.graphics.d dVarB = androidx.compose.ui.graphics.d.a.b(androidx.compose.ui.graphics.d.f2452b, j10, 0, 2, null);
            return dVar.o(new l9.l() { // from class: p0.i
                @Override // l9.l
                public final Object m(Object obj) {
                    return g.b.h(aVar, z10, y2VarL, dVarB, (t1.c) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 h(l9.a aVar, boolean z10, r1.y2 y2Var, androidx.compose.ui.graphics.d dVar, t1.c cVar) {
            cVar.u1();
            if (!((Boolean) aVar.b()).booleanValue()) {
                return y8.n0.f23721a;
            }
            if (z10) {
                long jH1 = cVar.h1();
                t1.d dVarU0 = cVar.U0();
                long jC = dVarU0.c();
                dVarU0.i().i();
                try {
                    dVarU0.f().e(-1.0f, 1.0f, jH1);
                    t1.f.g(cVar, y2Var, 0L, 0.0f, null, dVar, 0, 46, null);
                } finally {
                    dVarU0.i().q();
                    dVarU0.g(jC);
                }
            } else {
                t1.f.g(cVar, y2Var, 0L, 0.0f, null, dVar, 0, 46, null);
            }
            return y8.n0.f23721a;
        }

        public final k1.n f(k1.n nVar, x0.o oVar, int i10) {
            oVar.V(-196777734);
            if (x0.y.L()) {
                x0.y.U(-196777734, i10, -1, "androidx.compose.foundation.text.selection.drawSelectionHandle.<anonymous> (AndroidSelectionHandles.android.kt:129)");
            }
            final long jB = ((o3) oVar.A(q3.c())).b();
            boolean zJ = oVar.j(jB) | oVar.U(this.f15544p) | oVar.c(this.f15545q);
            final l9.a aVar = this.f15544p;
            final boolean z10 = this.f15545q;
            Object objG = oVar.g();
            if (zJ || objG == x0.o.f22761a.a()) {
                objG = new l9.l() { // from class: p0.h
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return g.b.g(jB, aVar, z10, (o1.d) obj);
                    }
                };
                oVar.L(objG);
            }
            k1.n nVarC = androidx.compose.ui.draw.b.c(nVar, (l9.l) objG);
            if (x0.y.L()) {
                x0.y.T();
            }
            oVar.K();
            return nVarC;
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return f((k1.n) obj, (x0.o) obj2, ((Number) obj3).intValue());
        }
    }

    public static final void e(final q qVar, final k1.e eVar, final l9.p pVar, x0.o oVar, final int i10) {
        int i11;
        x0.o oVarP = oVar.p(-1090171650);
        if ((i10 & 6) == 0) {
            i11 = (((i10 & 8) == 0 ? oVarP.U(qVar) : oVarP.l(qVar)) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.U(eVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= oVarP.l(pVar) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        boolean z10 = false;
        if (oVarP.C((i11 & 147) != 146, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(-1090171650, i11, -1, "androidx.compose.foundation.text.selection.HandlePopup (AndroidSelectionHandles.android.kt:219)");
            }
            boolean z11 = (i11 & 112) == 32;
            if ((i11 & 14) == 4 || ((i11 & 8) != 0 && oVarP.U(qVar))) {
                z10 = true;
            }
            boolean z12 = z11 | z10;
            Object objG = oVarP.g();
            if (z12 || objG == x0.o.f22761a.a()) {
                objG = new o(eVar, qVar);
                oVarP.L(objG);
            }
            androidx.compose.ui.window.a.a((o) objG, null, new androidx.compose.ui.window.m(false, false, false, null, true, false, 15, null), pVar, oVarP, ((i11 << 3) & 7168) | 384, 2);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: p0.a
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return g.f(qVar, eVar, pVar, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 f(q qVar, k1.e eVar, l9.p pVar, int i10, x0.o oVar, int i11) {
        e(qVar, eVar, pVar, oVar, x0.l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    public static final void g(final q qVar, final boolean z10, final e3.i iVar, boolean z11, long j10, final float f10, final k1.n nVar, x0.o oVar, final int i10, final int i11) {
        int i12;
        boolean z12;
        long jA;
        x0.o oVarP = oVar.p(-466280168);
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
            i12 |= oVarP.c(z10) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= oVarP.i(iVar.ordinal()) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
            z12 = z11;
        } else {
            z12 = z11;
            if ((i10 & 3072) == 0) {
                i12 |= oVarP.c(z12) ? 2048 : Spliterator.IMMUTABLE;
            }
        }
        if ((i10 & 24576) == 0) {
            jA = j10;
            i12 |= ((i11 & 16) == 0 && oVarP.j(jA)) ? Spliterator.SUBSIZED : ConstantsKt.DEFAULT_BUFFER_SIZE;
        } else {
            jA = j10;
        }
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            i12 |= oVarP.U(nVar) ? 1048576 : 524288;
        }
        if (oVarP.C((533651 & i12) != 533650, i12 & 1)) {
            oVarP.o();
            if ((i10 & 1) != 0 && !oVarP.H()) {
                oVarP.z();
                if ((i11 & 16) != 0) {
                    i12 &= -57345;
                }
            } else if ((i11 & 16) != 0) {
                jA = f3.l.f10001b.a();
                i12 &= -57345;
            }
            oVarP.T();
            if (x0.y.L()) {
                x0.y.U(-466280168, i12, -1, "androidx.compose.foundation.text.selection.SelectionHandle (AndroidSelectionHandles.android.kt:65)");
            }
            final boolean zF = __NativeAlias_h1_f187ce.f(z10, iVar, z11);
            k1.a aVar = k1.a.f13081a;
            k1.e eVarB = zF ? aVar.b() : aVar.a();
            int i13 = i12 & 14;
            boolean zC = ((i12 & 112) == 32) | (i13 == 4 || ((i12 & 8) != 0 && oVarP.l(qVar))) | oVarP.c(zF);
            Object objG = oVarP.g();
            if (zC || objG == x0.o.f22761a.a()) {
                objG = new l9.l() { // from class: p0.b
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return g.j(qVar, z10, zF, (q2.b0) obj);
                    }
                };
                oVarP.L(objG);
            }
            long j11 = jA;
            e(qVar, eVarB, migration.probe.alias.__NativeAliasF1G.e(1365123137, true, new a((t4) oVarP.A(androidx.compose.ui.platform.c2.p()), j11, zF, q2.q.d(nVar, false, (l9.l) objG, 1, null), qVar), oVarP, 54), oVarP, i13 | 384);
            if (x0.y.L()) {
                x0.y.T();
            }
            jA = j11;
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            final boolean z13 = z12;
            final long j12 = jA;
            g4VarW.a(new l9.p() { // from class: p0.c
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return g.k(qVar, z10, iVar, z13, j12, f10, nVar, i10, i11, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void h(final k1.n nVar, final l9.a aVar, final boolean z10, x0.o oVar, final int i10) {
        int i11;
        x0.o oVarP = oVar.p(2111672474);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.U(nVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= oVarP.l(aVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= oVarP.c(z10) ? Spliterator.NONNULL : Uuid.SIZE_BITS;
        }
        if (oVarP.C((i11 & 147) != 146, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(2111672474, i11, -1, "androidx.compose.foundation.text.selection.SelectionHandleIcon (AndroidSelectionHandles.android.kt:123)");
            }
            migration.probe.alias.__NativeAliasP0RootZ.spacer(m(androidx.compose.foundation.layout.l.m(nVar, __NativeAlias_h1_f187ce.c(), __NativeAlias_h1_f187ce.b()), aVar, z10), oVarP, 0);
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: p0.d
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return g.i(nVar, aVar, z10, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 i(k1.n nVar, l9.a aVar, boolean z10, int i10, x0.o oVar, int i11) {
        h(nVar, aVar, z10, oVar, x0.l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 j(q qVar, boolean z10, boolean z11, q2.b0 b0Var) {
        long jA = qVar.a();
        b0Var.e(__NativeAlias_h1_f187ce.d(), new g1(z10 ? d0.y0.SelectionStart : d0.y0.SelectionEnd, jA, z11 ? f1.Left : f1.Right, (9223372034707292159L & jA) != 9205357640488583168L, null));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 k(q qVar, boolean z10, e3.i iVar, boolean z11, long j10, float f10, k1.n nVar, int i10, int i11, x0.o oVar, int i12) {
        g(qVar, z10, iVar, z11, j10, f10, nVar, oVar, x0.l3.a(i10 | 1), i11);
        return y8.n0.f23721a;
    }

    public static final r1.y2 l(o1.d dVar, float f10) {
        int iCeil = ((int) Math.ceil(f10)) * 2;
        n nVar = n.f15601a;
        r1.y2 y2VarC = nVar.c();
        r1.g1 g1VarA = nVar.a();
        t1.a aVarB = nVar.b();
        if (y2VarC == null || g1VarA == null || iCeil > y2VarC.c() || iCeil > y2VarC.a()) {
            y2VarC = r1.a3.b(iCeil, iCeil, r1.z2.f17241b.a(), false, null, 24, null);
            nVar.f(y2VarC);
            g1VarA = r1.i1.a(y2VarC);
            nVar.d(g1VarA);
        }
        r1.y2 y2Var = y2VarC;
        r1.g1 g1Var = g1VarA;
        if (aVarB == null) {
            aVarB = new t1.a();
            nVar.e(aVarB);
        }
        t1.a aVar = aVarB;
        f3.v layoutDirection = dVar.getLayoutDirection();
        float fC = y2Var.c();
        long jD = q1.k.d((((long) Float.floatToRawIntBits(y2Var.a())) & 4294967295L) | (Float.floatToRawIntBits(fC) << 32));
        t1.a.C0348a c0348aH = aVar.H();
        f3.e eVarA = c0348aH.a();
        f3.v vVarB = c0348aH.b();
        r1.g1 g1VarC = c0348aH.c();
        long jD2 = c0348aH.d();
        t1.a.C0348a c0348aH2 = aVar.H();
        c0348aH2.j(dVar);
        c0348aH2.k(layoutDirection);
        c0348aH2.i(g1Var);
        c0348aH2.l(jD);
        g1Var.i();
        t1.f.k(aVar, r1.o1.f17182b.a(), 0L, aVar.c(), 0.0f, null, null, androidx.compose.ui.graphics.c.f2426a.a(), 58, null);
        t1.f.k(aVar, r1.p1.d(4278190080L), q1.e.f16606b.c(), q1.k.d((((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L)), 0.0f, null, null, 0, 120, null);
        t1.f.e(aVar, r1.p1.d(4278190080L), f10, q1.e.e((((long) Float.floatToRawIntBits(f10)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32)), 0.0f, null, null, 0, 120, null);
        g1Var.q();
        t1.a.C0348a c0348aH3 = aVar.H();
        c0348aH3.j(eVarA);
        c0348aH3.k(vVarB);
        c0348aH3.i(g1VarC);
        c0348aH3.l(jD2);
        return y2Var;
    }

    public static final k1.n m(k1.n nVar, l9.a aVar, boolean z10) {
        return k1.k.c(nVar, null, new b(aVar, z10), 1, null);
    }
}

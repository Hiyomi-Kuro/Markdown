package androidx.compose.ui.focus;

import android.os.Trace;
import androidx.appcompat.app.g0;
import java.util.Spliterator;
import j2.f1;
import j2.__NativeAlias_j1_bf2635;
import j2.m1;
import j2.__NativeAlias_n1_bf2635;
import m9.o0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends k1.n.c implements j2.h, o, m1, i2.i {
    private final l9.p D;
    private final l9.l E;
    private boolean F;
    private boolean G;
    private p1.p H;
    private final boolean I = false;
    private int J;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f2379b;

        static {
            int[] iArr = new int[p1.b.values().length];
            try {
                iArr[p1.b.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p1.b.Redirected.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[p1.b.Cancelled.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[p1.b.RedirectCancelled.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f2378a = iArr;
            int[] iArr2 = new int[p1.p.values().length];
            try {
                iArr2[p1.p.Active.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[p1.p.Captured.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[p1.p.ActiveParent.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[p1.p.Inactive.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            f2379b = iArr2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ o0 f2380q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ q f2381r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(o0 o0Var, q qVar) {
            super(0);
            this.f2380q = o0Var;
            this.f2381r = qVar;
        }

        public final void a() {
            this.f2380q.f14422p = this.f2381r.j2();
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return n0.f23721a;
        }
    }

    public /* synthetic */ q(int i10, l9.p pVar, l9.l lVar, m9.k kVar) {
        this(i10, pVar, lVar);
    }

    @Override // i2.i
    public /* synthetic */ i2.g G0() {
        return i2.h.b(this);
    }

    @Override // k1.n.c
    public boolean G1() {
        return this.I;
    }

    @Override // androidx.compose.ui.focus.o
    public boolean K(int i10) {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            boolean zI = false;
            if (!j2().q()) {
                Trace.endSection();
                return false;
            }
            int i11 = a.f2378a[r.h(this, i10).ordinal()];
            if (i11 == 1) {
                zI = r.i(this);
            } else if (i11 == 2) {
                zI = true;
            } else if (i11 != 3 && i11 != 4) {
                throw new y8.t();
            }
            Trace.endSection();
            return zI;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // k1.n.c
    public void N1() {
        int i10 = a.f2379b[g0().ordinal()];
        if (i10 == 1 || i10 == 2) {
            p1.k focusOwner = j2.l.q(this).getFocusOwner();
            focusOwner.j(true, true, false, d.f2344b.c());
            focusOwner.e();
        } else if (i10 != 3 && i10 != 4) {
            throw new y8.t();
        }
        this.H = null;
    }

    @Override // k1.n.c
    public void P1() {
        if (k1.i.f13127i && g0().f()) {
            j2.l.q(this).getFocusOwner().j(true, true, true, d.f2344b.c());
        }
    }

    @Override // i2.l
    public /* synthetic */ Object X0(i2.c cVar) {
        return i2.h.a(this, cVar);
    }

    @Override // j2.m1
    public void Y0() {
        n2();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r10v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v5 */
    public final void i2(p1.o oVar, p1.o oVar2) {
        f1 f1VarS0;
        l9.p pVar;
        p1.k focusOwner = j2.l.q(this).getFocusOwner();
        q qVarS = focusOwner.s();
        if (!m9.t.a(oVar, oVar2) && (pVar = this.D) != null) {
            pVar.u(oVar, oVar2);
        }
        int iA = __NativeAlias_j1_bf2635.a(4096);
        int iA2 = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
        k1.n.c cVarB = B();
        int i10 = iA | iA2;
        if (!B().I1()) {
            g2.a.b("visitAncestors called on an unattached node");
        }
        k1.n.c cVarB2 = B();
        j2.n0 n0VarP = j2.l.p(this);
        loop0: while (n0VarP != null) {
            if ((n0VarP.s0().k().y1() & i10) != 0) {
                while (cVarB2 != null) {
                    if ((cVarB2.D1() & i10) != 0) {
                        if (cVarB2 != cVarB && (cVarB2.D1() & iA2) != 0) {
                            break loop0;
                        }
                        if ((cVarB2.D1() & iA) != 0) {
                            k1.n.c cVar = cVarB2;
                            z0.c cVar2 = null;
                            while (cVar != null) {
                                if (cVar instanceof p1.d) {
                                    p1.d dVar = (p1.d) cVar;
                                    if (qVarS == focusOwner.s()) {
                                        dVar.H0(oVar2);
                                    }
                                } else if ((cVar.D1() & iA) != 0 && (cVar instanceof j2.n)) {
                                    k1.n.c cVarF2 = ((j2.n) cVar).f2();
                                    int i11 = 0;
                                    while (cVarF2 != null) {
                                        if ((cVarF2.D1() & iA) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVar = cVarF2;
                                            } else {
                                                if (cVar2 == null) {
                                                    cVar2 = new z0.c(new k1.n.c[16], 0);
                                                }
                                                if (cVar != null) {
                                                    cVar2.b(cVar);
                                                    cVar = null;
                                                }
                                                cVar2.b(cVarF2);
                                            }
                                        }
                                        cVarF2 = cVarF2.z1();
                                    }
                                    if (i11 == 1) {
                                        continue;
                                    }
                                }
                                cVar = j2.l.i(cVar2);
                            }
                        }
                    }
                    cVarB2 = cVarB2.F1();
                }
            }
            n0VarP = n0VarP.z0();
            cVarB2 = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
        }
        l9.l lVar = this.E;
        if (lVar != null) {
            lVar.m(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final i j2() {
        f1 f1VarS0;
        j jVar = new j();
        jVar.a(t.d(m2(), this));
        int iA = __NativeAlias_j1_bf2635.a(2048);
        int iA2 = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
        k1.n.c cVarB = B();
        int i10 = iA | iA2;
        if (!B().I1()) {
            g2.a.b("visitAncestors called on an unattached node");
        }
        k1.n.c cVarB2 = B();
        j2.n0 n0VarP = j2.l.p(this);
        while (n0VarP != null) {
            if ((n0VarP.s0().k().y1() & i10) != 0) {
                while (cVarB2 != null) {
                    if ((cVarB2.D1() & i10) != 0) {
                        if (cVarB2 != cVarB && (cVarB2.D1() & iA2) != 0) {
                            return jVar;
                        }
                        if ((cVarB2.D1() & iA) != 0) {
                            k1.n.c cVar = cVarB2;
                            z0.c cVar2 = null;
                            while (cVar != null) {
                                if (cVar instanceof p1.l) {
                                    ((p1.l) cVar).k0(jVar);
                                } else if ((cVar.D1() & iA) != 0 && (cVar instanceof j2.n)) {
                                    k1.n.c cVarF2 = ((j2.n) cVar).f2();
                                    int i11 = 0;
                                    while (cVarF2 != null) {
                                        if ((cVarF2.D1() & iA) != 0) {
                                            i11++;
                                            if (i11 == 1) {
                                                cVar = cVarF2;
                                            } else {
                                                if (cVar2 == null) {
                                                    cVar2 = new z0.c(new k1.n.c[16], 0);
                                                }
                                                if (cVar != null) {
                                                    cVar2.b(cVar);
                                                    cVar = null;
                                                }
                                                cVar2.b(cVarF2);
                                            }
                                        }
                                        cVarF2 = cVarF2.z1();
                                    }
                                    if (i11 == 1) {
                                        continue;
                                    }
                                }
                                cVar = j2.l.i(cVar2);
                            }
                        }
                    }
                    cVarB2 = cVarB2.F1();
                }
            }
            n0VarP = n0VarP.z0();
            cVarB2 = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
        }
        return jVar;
    }

    public final h2.c k2() {
        g0.a(X0(h2.d.a()));
        return null;
    }

    @Override // androidx.compose.ui.focus.o
    /* JADX INFO: renamed from: l2, reason: merged with bridge method [inline-methods] */
    public p1.p g0() {
        f1 f1VarS0;
        if (!I1()) {
            return p1.p.Inactive;
        }
        p1.k focusOwner = j2.l.q(this).getFocusOwner();
        q qVarS = focusOwner.s();
        if (qVarS == null) {
            return p1.p.Inactive;
        }
        if (this == qVarS) {
            return focusOwner.i() ? p1.p.Captured : p1.p.Active;
        }
        if (qVarS.I1()) {
            int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE);
            if (!qVarS.B().I1()) {
                g2.a.b("visitAncestors called on an unattached node");
            }
            k1.n.c cVarF1 = qVarS.B().F1();
            j2.n0 n0VarP = j2.l.p(qVarS);
            while (n0VarP != null) {
                if ((n0VarP.s0().k().y1() & iA) != 0) {
                    while (cVarF1 != null) {
                        if ((cVarF1.D1() & iA) != 0) {
                            k1.n.c cVarI = cVarF1;
                            z0.c cVar = null;
                            while (cVarI != null) {
                                if (cVarI instanceof q) {
                                    if (this == ((q) cVarI)) {
                                        return p1.p.ActiveParent;
                                    }
                                } else if ((cVarI.D1() & iA) != 0 && (cVarI instanceof j2.n)) {
                                    int i10 = 0;
                                    for (k1.n.c cVarF2 = ((j2.n) cVarI).f2(); cVarF2 != null; cVarF2 = cVarF2.z1()) {
                                        if ((cVarF2.D1() & iA) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                cVarI = cVarF2;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new z0.c(new k1.n.c[16], 0);
                                                }
                                                if (cVarI != null) {
                                                    cVar.b(cVarI);
                                                    cVarI = null;
                                                }
                                                cVar.b(cVarF2);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                cVarI = j2.l.i(cVar);
                            }
                        }
                        cVarF1 = cVarF1.F1();
                    }
                }
                n0VarP = n0VarP.z0();
                cVarF1 = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
            }
        }
        return p1.p.Inactive;
    }

    public int m2() {
        return this.J;
    }

    public final void n2() {
        i iVar;
        int i10 = a.f2379b[g0().ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3 && i10 != 4) {
                throw new y8.t();
            }
            return;
        }
        o0 o0Var = new o0();
        __NativeAlias_n1_bf2635.a(this, new b(o0Var, this));
        Object obj = o0Var.f14422p;
        if (obj == null) {
            m9.t.r("focusProperties");
            iVar = null;
        } else {
            iVar = (i) obj;
        }
        if (iVar.q()) {
            return;
        }
        j2.l.q(this).getFocusOwner().u(true);
    }

    public /* synthetic */ q(int i10, l9.p pVar, l9.l lVar, int i11, m9.k kVar) {
        this((i11 & 1) != 0 ? t.f2386a.a() : i10, (i11 & 2) != 0 ? null : pVar, (i11 & 4) != 0 ? null : lVar, null);
    }

    private q(int i10, l9.p pVar, l9.l lVar) {
        this.D = pVar;
        this.E = lVar;
        this.J = i10;
    }

    public static final boolean e2(q qVar) {
        return qVar.G;
    }

    public static final boolean f2(q qVar) {
        return qVar.F;
    }

    public static final void g2(q qVar, boolean z10) {
        qVar.G = z10;
    }

    public static final void h2(q qVar, boolean z10) {
        qVar.F = z10;
    }

}

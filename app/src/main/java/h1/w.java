package h1;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final long f11467b = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static q f11470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f11471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final o f11472g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final i0 f11473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static List f11474i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static List f11475j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final b f11476k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final l f11477l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static f1.a f11478m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l9.l f11466a = new l9.l() { // from class: h1.s
        @Override // l9.l
        public final Object m(Object obj) {
            return w.N((q) obj);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f1.q f11468c = new f1.q();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Object f11469d = new Object();

    static {
        q.a aVar = q.f11436t;
        f11470e = aVar.a();
        long j10 = 1;
        f11471f = r.c(1) + j10;
        f11472g = new o();
        f11473h = new i0();
        f11474i = z8.u.l();
        f11475j = z8.u.l();
        long j11 = f11471f;
        f11471f = j10 + j11;
        b bVar = new b(j11, aVar.a());
        f11470e = f11470e.w(bVar.i());
        f11476k = bVar;
        f11477l = bVar;
        f11478m = new f1.a(0);
    }

    public static final q E(q qVar, long j10, long j11) {
        while (m9.t.h(j10, j11) < 0) {
            qVar = qVar.w(j10);
            j10 += (long) 1;
        }
        return qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x0095 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0097 A[Catch: all -> 0x008d, LOOP:1: B:31:0x005d->B:43:0x0097, LOOP_END, TryCatch #2 {all -> 0x008d, blocks: (B:26:0x004e, B:28:0x0053, B:31:0x005d, B:33:0x006d, B:35:0x0079, B:37:0x0082, B:40:0x008f, B:43:0x0097, B:44:0x009a), top: B:55:0x004e }] */
    /* JADX WARN: Code duplicated, block: B:59:0x009a A[EDGE_INSN: B:59:0x009a->B:44:0x009a BREAK  A[LOOP:1: B:31:0x005d->B:43:0x0097], SYNTHETIC] */
    public static final Object F(l9.l lVar) {
        p.p0 p0VarE;
        Object objH0;
        b bVar = f11476k;
        synchronized (O()) {
            try {
                p0VarE = bVar.E();
                if (p0VarE != null) {
                    f11478m.a(1);
                }
                objH0 = h0(bVar, lVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (p0VarE != null) {
            try {
                List list = f11474i;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((l9.p) list.get(i10)).u(z0.f.a(p0VarE), bVar);
                }
                f11478m.a(-1);
            } catch (Throwable th2) {
                f11478m.a(-1);
                throw th2;
            }
        }
        synchronized (O()) {
            try {
                H();
                if (p0VarE != null) {
                    Object[] objArr = p0VarE.f15256b;
                    long[] jArr = p0VarE.f15255a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i11 = 0;
                        while (true) {
                            long j10 = jArr[i11];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                if (i11 != length) {
                                    break;
                                }
                                i11++;
                            } else {
                                int i12 = 8 - ((~(i11 - length)) >>> 31);
                                for (int i13 = 0; i13 < i12; i13++) {
                                    if ((255 & j10) < 128) {
                                        b0((m0) objArr[(i11 << 3) + i13]);
                                    }
                                    j10 >>= 8;
                                }
                                if (i12 != 8) {
                                    break;
                                }
                                if (i11 != length) {
                                    break;
                                }
                                i11++;
                            }
                        }
                    }
                    y8.n0 n0Var = y8.n0.f23721a;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return objH0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G() {
        F(f11466a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H() {
        i0 i0Var = f11473h;
        int iE = i0Var.e();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            if (i10 >= iE) {
                break;
            }
            f1.y yVar = i0Var.f()[i10];
            Object obj = yVar != null ? yVar.get() : null;
            if (obj != null && a0((m0) obj)) {
                if (i11 != i10) {
                    i0Var.f()[i11] = yVar;
                    i0Var.d()[i11] = i0Var.d()[i10];
                }
                i11++;
            }
            i10++;
        }
        for (int i12 = i11; i12 < iE; i12++) {
            i0Var.f()[i12] = null;
            i0Var.d()[i12] = 0;
        }
        if (i11 != iE) {
            i0Var.g(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l I(l lVar, l9.l lVar2, boolean z10) {
        boolean z11 = lVar instanceof d;
        if (z11 || lVar == null) {
            return new q0(z11 ? (d) lVar : null, lVar2, null, false, z10);
        }
        return new r0(lVar, lVar2, false, z10);
    }

    static /* synthetic */ l J(l lVar, l9.l lVar2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            lVar2 = null;
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return I(lVar, lVar2, z10);
    }

    public static final o0 K(o0 o0Var) {
        o0 o0VarD0;
        l.a aVar = l.f11412e;
        l lVarC = aVar.c();
        o0 o0VarD1 = d0(o0Var, lVarC.i(), lVarC.f());
        if (o0VarD1 != null) {
            return o0VarD1;
        }
        synchronized (O()) {
            l lVarC2 = aVar.c();
            o0VarD0 = d0(o0Var, lVarC2.i(), lVarC2.f());
        }
        if (o0VarD0 != null) {
            return o0VarD0;
        }
        c0();
        throw new y8.k();
    }

    public static final o0 L(o0 o0Var, l lVar) {
        o0 o0VarD0;
        o0 o0VarD1 = d0(o0Var, lVar.i(), lVar.f());
        if (o0VarD1 != null) {
            return o0VarD1;
        }
        synchronized (O()) {
            o0VarD0 = d0(o0Var, lVar.i(), lVar.f());
        }
        if (o0VarD0 != null) {
            return o0VarD0;
        }
        c0();
        throw new y8.k();
    }

    public static final l M() {
        l lVar = (l) f11468c.a();
        return lVar == null ? f11476k : lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 N(q qVar) {
        return y8.n0.f23721a;
    }

    public static final Object O() {
        return f11469d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l9.l P(final l9.l lVar, l9.l lVar2, boolean z10) {
        if (!z10) {
            lVar2 = null;
        }
        final l9.l normalizedSecond = lVar2;
        if (lVar == null || normalizedSecond == null || lVar == normalizedSecond) {
            return lVar == null ? normalizedSecond : lVar;
        }
        return new l9.l() { // from class: h1.t
            @Override // l9.l
            public final Object m(Object obj) {
                return w.R(lVar, normalizedSecond, obj);
            }
        };
    }

    static /* synthetic */ l9.l Q(l9.l lVar, l9.l lVar2, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        return P(lVar, lVar2, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 R(l9.l lVar, l9.l lVar2, Object obj) {
        lVar.m(obj);
        lVar2.m(obj);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l9.l S(final l9.l lVar, final l9.l lVar2) {
        if (lVar == null || lVar2 == null || lVar == lVar2) {
            return lVar == null ? lVar2 : lVar;
        }
        return new l9.l() { // from class: h1.u
            @Override // l9.l
            public final Object m(Object obj) {
                return w.T(lVar, lVar2, obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 T(l9.l lVar, l9.l lVar2, Object obj) {
        lVar.m(obj);
        lVar2.m(obj);
        return y8.n0.f23721a;
    }

    public static final o0 U(o0 o0Var, m0 m0Var) {
        o0 o0VarL0 = l0(m0Var);
        if (o0VarL0 != null) {
            o0VarL0.h(LongCompanionObject.MAX_VALUE);
            return o0VarL0;
        }
        o0 o0VarD = o0Var.d(LongCompanionObject.MAX_VALUE);
        o0VarD.g(m0Var.e());
        m9.t.c(o0VarD, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked");
        m0Var.p(o0VarD);
        m9.t.c(o0VarD, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.newOverwritableRecordLocked");
        return o0VarD;
    }

    public static final o0 V(o0 o0Var, m0 m0Var, l lVar) {
        o0 o0VarW;
        synchronized (O()) {
            o0VarW = W(o0Var, m0Var, lVar);
        }
        return o0VarW;
    }

    private static final o0 W(o0 o0Var, m0 m0Var, l lVar) {
        o0 o0VarU = U(o0Var, m0Var);
        o0VarU.c(o0Var);
        o0VarU.h(lVar.i());
        return o0VarU;
    }

    public static final void X(l lVar, m0 m0Var) {
        lVar.w(lVar.j() + 1);
        l9.l lVarK = lVar.k();
        if (lVarK != null) {
            lVarK.m(m0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map Y(long j10, d dVar, q qVar) {
        long[] jArr;
        Map map;
        q qVar2;
        long[] jArr2;
        Map map2;
        char c10;
        p.p0 p0VarE = dVar.E();
        Map map3 = null;
        if (p0VarE == null) {
            return null;
        }
        q qVarV = dVar.f().w(dVar.i()).v(dVar.F());
        Object[] objArr = p0VarE.f15256b;
        long[] jArr3 = p0VarE.f15255a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return null;
        }
        HashMap map4 = null;
        int i10 = 0;
        while (true) {
            long j11 = jArr3[i10];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                int i12 = 0;
                while (i12 < i11) {
                    if ((255 & j11) < 128) {
                        m0 m0Var = (m0) objArr[(i10 << 3) + i12];
                        map2 = map3;
                        o0 o0VarE = m0Var.e();
                        c10 = '\b';
                        o0 o0VarD0 = d0(o0VarE, j10, qVar);
                        if (o0VarD0 == null) {
                            jArr2 = jArr3;
                        } else {
                            jArr2 = jArr3;
                            o0 o0VarD1 = d0(o0VarE, j10, qVarV);
                            if (o0VarD1 != null && !m9.t.a(o0VarD0, o0VarD1)) {
                                o0 o0VarD2 = d0(o0VarE, dVar.i(), dVar.f());
                                if (o0VarD2 == null) {
                                    c0();
                                    throw new y8.k();
                                }
                                o0 o0VarR = m0Var.r(o0VarD1, o0VarD0, o0VarD2);
                                if (o0VarR == null) {
                                    return map2;
                                }
                                if (map4 == null) {
                                    map4 = new HashMap();
                                }
                                map4.put(o0VarD0, o0VarR);
                                map4 = map4;
                            }
                        }
                    } else {
                        jArr2 = jArr3;
                        map2 = map3;
                        c10 = '\b';
                    }
                    j11 >>= c10;
                    i12++;
                    j10 = j10;
                    map3 = map2;
                    jArr3 = jArr2;
                    qVarV = qVarV;
                }
                jArr = jArr3;
                map = map3;
                qVar2 = qVarV;
                if (i11 != 8) {
                    return map4;
                }
            } else {
                jArr = jArr3;
                map = map3;
                qVar2 = qVarV;
            }
            if (i10 == length) {
                return map4;
            }
            i10++;
            map3 = map;
            jArr3 = jArr;
            qVarV = qVar2;
        }
    }

    public static final o0 Z(o0 o0Var, m0 m0Var, l lVar, o0 o0Var2) {
        o0 o0VarU;
        if (lVar.h()) {
            lVar.p(m0Var);
        }
        long jI = lVar.i();
        if (o0Var2.f() == jI) {
            return o0Var2;
        }
        synchronized (O()) {
            o0VarU = U(o0Var, m0Var);
        }
        o0VarU.h(jI);
        if (o0Var2.f() != r.c(1)) {
            lVar.p(m0Var);
        }
        return o0VarU;
    }

    private static final boolean a0(m0 m0Var) {
        o0 o0Var;
        long jE = f11472g.e(f11471f);
        o0 o0Var2 = null;
        o0 o0VarE = null;
        int i10 = 0;
        for (o0 o0VarE2 = m0Var.e(); o0VarE2 != null; o0VarE2 = o0VarE2.e()) {
            long jF = o0VarE2.f();
            if (jF != f11467b) {
                if (m9.t.h(jF, jE) >= 0) {
                    i10++;
                } else if (o0Var2 == null) {
                    i10++;
                    o0Var2 = o0VarE2;
                } else {
                    if (m9.t.h(o0VarE2.f(), o0Var2.f()) < 0) {
                        o0Var = o0Var2;
                        o0Var2 = o0VarE2;
                    } else {
                        o0Var = o0VarE2;
                    }
                    if (o0VarE == null) {
                        o0VarE = m0Var.e();
                        o0 o0Var3 = o0VarE;
                        while (true) {
                            if (o0VarE == null) {
                                o0VarE = o0Var3;
                                break;
                            }
                            if (m9.t.h(o0VarE.f(), jE) >= 0) {
                                break;
                            }
                            if (m9.t.h(o0Var3.f(), o0VarE.f()) < 0) {
                                o0Var3 = o0VarE;
                            }
                            o0VarE = o0VarE.e();
                        }
                    }
                    o0Var2.h(f11467b);
                    o0Var2.c(o0VarE);
                    o0Var2 = o0Var;
                }
            }
        }
        return i10 > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b0(m0 m0Var) {
        if (a0(m0Var)) {
            f11473h.a(m0Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void c0() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0 d0(o0 o0Var, long j10, q qVar) {
        o0 o0Var2 = null;
        while (o0Var != null) {
            if (n0(o0Var, j10, qVar) && (o0Var2 == null || m9.t.h(o0Var2.f(), o0Var.f()) < 0)) {
                o0Var2 = o0Var;
            }
            o0Var = o0Var.e();
        }
        if (o0Var2 != null) {
            return o0Var2;
        }
        return null;
    }

    public static final o0 e0(o0 o0Var, m0 m0Var) {
        o0 o0VarD0;
        l.a aVar = l.f11412e;
        l lVarC = aVar.c();
        l9.l lVarG = lVarC.g();
        if (lVarG != null) {
            lVarG.m(m0Var);
        }
        o0 o0VarD1 = d0(o0Var, lVarC.i(), lVarC.f());
        if (o0VarD1 != null) {
            return o0VarD1;
        }
        synchronized (O()) {
            l lVarC2 = aVar.c();
            o0 o0VarE = m0Var.e();
            m9.t.c(o0VarE, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable");
            o0VarD0 = d0(o0VarE, lVarC2.i(), lVarC2.f());
            if (o0VarD0 == null) {
                c0();
                throw new y8.k();
            }
        }
        return o0VarD0;
    }

    public static final void f0(int i10) {
        f11472g.f(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Void g0() {
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h0(b bVar, l9.l lVar) {
        long jI = bVar.i();
        Object objM = lVar.m(f11470e.s(jI));
        long j10 = f11471f;
        f11471f = ((long) 1) + j10;
        f11470e = f11470e.s(jI);
        bVar.v(j10);
        bVar.u(f11470e);
        bVar.w(0);
        bVar.Q(null);
        bVar.q();
        f11470e = f11470e.w(j10);
        return objM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l i0(final l9.l lVar) {
        return (l) F(new l9.l() { // from class: h1.v
            @Override // l9.l
            public final Object m(Object obj) {
                return w.j0(lVar, (q) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l j0(l9.l lVar, q qVar) {
        l lVar2 = (l) lVar.m(qVar);
        synchronized (O()) {
            f11470e = f11470e.w(lVar2.i());
            y8.n0 n0Var = y8.n0.f23721a;
        }
        return lVar2;
    }

    public static final int k0(long j10, q qVar) {
        int iA;
        long jU = qVar.u(j10);
        synchronized (O()) {
            iA = f11472g.a(jU);
        }
        return iA;
    }

    private static final o0 l0(m0 m0Var) {
        long jE = f11472g.e(f11471f) - ((long) 1);
        q qVarA = q.f11436t.a();
        o0 o0Var = null;
        for (o0 o0VarE = m0Var.e(); o0VarE != null; o0VarE = o0VarE.e()) {
            if (o0VarE.f() != f11467b) {
                if (n0(o0VarE, jE, qVarA)) {
                    if (o0Var == null) {
                        o0Var = o0VarE;
                    } else if (m9.t.h(o0VarE.f(), o0Var.f()) >= 0) {
                        return o0Var;
                    }
                }
            }
            return o0VarE;
        }
        return null;
    }

    private static final boolean m0(long j10, long j11, q qVar) {
        return (j11 == f11467b || m9.t.h(j11, j10) > 0 || qVar.t(j11)) ? false : true;
    }

    private static final boolean n0(o0 o0Var, long j10, q qVar) {
        return m0(j10, o0Var.f(), qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(l lVar) {
        long jE;
        if (f11470e.t(lVar.i())) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Snapshot is not open: snapshotId=");
        sb2.append(lVar.i());
        sb2.append(", disposed=");
        sb2.append(lVar.e());
        sb2.append(", applied=");
        d dVar = lVar instanceof d ? (d) lVar : null;
        sb2.append(dVar != null ? Boolean.valueOf(dVar.D()) : "read-only");
        sb2.append(", lowestPin=");
        synchronized (O()) {
            jE = f11472g.e(-1L);
        }
        sb2.append(jE);
        throw new IllegalStateException(sb2.toString().toString());
    }

    public static final o0 p0(o0 o0Var, m0 m0Var, l lVar) {
        o0 o0VarD0;
        if (lVar.h()) {
            lVar.p(m0Var);
        }
        long jI = lVar.i();
        o0 o0VarD1 = d0(o0Var, jI, lVar.f());
        if (o0VarD1 == null) {
            c0();
            throw new y8.k();
        }
        if (o0VarD1.f() == lVar.i()) {
            return o0VarD1;
        }
        synchronized (O()) {
            o0VarD0 = d0(m0Var.e(), jI, lVar.f());
            if (o0VarD0 == null) {
                c0();
                throw new y8.k();
            }
            if (o0VarD0.f() != jI) {
                o0VarD0 = W(o0VarD0, m0Var, lVar);
            }
        }
        m9.t.c(o0VarD0, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.writableRecord");
        if (o0VarD1.f() != r.c(1)) {
            lVar.p(m0Var);
        }
        return o0VarD0;
    }

    public static final void A(long value) { f11471f = value; }
    public static final void B(q value) { f11470e = value; }
    public static final List i() { return f11474i; }
    public static final l9.l j() { return f11466a; }
    public static final b k() { return f11476k; }
    public static final List l() { return f11475j; }
    public static final long m() { return f11467b; }
    public static final long n() { return f11471f; }
    public static final q o() { return f11470e; }
    public static final f1.q p() { return f11468c; }
    public static final void t(m0 value) { b0(value); }
    public static final void y(List value) { f11474i = value; }
    public static final void z(List value) { f11475j = value; }
}


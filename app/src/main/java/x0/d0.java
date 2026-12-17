package x0;

import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements r0, d4, m3, r2, j1.r {
    private final y0.a A;
    private final p.o0 B;
    private p.o0 C;
    private boolean D;
    private h4 E;
    private v2 F;
    private d0 G;
    private int H;
    private final m0 I;
    private final f1.p J;
    private final u K;
    private final c9.i L;
    private final boolean M;
    private int N;
    private l9.p O;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final a0 f22555p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final e f22556q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final AtomicReference f22557r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final Object f22558s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Set f22559t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final j4 f22560u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p.o0 f22561v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p.p0 f22562w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p.p0 f22563x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p.o0 f22564y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final y0.a f22565z;

    public d0(a0 a0Var, e eVar, c9.i iVar) {
        this.f22555p = a0Var;
        this.f22556q = eVar;
        this.f22557r = new AtomicReference(null);
        this.f22558s = new Object();
        Set setL = new p.p0(0, 1, null).l();
        this.f22559t = setL;
        j4 j4Var = new j4();
        if (a0Var.d()) {
            j4Var.p();
        }
        if (a0Var.f()) {
            j4Var.r();
        }
        this.f22560u = j4Var;
        this.f22561v = z0.g.d(null, 1, null);
        this.f22562w = new p.p0(0, 1, null);
        this.f22563x = new p.p0(0, 1, null);
        this.f22564y = z0.g.d(null, 1, null);
        y0.a aVar = new y0.a();
        this.f22565z = aVar;
        y0.a aVar2 = new y0.a();
        this.A = aVar2;
        this.B = z0.g.d(null, 1, null);
        this.C = z0.g.d(null, 1, null);
        m0 m0Var = new m0(null, false, a0Var, 3, null);
        this.I = m0Var;
        this.J = new f1.p();
        u uVar = new u(eVar, a0Var, j4Var, setL, aVar, aVar2, m0Var, this);
        a0Var.q(uVar);
        this.K = uVar;
        this.L = iVar;
        this.M = a0Var instanceof t3;
        this.O = h.f22614a.b();
    }

    private final void E() {
        long j10;
        long j11;
        char c10;
        long j12;
        long[] jArr;
        long[] jArr2;
        long j13;
        int i10;
        long j14;
        long j15;
        boolean zD;
        long[] jArr3;
        int i11;
        int i12;
        p.o0 o0Var = this.f22564y;
        long[] jArr4 = o0Var.f15415a;
        int length = jArr4.length - 2;
        char c11 = 7;
        long j16 = -9187201950435737472L;
        if (length >= 0) {
            int i13 = 0;
            long j17 = 128;
            while (true) {
                long j18 = jArr4[i13];
                j11 = 255;
                if ((((~j18) << c11) & j18 & j16) != j16) {
                    int i14 = 8 - ((~(i13 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j18 & 255) < j17) {
                            int i16 = (i13 << 3) + i15;
                            j14 = j16;
                            Object obj = o0Var.f15416b[i16];
                            Object obj2 = o0Var.f15417c[i16];
                            if (obj2 instanceof p.p0) {
                                m9.t.c(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                p.p0 p0Var = (p.p0) obj2;
                                Object[] objArr = p0Var.f15256b;
                                long[] jArr5 = p0Var.f15255a;
                                int length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    j15 = j17;
                                    int i17 = 0;
                                    while (true) {
                                        int i18 = length2;
                                        long j19 = jArr5[i17];
                                        j13 = j18;
                                        if ((((~j19) << 7) & j19 & j14) != j14) {
                                            int i19 = 8 - ((~(i17 - i18)) >>> 31);
                                            int i20 = 0;
                                            while (i20 < i19) {
                                                if ((j19 & 255) < j15) {
                                                    jArr3 = jArr4;
                                                    int i21 = (i17 << 3) + i20;
                                                    i11 = i20;
                                                    i12 = i15;
                                                    if (!z0.g.e(this.f22561v, (u0) objArr[i21])) {
                                                        p0Var.A(i21);
                                                    }
                                                } else {
                                                    jArr3 = jArr4;
                                                    i11 = i20;
                                                    i12 = i15;
                                                }
                                                j19 >>= 8;
                                                i20 = i11 + 1;
                                                i15 = i12;
                                                jArr4 = jArr3;
                                            }
                                            jArr2 = jArr4;
                                            i10 = i15;
                                            if (i19 != 8) {
                                                break;
                                            }
                                        } else {
                                            jArr2 = jArr4;
                                            i10 = i15;
                                        }
                                        length2 = i18;
                                        if (i17 == length2) {
                                            break;
                                        }
                                        i17++;
                                        j18 = j13;
                                        i15 = i10;
                                        jArr4 = jArr2;
                                    }
                                } else {
                                    jArr2 = jArr4;
                                    j13 = j18;
                                    i10 = i15;
                                    j15 = j17;
                                }
                                zD = p0Var.d();
                            } else {
                                jArr2 = jArr4;
                                j13 = j18;
                                i10 = i15;
                                j15 = j17;
                                m9.t.c(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                zD = !z0.g.e(this.f22561v, (u0) obj2);
                            }
                            if (zD) {
                                o0Var.v(i16);
                            }
                        } else {
                            jArr2 = jArr4;
                            j13 = j18;
                            i10 = i15;
                            j14 = j16;
                            j15 = j17;
                        }
                        j18 = j13 >> 8;
                        i15 = i10 + 1;
                        j16 = j14;
                        j17 = j15;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    j10 = j16;
                    j12 = j17;
                    c10 = 7;
                    if (i14 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                    j10 = j16;
                    j12 = j17;
                    c10 = 7;
                }
                if (i13 == length) {
                    break;
                }
                i13++;
                j16 = j10;
                j17 = j12;
                jArr4 = jArr;
                c11 = 7;
            }
        } else {
            j10 = -9187201950435737472L;
            j11 = 255;
            c10 = 7;
            j12 = 128;
        }
        if (!this.f22563x.e()) {
            return;
        }
        p.p0 p0Var2 = this.f22563x;
        Object[] objArr2 = p0Var2.f15256b;
        long[] jArr6 = p0Var2.f15255a;
        int length3 = jArr6.length - 2;
        if (length3 < 0) {
            return;
        }
        int i22 = 0;
        while (true) {
            long j20 = jArr6[i22];
            if ((((~j20) << c10) & j20 & j10) != j10) {
                int i23 = 8 - ((~(i22 - length3)) >>> 31);
                for (int i24 = 0; i24 < i23; i24++) {
                    if ((j20 & j11) < j12) {
                        int i25 = (i22 << 3) + i24;
                        if (!((k3) objArr2[i25]).w()) {
                            p0Var2.A(i25);
                        }
                    }
                    j20 >>= 8;
                }
                if (i23 != 8) {
                    return;
                }
            }
            if (i22 == length3) {
                return;
            } else {
                i22++;
            }
        }
    }

    private final boolean F() {
        boolean z10;
        synchronized (this.f22558s) {
            z10 = true;
            if (this.N != 1) {
                z10 = false;
            }
            if (z10) {
                this.N = 0;
            }
        }
        return z10;
    }

    private final void G(l9.p pVar) {
        this.O = pVar;
        this.f22555p.a(this, pVar);
    }

    private final u2 H(boolean z10, l9.p pVar) {
        if (!(this.F == null)) {
            a3.b("A pausable composition is in progress");
        }
        v2 v2Var = new v2(this, this.f22555p, this.K, this.f22559t, pVar, z10, this.f22556q, this.f22558s);
        this.F = v2Var;
        return v2Var;
    }

    private final void I(l9.p pVar) {
        this.K.z1();
        G(pVar);
        this.K.x0();
    }

    private final void J() {
        Object andSet = this.f22557r.getAndSet(e0.c());
        if (andSet != null) {
            if (m9.t.a(andSet, e0.c())) {
                y.u("pending composition has not been applied");
                throw new y8.k();
            }
            if (andSet instanceof Set) {
                t((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                y.u("corrupt pendingModifications drain: " + this.f22557r);
                throw new y8.k();
            }
            for (Set set : (Set[]) andSet) {
                t(set, true);
            }
        }
    }

    private final void K() {
        Object andSet = this.f22557r.getAndSet(null);
        if (m9.t.a(andSet, e0.c())) {
            return;
        }
        if (andSet instanceof Set) {
            t((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set set : (Set[]) andSet) {
                t(set, false);
            }
            return;
        }
        if (andSet == null) {
            y.u("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw new y8.k();
        }
        y.u("corrupt pendingModifications drain: " + this.f22557r);
        throw new y8.k();
    }

    private final void L() {
        Object andSet = this.f22557r.getAndSet(z8.x0.d());
        if (m9.t.a(andSet, e0.c()) || andSet == null) {
            return;
        }
        if (andSet instanceof Set) {
            t((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            y.u("corrupt pendingModifications drain: " + this.f22557r);
            throw new y8.k();
        }
        for (Set set : (Set[]) andSet) {
            t(set, false);
        }
    }

    private final void M() {
        String str;
        int i10 = this.N;
        if (!(i10 == 0)) {
            if (i10 == 1) {
                str = "The composition should be activated before setting content.";
            } else if (i10 != 2) {
                str = i10 != 3 ? "" : "The composition is disposed";
            } else {
                str = "A previous pausable composition for this composition was cancelled. This composition must be disposed.";
            }
            a3.b(str);
        }
        if (this.F == null) {
            return;
        }
        a3.b("A pausable composition is in progress");
    }

    private final boolean N() {
        return this.K.G0();
    }

    /* JADX WARN: Code duplicated, block: B:44:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x009e A[Catch: all -> 0x001e, LOOP:0: B:31:0x005c->B:45:0x009e, LOOP_END, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:20:0x002f, B:21:0x0038, B:23:0x003c, B:24:0x0044, B:26:0x004c, B:28:0x0050, B:31:0x005c, B:33:0x006c, B:35:0x0078, B:37:0x0082, B:41:0x0091, B:45:0x009e, B:46:0x00a1, B:49:0x00a6), top: B:62:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a6 A[Catch: all -> 0x001e, EDGE_INSN: B:49:0x00a6->B:50:0x00ab BREAK  A[LOOP:0: B:31:0x005c->B:45:0x009e], TRY_LEAVE, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:20:0x002f, B:21:0x0038, B:23:0x003c, B:24:0x0044, B:26:0x004c, B:28:0x0050, B:31:0x005c, B:33:0x006c, B:35:0x0078, B:37:0x0082, B:41:0x0091, B:45:0x009e, B:46:0x00a1, B:49:0x00a6), top: B:62:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00a6 A[SYNTHETIC] */
    private final l1 Q(k3 k3Var, b bVar, Object obj) {
        char c10;
        d0 d0Var2;
        cacheLookup: synchronized (this.f22558s) {
            try {
                d0 d0Var = this.G;
                d0Var2 = null;
                if (d0Var != null) {
                    if (!this.f22560u.C(this.H, bVar)) {
                        d0Var = null;
                    }
                    d0Var2 = d0Var;
                }
                if (d0Var2 == null) {
                    if (X(k3Var, obj)) {
                        return l1.IMMINENT;
                    }
                    if (obj != null && (obj instanceof u0)) {
                        Object objE = this.C.e(k3Var);
                        if (objE == null) {
                            z0.g.a(this.C, k3Var, obj);
                            break cacheLookup;
                        }
                        if (objE instanceof p.p0) {
                            p.p0 p0Var = (p.p0) objE;
                            Object[] objArr = p0Var.f15256b;
                            long[] jArr = p0Var.f15255a;
                            int length = jArr.length - 2;
                            if (length < 0) {
                                z0.g.a(this.C, k3Var, obj);
                                break cacheLookup;
                            }
                            int i10 = 0;
                            loop0: while (true) {
                                long j10 = jArr[i10];
                                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                                    for (int i12 = 0; i12 < i11; i12++) {
                                        if ((j10 & 255) < 128) {
                                            c10 = '\b';
                                            if (objArr[(i10 << 3) + i12] == f4.f22607a) {
                                                break loop0;
                                            }
                                        } else {
                                            c10 = '\b';
                                        }
                                        j10 >>= c10;
                                    }
                                    if (i11 == 8) {
                                        if (i10 == length) {
                                            i10++;
                                        }
                                    }
                                    z0.g.a(this.C, k3Var, obj);
                                    break;
                                }
                                if (i10 == length) {
                                    z0.g.a(this.C, k3Var, obj);
                                    break;
                                }
                                i10++;
                            }
                        } else {
                            if (objE != f4.f22607a) {
                                z0.g.a(this.C, k3Var, obj);
                                break cacheLookup;
                            }
                        }
                    } else {
                        z0.g.i(this.C, k3Var, f4.f22607a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (d0Var2 != null) {
            return d0Var2.Q(k3Var, bVar, obj);
        }
        this.f22555p.m(this);
        return p() ? l1.DEFERRED : l1.SCHEDULED;
    }

    private final void R(Object obj) {
        Object objE = this.f22561v.e(obj);
        if (objE == null) {
            return;
        }
        if (!(objE instanceof p.p0)) {
            k3 k3Var = (k3) objE;
            if (k3Var.v(obj) == l1.IMMINENT) {
                z0.g.a(this.B, obj, k3Var);
                return;
            }
            return;
        }
        p.p0 p0Var = (p.p0) objE;
        Object[] objArr = p0Var.f15256b;
        long[] jArr = p0Var.f15255a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        k3 k3Var2 = (k3) objArr[(i10 << 3) + i12];
                        if (k3Var2.v(obj) == l1.IMMINENT) {
                            z0.g.a(this.B, obj, k3Var2);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final j1.l S() {
        this.I.a();
        return null;
    }

    private final p.o0 W() {
        p.o0 o0Var = this.C;
        this.C = z0.g.d(null, 1, null);
        return o0Var;
    }

    private final boolean X(k3 k3Var, Object obj) {
        return p() && this.K.B1(k3Var, obj);
    }

    private final void l(Object obj, boolean z10) {
        Object objE = this.f22561v.e(obj);
        if (objE == null) {
            return;
        }
        if (!(objE instanceof p.p0)) {
            k3 k3Var = (k3) objE;
            if (z0.g.g(this.B, obj, k3Var) || k3Var.v(obj) == l1.IGNORED) {
                return;
            }
            if (!k3Var.w() || z10) {
                this.f22562w.h(k3Var);
                return;
            } else {
                this.f22563x.h(k3Var);
                return;
            }
        }
        p.p0 p0Var = (p.p0) objE;
        Object[] objArr = p0Var.f15256b;
        long[] jArr = p0Var.f15255a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        k3 k3Var2 = (k3) objArr[(i10 << 3) + i12];
                        if (!z0.g.g(this.B, obj, k3Var2) && k3Var2.v(obj) != l1.IGNORED) {
                            if (!k3Var2.w() || z10) {
                                this.f22562w.h(k3Var2);
                            } else {
                                this.f22563x.h(k3Var2);
                            }
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x023c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x023e A[LOOP:6: B:93:0x01ea->B:110:0x023e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:169:0x034d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:170:0x034f A[LOOP:10: B:152:0x0302->B:170:0x034f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:191:0x00c9 A[EDGE_INSN: B:191:0x00c9->B:37:0x00c9 BREAK  A[LOOP:2: B:23:0x0077->B:34:0x00b4], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x024b A[EDGE_INSN: B:199:0x024b->B:112:0x024b BREAK  A[LOOP:6: B:93:0x01ea->B:110:0x023e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0356 A[EDGE_INSN: B:205:0x0356->B:172:0x0356 BREAK  A[LOOP:10: B:152:0x0302->B:170:0x034f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0188 A[EDGE_INSN: B:214:0x0188->B:74:0x0188 BREAK  A[LOOP:13: B:61:0x014c->B:72:0x0180], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4 A[LOOP:2: B:23:0x0077->B:34:0x00b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:71:0x017e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0180 A[LOOP:13: B:61:0x014c->B:72:0x0180, LOOP_END] */
    private final void t(Set set, boolean z10) {
        long j10;
        long j11;
        long j12;
        char c10;
        long[] jArr;
        String str;
        long j13;
        boolean zA;
        long j14;
        long[] jArr2;
        int i10;
        long[] jArr3;
        int i11;
        int i12;
        long j15;
        boolean zD;
        int i13;
        long j16;
        long j17;
        long j18;
        int i14;
        char c11;
        Object obj = null;
        char c12 = 7;
        long j19 = -9187201950435737472L;
        if (set instanceof z0.e) {
            p.a1 a1VarE = ((z0.e) set).e();
            Object[] objArr = a1VarE.f15256b;
            long[] jArr4 = a1VarE.f15255a;
            int length = jArr4.length - 2;
            if (length >= 0) {
                int i15 = 0;
                j11 = 128;
                while (true) {
                    long j20 = jArr4[i15];
                    j12 = 255;
                    if ((((~j20) << c12) & j20 & j19) != j19) {
                        int i16 = 8 - ((~(i15 - length)) >>> 31);
                        int i17 = 0;
                        while (i17 < i16) {
                            if ((j20 & 255) < 128) {
                                Object obj2 = objArr[(i15 << 3) + i17];
                                j18 = j19;
                                if (obj2 instanceof k3) {
                                    ((k3) obj2).v(obj);
                                    j17 = j20;
                                    i14 = length;
                                } else {
                                    l(obj2, z10);
                                    Object objE = this.f22564y.e(obj2);
                                    if (objE == null) {
                                        j17 = j20;
                                        i14 = length;
                                    } else if (objE instanceof p.p0) {
                                        p.p0 p0Var = (p.p0) objE;
                                        Object[] objArr2 = p0Var.f15256b;
                                        long[] jArr5 = p0Var.f15255a;
                                        int length2 = jArr5.length - 2;
                                        if (length2 >= 0) {
                                            j17 = j20;
                                            int i18 = 0;
                                            while (true) {
                                                long j21 = jArr5[i18];
                                                i14 = length;
                                                int i19 = 8;
                                                if ((((~j21) << 7) & j21 & j18) != j18) {
                                                    int i20 = 8 - ((~(i18 - length2)) >>> 31);
                                                    int i21 = 0;
                                                    while (i21 < i20) {
                                                        if ((j21 & 255) < 128) {
                                                            c11 = '\b';
                                                            l((u0) objArr2[(i18 << 3) + i21], z10);
                                                        } else {
                                                            c11 = '\b';
                                                        }
                                                        j21 >>= c11;
                                                        i21++;
                                                        i19 = 8;
                                                    }
                                                    if (i20 != i19) {
                                                        break;
                                                    }
                                                    if (i18 != length2) {
                                                        break;
                                                    }
                                                    i18++;
                                                    length = i14;
                                                } else if (i18 != length2) {
                                                    break;
                                                } else {
                                                    i18++;
                                                    length = i14;
                                                }
                                            }
                                        } else {
                                            j17 = j20;
                                            i14 = length;
                                        }
                                    } else {
                                        j17 = j20;
                                        i14 = length;
                                        l((u0) objE, z10);
                                    }
                                    y8.n0 n0Var = y8.n0.f23721a;
                                }
                            } else {
                                j17 = j20;
                                j18 = j19;
                                i14 = length;
                            }
                            i17++;
                            length = i14;
                            j20 = j17 >> 8;
                            j19 = j18;
                            obj = null;
                        }
                        j10 = j19;
                        int i22 = length;
                        c10 = 7;
                        if (i16 != 8) {
                            break;
                        } else {
                            length = i22;
                        }
                    } else {
                        j10 = j19;
                        c10 = 7;
                    }
                    if (i15 == length) {
                        break;
                    }
                    i15++;
                    j19 = j10;
                    obj = null;
                    c12 = 7;
                }
            } else {
                j10 = -9187201950435737472L;
                j11 = 128;
                j12 = 255;
                c10 = 7;
            }
        } else {
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
            c10 = 7;
            for (Object obj3 : set) {
                if (obj3 instanceof k3) {
                    ((k3) obj3).v(null);
                } else {
                    l(obj3, z10);
                    Object objE2 = this.f22564y.e(obj3);
                    if (objE2 != null) {
                        if (objE2 instanceof p.p0) {
                            p.p0 p0Var2 = (p.p0) objE2;
                            Object[] objArr3 = p0Var2.f15256b;
                            long[] jArr6 = p0Var2.f15255a;
                            int length3 = jArr6.length - 2;
                            if (length3 >= 0) {
                                int i23 = 0;
                                while (true) {
                                    long j22 = jArr6[i23];
                                    if ((((~j22) << 7) & j22 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i23 != length3) {
                                            break;
                                        }
                                        i23++;
                                    } else {
                                        int i24 = 8 - ((~(i23 - length3)) >>> 31);
                                        for (int i25 = 0; i25 < i24; i25++) {
                                            if ((j22 & 255) < 128) {
                                                l((u0) objArr3[(i23 << 3) + i25], z10);
                                            }
                                            j22 >>= 8;
                                        }
                                        if (i24 != 8) {
                                            break;
                                        } else if (i23 != length3) {
                                            break;
                                        } else {
                                            i23++;
                                        }
                                    }
                                }
                            }
                        } else {
                            l((u0) objE2, z10);
                        }
                    }
                    y8.n0 n0Var2 = y8.n0.f23721a;
                }
            }
        }
        p.p0 p0Var3 = this.f22563x;
        p.p0 p0Var4 = this.f22562w;
        String str2 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>";
        if (!z10 || !p0Var3.e()) {
            if (p0Var4.e()) {
                p.o0 o0Var = this.f22561v;
                long[] jArr7 = o0Var.f15415a;
                int length4 = jArr7.length - 2;
                if (length4 >= 0) {
                    int i26 = 0;
                    while (true) {
                        long j23 = jArr7[i26];
                        if ((((~j23) << c10) & j23 & j10) != j10) {
                            int i27 = 8 - ((~(i26 - length4)) >>> 31);
                            int i28 = 0;
                            while (i28 < i27) {
                                if ((j23 & j12) < j11) {
                                    int i29 = (i26 << 3) + i28;
                                    Object obj4 = o0Var.f15416b[i29];
                                    Object obj5 = o0Var.f15417c[i29];
                                    if (obj5 instanceof p.p0) {
                                        m9.t.c(obj5, str2);
                                        p.p0 p0Var5 = (p.p0) obj5;
                                        Object[] objArr4 = p0Var5.f15256b;
                                        long[] jArr8 = p0Var5.f15255a;
                                        int length5 = jArr8.length - 2;
                                        if (length5 >= 0) {
                                            int i30 = 0;
                                            while (true) {
                                                long j24 = jArr8[i30];
                                                j13 = j23;
                                                if ((((~j24) << c10) & j24 & j10) != j10) {
                                                    int i31 = 8 - ((~(i30 - length5)) >>> 31);
                                                    int i32 = 0;
                                                    while (i32 < i31) {
                                                        if ((j24 & j12) < j11) {
                                                            j14 = j24;
                                                            int i33 = (i30 << 3) + i32;
                                                            if (p0Var4.a((k3) objArr4[i33])) {
                                                                p0Var5.A(i33);
                                                            }
                                                        } else {
                                                            j14 = j24;
                                                        }
                                                        i32++;
                                                        j24 = j14 >> 8;
                                                    }
                                                    if (i31 != 8) {
                                                        break;
                                                    }
                                                    if (i30 != length5) {
                                                        break;
                                                    }
                                                    i30++;
                                                    j23 = j13;
                                                } else if (i30 != length5) {
                                                    break;
                                                } else {
                                                    i30++;
                                                    j23 = j13;
                                                }
                                            }
                                        } else {
                                            j13 = j23;
                                        }
                                        zA = p0Var5.d();
                                    } else {
                                        j13 = j23;
                                        m9.t.c(obj5, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                        zA = p0Var4.a((k3) obj5);
                                    }
                                    if (zA) {
                                        o0Var.v(i29);
                                    }
                                } else {
                                    jArr7 = jArr7;
                                    str2 = str2;
                                    j13 = j23;
                                }
                                j23 = j13 >> 8;
                                i28++;
                                jArr7 = jArr7;
                                str2 = str2;
                            }
                            jArr = jArr7;
                            str = str2;
                            if (i27 != 8) {
                                break;
                            }
                        } else {
                            jArr = jArr7;
                            str = str2;
                        }
                        if (i26 == length4) {
                            break;
                        }
                        i26++;
                        jArr7 = jArr;
                        str2 = str;
                    }
                }
                E();
                p0Var4.m();
                return;
            }
            return;
        }
        p.o0 o0Var2 = this.f22561v;
        long[] jArr9 = o0Var2.f15415a;
        int length6 = jArr9.length - 2;
        if (length6 >= 0) {
            int i34 = 0;
            while (true) {
                long j25 = jArr9[i34];
                if ((((~j25) << c10) & j25 & j10) != j10) {
                    int i35 = 8 - ((~(i34 - length6)) >>> 31);
                    int i36 = 0;
                    while (i36 < i35) {
                        if ((j25 & j12) < j11) {
                            int i37 = (i34 << 3) + i36;
                            Object obj6 = o0Var2.f15416b[i37];
                            Object obj7 = o0Var2.f15417c[i37];
                            if (obj7 instanceof p.p0) {
                                m9.t.c(obj7, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                p.p0 p0Var6 = (p.p0) obj7;
                                Object[] objArr5 = p0Var6.f15256b;
                                long[] jArr10 = p0Var6.f15255a;
                                jArr3 = jArr9;
                                int length7 = jArr10.length - 2;
                                if (length7 >= 0) {
                                    j15 = j25;
                                    int i38 = 0;
                                    while (true) {
                                        long j26 = jArr10[i38];
                                        i11 = length6;
                                        i12 = i34;
                                        if ((((~j26) << c10) & j26 & j10) != j10) {
                                            int i39 = 8 - ((~(i38 - length7)) >>> 31);
                                            for (int i40 = 0; i40 < i39; i40 = i13 + 1) {
                                                if ((j26 & j12) < j11) {
                                                    i13 = i40;
                                                    int i41 = (i38 << 3) + i13;
                                                    j16 = j26;
                                                    k3 k3Var = (k3) objArr5[i41];
                                                    if (p0Var3.a(k3Var) || p0Var4.a(k3Var)) {
                                                        p0Var6.A(i41);
                                                    }
                                                } else {
                                                    i13 = i40;
                                                    j16 = j26;
                                                }
                                                j26 = j16 >> 8;
                                            }
                                            if (i39 != 8) {
                                                break;
                                            }
                                            if (i38 != length7) {
                                                break;
                                            }
                                            i38++;
                                            length6 = i11;
                                            i34 = i12;
                                        } else if (i38 != length7) {
                                            break;
                                        } else {
                                            i38++;
                                            length6 = i11;
                                            i34 = i12;
                                        }
                                    }
                                } else {
                                    i11 = length6;
                                    i12 = i34;
                                    j15 = j25;
                                }
                                zD = p0Var6.d();
                            } else {
                                jArr3 = jArr9;
                                i11 = length6;
                                i12 = i34;
                                j15 = j25;
                                m9.t.c(obj7, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                k3 k3Var2 = (k3) obj7;
                                zD = p0Var3.a(k3Var2) || p0Var4.a(k3Var2);
                            }
                            if (zD) {
                                o0Var2.v(i37);
                            }
                        } else {
                            jArr3 = jArr9;
                            i11 = length6;
                            i12 = i34;
                            j15 = j25;
                        }
                        j25 = j15 >> 8;
                        i36++;
                        length6 = i11;
                        jArr9 = jArr3;
                        i34 = i12;
                    }
                    jArr2 = jArr9;
                    int i42 = length6;
                    int i43 = i34;
                    if (i35 != 8) {
                        break;
                    }
                    length6 = i42;
                    i10 = i43;
                } else {
                    jArr2 = jArr9;
                    i10 = i34;
                }
                if (i10 == length6) {
                    break;
                }
                i34 = i10 + 1;
                jArr9 = jArr2;
            }
        }
        p0Var3.m();
        E();
    }

    private final void v(y0.a aVar) {
        e eVarD;
        f1.p pVarE;
        long[] jArr;
        long[] jArr2;
        long j10;
        long j11;
        boolean zD;
        long[] jArr3;
        this.J.r(this.f22559t, this.K.K0());
        try {
            if (aVar.c()) {
                try {
                    if (this.A.c() && this.F == null) {
                        this.J.j();
                    }
                } finally {
                    this.J.i();
                }
            } else {
                f1.w wVar = f1.w.f9977a;
                Object objA = wVar.a("Compose:applyChanges");
                try {
                    v2 v2Var = this.F;
                    if (v2Var == null || (eVarD = v2Var.d()) == null) {
                        eVarD = this.f22556q;
                    }
                    v2 v2Var2 = this.F;
                    if (v2Var2 == null || (pVarE = v2Var2.e()) == null) {
                        pVarE = this.J;
                    }
                    eVarD.f();
                    m4 m4VarE = this.f22560u.E();
                    try {
                        aVar.b(eVarD, m4VarE, pVarE, this.K.K0());
                        y8.n0 n0Var = y8.n0.f23721a;
                        m4VarE.J(true);
                        eVarD.k();
                        wVar.b(objA);
                        this.J.m();
                        this.J.n();
                        if (this.D) {
                            Object objA2 = wVar.a("Compose:unobserve");
                            try {
                                this.D = false;
                                p.o0 o0Var = this.f22561v;
                                long[] jArr4 = o0Var.f15415a;
                                int length = jArr4.length - 2;
                                if (length >= 0) {
                                    int i10 = 0;
                                    while (true) {
                                        long j12 = jArr4[i10];
                                        long j13 = -9187201950435737472L;
                                        if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                                            int i12 = 0;
                                            while (i12 < i11) {
                                                if ((j12 & 255) < 128) {
                                                    int i13 = (i10 << 3) + i12;
                                                    Object obj = o0Var.f15416b[i13];
                                                    Object obj2 = o0Var.f15417c[i13];
                                                    j11 = j13;
                                                    if (obj2 instanceof p.p0) {
                                                        m9.t.c(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap>");
                                                        p.p0 p0Var = (p.p0) obj2;
                                                        Object[] objArr = p0Var.f15256b;
                                                        long[] jArr5 = p0Var.f15255a;
                                                        int length2 = jArr5.length - 2;
                                                        if (length2 >= 0) {
                                                            j10 = j12;
                                                            int i14 = 0;
                                                            while (true) {
                                                                long j14 = jArr5[i14];
                                                                Object[] objArr2 = objArr;
                                                                long[] jArr6 = jArr5;
                                                                if ((((~j14) << 7) & j14 & j11) != j11) {
                                                                    int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                                                    int i16 = 0;
                                                                    while (i16 < i15) {
                                                                        if ((j14 & 255) < 128) {
                                                                            jArr3 = jArr4;
                                                                            int i17 = (i14 << 3) + i16;
                                                                            if (!((k3) objArr2[i17]).u()) {
                                                                                p0Var.A(i17);
                                                                            }
                                                                        } else {
                                                                            jArr3 = jArr4;
                                                                        }
                                                                        j14 >>= 8;
                                                                        i16++;
                                                                        jArr4 = jArr3;
                                                                    }
                                                                    jArr2 = jArr4;
                                                                    if (i15 != 8) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    jArr2 = jArr4;
                                                                }
                                                                if (i14 == length2) {
                                                                    break;
                                                                }
                                                                i14++;
                                                                objArr = objArr2;
                                                                jArr5 = jArr6;
                                                                jArr4 = jArr2;
                                                            }
                                                        } else {
                                                            jArr2 = jArr4;
                                                            j10 = j12;
                                                        }
                                                        zD = p0Var.d();
                                                    } else {
                                                        jArr2 = jArr4;
                                                        j10 = j12;
                                                        m9.t.c(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap");
                                                        zD = !((k3) obj2).u();
                                                    }
                                                    if (zD) {
                                                        o0Var.v(i13);
                                                    }
                                                } else {
                                                    jArr2 = jArr4;
                                                    j10 = j12;
                                                    j11 = j13;
                                                }
                                                j12 = j10 >> 8;
                                                i12++;
                                                j13 = j11;
                                                jArr4 = jArr2;
                                            }
                                            jArr = jArr4;
                                            if (i11 != 8) {
                                                break;
                                            }
                                        } else {
                                            jArr = jArr4;
                                        }
                                        if (i10 == length) {
                                            break;
                                        }
                                        i10++;
                                        jArr4 = jArr;
                                    }
                                }
                                E();
                                y8.n0 n0Var2 = y8.n0.f23721a;
                                f1.w.f9977a.b(objA2);
                            } catch (Throwable th) {
                                f1.w.f9977a.b(objA2);
                                throw th;
                            }
                        }
                        try {
                            if (this.A.c() && this.F == null) {
                                this.J.j();
                            }
                        } finally {
                            this.J.i();
                        }
                    } catch (Throwable th2) {
                        m4VarE.J(false);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    f1.w.f9977a.b(objA);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            try {
                if (this.A.c() && this.F == null) {
                    this.J.j();
                }
                throw th4;
            } finally {
                this.J.i();
            }
        }
    }

    @Override // x0.r0
    public void A() {
        synchronized (this.f22558s) {
            try {
                this.K.h0();
                if (!this.f22559t.isEmpty()) {
                    f1.p pVar = this.J;
                    try {
                        pVar.r(this.f22559t, this.K.K0());
                        pVar.j();
                        pVar.i();
                    } catch (Throwable th) {
                        pVar.i();
                        throw th;
                    }
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th2) {
                try {
                    if (!this.f22559t.isEmpty()) {
                        f1.p pVar2 = this.J;
                        try {
                            pVar2.r(this.f22559t, this.K.K0());
                            pVar2.j();
                        } finally {
                            pVar2.i();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    z();
                    throw th3;
                }
            }
        }
    }

    @Override // x0.r0
    public void B(y1 y1Var) {
        f1.p pVar = this.J;
        try {
            pVar.r(this.f22559t, this.K.K0());
            m4 m4VarE = y1Var.a().E();
            try {
                y.O(m4VarE, this.J);
                y8.n0 n0Var = y8.n0.f23721a;
                m4VarE.J(true);
                pVar.m();
                pVar.i();
            } catch (Throwable th) {
                m4VarE.J(false);
                throw th;
            }
        } catch (Throwable th2) {
            pVar.i();
            throw th2;
        }
    }

    @Override // x0.r0
    public boolean C() {
        synchronized (this.f22558s) {
            v2 v2Var = this.F;
            if (v2Var != null && !v2Var.f()) {
                v2Var.h();
                return false;
            }
            J();
            try {
                p.o0 o0VarW = W();
                try {
                    boolean zD1 = this.K.d1(o0VarW, this.E);
                    if (!zD1) {
                        K();
                    }
                    return zD1;
                } catch (Throwable th) {
                    this.C = o0VarW;
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    if (!this.f22559t.isEmpty()) {
                        f1.p pVar = this.J;
                        try {
                            pVar.r(this.f22559t, this.K.K0());
                            pVar.j();
                        } finally {
                            pVar.i();
                        }
                    }
                    throw th2;
                } catch (Throwable th3) {
                    z();
                    throw th3;
                }
            }
        }
    }

    @Override // x0.r0
    public void D() {
        synchronized (this.f22558s) {
            try {
                for (Object obj : this.f22560u.x()) {
                    k3 k3Var = obj instanceof k3 ? (k3) obj : null;
                    if (k3Var != null) {
                        k3Var.invalidate();
                    }
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final m0 O() {
        return this.I;
    }

    public final j4 P() {
        return this.f22560u;
    }

    public final void T(p.a1 a1Var) {
        this.F = null;
        if (a1Var != null) {
            this.J.q(a1Var);
            this.N = 2;
        }
    }

    public final void U(u0 u0Var) {
        if (z0.g.e(this.f22561v, u0Var)) {
            return;
        }
        z0.g.h(this.f22564y, u0Var);
    }

    public final void V(Object obj, k3 k3Var) {
        z0.g.g(this.f22561v, obj, k3Var);
    }

    public final void Y() {
        synchronized (this.f22558s) {
            L();
            p.o0 o0VarW = W();
            try {
                this.K.D1(o0VarW);
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                this.C = o0VarW;
                throw th;
            }
        }
    }

    @Override // x0.z
    public void a() {
        synchronized (this.f22558s) {
            try {
                if (this.K.V0()) {
                    a3.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (this.N != 3) {
                    this.N = 3;
                    this.O = h.f22614a.a();
                    y0.a aVarJ0 = this.K.J0();
                    if (aVarJ0 != null) {
                        v(aVarJ0);
                    }
                    boolean z10 = this.f22560u.w() > 0;
                    if (z10 || !this.f22559t.isEmpty()) {
                        f1.p pVar = this.J;
                        try {
                            pVar.r(this.f22559t, this.K.K0());
                            if (z10) {
                                this.f22556q.f();
                                m4 m4VarE = this.f22560u.E();
                                try {
                                    y.O(m4VarE, this.J);
                                    y8.n0 n0Var = y8.n0.f23721a;
                                    m4VarE.J(true);
                                    this.f22556q.clear();
                                    this.f22556q.k();
                                    pVar.m();
                                } catch (Throwable th) {
                                    m4VarE.J(false);
                                    throw th;
                                }
                            }
                            pVar.j();
                            pVar.i();
                        } catch (Throwable th2) {
                            pVar.i();
                            throw th2;
                        }
                    }
                    this.K.r0();
                }
                y8.n0 n0Var2 = y8.n0.f23721a;
            } catch (Throwable th3) {
                throw th3;
            }
        }
        this.f22555p.v(this);
    }

    @Override // x0.r0, x0.m3
    public void b(Object obj) {
        k3 k3VarI0;
        char c10;
        if (N() || (k3VarI0 = this.K.I0()) == null) {
            return;
        }
        k3VarI0.O(true);
        boolean z10 = k3VarI0.z(obj);
        S();
        if (z10) {
            return;
        }
        if (obj instanceof h1.n0) {
            ((h1.n0) obj).s(h1.h.a(1));
        }
        z0.g.a(this.f22561v, obj, k3VarI0);
        if (obj instanceof u0) {
            u0 u0Var = (u0) obj;
            u0.a aVarQ = u0Var.q();
            z0.g.h(this.f22564y, obj);
            p.r0 r0VarB = aVarQ.b();
            Object[] objArr = r0VarB.f15376b;
            long[] jArr = r0VarB.f15375a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((j10 & 255) < 128) {
                                h1.m0 m0Var = (h1.m0) objArr[(i10 << 3) + i12];
                                if (m0Var instanceof h1.n0) {
                                    c10 = '\b';
                                    ((h1.n0) m0Var).s(h1.h.a(1));
                                } else {
                                    c10 = '\b';
                                }
                                z0.g.a(this.f22564y, m0Var, obj);
                            } else {
                                c10 = '\b';
                            }
                            j10 >>= c10;
                        }
                        if (i11 != 8) {
                            break;
                        }
                    }
                    if (i10 == length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
            k3VarI0.y(u0Var, aVarQ.a());
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005d A[LOOP:0: B:7:0x001a->B:21:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0081 A[SYNTHETIC] */
    @Override // x0.r0
    public boolean c(Set set) {
        if (set instanceof z0.e) {
            p.a1 a1VarE = ((z0.e) set).e();
            Object[] objArr = a1VarE.f15256b;
            long[] jArr = a1VarE.f15255a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                loop0: while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                Object obj = objArr[(i10 << 3) + i12];
                                if (z0.g.e(this.f22561v, obj) || z0.g.e(this.f22564y, obj)) {
                                    break loop0;
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i11 == 8) {
                            if (i10 != length) {
                                i10++;
                            }
                        }
                    } else if (i10 != length) {
                        i10++;
                    }
                }
                return true;
            }
        } else {
            for (Object obj2 : set) {
                if (z0.g.e(this.f22561v, obj2) || z0.g.e(this.f22564y, obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // x0.r2
    public u2 d(l9.p pVar) {
        F();
        M();
        return H(true, pVar);
    }

    @Override // x0.d4
    public void deactivate() {
        synchronized (this.f22558s) {
            try {
                if (!(this.F == null)) {
                    a3.b("Deactivate is not supported while pausable composition is in progress");
                }
                boolean z10 = this.f22560u.w() > 0;
                if (z10 || !this.f22559t.isEmpty()) {
                    f1.w wVar = f1.w.f9977a;
                    Object objA = wVar.a("Compose:deactivate");
                    try {
                        f1.p pVar = this.J;
                        try {
                            pVar.r(this.f22559t, this.K.K0());
                            if (z10) {
                                this.f22556q.f();
                                m4 m4VarE = this.f22560u.E();
                                try {
                                    y.v(m4VarE, this.J);
                                    y8.n0 n0Var = y8.n0.f23721a;
                                    m4VarE.J(true);
                                    this.f22556q.k();
                                    pVar.m();
                                } catch (Throwable th) {
                                    m4VarE.J(false);
                                    throw th;
                                }
                            }
                            pVar.j();
                            pVar.i();
                            y8.n0 n0Var2 = y8.n0.f23721a;
                            wVar.b(objA);
                        } catch (Throwable th2) {
                            pVar.i();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        f1.w.f9977a.b(objA);
                        throw th3;
                    }
                }
                z0.g.b(this.f22561v);
                z0.g.b(this.f22564y);
                z0.g.b(this.C);
                this.f22565z.a();
                this.A.a();
                this.K.q0();
                this.N = 1;
                y8.n0 n0Var3 = y8.n0.f23721a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // x0.r0
    public void e() {
        synchronized (this.f22558s) {
            try {
                if (this.A.d()) {
                    v(this.A);
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                try {
                    if (!this.f22559t.isEmpty()) {
                        f1.p pVar = this.J;
                        try {
                            pVar.r(this.f22559t, this.K.K0());
                            pVar.j();
                        } finally {
                            pVar.i();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    z();
                    throw th2;
                }
            }
        }
    }

    @Override // x0.m3
    public l1 f(k3 k3Var, Object obj) {
        d0 d0Var;
        if (k3Var.j()) {
            k3Var.F(true);
        }
        b bVarH = k3Var.h();
        if (bVarH == null || !bVarH.b()) {
            return l1.IGNORED;
        }
        if (!this.f22560u.F(bVarH)) {
            synchronized (this.f22558s) {
                d0Var = this.G;
            }
            return (d0Var == null || !d0Var.X(k3Var, obj)) ? l1.IGNORED : l1.IMMINENT;
        }
        if (!k3Var.i()) {
            return l1.IGNORED;
        }
        l1 l1VarQ = Q(k3Var, bVarH, obj);
        if (l1VarQ != l1.IGNORED) {
            S();
        }
        return l1VarQ;
    }

    @Override // x0.m3
    public void g(k3 k3Var) {
        this.D = true;
        S();
    }

    @Override // x0.r0
    public void h(l9.p pVar) {
        try {
            synchronized (this.f22558s) {
                J();
                p.o0 o0VarW = W();
                try {
                    this.K.k0(o0VarW, pVar, this.E);
                    y8.n0 n0Var = y8.n0.f23721a;
                } catch (Throwable th) {
                    this.C = o0VarW;
                    throw th;
                }
            }
        } catch (Throwable th2) {
            try {
                if (!this.f22559t.isEmpty()) {
                    f1.p pVar2 = this.J;
                    try {
                        pVar2.r(this.f22559t, this.K.K0());
                        pVar2.j();
                    } finally {
                        pVar2.i();
                    }
                }
                throw th2;
            } catch (Throwable th3) {
                z();
                throw th3;
            }
        }
    }

    @Override // x0.r0
    public h4 j(h4 h4Var) {
        h4 h4Var2 = this.E;
        this.E = h4Var;
        return h4Var2;
    }

    @Override // x0.z
    public boolean k() {
        return this.N == 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // x0.r0
    public void m(Set set) {
        Object obj;
        Object objY;
        do {
            obj = this.f22557r.get();
            if (obj == null || m9.t.a(obj, e0.c())) {
                objY = set;
            } else if (obj instanceof Set) {
                Set[] setArray = new Set[2];
                ((Object[]) setArray)[0] = obj;
                setArray[1] = set;
                objY = setArray;
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.f22557r).toString());
                }
                m9.t.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                objY = z8.n.y((Set[]) obj, set);
            }
        } while (!s.e1.a(this.f22557r, obj, objY));
        if (obj == null) {
            synchronized (this.f22558s) {
                K();
                y8.n0 n0Var = y8.n0.f23721a;
            }
        }
    }

    @Override // x0.r0
    public void n() {
        synchronized (this.f22558s) {
            try {
                v(this.f22565z);
                K();
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                try {
                    if (!this.f22559t.isEmpty()) {
                        f1.p pVar = this.J;
                        try {
                            pVar.r(this.f22559t, this.K.K0());
                            pVar.j();
                        } finally {
                            pVar.i();
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    z();
                    throw th2;
                }
            }
        }
    }

    @Override // x0.r0
    public void o(l9.a aVar) {
        this.K.b1(aVar);
    }

    @Override // x0.r0
    public boolean p() {
        return this.K.V0();
    }

    @Override // x0.r2
    public u2 q(l9.p pVar) {
        return H(F(), pVar);
    }

    @Override // x0.r0
    public void r(List list) {
        int size = list.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                z10 = true;
                break;
            } else if (!m9.t.a(((z1) ((y8.v) list.get(i10)).c()).b(), this)) {
                break;
            } else {
                i10++;
            }
        }
        if (!z10) {
            y.t("Check failed");
        }
        try {
            this.K.R0(list);
            y8.n0 n0Var = y8.n0.f23721a;
        } catch (Throwable th) {
            try {
                if (!this.f22559t.isEmpty()) {
                    f1.p pVar = this.J;
                    try {
                        pVar.r(this.f22559t, this.K.K0());
                        pVar.j();
                    } finally {
                        pVar.i();
                    }
                }
                throw th;
            } catch (Throwable th2) {
                z();
                throw th2;
            }
        }
    }

    @Override // x0.z
    public void s(l9.p pVar) {
        boolean zF = F();
        M();
        if (zF) {
            I(pVar);
        } else {
            G(pVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x005d A[Catch: all -> 0x0053, LOOP:0: B:11:0x0023->B:23:0x005d, LOOP_END, TryCatch #0 {all -> 0x0053, blocks: (B:4:0x0005, B:6:0x0012, B:8:0x0016, B:11:0x0023, B:13:0x0033, B:15:0x003f, B:17:0x0048, B:20:0x0055, B:23:0x005d, B:24:0x0060, B:25:0x0065), top: B:30:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0065 A[EDGE_INSN: B:33:0x0065->B:25:0x0065 BREAK  A[LOOP:0: B:11:0x0023->B:23:0x005d], SYNTHETIC] */
    @Override // x0.r0
    public void u(Object obj) {
        synchronized (this.f22558s) {
            try {
                R(obj);
                Object objE = this.f22564y.e(obj);
                if (objE != null) {
                    if (objE instanceof p.p0) {
                        p.p0 p0Var = (p.p0) objE;
                        Object[] objArr = p0Var.f15256b;
                        long[] jArr = p0Var.f15255a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i10 = 0;
                            while (true) {
                                long j10 = jArr[i10];
                                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i10 != length) {
                                        break;
                                    }
                                    i10++;
                                } else {
                                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                                    for (int i12 = 0; i12 < i11; i12++) {
                                        if ((255 & j10) < 128) {
                                            R((u0) objArr[(i10 << 3) + i12]);
                                        }
                                        j10 >>= 8;
                                    }
                                    if (i11 != 8) {
                                        break;
                                    } else if (i10 != length) {
                                        break;
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                        }
                    } else {
                        R((u0) objE);
                    }
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // x0.z
    public boolean w() {
        boolean z10;
        synchronized (this.f22558s) {
            z10 = z0.g.f(this.C) > 0;
        }
        return z10;
    }

    @Override // x0.d4
    public void x(l9.p pVar) {
        F();
        M();
        I(pVar);
    }

    @Override // x0.r0
    public Object y(r0 r0Var, int i10, l9.a aVar) {
        if (r0Var == null || m9.t.a(r0Var, this) || i10 < 0) {
            return aVar.b();
        }
        this.G = (d0) r0Var;
        this.H = i10;
        try {
            return aVar.b();
        } finally {
            this.G = null;
            this.H = 0;
        }
    }

    @Override // x0.r0
    public void z() {
        this.f22557r.set(null);
        this.f22565z.a();
        this.A.a();
        if (this.f22559t.isEmpty()) {
            return;
        }
        f1.p pVar = this.J;
        try {
            pVar.r(this.f22559t, this.K.K0());
            pVar.j();
        } finally {
            pVar.i();
        }
    }

    public /* synthetic */ d0(a0 a0Var, e eVar, c9.i iVar, int i10, m9.k kVar) {
        this(a0Var, eVar, (i10 & 4) != 0 ? null : iVar);
    }
}

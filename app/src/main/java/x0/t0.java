package x0;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class t0 extends h1.n0 implements u0 {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final l9.a f22803q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final z4 f22804r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f22805s = new a(h1.w.M().i());

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends h1.o0 implements u0.a {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final C0391a f22806h = new C0391a(null);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final int f22807i = 8;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final Object f22808j = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f22809c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f22810d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private p.r0 f22811e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Object f22812f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f22813g;

        /* JADX INFO: renamed from: x0.t0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0391a {
            public /* synthetic */ C0391a(m9.k kVar) {
                this();
            }

            public final Object a() {
                return a.f22808j;
            }

            private C0391a() {
            }
        }

        public a(long j10) {
            super(j10);
            this.f22811e = p.s0.a();
            this.f22812f = f22808j;
        }

        @Override // x0.u0.a
        public Object a() {
            return this.f22812f;
        }

        @Override // x0.u0.a
        public p.r0 b() {
            return this.f22811e;
        }

        @Override // h1.o0
        public void c(h1.o0 o0Var) {
            m9.t.c(o0Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
            a aVar = (a) o0Var;
            m(aVar.b());
            this.f22812f = aVar.f22812f;
            this.f22813g = aVar.f22813g;
        }

        @Override // h1.o0
        public h1.o0 d(long j10) {
            return new a(j10);
        }

        public final Object j() {
            return this.f22812f;
        }

        public final boolean k(u0 u0Var, h1.l lVar) {
            boolean z10;
            boolean z11;
            synchronized (h1.w.O()) {
                z10 = true;
                z11 = (this.f22809c == lVar.i() && this.f22810d == lVar.j()) ? false : true;
            }
            if (this.f22812f == f22808j || (z11 && this.f22813g != l(u0Var, lVar))) {
                z10 = false;
            }
            if (!z10 || !z11) {
                return z10;
            }
            synchronized (h1.w.O()) {
                this.f22809c = lVar.i();
                this.f22810d = lVar.j();
                y8.n0 n0Var = y8.n0.f23721a;
            }
            return z10;
        }

        /* JADX WARN: Code duplicated, block: B:44:0x00c6 A[DONT_GENERATE, LOOP:3: B:43:0x00c4->B:44:0x00c6, LOOP_END] */
        public final int l(u0 u0Var, h1.l lVar) {
            p.r0 r0VarB;
            int i10;
            int iA;
            char c10;
            synchronized (h1.w.O()) {
                r0VarB = b();
            }
            char c11 = 7;
            if (!r0VarB.h()) {
                return 7;
            }
            z0.c cVarB = a5.b();
            Object[] objArr = cVarB.f24249p;
            int iN = cVarB.n();
            for (int i11 = 0; i11 < iN; i11++) {
                ((v0) objArr[i11]).a(u0Var);
            }
            try {
                Object[] objArr2 = r0VarB.f15376b;
                int[] iArr = r0VarB.f15377c;
                long[] jArr = r0VarB.f15375a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    iA = 7;
                    while (true) {
                        long j10 = jArr[i12];
                        if ((((~j10) << c11) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((j10 & 255) < 128) {
                                    int i15 = (i12 << 3) + i14;
                                    h1.m0 m0Var = (h1.m0) objArr2[i15];
                                    c10 = '\b';
                                    if (iArr[i15] == 1) {
                                        h1.o0 o0VarU = m0Var instanceof t0 ? ((t0) m0Var).u(lVar) : h1.w.L(m0Var.e(), lVar);
                                        iA = (((iA * 31) + f1.s.a(o0VarU)) * 31) + p.r.a(o0VarU.f());
                                    }
                                } else {
                                    c10 = '\b';
                                }
                                j10 >>= c10;
                            }
                            if (i13 != 8) {
                                break;
                            }
                        }
                        if (i12 != length) {
                            i12++;
                            c11 = 7;
                        } else {
                            i10 = iA;
                        }
                    }
                    y8.n0 n0Var = y8.n0.f23721a;
                    return iA;
                }
                i10 = 7;
                iA = i10;
                y8.n0 n0Var2 = y8.n0.f23721a;
                return iA;
            } finally {
                Object[] objArr3 = cVarB.f24249p;
                int iN2 = cVarB.n();
                for (int i16 = 0; i16 < iN2; i16++) {
                    ((v0) objArr3[i16]).b(u0Var);
                }
            }
        }

        public void m(p.r0 r0Var) {
            this.f22811e = r0Var;
        }

        public final void n(Object obj) {
            this.f22812f = obj;
        }

        public final void o(int i10) {
            this.f22813g = i10;
        }

        public final void p(long j10) {
            this.f22809c = j10;
        }

        public final void q(int i10) {
            this.f22810d = i10;
        }
    }

    public t0(l9.a aVar, z4 z4Var) {
        this.f22803q = aVar;
        this.f22804r = z4Var;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ac A[Catch: all -> 0x0043, LOOP:1: B:16:0x0056->B:30:0x00ac, LOOP_END, TryCatch #2 {all -> 0x0043, blocks: (B:8:0x0026, B:10:0x0036, B:13:0x0046, B:16:0x0056, B:18:0x0069, B:20:0x0074, B:22:0x007e, B:24:0x0097, B:26:0x009d, B:30:0x00ac, B:31:0x00b2), top: B:87:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x00b2 A[EDGE_INSN: B:92:0x00b2->B:31:0x00b2 BREAK  A[LOOP:1: B:16:0x0056->B:30:0x00ac], SYNTHETIC] */
    private final a v(a aVar, h1.l lVar, boolean z10, l9.a aVar2) {
        h1.l.a aVar3;
        z4 z4VarC;
        char c10;
        a aVar4 = aVar;
        int i10 = 0;
        if (!aVar4.k(this, lVar)) {
            final p.k0 k0Var = new p.k0(0, 1, null);
            f1.j jVar = (f1.j) b5.a().a();
            if (jVar == null) {
                jVar = new f1.j(0);
                b5.a().b(jVar);
            }
            final int iA = jVar.a();
            z0.c cVarB = a5.b();
            Object[] objArr = cVarB.f24249p;
            int iN = cVarB.n();
            for (int i11 = 0; i11 < iN; i11++) {
                ((v0) objArr[i11]).a(this);
            }
            try {
                jVar.b(iA + 1);
                Object objG = h1.l.f11412e.g(new __NativeAlias_s0_r971(this, jVar, k0Var, iA), null, aVar2);
                jVar.b(iA);
                Object[] objArr2 = cVarB.f24249p;
                int iN2 = cVarB.n();
                for (int i12 = 0; i12 < iN2; i12++) {
                    ((v0) objArr2[i12]).b(this);
                }
                synchronized (h1.w.O()) {
                    try {
                        aVar3 = h1.l.f11412e;
                        h1.l lVarC = aVar3.c();
                        if (aVar4.j() == a.f22806h.a() || (z4VarC = c()) == null || !z4VarC.a(objG, aVar4.j())) {
                            aVar4 = (a) h1.w.V(this.f22805s, this, lVarC);
                            aVar4.m(k0Var);
                            aVar4.o(aVar4.l(this, lVarC));
                            aVar4.n(objG);
                        } else {
                            aVar4.m(k0Var);
                            aVar4.o(aVar4.l(this, lVarC));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                f1.j jVar2 = (f1.j) b5.a().a();
                if (jVar2 == null || jVar2.a() != 0) {
                    return aVar4;
                }
                aVar3.f();
                synchronized (h1.w.O()) {
                    h1.l lVarC2 = aVar3.c();
                    aVar4.p(lVarC2.i());
                    aVar4.q(lVarC2.j());
                    y8.n0 n0Var = y8.n0.f23721a;
                }
                return aVar4;
            } catch (Throwable th2) {
                Object[] objArr3 = cVarB.f24249p;
                int iN3 = cVarB.n();
                for (int i13 = 0; i13 < iN3; i13++) {
                    ((v0) objArr3[i13]).b(this);
                }
                throw th2;
            }
        }
        if (z10) {
            z0.c cVarB2 = a5.b();
            Object[] objArr4 = cVarB2.f24249p;
            int iN4 = cVarB2.n();
            for (int i14 = 0; i14 < iN4; i14++) {
                ((v0) objArr4[i14]).a(this);
            }
            try {
                p.r0 r0VarB = aVar4.b();
                f1.j jVar3 = (f1.j) b5.a().a();
                if (jVar3 == null) {
                    jVar3 = new f1.j(0);
                    b5.a().b(jVar3);
                }
                int iA2 = jVar3.a();
                Object[] objArr5 = r0VarB.f15376b;
                int[] iArr = r0VarB.f15377c;
                long[] jArr = r0VarB.f15375a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i15 = 0;
                    while (true) {
                        long j10 = jArr[i15];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i15 != length) {
                                break;
                            }
                            i15++;
                            i10 = 0;
                        } else {
                            int i16 = 8 - ((~(i15 - length)) >>> 31);
                            while (i10 < i16) {
                                if ((j10 & 255) < 128) {
                                    int i17 = (i15 << 3) + i10;
                                    c10 = '\b';
                                    h1.m0 m0Var = (h1.m0) objArr5[i17];
                                    jVar3.b(iA2 + iArr[i17]);
                                    l9.l lVarG = lVar.g();
                                    if (lVarG != null) {
                                        lVarG.m(m0Var);
                                    }
                                } else {
                                    c10 = '\b';
                                }
                                j10 >>= c10;
                                i10++;
                            }
                            if (i16 != 8) {
                                break;
                            }
                            if (i15 != length) {
                                break;
                            }
                            i15++;
                            i10 = 0;
                        }
                    }
                }
                jVar3.b(iA2);
                y8.n0 n0Var2 = y8.n0.f23721a;
            } finally {
                Object[] objArr6 = cVarB2.f24249p;
                int iN5 = cVarB2.n();
                for (int i18 = 0; i18 < iN5; i18++) {
                    ((v0) objArr6[i18]).b(this);
                }
            }
        }
        return aVar4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ y8.n0 t(t0 t0Var, f1.j jVar, p.k0 k0Var, int i10, Object obj) {
        return w(t0Var, jVar, k0Var, i10, obj);
    }

private static final y8.n0 w(t0 t0Var, f1.j jVar, p.k0 k0Var, int i10, Object obj) {
        if (obj == t0Var) {
            throw new IllegalStateException("A derived state calculation cannot read itself");
        }
        if (obj instanceof h1.m0) {
            k0Var.u(obj, Math.min(jVar.a() - i10, k0Var.e(obj, IntCompanionObject.MAX_VALUE)));
        }
        return y8.n0.f23721a;
    }

    private final String x() {
        a aVar = (a) h1.w.K(this.f22805s);
        return aVar.k(this, h1.l.f11412e.c()) ? String.valueOf(aVar.j()) : "<Not calculated>";
    }

    @Override // x0.u0
    public z4 c() {
        return this.f22804r;
    }

    @Override // h1.m0
    public h1.o0 e() {
        return this.f22805s;
    }

    @Override // x0.n5
    public Object getValue() {
        h1.l.a aVar = h1.l.f11412e;
        l9.l lVarG = aVar.c().g();
        if (lVarG != null) {
            lVarG.m(this);
        }
        h1.l lVarC = aVar.c();
        return v((a) h1.w.L(this.f22805s, lVarC), lVarC, true, this.f22803q).j();
    }

    @Override // h1.m0
    public void p(h1.o0 o0Var) {
        m9.t.c(o0Var, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f22805s = (a) o0Var;
    }

    @Override // x0.u0
    public u0.a q() {
        h1.l lVarC = h1.l.f11412e.c();
        return v((a) h1.w.L(this.f22805s, lVarC), lVarC, false, this.f22803q);
    }

    public String toString() {
        return "DerivedState(value=" + x() + ")@" + hashCode();
    }

    public final h1.o0 u(h1.l lVar) {
        return v((a) h1.w.L(this.f22805s, lVar), lVar, false, this.f22803q);
    }
}

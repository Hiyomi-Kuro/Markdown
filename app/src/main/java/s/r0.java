package s;

import x0.g4;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f17815f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f17816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z0.c f17817b = new z0.c(new a[16], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x0.g2 f17818c = x0.a5.f(Boolean.FALSE, x0.a5.n());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f17819d = Long.MIN_VALUE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x0.g2 f17820e = x0.a5.f(Boolean.TRUE, x0.a5.n());

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class a implements n5 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private Object f17821p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private Object f17822q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final q2 f17823r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final String f17824s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final x0.g2 f17825t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private l f17826u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private z1 f17827v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private boolean f17828w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private boolean f17829x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private long f17830y;

        public a(Object obj, Object obj2, q2 q2Var, l lVar, String str) {
            this.f17821p = obj;
            this.f17822q = obj2;
            this.f17823r = q2Var;
            this.f17824s = str;
            this.f17825t = x0.a5.f(obj, x0.a5.n());
            this.f17826u = lVar;
            this.f17827v = new z1(this.f17826u, q2Var, this.f17821p, this.f17822q, null, 16, null);
        }

        public final Object e() {
            return this.f17821p;
        }

        @Override // x0.n5
        public Object getValue() {
            return this.f17825t.getValue();
        }

        public final Object j() {
            return this.f17822q;
        }

        public final boolean l() {
            return this.f17828w;
        }

        public final void m(long j10) {
            r0.this.n(false);
            if (this.f17829x) {
                this.f17829x = false;
                this.f17830y = j10;
            }
            long j11 = j10 - this.f17830y;
            r(this.f17827v.f(j11));
            this.f17828w = this.f17827v.e(j11);
        }

        public final void p() {
            this.f17829x = true;
        }

        public void r(Object obj) {
            this.f17825t.setValue(obj);
        }

        public final void s() {
            r(this.f17827v.g());
            this.f17829x = true;
        }

        public final void t(Object obj, Object obj2, l lVar) {
            this.f17821p = obj;
            this.f17822q = obj2;
            this.f17826u = lVar;
            this.f17827v = new z1(lVar, this.f17823r, obj, obj2, null, 16, null);
            r0.this.n(true);
            this.f17828w = false;
            this.f17829x = true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f17832t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f17833u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f17834v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ x0.g2 f17835w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ r0 f17836x;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f17837t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            /* synthetic */ float f17838u;

            a(c9.e eVar) {
                super(2, eVar);
            }

            public final Object D(float f10, c9.e eVar) {
                return ((a) a(Float.valueOf(f10), eVar)).z(y8.n0.f23721a);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                a aVar = new a(eVar);
                aVar.f17838u = ((Number) obj).floatValue();
                return aVar;
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                return D(((Number) obj).floatValue(), (c9.e) obj2);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                d9.b.f();
                if (this.f17837t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                return e9.b.a(this.f17838u > 0.0f);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(x0.g2 g2Var, r0 r0Var, c9.e eVar) {
            super(2, eVar);
            this.f17835w = g2Var;
            this.f17836x = r0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 G(x0.g2 g2Var, r0 r0Var, m9.l0 l0Var, oc.j0 j0Var, long j10) {
            n5 n5Var = (n5) g2Var.getValue();
            long jLongValue = n5Var != null ? ((Number) n5Var.getValue()).longValue() : j10;
            if (r0Var.f17819d == Long.MIN_VALUE || l0Var.f14418p != y1.B(j0Var.getCoroutineContext())) {
                r0Var.f17819d = j10;
                z0.c cVar = r0Var.f17817b;
                Object[] objArr = cVar.f24249p;
                int iN = cVar.n();
                for (int i10 = 0; i10 < iN; i10++) {
                    ((r0.a) objArr[i10]).p();
                }
                l0Var.f14418p = y1.B(j0Var.getCoroutineContext());
            }
            if (l0Var.f14418p == 0.0f) {
                z0.c cVar2 = r0Var.f17817b;
                Object[] objArr2 = cVar2.f24249p;
                int iN2 = cVar2.n();
                for (int i11 = 0; i11 < iN2; i11++) {
                    ((r0.a) objArr2[i11]).s();
                }
            } else {
                r0Var.j((long) ((jLongValue - r0Var.f17819d) / l0Var.f14418p));
            }
            return y8.n0.f23721a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float I(oc.j0 j0Var) {
            return y1.B(j0Var.getCoroutineContext());
        }

        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public final Object F(oc.j0 j0Var, c9.e eVar) {
            return ((b) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return F((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = new b(this.f17835w, this.f17836x, eVar);
            bVar.f17834v = obj;
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0040 A[PHI: r1 r8
  0x0040: PHI (r1v3 m9.l0) = (r1v1 m9.l0), (r1v2 m9.l0), (r1v2 m9.l0), (r1v7 m9.l0) binds: [B:10:0x0030, B:15:0x005b, B:17:0x0076, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]
  0x0040: PHI (r8v4 oc.j0) = (r8v2 oc.j0), (r8v3 oc.j0), (r8v3 oc.j0), (r8v7 oc.j0) binds: [B:10:0x0030, B:15:0x005b, B:17:0x0076, B:6:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:14:0x0056 A[PHI: r1 r8
  0x0056: PHI (r1v2 m9.l0) = (r1v3 m9.l0), (r1v5 m9.l0) binds: [B:12:0x0053, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0056: PHI (r8v3 oc.j0) = (r8v4 oc.j0), (r8v5 oc.j0) binds: [B:12:0x0053, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:16:0x005d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x005b -> B:11:0x0040). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0076 -> B:11:0x0040). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final java.lang.Object z(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = d9.b.f()
                int r1 = r7.f17833u
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L30
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r7.f17832t
                m9.l0 r1 = (m9.l0) r1
                java.lang.Object r4 = r7.f17834v
                oc.j0 r4 = (oc.j0) r4
                y8.y.b(r8)
                r8 = r4
                goto L40
            L1b:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L23:
                java.lang.Object r1 = r7.f17832t
                m9.l0 r1 = (m9.l0) r1
                java.lang.Object r4 = r7.f17834v
                oc.j0 r4 = (oc.j0) r4
                y8.y.b(r8)
                r8 = r4
                goto L56
            L30:
                y8.y.b(r8)
                java.lang.Object r8 = r7.f17834v
                oc.j0 r8 = (oc.j0) r8
                m9.l0 r1 = new m9.l0
                r1.<init>()
                r4 = 1065353216(0x3f800000, float:1.0)
                r1.f14418p = r4
            L40:
                x0.g2 r4 = r7.f17835w
                s.r0 r5 = r7.f17836x
                s.s0 r6 = new s.s0
                r6.<init>()
                r7.f17834v = r8
                r7.f17832t = r1
                r7.f17833u = r3
                java.lang.Object r4 = s.o0.a(r6, r7)
                if (r4 != r0) goto L56
                goto L78
            L56:
                float r4 = r1.f14418p
                r5 = 0
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 != 0) goto L40
                s.t0 r4 = new s.t0
                r4.<init>()
                rc.d r4 = x0.a5.m(r4)
                s.r0$b$a r5 = new s.r0$b$a
                r6 = 0
                r5.<init>(r6)
                r7.f17834v = r8
                r7.f17832t = r1
                r7.f17833u = r2
                java.lang.Object r4 = rc.f.m(r4, r5, r7)
                if (r4 != r0) goto L40
            L78:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: s.r0.b.z(java.lang.Object):java.lang.Object");
        }
    }

    public r0(String str) {
        this.f17816a = str;
    }

    private final boolean h() {
        return ((Boolean) this.f17818c.getValue()).booleanValue();
    }

    private final boolean i() {
        return ((Boolean) this.f17820e.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j(long j10) {
        z0.c cVar = this.f17817b;
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        boolean z10 = true;
        for (int i10 = 0; i10 < iN; i10++) {
            a aVar = (a) objArr[i10];
            if (!aVar.l()) {
                aVar.m(j10);
            }
            if (!aVar.l()) {
                z10 = false;
            }
        }
        o(!z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 m(r0 r0Var, int i10, x0.o oVar, int i11) {
        r0Var.l(oVar, x0.l3.a(i10 | 1));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(boolean z10) {
        this.f17818c.setValue(Boolean.valueOf(z10));
    }

    private final void o(boolean z10) {
        this.f17820e.setValue(Boolean.valueOf(z10));
    }

    public final void g(a aVar) {
        this.f17817b.b(aVar);
        n(true);
    }

    public final void k(a aVar) {
        this.f17817b.r(aVar);
    }

    public final void l(x0.o oVar, final int i10) {
        int i11;
        x0.o oVarP = oVar.p(-318043801);
        if ((i10 & 6) == 0) {
            i11 = (oVarP.l(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (oVarP.C((i11 & 3) != 2, i11 & 1)) {
            if (x0.y.L()) {
                x0.y.U(-318043801, i11, -1, "androidx.compose.animation.core.InfiniteTransition.run (InfiniteTransition.kt:164)");
            }
            Object objG = oVarP.g();
            x0.o.a aVar = x0.o.f22761a;
            if (objG == aVar.a()) {
                objG = x0.a5.f(null, x0.a5.n());
                oVarP.L(objG);
            }
            x0.g2 g2Var = (x0.g2) objG;
            if (i() || h()) {
                oVarP.V(-144783432);
                boolean zL = oVarP.l(this);
                Object objG2 = oVarP.g();
                if (zL || objG2 == aVar.a()) {
                    objG2 = new b(g2Var, this, null);
                    oVarP.L(objG2);
                }
                x0.b1.d(this, (l9.p) objG2, oVarP, i11 & 14);
                oVarP.K();
            } else {
                oVarP.V(-143396709);
                oVarP.K();
            }
            if (x0.y.L()) {
                x0.y.T();
            }
        } else {
            oVarP.z();
        }
        g4 g4VarW = oVarP.w();
        if (g4VarW != null) {
            g4VarW.a(new l9.p() { // from class: s.q0
                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return r0.m(r0.this, i10, (x0.o) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}

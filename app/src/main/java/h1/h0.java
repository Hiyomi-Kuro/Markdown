package h1;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p.a1;
import s.e1;
import x0.a3;
import x0.a5;
import x0.u0;
import x0.v0;
import x0.z4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f11373l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9.l f11374a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f11376c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private g f11381h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f11382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f11383j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference f11375b = new AtomicReference(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l9.p f11377d = new l9.p() { // from class: h1.e0
        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return h0.e(h0.this, (Set) obj, (l) obj2);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l9.l f11378e = new l9.l() { // from class: h1.f0
        @Override // l9.l
        public final Object m(Object obj) {
            return h0.k(h0.this, obj);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final z0.c f11379f = new z0.c(new a[16], 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f11380g = new Object();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f11384k = -1;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l9.l f11385a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Object f11386b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private p.k0 f11387c;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private int f11394j;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f11388d = -1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final p.o0 f11389e = z0.g.d(null, 1, null);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final p.o0 f11390f = new p.o0(0, 1, null);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final p.p0 f11391g = new p.p0(0, 1, null);

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final z0.c f11392h = new z0.c(new u0[16], 0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final v0 f11393i = new C0195a(this);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final p.o0 f11395k = z0.g.d(null, 1, null);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final HashMap f11396l = new HashMap();

        /* JADX INFO: renamed from: h1.h0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0195a implements v0 {
            final a owner;

            C0195a(a owner) {
                this.owner = owner;
            }

            @Override // x0.v0
            public void a(u0 u0Var) {
                this.owner.f11394j++;
            }

            @Override // x0.v0
            public void b(u0 u0Var) {
                this.owner.f11394j--;
            }
        }

        public a(l9.l lVar) {
            this.f11385a = lVar;
        }

        private final void d(Object obj) {
            int i10 = this.f11388d;
            p.k0 k0Var = this.f11387c;
            if (k0Var == null) {
                return;
            }
            long[] jArr = k0Var.f15375a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i11 = 0;
            while (true) {
                long j10 = jArr[i11];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((255 & j10) < 128) {
                            int i14 = (i11 << 3) + i13;
                            Object obj2 = k0Var.f15376b[i14];
                            boolean z10 = k0Var.f15377c[i14] != i10;
                            if (z10) {
                                l(obj, obj2);
                            }
                            if (z10) {
                                k0Var.s(i14);
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i12 != 8) {
                        return;
                    }
                }
                if (i11 == length) {
                    return;
                } else {
                    i11++;
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0098  */
        private final void k(Object obj, int i10, Object obj2, p.k0 k0Var) {
            int i11;
            if (this.f11394j > 0) {
                return;
            }
            int iQ = k0Var.q(obj, i10, -1);
            if (!(obj instanceof u0) || iQ == i10) {
                i11 = 2;
            } else {
                u0.a aVarQ = ((u0) obj).q();
                this.f11396l.put(obj, aVarQ.a());
                p.r0 r0VarB = aVarQ.b();
                p.o0 o0Var = this.f11395k;
                z0.g.h(o0Var, obj);
                Object[] objArr = r0VarB.f15376b;
                long[] jArr = r0VarB.f15375a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i12 = 0;
                    while (true) {
                        long j10 = jArr[i12];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i13 = 8 - ((~(i12 - length)) >>> 31);
                            for (int i14 = 0; i14 < i13; i14++) {
                                if ((j10 & 255) < 128) {
                                    m0 m0Var = (m0) objArr[(i12 << 3) + i14];
                                    if (m0Var instanceof n0) {
                                        ((n0) m0Var).s(h.a(2));
                                    }
                                    z0.g.a(o0Var, m0Var, obj);
                                }
                                j10 >>= 8;
                            }
                            i11 = 2;
                            if (i13 != 8) {
                                break;
                            }
                        } else {
                            i11 = 2;
                        }
                        if (i12 == length) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                } else {
                    i11 = 2;
                }
            }
            if (iQ == -1) {
                if (obj instanceof n0) {
                    ((n0) obj).s(h.a(i11));
                }
                z0.g.a(this.f11389e, obj, obj2);
            }
        }

        private final void l(Object obj, Object obj2) {
            z0.g.g(this.f11389e, obj2, obj);
            if (!(obj2 instanceof u0) || z0.g.e(this.f11389e, obj2)) {
                return;
            }
            z0.g.h(this.f11395k, obj2);
            this.f11396l.remove(obj2);
        }

        public final void c() {
            z0.g.b(this.f11389e);
            this.f11390f.k();
            z0.g.b(this.f11395k);
            this.f11396l.clear();
        }

        public final l9.l e() {
            return this.f11385a;
        }

        public final boolean f() {
            return this.f11390f.i();
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0044 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:15:0x0046 A[LOOP:0: B:5:0x0011->B:15:0x0046, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:19:0x0049 A[EDGE_INSN: B:19:0x0049->B:16:0x0049 BREAK  A[LOOP:0: B:5:0x0011->B:15:0x0046], SYNTHETIC] */
        public final void g() {
            p.p0 p0Var = this.f11391g;
            l9.l lVar = this.f11385a;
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
                                lVar.m(objArr[(i10 << 3) + i12]);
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
            p0Var.m();
        }

        public final void h(Object obj, l9.l lVar, l9.a aVar) {
            Object obj2 = this.f11386b;
            p.k0 k0Var = this.f11387c;
            int i10 = this.f11388d;
            this.f11386b = obj;
            this.f11387c = (p.k0) this.f11390f.e(obj);
            if (this.f11388d == -1) {
                this.f11388d = p.r.a(w.M().i());
            }
            v0 v0Var = this.f11393i;
            z0.c cVarB = a5.b();
            try {
                cVarB.b(v0Var);
                l.f11412e.g(lVar, null, aVar);
                cVarB.t(cVarB.n() - 1);
                Object obj3 = this.f11386b;
                m9.t.b(obj3);
                d(obj3);
                this.f11386b = obj2;
                this.f11387c = k0Var;
                this.f11388d = i10;
            } catch (Throwable th) {
                cVarB.t(cVarB.n() - 1);
                throw th;
            }
        }

        /* JADX WARN: Code duplicated, block: B:102:0x0233  */
        /* JADX WARN: Code duplicated, block: B:122:0x0294 A[DONT_INVERT, PHI: r11
  0x0294: PHI (r11v44 boolean) = (r11v43 boolean), (r11v45 boolean) binds: [B:113:0x026d, B:121:0x0292] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:123:0x0296 A[LOOP:6: B:112:0x0263->B:123:0x0296, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:182:0x03e7 A[DONT_INVERT, PHI: r13
  0x03e7: PHI (r13v7 boolean) = (r13v6 boolean), (r13v9 boolean) binds: [B:173:0x03bc, B:181:0x03e5] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:183:0x03e9 A[LOOP:14: B:172:0x03ae->B:183:0x03e9, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:186:0x03f9  */
        /* JADX WARN: Code duplicated, block: B:220:0x04ad A[DONT_INVERT, PHI: r11
  0x04ad: PHI (r11v15 boolean) = (r11v14 boolean), (r11v16 boolean) binds: [B:211:0x0486, B:219:0x04ab] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:221:0x04af A[LOOP:18: B:210:0x047c->B:221:0x04af, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:225:0x04bf  */
        /* JADX WARN: Code duplicated, block: B:263:0x0152 A[EDGE_INSN: B:263:0x0152->B:61:0x0152 BREAK  A[LOOP:4: B:46:0x00fd->B:58:0x0138], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:268:0x029d A[EDGE_INSN: B:268:0x029d->B:125:0x029d BREAK  A[LOOP:6: B:112:0x0263->B:123:0x0296], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:273:0x022a A[EDGE_INSN: B:273:0x022a->B:100:0x022a BREAK  A[LOOP:8: B:87:0x01f0->B:98:0x0223], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:287:0x03f0 A[EDGE_INSN: B:287:0x03f0->B:184:0x03f0 BREAK  A[LOOP:14: B:172:0x03ae->B:183:0x03e9], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:295:0x04b6 A[EDGE_INSN: B:295:0x04b6->B:223:0x04b6 BREAK  A[LOOP:18: B:210:0x047c->B:221:0x04af], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:57:0x0136 A[DONT_INVERT, PHI: r37
  0x0136: PHI (r37v5 boolean) = (r37v4 boolean), (r37v6 boolean) binds: [B:47:0x010b, B:56:0x0134] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:58:0x0138 A[LOOP:4: B:46:0x00fd->B:58:0x0138, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:60:0x014c  */
        /* JADX WARN: Code duplicated, block: B:97:0x0221 A[DONT_INVERT, PHI: r11
  0x0221: PHI (r11v55 boolean) = (r11v54 boolean), (r11v56 boolean) binds: [B:88:0x01fa, B:96:0x021f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:98:0x0223 A[LOOP:8: B:87:0x01f0->B:98:0x0223, LOOP_END] */
        public final boolean i(Set set) {
            boolean z10;
            Iterator it;
            p.o0 o0Var;
            Object objE;
            long[] jArr;
            Object[] objArr;
            Iterator it2;
            p.o0 o0Var2;
            long[] jArr2;
            Object[] objArr2;
            long[] jArr3;
            Object[] objArr3;
            String str;
            int i10;
            long[] jArr4;
            Object[] objArr4;
            String str2;
            int i11;
            int i12;
            long j10;
            int i13;
            Object obj;
            Object obj2;
            String str3;
            Object obj3;
            int i14;
            long j11;
            int i15;
            p.o0 o0Var3 = this.f11395k;
            HashMap map = this.f11396l;
            p.o0 o0Var4 = this.f11389e;
            p.p0 p0Var = this.f11391g;
            String str4 = "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>";
            if (set instanceof z0.e) {
                a1 a1VarE = ((z0.e) set).e();
                Object[] objArr5 = a1VarE.f15256b;
                long[] jArr5 = a1VarE.f15255a;
                int length = jArr5.length - 2;
                if (length >= 0) {
                    int i16 = 0;
                    z10 = false;
                    while (true) {
                        long j12 = jArr5[i16];
                        if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i17 = 8 - ((~(i16 - length)) >>> 31);
                            int i18 = 0;
                            while (i18 < i17) {
                                if ((j12 & 255) < 128) {
                                    char c10 = '\b';
                                    Object obj4 = objArr5[(i16 << 3) + i18];
                                    jArr4 = jArr5;
                                    boolean skipDerivedState = obj4 instanceof n0 && !((n0) obj4).l(h.a(2));
                                    objArr4 = objArr5;
                                    if (!skipDerivedState && z0.g.e(o0Var3, obj4)) {
                                        Object objE2 = o0Var3.e(obj4);
                                        if (objE2 == null) {
                                            str2 = str4;
                                            obj2 = obj4;
                                            i11 = length;
                                            i12 = i16;
                                            j10 = j12;
                                            i13 = i17;
                                        } else if (objE2 instanceof p.p0) {
                                            p.p0 p0Var2 = (p.p0) objE2;
                                            Object[] objArr6 = p0Var2.f15256b;
                                            long[] jArr6 = p0Var2.f15255a;
                                            int length2 = jArr6.length - 2;
                                            if (length2 >= 0) {
                                                j10 = j12;
                                                int i19 = 0;
                                                boolean z11 = z10;
                                                while (true) {
                                                    long j13 = jArr6[i19];
                                                    i11 = length;
                                                    i12 = i16;
                                                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                        int i20 = 8 - ((~(i19 - length2)) >>> 31);
                                                        int i21 = 0;
                                                        while (i21 < i20) {
                                                            if ((j13 & 255) < 128) {
                                                                i14 = i21;
                                                                u0 u0Var = (u0) objArr6[(i19 << 3) + i21];
                                                                m9.t.c(u0Var, str4);
                                                                j11 = j13;
                                                                Object obj5 = map.get(u0Var);
                                                                z4 z4VarC = u0Var.c();
                                                                if (z4VarC == null) {
                                                                    z4VarC = a5.n();
                                                                }
                                                                boolean z12 = z11;
                                                                if (z4VarC.a(u0Var.q().a(), obj5)) {
                                                                    str3 = str4;
                                                                    obj3 = obj4;
                                                                    i15 = i17;
                                                                    this.f11392h.b(u0Var);
                                                                    z11 = z12;
                                                                } else {
                                                                    Object objE3 = o0Var4.e(u0Var);
                                                                    if (objE3 == null) {
                                                                        str3 = str4;
                                                                        obj3 = obj4;
                                                                        i15 = i17;
                                                                        z11 = z12;
                                                                    } else if (objE3 instanceof p.p0) {
                                                                        p.p0 p0Var3 = (p.p0) objE3;
                                                                        Object[] objArr7 = p0Var3.f15256b;
                                                                        long[] jArr7 = p0Var3.f15255a;
                                                                        int length3 = jArr7.length - 2;
                                                                        if (length3 >= 0) {
                                                                            i15 = i17;
                                                                            int i22 = 0;
                                                                            while (true) {
                                                                                long j14 = jArr7[i22];
                                                                                str3 = str4;
                                                                                obj3 = obj4;
                                                                                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                                    if (i22 != length3) {
                                                                                        break;
                                                                                    }
                                                                                    i22++;
                                                                                    str4 = str3;
                                                                                    obj4 = obj3;
                                                                                    c10 = '\b';
                                                                                } else {
                                                                                    int i23 = 8 - ((~(i22 - length3)) >>> 31);
                                                                                    for (int i24 = 0; i24 < i23; i24++) {
                                                                                        if ((j14 & 255) < 128) {
                                                                                            p0Var.h(objArr7[(i22 << 3) + i24]);
                                                                                            z12 = true;
                                                                                        }
                                                                                        j14 >>= c10;
                                                                                    }
                                                                                    if (i23 != 8) {
                                                                                        break;
                                                                                    }
                                                                                    if (i22 != length3) {
                                                                                        break;
                                                                                    }
                                                                                    i22++;
                                                                                    str4 = str3;
                                                                                    obj4 = obj3;
                                                                                    c10 = '\b';
                                                                                }
                                                                            }
                                                                        } else {
                                                                            str3 = str4;
                                                                            obj3 = obj4;
                                                                            i15 = i17;
                                                                        }
                                                                        z11 = z12;
                                                                    } else {
                                                                        str3 = str4;
                                                                        obj3 = obj4;
                                                                        i15 = i17;
                                                                        p0Var.h(objE3);
                                                                        z11 = true;
                                                                    }
                                                                    y8.n0 n0Var = y8.n0.f23721a;
                                                                }
                                                            } else {
                                                                str3 = str4;
                                                                obj3 = obj4;
                                                                i14 = i21;
                                                                j11 = j13;
                                                                i15 = i17;
                                                            }
                                                            j13 = j11 >> 8;
                                                            i21 = i14 + 1;
                                                            i17 = i15;
                                                            str4 = str3;
                                                            obj4 = obj3;
                                                            c10 = '\b';
                                                        }
                                                        str2 = str4;
                                                        obj2 = obj4;
                                                        boolean z13 = z11;
                                                        i13 = i17;
                                                        if (i20 != 8) {
                                                            z10 = z13;
                                                            break;
                                                        }
                                                        z11 = z13;
                                                    } else {
                                                        str2 = str4;
                                                        obj2 = obj4;
                                                        i13 = i17;
                                                    }
                                                    if (i19 == length2) {
                                                        z10 = z11;
                                                        break;
                                                    }
                                                    i19++;
                                                    length = i11;
                                                    i16 = i12;
                                                    i17 = i13;
                                                    str4 = str2;
                                                    obj4 = obj2;
                                                    c10 = '\b';
                                                }
                                            } else {
                                                str2 = str4;
                                                obj2 = obj4;
                                                i11 = length;
                                                i12 = i16;
                                                j10 = j12;
                                                i13 = i17;
                                            }
                                        } else {
                                            str2 = str4;
                                            obj2 = obj4;
                                            i11 = length;
                                            i12 = i16;
                                            j10 = j12;
                                            i13 = i17;
                                            u0 u0Var2 = (u0) objE2;
                                            Object obj6 = map.get(u0Var2);
                                            z4 z4VarC2 = u0Var2.c();
                                            if (z4VarC2 == null) {
                                                z4VarC2 = a5.n();
                                            }
                                            if (z4VarC2.a(u0Var2.q().a(), obj6)) {
                                                this.f11392h.b(u0Var2);
                                            } else {
                                                Object objE4 = o0Var4.e(u0Var2);
                                                if (objE4 != null) {
                                                    if (objE4 instanceof p.p0) {
                                                        p.p0 p0Var4 = (p.p0) objE4;
                                                        Object[] objArr8 = p0Var4.f15256b;
                                                        long[] jArr8 = p0Var4.f15255a;
                                                        int length4 = jArr8.length - 2;
                                                        if (length4 >= 0) {
                                                            int i25 = 0;
                                                            while (true) {
                                                                long j15 = jArr8[i25];
                                                                if ((((~j15) << 7) & j15 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                    if (i25 != length4) {
                                                                        break;
                                                                    }
                                                                    i25++;
                                                                } else {
                                                                    int i26 = 8 - ((~(i25 - length4)) >>> 31);
                                                                    for (int i27 = 0; i27 < i26; i27++) {
                                                                        if ((j15 & 255) < 128) {
                                                                            p0Var.h(objArr8[(i25 << 3) + i27]);
                                                                            z10 = true;
                                                                        }
                                                                        j15 >>= 8;
                                                                    }
                                                                    if (i26 != 8) {
                                                                        break;
                                                                    }
                                                                    if (i25 != length4) {
                                                                        break;
                                                                    }
                                                                    i25++;
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        p0Var.h(objE4);
                                                        z10 = true;
                                                    }
                                                }
                                                y8.n0 n0Var2 = y8.n0.f23721a;
                                            }
                                        }
                                        obj = obj2;
                                    } else {
                                        str2 = str4;
                                        i11 = length;
                                        i12 = i16;
                                        j10 = j12;
                                        i13 = i17;
                                        obj = obj4;
                                    }
                                    Object objE5 = o0Var4.e(obj);
                                    if (objE5 != null) {
                                        if (objE5 instanceof p.p0) {
                                            p.p0 p0Var5 = (p.p0) objE5;
                                            Object[] objArr9 = p0Var5.f15256b;
                                            long[] jArr9 = p0Var5.f15255a;
                                            int length5 = jArr9.length - 2;
                                            if (length5 >= 0) {
                                                int i28 = 0;
                                                while (true) {
                                                    long j16 = jArr9[i28];
                                                    if ((((~j16) << 7) & j16 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                        if (i28 != length5) {
                                                            break;
                                                        }
                                                        i28++;
                                                    } else {
                                                        int i29 = 8 - ((~(i28 - length5)) >>> 31);
                                                        for (int i30 = 0; i30 < i29; i30++) {
                                                            if ((j16 & 255) < 128) {
                                                                p0Var.h(objArr9[(i28 << 3) + i30]);
                                                                z10 = true;
                                                            }
                                                            j16 >>= 8;
                                                        }
                                                        if (i29 != 8) {
                                                            break;
                                                        }
                                                        if (i28 != length5) {
                                                            break;
                                                        }
                                                        i28++;
                                                    }
                                                }
                                            }
                                        } else {
                                            p0Var.h(objE5);
                                            z10 = true;
                                        }
                                    }
                                    j12 = j10 >> 8;
                                    i18++;
                                    jArr5 = jArr4;
                                    objArr5 = objArr4;
                                    length = i11;
                                    i16 = i12;
                                    i17 = i13;
                                    str4 = str2;
                                } else {
                                    jArr4 = jArr5;
                                    objArr4 = objArr5;
                                }
                                str2 = str4;
                                i11 = length;
                                i12 = i16;
                                j10 = j12;
                                i13 = i17;
                                j12 = j10 >> 8;
                                i18++;
                                jArr5 = jArr4;
                                objArr5 = objArr4;
                                length = i11;
                                i16 = i12;
                                i17 = i13;
                                str4 = str2;
                            }
                            jArr3 = jArr5;
                            objArr3 = objArr5;
                            str = str4;
                            int i31 = length;
                            int i32 = i16;
                            if (i17 != 8) {
                                break;
                            }
                            length = i31;
                            i10 = i32;
                        } else {
                            jArr3 = jArr5;
                            objArr3 = objArr5;
                            str = str4;
                            i10 = i16;
                        }
                        if (i10 == length) {
                            break;
                        }
                        i16 = i10 + 1;
                        jArr5 = jArr3;
                        objArr5 = objArr3;
                        str4 = str;
                    }
                } else {
                    z10 = false;
                }
            } else {
                Iterator it3 = set.iterator();
                z10 = false;
                while (it3.hasNext()) {
                    Object next = it3.next();
                    if (!(next instanceof n0) || ((n0) next).l(h.a(2))) {
                        if (!z0.g.e(o0Var3, next) || (objE = o0Var3.e(next)) == null) {
                            it = it3;
                            o0Var = o0Var3;
                        } else if (objE instanceof p.p0) {
                            p.p0 p0Var6 = (p.p0) objE;
                            Object[] objArr10 = p0Var6.f15256b;
                            long[] jArr10 = p0Var6.f15255a;
                            int length6 = jArr10.length - 2;
                            if (length6 >= 0) {
                                int i33 = 0;
                                while (true) {
                                    long j17 = jArr10[i33];
                                    if ((((~j17) << 7) & j17 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i34 = 8 - ((~(i33 - length6)) >>> 31);
                                        int i35 = 0;
                                        while (i35 < i34) {
                                            if ((j17 & 255) < 128) {
                                                it2 = it3;
                                                u0 u0Var3 = (u0) objArr10[(i33 << 3) + i35];
                                                o0Var2 = o0Var3;
                                                m9.t.c(u0Var3, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
                                                Object obj7 = map.get(u0Var3);
                                                z4 z4VarC3 = u0Var3.c();
                                                if (z4VarC3 == null) {
                                                    z4VarC3 = a5.n();
                                                }
                                                jArr2 = jArr10;
                                                objArr2 = objArr10;
                                                if (z4VarC3.a(u0Var3.q().a(), obj7)) {
                                                    j17 = j17;
                                                    this.f11392h.b(u0Var3);
                                                } else {
                                                    Object objE6 = o0Var4.e(u0Var3);
                                                    if (objE6 != null) {
                                                        if (objE6 instanceof p.p0) {
                                                            p.p0 p0Var7 = (p.p0) objE6;
                                                            Object[] objArr11 = p0Var7.f15256b;
                                                            long[] jArr11 = p0Var7.f15255a;
                                                            int length7 = jArr11.length - 2;
                                                            if (length7 >= 0) {
                                                                int i36 = 0;
                                                                boolean z14 = z10;
                                                                while (true) {
                                                                    long j18 = jArr11[i36];
                                                                    long[] jArr12 = jArr11;
                                                                    Object[] objArr12 = objArr11;
                                                                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                                        if (i36 != length7) {
                                                                            break;
                                                                        }
                                                                        i36++;
                                                                        objArr11 = objArr12;
                                                                        jArr11 = jArr12;
                                                                    } else {
                                                                        int i37 = 8 - ((~(i36 - length7)) >>> 31);
                                                                        for (int i38 = 0; i38 < i37; i38++) {
                                                                            if ((j18 & 255) < 128) {
                                                                                p0Var.h(objArr12[(i36 << 3) + i38]);
                                                                                z14 = true;
                                                                            }
                                                                            j18 >>= 8;
                                                                        }
                                                                        if (i37 != 8) {
                                                                            break;
                                                                        }
                                                                        if (i36 != length7) {
                                                                            break;
                                                                        }
                                                                        i36++;
                                                                        objArr11 = objArr12;
                                                                        jArr11 = jArr12;
                                                                    }
                                                                }
                                                                z10 = z14;
                                                            }
                                                        } else {
                                                            p0Var.h(objE6);
                                                            z10 = true;
                                                        }
                                                    }
                                                    y8.n0 n0Var3 = y8.n0.f23721a;
                                                }
                                            } else {
                                                it2 = it3;
                                                o0Var2 = o0Var3;
                                                jArr2 = jArr10;
                                                objArr2 = objArr10;
                                                j17 = j17;
                                            }
                                            j17 >>= 8;
                                            i35++;
                                            it3 = it2;
                                            o0Var3 = o0Var2;
                                            jArr10 = jArr2;
                                            objArr10 = objArr2;
                                        }
                                        it = it3;
                                        o0Var = o0Var3;
                                        jArr = jArr10;
                                        objArr = objArr10;
                                        if (i34 != 8) {
                                            break;
                                        }
                                    } else {
                                        it = it3;
                                        o0Var = o0Var3;
                                        jArr = jArr10;
                                        objArr = objArr10;
                                    }
                                    if (i33 == length6) {
                                        break;
                                    }
                                    i33++;
                                    it3 = it;
                                    o0Var3 = o0Var;
                                    jArr10 = jArr;
                                    objArr10 = objArr;
                                }
                            } else {
                                it = it3;
                                o0Var = o0Var3;
                            }
                        } else {
                            it = it3;
                            o0Var = o0Var3;
                            u0 u0Var4 = (u0) objE;
                            Object obj8 = map.get(u0Var4);
                            z4 z4VarC4 = u0Var4.c();
                            if (z4VarC4 == null) {
                                z4VarC4 = a5.n();
                            }
                            if (z4VarC4.a(u0Var4.q().a(), obj8)) {
                                this.f11392h.b(u0Var4);
                            } else {
                                Object objE7 = o0Var4.e(u0Var4);
                                if (objE7 != null) {
                                    if (objE7 instanceof p.p0) {
                                        p.p0 p0Var8 = (p.p0) objE7;
                                        Object[] objArr13 = p0Var8.f15256b;
                                        long[] jArr13 = p0Var8.f15255a;
                                        int length8 = jArr13.length - 2;
                                        if (length8 >= 0) {
                                            int i39 = 0;
                                            while (true) {
                                                long j19 = jArr13[i39];
                                                if ((((~j19) << 7) & j19 & (-9187201950435737472L)) == -9187201950435737472L) {
                                                    if (i39 != length8) {
                                                        break;
                                                    }
                                                    i39++;
                                                } else {
                                                    int i40 = 8 - ((~(i39 - length8)) >>> 31);
                                                    for (int i41 = 0; i41 < i40; i41++) {
                                                        if ((j19 & 255) < 128) {
                                                            p0Var.h(objArr13[(i39 << 3) + i41]);
                                                            z10 = true;
                                                        }
                                                        j19 >>= 8;
                                                    }
                                                    if (i40 != 8) {
                                                        break;
                                                    }
                                                    if (i39 != length8) {
                                                        break;
                                                    }
                                                    i39++;
                                                }
                                            }
                                        }
                                    } else {
                                        p0Var.h(objE7);
                                        z10 = true;
                                    }
                                }
                                y8.n0 n0Var4 = y8.n0.f23721a;
                            }
                        }
                        Object objE8 = o0Var4.e(next);
                        if (objE8 != null) {
                            if (objE8 instanceof p.p0) {
                                p.p0 p0Var9 = (p.p0) objE8;
                                Object[] objArr14 = p0Var9.f15256b;
                                long[] jArr14 = p0Var9.f15255a;
                                int length9 = jArr14.length - 2;
                                if (length9 >= 0) {
                                    int i42 = 0;
                                    while (true) {
                                        long j20 = jArr14[i42];
                                        if ((((~j20) << 7) & j20 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i43 = 8 - ((~(i42 - length9)) >>> 31);
                                            for (int i44 = 0; i44 < i43; i44++) {
                                                if ((j20 & 255) < 128) {
                                                    p0Var.h(objArr14[(i42 << 3) + i44]);
                                                    z10 = true;
                                                }
                                                j20 >>= 8;
                                            }
                                            if (i43 != 8) {
                                                break;
                                            }
                                        }
                                        if (i42 == length9) {
                                            break;
                                        }
                                        i42++;
                                    }
                                }
                            } else {
                                p0Var.h(objE8);
                                z10 = true;
                            }
                        }
                        it3 = it;
                        o0Var3 = o0Var;
                    } else {
                        it = it3;
                        o0Var = o0Var3;
                    }
                    it3 = it;
                    o0Var3 = o0Var;
                }
            }
            if (this.f11392h.n() != 0) {
                z0.c cVar = this.f11392h;
                Object[] objArr15 = cVar.f24249p;
                int iN = cVar.n();
                for (int i45 = 0; i45 < iN; i45++) {
                    n((u0) objArr15[i45]);
                }
                this.f11392h.k();
            }
            return z10;
        }

        public final void j(Object obj) {
            Object obj2 = this.f11386b;
            m9.t.b(obj2);
            int i10 = this.f11388d;
            p.k0 k0Var = this.f11387c;
            if (k0Var == null) {
                k0Var = new p.k0(0, 1, null);
                this.f11387c = k0Var;
                this.f11390f.x(obj2, k0Var);
                y8.n0 n0Var = y8.n0.f23721a;
            }
            k(obj, i10, obj2, k0Var);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x009d A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:28:0x009f A[LOOP:2: B:16:0x0066->B:28:0x009f, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
        /* JADX WARN: Code duplicated, block: B:47:0x00ac A[EDGE_INSN: B:47:0x00ac->B:30:0x00ac BREAK  A[LOOP:2: B:16:0x0066->B:28:0x009f], SYNTHETIC] */
        public final void m(l9.l lVar) {
            long[] jArr;
            long[] jArr2;
            long j10;
            long j11;
            p.o0 o0Var = this.f11390f;
            long[] jArr3 = o0Var.f15415a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                long j12 = jArr3[i10];
                long j13 = -9187201950435737472L;
                if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j12 & 255) < 128) {
                            int i13 = (i10 << 3) + i12;
                            Object obj = o0Var.f15416b[i13];
                            j11 = j13;
                            p.k0 k0Var = (p.k0) o0Var.f15417c[i13];
                            Boolean bool = (Boolean) lVar.m(obj);
                            if (bool.booleanValue()) {
                                Object[] objArr = k0Var.f15376b;
                                int[] iArr = k0Var.f15377c;
                                long[] jArr4 = k0Var.f15375a;
                                char c10 = '\b';
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    jArr2 = jArr3;
                                    j10 = j12;
                                    int i14 = 0;
                                    while (true) {
                                        long j14 = jArr4[i14];
                                        long[] jArr5 = jArr4;
                                        if ((((~j14) << 7) & j14 & j11) != j11) {
                                            int i15 = 8 - ((~(i14 - length2)) >>> 31);
                                            for (int i16 = 0; i16 < i15; i16++) {
                                                if ((j14 & 255) < 128) {
                                                    int i17 = (i14 << 3) + i16;
                                                    Object obj2 = objArr[i17];
                                                    int i18 = iArr[i17];
                                                    l(obj, obj2);
                                                }
                                                j14 >>= c10;
                                            }
                                            if (i15 != 8) {
                                                break;
                                            }
                                            if (i14 != length2) {
                                                break;
                                            }
                                            i14++;
                                            jArr4 = jArr5;
                                            c10 = '\b';
                                        } else if (i14 != length2) {
                                            break;
                                        } else {
                                            i14++;
                                            jArr4 = jArr5;
                                            c10 = '\b';
                                        }
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j10 = j12;
                                }
                            } else {
                                jArr2 = jArr3;
                                j10 = j12;
                            }
                            if (bool.booleanValue()) {
                                o0Var.v(i13);
                            }
                        } else {
                            jArr2 = jArr3;
                            j10 = j12;
                            j11 = j13;
                        }
                        i12++;
                        j12 = j10 >> 8;
                        j13 = j11;
                        jArr3 = jArr2;
                    }
                    jArr = jArr3;
                    if (i11 != 8) {
                        return;
                    }
                } else {
                    jArr = jArr3;
                }
                if (i10 == length) {
                    return;
                }
                i10++;
                jArr3 = jArr;
            }
        }

        public final void n(u0 u0Var) {
            long[] jArr;
            char c10;
            p.k0 k0Var;
            p.o0 o0Var = this.f11390f;
            int iA = p.r.a(w.M().i());
            Object objE = this.f11389e.e(u0Var);
            if (objE == null) {
                return;
            }
            if (!(objE instanceof p.p0)) {
                p.k0 k0Var2 = (p.k0) o0Var.e(objE);
                if (k0Var2 == null) {
                    k0Var2 = new p.k0(0, 1, null);
                    o0Var.x(objE, k0Var2);
                    y8.n0 n0Var = y8.n0.f23721a;
                }
                k(u0Var, iA, objE, k0Var2);
                return;
            }
            p.p0 p0Var = (p.p0) objE;
            Object[] objArr = p0Var.f15256b;
            long[] jArr2 = p0Var.f15255a;
            int length = jArr2.length - 2;
            if (length < 0) {
                return;
            }
            int i10 = 0;
            while (true) {
                long j10 = jArr2[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j10 & 255) < 128) {
                            c10 = '\b';
                            Object obj = objArr[(i10 << 3) + i12];
                            p.k0 k0Var3 = (p.k0) o0Var.e(obj);
                            if (k0Var3 == null) {
                                k0Var = new p.k0(0, 1, null);
                                o0Var.x(obj, k0Var);
                                y8.n0 n0Var2 = y8.n0.f23721a;
                            } else {
                                k0Var = k0Var3;
                            }
                            k(u0Var, iA, obj, k0Var);
                        } else {
                            c10 = '\b';
                        }
                        j10 >>= c10;
                        i12++;
                        jArr2 = jArr2;
                    }
                    jArr = jArr2;
                    if (i11 != 8) {
                        return;
                    }
                } else {
                    jArr = jArr2;
                }
                if (i10 == length) {
                    return;
                }
                i10++;
                jArr2 = jArr;
            }
        }
    }

    public h0(l9.l lVar) {
        this.f11374a = lVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void d(Set set) {
        Object obj;
        Object setU0;
        do {
            obj = this.f11375b.get();
            if (obj == null) {
                setU0 = set;
            } else if (obj instanceof Set) {
                setU0 = z8.u.o(obj, set);
            } else {
                if (!(obj instanceof List)) {
                    m();
                    throw new y8.k();
                }
                setU0 = z8.u.u0((Collection) obj, z8.u.e(set));
            }
        } while (!e1.a(this.f11375b, obj, setU0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 e(h0 h0Var, Set set, l lVar) {
        h0Var.d(set);
        if (h0Var.h()) {
            h0Var.n();
        }
        return y8.n0.f23721a;
    }

    private final boolean h() {
        boolean z10;
        synchronized (this.f11380g) {
            z10 = this.f11376c;
        }
        if (z10) {
            return false;
        }
        boolean z11 = false;
        while (true) {
            Set setL = l();
            if (setL == null) {
                return z11;
            }
            synchronized (this.f11380g) {
                try {
                    z0.c cVar = this.f11379f;
                    Object[] objArr = cVar.f24249p;
                    int iN = cVar.n();
                    for (int i10 = 0; i10 < iN; i10++) {
                        z11 = ((a) objArr[i10]).i(setL) || z11;
                    }
                    y8.n0 n0Var = y8.n0.f23721a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private final a i(l9.l lVar) {
        Object obj;
        z0.c cVar = this.f11379f;
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        int i10 = 0;
        while (true) {
            if (i10 >= iN) {
                obj = null;
                break;
            }
            obj = objArr[i10];
            if (((a) obj).e() == lVar) {
                break;
            }
            i10++;
        }
        a aVar = (a) obj;
        if (aVar != null) {
            return aVar;
        }
        m9.t.c(lVar, "null cannot be cast to non-null type kotlin.Function1<kotlin.Any, kotlin.Unit>");
        a aVar2 = new a((l9.l) m9.v0.d(lVar, 1));
        this.f11379f.b(aVar2);
        return aVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 k(h0 h0Var, Object obj) {
        if (!h0Var.f11382i) {
            synchronized (h0Var.f11380g) {
                a aVar = h0Var.f11383j;
                m9.t.b(aVar);
                aVar.j(obj);
                y8.n0 n0Var = y8.n0.f23721a;
            }
        }
        return y8.n0.f23721a;
    }

    private final Set l() {
        Object obj;
        Object objSubList;
        Set set;
        do {
            obj = this.f11375b.get();
            objSubList = null;
            if (obj == null) {
                return null;
            }
            if (obj instanceof Set) {
                set = (Set) obj;
            } else {
                if (!(obj instanceof List)) {
                    m();
                    throw new y8.k();
                }
                List list = (List) obj;
                Set set2 = (Set) list.get(0);
                if (list.size() == 2) {
                    objSubList = list.get(1);
                } else if (list.size() > 2) {
                    objSubList = list.subList(1, list.size());
                }
                set = set2;
            }
        } while (!e1.a(this.f11375b, obj, objSubList));
        return set;
    }

    private final Void m() {
        x0.y.u("Unexpected notification");
        throw new y8.k();
    }

    private final void n() {
        this.f11374a.m(new l9.a() { // from class: h1.g0
            @Override // l9.a
            public final Object b() {
                return h0.o(h0.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 o(h0 h0Var) {
        do {
            synchronized (h0Var.f11380g) {
                try {
                    if (!h0Var.f11376c) {
                        h0Var.f11376c = true;
                        try {
                            z0.c cVar = h0Var.f11379f;
                            Object[] objArr = cVar.f24249p;
                            int iN = cVar.n();
                            for (int i10 = 0; i10 < iN; i10++) {
                                ((a) objArr[i10]).g();
                            }
                            h0Var.f11376c = false;
                        } catch (Throwable th) {
                            h0Var.f11376c = false;
                            throw th;
                        }
                    }
                    y8.n0 n0Var = y8.n0.f23721a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (h0Var.h());
        return y8.n0.f23721a;
    }

    public final void f() {
        synchronized (this.f11380g) {
            try {
                z0.c cVar = this.f11379f;
                Object[] objArr = cVar.f24249p;
                int iN = cVar.n();
                for (int i10 = 0; i10 < iN; i10++) {
                    ((a) objArr[i10]).c();
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(l9.l lVar) {
        synchronized (this.f11380g) {
            try {
                z0.c cVar = this.f11379f;
                int iN = cVar.n();
                int i10 = 0;
                for (int i11 = 0; i11 < iN; i11++) {
                    a aVar = (a) cVar.f24249p[i11];
                    aVar.m(lVar);
                    if (!aVar.f()) {
                        i10++;
                    } else if (i10 > 0) {
                        Object[] objArr = cVar.f24249p;
                        objArr[i11 - i10] = objArr[i11];
                    }
                }
                int i12 = iN - i10;
                z8.n.s(cVar.f24249p, null, i12, iN);
                cVar.y(i12);
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j(Object obj, l9.l lVar, l9.a aVar) {
        a aVarI;
        synchronized (this.f11380g) {
            aVarI = i(lVar);
        }
        boolean z10 = this.f11382i;
        a aVar2 = this.f11383j;
        long j10 = this.f11384k;
        if (j10 != -1) {
            if (!(j10 == f1.v.a())) {
                a3.a("Detected multithreaded access to SnapshotStateObserver: previousThreadId=" + j10 + "), currentThread={id=" + f1.v.a() + ", name=" + f1.v.b() + "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
            }
        }
        try {
            this.f11382i = false;
            this.f11383j = aVarI;
            this.f11384k = f1.v.a();
            aVarI.h(obj, this.f11378e, aVar);
        } finally {
            this.f11383j = aVar2;
            this.f11382i = z10;
            this.f11384k = j10;
        }
    }

    public final void p() {
        this.f11381h = l.f11412e.h(this.f11377d);
    }

    public final void q() {
        g gVar = this.f11381h;
        if (gVar != null) {
            gVar.a();
        }
    }
}

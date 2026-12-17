package p1;

import java.util.Spliterator;
import j2.f1;
import j2.__NativeAlias_j1_bf2635;
import j2.__NativeAlias_t1_bf2635;
import p.b1;
import p.p0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k f15785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final __NativeAlias_t1_bf2635 f15786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p0 f15787c = b1.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p0 f15788d = b1.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f15789e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    /* synthetic */ class a extends m9.q implements l9.a {
        a(Object obj) {
            super(0, obj, f.class, "invalidateNodes", "invalidateNodes()V", 0);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            y();
            return n0.f23721a;
        }

        public final void y() {
            ((f) this.f14404q).c();
        }
    }

    public f(k kVar, __NativeAlias_t1_bf2635 t1Var) {
        this.f15785a = kVar;
        this.f15786b = t1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:69:0x013e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0140 A[LOOP:4: B:60:0x0112->B:70:0x0140, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x0143 A[EDGE_INSN: B:91:0x0143->B:71:0x0143 BREAK  A[LOOP:4: B:60:0x0112->B:70:0x0140], SYNTHETIC] */
    public final void c() {
        f1 f1VarS0;
        long j10;
        androidx.compose.ui.focus.q qVarS = this.f15785a.s();
        long j11 = 255;
        if (qVarS == null) {
            p0 p0Var = this.f15788d;
            Object[] objArr = p0Var.f15256b;
            long[] jArr = p0Var.f15255a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j12 = jArr[i10];
                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        int i12 = 0;
                        while (i12 < i11) {
                            if ((j12 & j11) < 128) {
                                ((d) objArr[(i10 << 3) + i12]).H0(p.Inactive);
                            }
                            j12 >>= 8;
                            i12++;
                            j11 = j11;
                        }
                        j10 = j11;
                        if (i11 != 8) {
                            break;
                        }
                    } else {
                        j10 = j11;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                    j11 = j10;
                }
            }
        } else if (qVarS.I1()) {
            if (this.f15787c.a(qVarS)) {
                qVarS.n2();
            }
            p pVarG0 = qVarS.g0();
            int iA = __NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE) | __NativeAlias_j1_bf2635.a(4096);
            if (!qVarS.B().I1()) {
                g2.a.b("visitAncestors called on an unattached node");
            }
            k1.n.c cVarB = qVarS.B();
            j2.n0 n0VarP = j2.l.p(qVarS);
            int i13 = 0;
            while (n0VarP != null) {
                if ((n0VarP.s0().k().y1() & iA) != 0) {
                    while (cVarB != null) {
                        if ((cVarB.D1() & iA) != 0) {
                            if ((__NativeAlias_j1_bf2635.a(Spliterator.IMMUTABLE) & cVarB.D1()) != 0) {
                                i13++;
                            }
                            if ((cVarB instanceof d) && this.f15788d.a(cVarB)) {
                                if (i13 <= 1) {
                                    ((d) cVarB).H0(pVarG0);
                                } else {
                                    ((d) cVarB).H0(p.ActiveParent);
                                }
                                this.f15788d.y(cVarB);
                            }
                        }
                        cVarB = cVarB.F1();
                    }
                }
                n0VarP = n0VarP.z0();
                cVarB = (n0VarP == null || (f1VarS0 = n0VarP.s0()) == null) ? null : f1VarS0.o();
            }
            p0 p0Var2 = this.f15788d;
            Object[] objArr2 = p0Var2.f15256b;
            long[] jArr2 = p0Var2.f15255a;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i14 = 0;
                while (true) {
                    long j13 = jArr2[i14];
                    if ((((~j13) << 7) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i14 != length2) {
                            break;
                        }
                        i14++;
                    } else {
                        int i15 = 8 - ((~(i14 - length2)) >>> 31);
                        for (int i16 = 0; i16 < i15; i16++) {
                            if ((j13 & 255) < 128) {
                                ((d) objArr2[(i14 << 3) + i16]).H0(p.Inactive);
                            }
                            j13 >>= 8;
                        }
                        if (i15 != 8) {
                            break;
                        } else if (i14 != length2) {
                            break;
                        } else {
                            i14++;
                        }
                    }
                }
            }
        }
        d();
        this.f15787c.m();
        this.f15788d.m();
        this.f15789e = false;
    }

    private final void d() {
        if (this.f15785a.s() == null || this.f15785a.l() == p.Inactive) {
            this.f15785a.c();
        }
    }

    public final boolean b() {
        return this.f15789e;
    }

    public final void e() {
        if (this.f15789e) {
            return;
        }
        this.f15786b.J(new a(this));
        this.f15789e = true;
    }

    public final void f(androidx.compose.ui.focus.q qVar) {
        if (this.f15787c.h(qVar)) {
            e();
        }
    }

    public final void g(d dVar) {
        if (this.f15788d.h(dVar)) {
            e();
        }
    }
}

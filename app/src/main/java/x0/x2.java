package x0;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f22962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f22964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f22965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p.f0 f22966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final y8.o f22967f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ x2 f22968g;
        a(x2 x2Var) {
            this.f22968g = x2Var;
        }

        public final p.o0 a() {
            p.o0 o0VarM = y.M(this.f22968g.b().size());
            x2 x2Var = this.f22968g;
            int size = x2Var.b().size();
            for (int i10 = 0; i10 < size; i10++) {
                n1 n1Var = (n1) x2Var.b().get(i10);
                z0.b.a(o0VarM, y.E(n1Var), n1Var);
            }
            return o0VarM;
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            return z0.b.b(a());
        }
    }

    public x2(List list, int i10) {
        this.f22962a = list;
        this.f22963b = i10;
        if (!(i10 >= 0)) {
            a3.a("Invalid start index");
        }
        this.f22965d = new ArrayList();
        p.f0 f0Var = new p.f0(0, 1, null);
        int size = list.size();
        int iC = 0;
        for (int i11 = 0; i11 < size; i11++) {
            n1 n1Var = (n1) this.f22962a.get(i11);
            f0Var.r(n1Var.b(), new e1(i11, iC, n1Var.c()));
            iC += n1Var.c();
        }
        this.f22966e = f0Var;
        this.f22967f = y8.p.a(new a(this));
    }

    public final int a() {
        return this.f22964c;
    }

    public final List b() {
        return this.f22962a;
    }

    public final p.o0 c() {
        return ((z0.b) this.f22967f.getValue()).o();
    }

    public final n1 d(int i10, Object obj) {
        return (n1) z0.b.k(c(), obj != null ? new m1(Integer.valueOf(i10), obj) : Integer.valueOf(i10));
    }

    public final int e() {
        return this.f22963b;
    }

    public final List f() {
        return this.f22965d;
    }

    public final int g(n1 n1Var) {
        e1 e1Var = (e1) this.f22966e.b(n1Var.b());
        if (e1Var != null) {
            return e1Var.b();
        }
        return -1;
    }

    public final boolean h(n1 n1Var) {
        return this.f22965d.add(n1Var);
    }

    public final void i(n1 n1Var, int i10) {
        this.f22966e.r(n1Var.b(), new e1(-1, i10, 0));
    }

    public final void j(int i10, int i11, int i12) {
        long j10;
        long j11;
        char c10 = 7;
        long j12 = -9187201950435737472L;
        if (i10 > i11) {
            p.f0 f0Var = this.f22966e;
            Object[] objArr = f0Var.f15327c;
            long[] jArr = f0Var.f15325a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i13 = 0;
            while (true) {
                long j13 = jArr[i13];
                if ((((~j13) << c10) & j13 & j12) != j12) {
                    int i14 = 8 - ((~(i13 - length)) >>> 31);
                    int i15 = 0;
                    while (i15 < i14) {
                        if ((j13 & 255) < 128) {
                            e1 e1Var = (e1) objArr[(i13 << 3) + i15];
                            j11 = j12;
                            int iB = e1Var.b();
                            if (i10 <= iB && iB < i10 + i12) {
                                e1Var.e((iB - i10) + i11);
                            } else if (i11 <= iB && iB < i10) {
                                e1Var.e(iB + i12);
                            }
                        } else {
                            j11 = j12;
                        }
                        j13 >>= 8;
                        i15++;
                        j12 = j11;
                    }
                    j10 = j12;
                    if (i14 != 8) {
                        return;
                    }
                } else {
                    j10 = j12;
                }
                if (i13 == length) {
                    return;
                }
                i13++;
                j12 = j10;
                c10 = 7;
            }
        } else {
            if (i11 <= i10) {
                return;
            }
            p.f0 f0Var2 = this.f22966e;
            Object[] objArr2 = f0Var2.f15327c;
            long[] jArr2 = f0Var2.f15325a;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i16 = 0;
            while (true) {
                long j14 = jArr2[i16];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i17 = 8 - ((~(i16 - length2)) >>> 31);
                    for (int i18 = 0; i18 < i17; i18++) {
                        if ((j14 & 255) < 128) {
                            e1 e1Var2 = (e1) objArr2[(i16 << 3) + i18];
                            int iB2 = e1Var2.b();
                            if (i10 <= iB2 && iB2 < i10 + i12) {
                                e1Var2.e((iB2 - i10) + i11);
                            } else if (i10 + 1 <= iB2 && iB2 < i11) {
                                e1Var2.e(iB2 - i12);
                            }
                        }
                        j14 >>= 8;
                    }
                    if (i17 != 8) {
                        return;
                    }
                }
                if (i16 == length2) {
                    return;
                } else {
                    i16++;
                }
            }
        }
    }

    public final void k(int i10, int i11) {
        long j10;
        long j11;
        char c10 = 7;
        long j12 = -9187201950435737472L;
        if (i10 > i11) {
            p.f0 f0Var = this.f22966e;
            Object[] objArr = f0Var.f15327c;
            long[] jArr = f0Var.f15325a;
            int length = jArr.length - 2;
            if (length < 0) {
                return;
            }
            int i12 = 0;
            while (true) {
                long j13 = jArr[i12];
                if ((((~j13) << c10) & j13 & j12) != j12) {
                    int i13 = 8 - ((~(i12 - length)) >>> 31);
                    int i14 = 0;
                    while (i14 < i13) {
                        if ((j13 & 255) < 128) {
                            e1 e1Var = (e1) objArr[(i12 << 3) + i14];
                            j11 = j12;
                            int iC = e1Var.c();
                            if (iC == i10) {
                                e1Var.f(i11);
                            } else if (i11 <= iC && iC < i10) {
                                e1Var.f(iC + 1);
                            }
                        } else {
                            j11 = j12;
                        }
                        j13 >>= 8;
                        i14++;
                        j12 = j11;
                    }
                    j10 = j12;
                    if (i13 != 8) {
                        return;
                    }
                } else {
                    j10 = j12;
                }
                if (i12 == length) {
                    return;
                }
                i12++;
                j12 = j10;
                c10 = 7;
            }
        } else {
            if (i11 <= i10) {
                return;
            }
            p.f0 f0Var2 = this.f22966e;
            Object[] objArr2 = f0Var2.f15327c;
            long[] jArr2 = f0Var2.f15325a;
            int length2 = jArr2.length - 2;
            if (length2 < 0) {
                return;
            }
            int i15 = 0;
            while (true) {
                long j14 = jArr2[i15];
                if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i16 = 8 - ((~(i15 - length2)) >>> 31);
                    for (int i17 = 0; i17 < i16; i17++) {
                        if ((j14 & 255) < 128) {
                            e1 e1Var2 = (e1) objArr2[(i15 << 3) + i17];
                            int iC2 = e1Var2.c();
                            if (iC2 == i10) {
                                e1Var2.f(i11);
                            } else if (i10 + 1 <= iC2 && iC2 < i11) {
                                e1Var2.f(iC2 - 1);
                            }
                        }
                        j14 >>= 8;
                    }
                    if (i16 != 8) {
                        return;
                    }
                }
                if (i15 == length2) {
                    return;
                } else {
                    i15++;
                }
            }
        }
    }

    public final void l(int i10) {
        this.f22964c = i10;
    }

    public final int m(n1 n1Var) {
        e1 e1Var = (e1) this.f22966e.b(n1Var.b());
        if (e1Var != null) {
            return e1Var.c();
        }
        return -1;
    }

    public final boolean n(int i10, int i11) {
        int iB;
        e1 e1Var = (e1) this.f22966e.b(i10);
        if (e1Var == null) {
            return false;
        }
        int iB2 = e1Var.b();
        int iA = i11 - e1Var.a();
        e1Var.d(i11);
        if (iA == 0) {
            return true;
        }
        p.f0 f0Var = this.f22966e;
        Object[] objArr = f0Var.f15327c;
        long[] jArr = f0Var.f15325a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i12 = 0;
        while (true) {
            long j10 = jArr[i12];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8 - ((~(i12 - length)) >>> 31);
                for (int i14 = 0; i14 < i13; i14++) {
                    if ((255 & j10) < 128) {
                        e1 e1Var2 = (e1) objArr[(i12 << 3) + i14];
                        if (e1Var2.b() >= iB2 && !m9.t.a(e1Var2, e1Var) && (iB = e1Var2.b() + iA) >= 0) {
                            e1Var2.e(iB);
                        }
                    }
                    j10 >>= 8;
                }
                if (i13 != 8) {
                    return true;
                }
            }
            if (i12 == length) {
                return true;
            }
            i12++;
        }
    }

    public final int o(n1 n1Var) {
        e1 e1Var = (e1) this.f22966e.b(n1Var.b());
        return e1Var != null ? e1Var.a() : n1Var.c();
    }
}

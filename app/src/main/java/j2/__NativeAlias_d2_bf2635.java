package j2;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class __NativeAlias_d2_bf2635 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f12390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.compose.ui.layout.y[] f12391b = new androidx.compose.ui.layout.y[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float[] f12392c = new float[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f12393d = new byte[32];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p.p0 f12394e = p.b1.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p.p0 f12395f = p.b1.b();

    public final void a() {
        int i10 = this.f12390a;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f12391b[i11] = null;
            this.f12392c[i11] = Float.NaN;
            this.f12393d[i11] = 0;
        }
        this.f12390a = 0;
    }

    public final boolean b(androidx.compose.ui.layout.y yVar) {
        return z8.n.K(this.f12391b, yVar);
    }

    public final float c(androidx.compose.ui.layout.y yVar, float f10) {
        int iB0 = z8.n.b0(this.f12391b, yVar);
        return iB0 < 0 ? f10 : this.f12392c[iB0];
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0127 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0129 A[LOOP:5: B:52:0x00ee->B:66:0x0129, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:86:0x012c A[EDGE_INSN: B:86:0x012c->B:67:0x012c BREAK  A[LOOP:5: B:52:0x00ee->B:66:0x0129], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(boolean z10, w0 w0Var, p.o0 o0Var) {
        long j10;
        long j11;
        char c10;
        n0 n0Var;
        int i10 = this.f12390a;
        for (int i11 = 0; i11 < i10; i11++) {
            byte b10 = this.f12393d[i11];
            if (b10 == 3) {
                p.p0 p0Var = this.f12395f;
                androidx.compose.ui.layout.y yVar = this.f12391b[i11];
                m9.t.b(yVar);
                p0Var.w(yVar);
            } else if (b10 != 0 && o0Var != null) {
                androidx.compose.ui.layout.y yVar2 = this.f12391b[i11];
                m9.t.b(yVar2);
                p.p0 p0Var2 = (p.p0) o0Var.u(yVar2);
                if (p0Var2 != null) {
                    this.f12394e.x(p0Var2);
                }
            }
        }
        int i12 = this.f12390a;
        int i13 = 0;
        for (int i14 = 0; i14 < i12; i14++) {
            byte[] bArr = this.f12393d;
            if (bArr[i14] == 2) {
                i13++;
            } else if (i13 > 0) {
                androidx.compose.ui.layout.y[] yVarArr = this.f12391b;
                yVarArr[i14 - i13] = yVarArr[i14];
            }
            bArr[i14] = 2;
        }
        int i15 = this.f12390a;
        for (int i16 = i15 - i13; i16 < i15; i16++) {
            this.f12391b[i16] = null;
        }
        this.f12390a -= i13;
        w0 w0VarS1 = w0Var.s1();
        p.p0 p0Var3 = this.f12395f;
        Object[] objArr = p0Var3.f15256b;
        long[] jArr = p0Var3.f15255a;
        int length = jArr.length - 2;
        char c11 = 7;
        if (length >= 0) {
            int i17 = 0;
            j10 = 128;
            while (true) {
                long j12 = jArr[i17];
                j11 = 255;
                if ((((~j12) << c11) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i18 = 8 - ((~(i17 - length)) >>> 31);
                    for (int i19 = 0; i19 < i18; i19++) {
                        if ((j12 & 255) < 128) {
                            (w0VarS1 == null ? w0Var : w0VarS1).B1((androidx.compose.ui.layout.y) objArr[(i17 << 3) + i19]);
                        }
                        j12 >>= 8;
                    }
                    c10 = 7;
                    if (i18 != 8) {
                        break;
                    }
                } else {
                    c10 = 7;
                }
                if (i17 == length) {
                    break;
                }
                i17++;
                c11 = 7;
            }
        } else {
            j10 = 128;
            j11 = 255;
            c10 = 7;
        }
        this.f12395f.m();
        p.p0 p0Var4 = this.f12394e;
        Object[] objArr2 = p0Var4.f15256b;
        long[] jArr2 = p0Var4.f15255a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i20 = 0;
            while (true) {
                long j13 = jArr2[i20];
                if ((((~j13) << c10) & j13 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i20 != length2) {
                        break;
                    }
                    i20++;
                } else {
                    int i21 = 8 - ((~(i20 - length2)) >>> 31);
                    for (int i22 = 0; i22 < i21; i22++) {
                        if ((j13 & j11) < j10 && (n0Var = (n0) ((__NativeAlias_q2_bf2635) objArr2[(i20 << 3) + i22]).get()) != null) {
                            if (z10) {
                                n0Var.A1(false);
                            } else {
                                n0Var.E1(false);
                            }
                        }
                        j13 >>= 8;
                    }
                    if (i21 != 8) {
                        break;
                    } else if (i20 != length2) {
                        break;
                    } else {
                        i20++;
                    }
                }
            }
        }
        this.f12394e.m();
    }

    public final void e(androidx.compose.ui.layout.y yVar, float f10) {
        int iB0 = z8.n.b0(this.f12391b, yVar);
        if (iB0 >= 0) {
            float[] fArr = this.f12392c;
            if (fArr[iB0] != f10) {
                fArr[iB0] = f10;
                this.f12393d[iB0] = 1;
                return;
            } else {
                byte[] bArr = this.f12393d;
                if (bArr[iB0] == 2) {
                    bArr[iB0] = 0;
                    return;
                }
                return;
            }
        }
        int i10 = this.f12390a;
        androidx.compose.ui.layout.y[] yVarArr = this.f12391b;
        if (i10 == yVarArr.length) {
            int i11 = i10 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(yVarArr, i11);
            m9.t.d(objArrCopyOf, "copyOf(...)");
            this.f12391b = (androidx.compose.ui.layout.y[]) objArrCopyOf;
            float[] fArrCopyOf = Arrays.copyOf(this.f12392c, i11);
            m9.t.d(fArrCopyOf, "copyOf(...)");
            this.f12392c = fArrCopyOf;
            byte[] bArrCopyOf = Arrays.copyOf(this.f12393d, i11);
            m9.t.d(bArrCopyOf, "copyOf(...)");
            this.f12393d = bArrCopyOf;
        }
        this.f12391b[i10] = yVar;
        this.f12393d[i10] = 3;
        this.f12392c[i10] = f10;
        this.f12390a++;
    }
}

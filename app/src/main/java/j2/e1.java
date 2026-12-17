package j2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e1 {
    private static final void b(b0 b0Var, r rVar) {
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < b0Var.c()) {
            int i13 = i10 + 2;
            int iB = b0Var.b(i10) - b0Var.b(i13);
            int iB2 = b0Var.b(i10 + 1) - b0Var.b(i13);
            int iB3 = b0Var.b(i13);
            i10 += 3;
            while (i11 < iB) {
                rVar.b(i12, i11);
                i11++;
            }
            while (i12 < iB2) {
                rVar.e(i12);
                i12++;
            }
            while (true) {
                int i14 = iB3 - 1;
                if (iB3 > 0) {
                    rVar.d(i11, i12);
                    i11++;
                    i12++;
                    iB3 = i14;
                }
            }
        }
    }

    private static final boolean c(int i10, int i11, int i12, int i13, r rVar, int[] iArr, int[] iArr2, int i14, int[] iArr3) {
        int iB;
        int i15;
        int i16;
        int i17 = (i11 - i10) - (i13 - i12);
        boolean z10 = (i17 & 1) == 0;
        int i18 = -i14;
        for (int i19 = i18; i19 <= i14; i19 += 2) {
            if (i19 == i18 || (i19 != i14 && f.b(iArr2, i19 + 1) < f.b(iArr2, i19 - 1))) {
                iB = f.b(iArr2, i19 + 1);
                i15 = iB;
            } else {
                iB = f.b(iArr2, i19 - 1);
                i15 = iB - 1;
            }
            int i20 = i13 - ((i11 - i15) - i19);
            int i21 = ((i14 != 0 ? 1 : 0) & (i15 == iB ? 1 : 0)) + i20;
            while (true) {
                if (i15 <= i10 || i20 <= i12) {
                    break;
                }
                if (!rVar.c(i15 - 1, i20 - 1)) {
                    break;
                }
                i15--;
                i20--;
            }
            f.d(iArr2, i19, i15);
            if (z10 && (i16 = i17 - i19) >= i18 && i16 <= i14) {
                if (f.b(iArr, i16) >= i15) {
                    f(i15, i20, iB, i21, true, iArr3);
                    return true;
                }
            }
        }
        return false;
    }

    private static final b0 d(int i10, int i11, r rVar) {
        char c10 = 1;
        int i12 = ((i10 + i11) + 1) / 2;
        b0 b0Var = new b0(i12 * 3);
        b0 b0Var2 = new b0(i12 * 4);
        b0Var2.h(0, i10, 0, i11);
        int i13 = (i12 * 2) + 1;
        int[] iArrA = f.a(new int[i13]);
        int[] iArrA2 = f.a(new int[i13]);
        int[] iArrB = __NativeAlias_h2_bf2635.b(new int[5]);
        while (b0Var2.d()) {
            int iF = b0Var2.f();
            int iF2 = b0Var2.f();
            int iF3 = b0Var2.f();
            int iF4 = b0Var2.f();
            iArrB = iArrB;
            if (h(iF4, iF3, iF2, iF, rVar, iArrA, iArrA2, iArrB)) {
                if (Math.min(iArrB[2] - iArrB[0], iArrB[3] - iArrB[c10]) > 0) {
                    __NativeAlias_h2_bf2635.a(iArrB, b0Var);
                }
                b0Var2.h(iF4, iArrB[0], iF2, iArrB[1]);
                b0Var2.h(iArrB[2], iF3, iArrB[3], iF);
                c10 = 1;
            }
        }
        b0Var.k();
        b0Var.g(i10, i11, 0);
        return b0Var;
    }

    public static final void e(int i10, int i11, r rVar) {
        b(d(i10, i11, rVar), rVar);
    }

    public static final void f(int i10, int i11, int i12, int i13, boolean z10, int[] iArr) {
        if (iArr.length < 5) {
            return;
        }
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = i12;
        iArr[3] = i13;
        iArr[4] = z10 ? 1 : 0;
    }

    private static final boolean g(int i10, int i11, int i12, int i13, r rVar, int[] iArr, int[] iArr2, int i14, int[] iArr3) {
        int iB;
        int i15;
        int i16 = (i11 - i10) - (i13 - i12);
        boolean z10 = (Math.abs(i16) & 1) == 1;
        int i17 = -i14;
        for (int i18 = i17; i18 <= i14; i18 += 2) {
            if (i18 == i17 || (i18 != i14 && f.b(iArr, i18 + 1) > f.b(iArr, i18 - 1))) {
                iB = f.b(iArr, i18 + 1);
                i15 = iB;
            } else {
                iB = f.b(iArr, i18 - 1);
                i15 = iB + 1;
            }
            int i19 = (i12 + (i15 - i10)) - i18;
            int i20 = i19 - ((i14 != 0 ? 1 : 0) & (i15 == iB ? 1 : 0));
            while (true) {
                if (i15 >= i11 || i19 >= i13) {
                    break;
                }
                if (!rVar.c(i15, i19)) {
                    break;
                }
                i15++;
                i19++;
            }
            f.d(iArr, i18, i15);
            if (z10) {
                int i21 = i16 - i18;
                if (i21 >= i17 + 1 && i21 <= i14 - 1) {
                    if (f.b(iArr2, i21) <= i15) {
                        f(iB, i20, i15, i19, false, iArr3);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static final boolean h(int i10, int i11, int i12, int i13, r rVar, int[] iArr, int[] iArr2, int[] iArr3) {
        int i14 = i11 - i10;
        int i15 = i13 - i12;
        if (i14 >= 1 && i15 >= 1) {
            int i16 = ((i14 + i15) + 1) / 2;
            int[] iArr4 = iArr;
            f.d(iArr4, 1, i10);
            int[] iArr5 = iArr2;
            f.d(iArr5, 1, i11);
            int i17 = 0;
            while (i17 < i16) {
                if (g(i10, i11, i12, i13, rVar, iArr4, iArr5, i17, iArr3) || c(i10, i11, i12, i13, rVar, iArr, iArr2, i17, iArr3)) {
                    return true;
                }
                i17++;
                iArr4 = iArr;
                iArr5 = iArr2;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(int[] iArr, int i10, int i11) {
        int i12 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = i12;
    }
}

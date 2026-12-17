package z;
import a0.a;

import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w0 {
    public static final h2.e0 a(v0 v0Var, int i10, int i11, int i12, int i13, int i14, androidx.compose.ui.layout.l lVar, List list, androidx.compose.ui.layout.s[] sVarArr, int i15, int i16, int[] iArr, int i17) {
        int i18;
        v0 v0Var2;
        int i19;
        int i20 = i13;
        long j10 = i14;
        int i21 = i16 - i15;
        int[] iArr2 = new int[i21];
        int i22 = i15;
        int i23 = 0;
        int i24 = 0;
        boolean z10 = false;
        int i25 = 0;
        int i26 = 0;
        float f10 = 0.0f;
        while (true) {
            int i27 = IntCompanionObject.MAX_VALUE;
            boolean z11 = true;
            if (i22 >= i16) {
                break;
            }
            h2.b0 b0Var = (h2.b0) list.get(i22);
            __NativeAlias_x0_395df8 x0VarD = t0.d(b0Var);
            float fE = t0.e(x0VarD);
            if (!z10 && !t0.f(x0VarD)) {
                z11 = false;
            }
            if (fE > 0.0f) {
                f10 += fE;
                i25++;
                i22 = i22;
                j10 = j10;
            } else {
                if (i20 != Integer.MAX_VALUE && x0VarD != null) {
                    x0VarD.c();
                }
                int i28 = i12 - i26;
                androidx.compose.ui.layout.s sVarT = sVarArr[i22];
                if (sVarT == null) {
                    if (i12 != Integer.MAX_VALUE) {
                        i27 = i28 < 0 ? 0 : i28;
                    }
                    v0Var2 = v0Var;
                    i19 = i24;
                    sVarT = b0Var.T(u0.a(v0Var2, 0, 0, i27, i20, false, 16, null));
                } else {
                    v0Var2 = v0Var;
                    i19 = i24;
                }
                int iG = v0Var2.g(sVarT);
                int iJ = v0Var2.j(sVarT);
                iArr2[i22 - i15] = iG;
                int i29 = i28 - iG;
                if (i29 < 0) {
                    i29 = 0;
                }
                int iMin = Math.min(i14, i29);
                i26 += iG + iMin;
                int iMax = Math.max(i19, iJ);
                sVarArr[i22] = sVarT;
                i24 = iMax;
                i23 = iMin;
            }
            i22++;
            z10 = z11;
            j10 = j10;
        }
        v0 v0Var3 = v0Var;
        long j11 = j10;
        int i30 = i24;
        if (i25 == 0) {
            i26 -= i23;
            i18 = 0;
        } else {
            long j12 = j11 * ((long) (i25 - 1));
            long jRound = ((long) ((i12 != Integer.MAX_VALUE ? i12 : i10) - i26)) - j12;
            if (jRound < 0) {
                jRound = 0;
            }
            float f11 = jRound / f10;
            for (int i31 = i15; i31 < i16; i31++) {
                jRound -= (long) Math.round(t0.e(t0.d((h2.b0) list.get(i31))) * f11);
            }
            int i32 = i15;
            int i33 = 0;
            while (i32 < i16) {
                if (sVarArr[i32] == null) {
                    h2.b0 b0Var2 = (h2.b0) list.get(i32);
                    __NativeAlias_x0_395df8 x0VarD2 = t0.d(b0Var2);
                    float fE2 = t0.e(x0VarD2);
                    if (i20 != Integer.MAX_VALUE && x0VarD2 != null) {
                        x0VarD2.c();
                    }
                    if (!(fE2 > 0.0f)) {
                        a.b("All weights <= 0 should have placeables");
                    }
                    int iA = o9.a.a(jRound);
                    long j13 = jRound - ((long) iA);
                    int iMax2 = Math.max(0, Math.round(fE2 * f11) + iA);
                    int i34 = (!t0.b(x0VarD2) || iMax2 == Integer.MAX_VALUE) ? 0 : iMax2;
                    v0Var3 = v0Var;
                    androidx.compose.ui.layout.s sVarT2 = b0Var2.T(v0Var3.f(i34, 0, iMax2, i20, true));
                    int iG2 = v0Var3.g(sVarT2);
                    int iJ2 = v0Var3.j(sVarT2);
                    iArr2[i32 - i15] = iG2;
                    i33 += iG2;
                    int iMax3 = Math.max(i30, iJ2);
                    sVarArr[i32] = sVarT2;
                    i30 = iMax3;
                    jRound = j13;
                }
                i32++;
                i20 = i13;
            }
            int i35 = (int) (((long) i33) + j12);
            i18 = i12 - i26;
            if (i35 < 0) {
                i35 = 0;
            }
            if (i35 <= i18) {
                i18 = i35;
            }
        }
        int i36 = i30;
        if (z10) {
            for (int i37 = i15; i37 < i16; i37++) {
                androidx.compose.ui.layout.s sVar = sVarArr[i37];
                m9.t.b(sVar);
                t0.a(t0.c(sVar));
            }
        }
        int i38 = i26 + i18;
        if (i38 < 0) {
            i38 = 0;
        }
        int iMax4 = Math.max(i38, i10);
        int iMax5 = Math.max(i36, Math.max(i11, 0));
        int[] iArr3 = new int[i21];
        v0Var3.a(iMax4, iArr2, iArr3, lVar);
        return v0Var3.e(sVarArr, lVar, 0, iArr3, iMax4, iMax5, iArr, i17, i15, i16);
    }
}

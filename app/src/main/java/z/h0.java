package z;

import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0 f24114a = new h0();

    private h0() {
    }

    public final int a(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i11, i10);
        int size = list.size();
        float f10 = 0.0f;
        int iMax = 0;
        for (int i12 = 0; i12 < size; i12++) {
            h2.l lVar = (h2.l) list.get(i12);
            float fE = t0.e(t0.d(lVar));
            if (fE == 0.0f) {
                int iMin2 = Math.min(lVar.S(IntCompanionObject.MAX_VALUE), i10 == Integer.MAX_VALUE ? IntCompanionObject.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, lVar.B(iMin2));
            } else if (fE > 0.0f) {
                f10 += fE;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? IntCompanionObject.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            h2.l lVar2 = (h2.l) list.get(i13);
            float fE2 = t0.e(t0.d(lVar2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, lVar2.B(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : IntCompanionObject.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int b(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            h2.l lVar = (h2.l) list.get(i13);
            float fE = t0.e(t0.d(lVar));
            int iS = lVar.S(i10);
            if (fE == 0.0f) {
                i12 += iS;
            } else if (fE > 0.0f) {
                f10 += fE;
                iMax = Math.max(iMax, Math.round(iS / fE));
            }
        }
        return Math.round(iMax * f10) + i12 + ((list.size() - 1) * i11);
    }

    public final int c(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i11, i10);
        int size = list.size();
        float f10 = 0.0f;
        int iMax = 0;
        for (int i12 = 0; i12 < size; i12++) {
            h2.l lVar = (h2.l) list.get(i12);
            float fE = t0.e(t0.d(lVar));
            if (fE == 0.0f) {
                int iMin2 = Math.min(lVar.S(IntCompanionObject.MAX_VALUE), i10 == Integer.MAX_VALUE ? IntCompanionObject.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, lVar.m0(iMin2));
            } else if (fE > 0.0f) {
                f10 += fE;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? IntCompanionObject.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            h2.l lVar2 = (h2.l) list.get(i13);
            float fE2 = t0.e(t0.d(lVar2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, lVar2.m0(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : IntCompanionObject.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int d(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            h2.l lVar = (h2.l) list.get(i13);
            float fE = t0.e(t0.d(lVar));
            int iR = lVar.R(i10);
            if (fE == 0.0f) {
                i12 += iR;
            } else if (fE > 0.0f) {
                f10 += fE;
                iMax = Math.max(iMax, Math.round(iR / fE));
            }
        }
        return Math.round(iMax * f10) + i12 + ((list.size() - 1) * i11);
    }

    public final int e(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            h2.l lVar = (h2.l) list.get(i13);
            float fE = t0.e(t0.d(lVar));
            int iB = lVar.B(i10);
            if (fE == 0.0f) {
                i12 += iB;
            } else if (fE > 0.0f) {
                f10 += fE;
                iMax = Math.max(iMax, Math.round(iB / fE));
            }
        }
        return Math.round(iMax * f10) + i12 + ((list.size() - 1) * i11);
    }

    public final int f(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i11, i10);
        int size = list.size();
        float f10 = 0.0f;
        int iMax = 0;
        for (int i12 = 0; i12 < size; i12++) {
            h2.l lVar = (h2.l) list.get(i12);
            float fE = t0.e(t0.d(lVar));
            if (fE == 0.0f) {
                int iMin2 = Math.min(lVar.B(IntCompanionObject.MAX_VALUE), i10 == Integer.MAX_VALUE ? IntCompanionObject.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, lVar.S(iMin2));
            } else if (fE > 0.0f) {
                f10 += fE;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? IntCompanionObject.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            h2.l lVar2 = (h2.l) list.get(i13);
            float fE2 = t0.e(t0.d(lVar2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, lVar2.S(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : IntCompanionObject.MAX_VALUE));
            }
        }
        return iMax;
    }

    public final int g(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        int iMax = 0;
        int i12 = 0;
        float f10 = 0.0f;
        for (int i13 = 0; i13 < size; i13++) {
            h2.l lVar = (h2.l) list.get(i13);
            float fE = t0.e(t0.d(lVar));
            int iM0 = lVar.m0(i10);
            if (fE == 0.0f) {
                i12 += iM0;
            } else if (fE > 0.0f) {
                f10 += fE;
                iMax = Math.max(iMax, Math.round(iM0 / fE));
            }
        }
        return Math.round(iMax * f10) + i12 + ((list.size() - 1) * i11);
    }

    public final int h(List list, int i10, int i11) {
        if (list.isEmpty()) {
            return 0;
        }
        int iMin = Math.min((list.size() - 1) * i11, i10);
        int size = list.size();
        float f10 = 0.0f;
        int iMax = 0;
        for (int i12 = 0; i12 < size; i12++) {
            h2.l lVar = (h2.l) list.get(i12);
            float fE = t0.e(t0.d(lVar));
            if (fE == 0.0f) {
                int iMin2 = Math.min(lVar.B(IntCompanionObject.MAX_VALUE), i10 == Integer.MAX_VALUE ? IntCompanionObject.MAX_VALUE : i10 - iMin);
                iMin += iMin2;
                iMax = Math.max(iMax, lVar.R(iMin2));
            } else if (fE > 0.0f) {
                f10 += fE;
            }
        }
        int iRound = f10 == 0.0f ? 0 : i10 == Integer.MAX_VALUE ? IntCompanionObject.MAX_VALUE : Math.round(Math.max(i10 - iMin, 0) / f10);
        int size2 = list.size();
        for (int i13 = 0; i13 < size2; i13++) {
            h2.l lVar2 = (h2.l) list.get(i13);
            float fE2 = t0.e(t0.d(lVar2));
            if (fE2 > 0.0f) {
                iMax = Math.max(iMax, lVar2.R(iRound != Integer.MAX_VALUE ? Math.round(iRound * fE2) : IntCompanionObject.MAX_VALUE));
            }
        }
        return iMax;
    }
}

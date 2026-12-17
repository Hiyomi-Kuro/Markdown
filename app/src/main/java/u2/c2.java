package u2;

import android.graphics.RectF;
import android.text.Layout;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c2 {
    private static final float a(int i10, int i11, float[] fArr) {
        return fArr[(i10 - i11) * 2];
    }

    private static final float b(int i10, int i11, float[] fArr) {
        return fArr[((i10 - i11) * 2) + 1];
    }

    private static final int c(o0.a aVar, RectF rectF, int i10, int i11, int i12, float f10, float f11, float[] fArr, v2.f fVar, l9.p pVar) {
        int iB;
        int iD;
        if (!g(rectF, f10, f11)) {
            return -1;
        }
        if ((aVar.c() || rectF.right < f11) && (!aVar.c() || rectF.left > f10)) {
            iB = aVar.b();
            int iA = aVar.a();
            while (iA - iB > 1) {
                int i13 = (iA + iB) / 2;
                float fA = a(i13, i10, fArr);
                if ((aVar.c() || fA <= rectF.right) && (!aVar.c() || fA >= rectF.left)) {
                    iB = i13;
                } else {
                    iA = i13;
                }
            }
            if (aVar.c()) {
                iB = iA;
            }
        } else {
            iB = aVar.a() - 1;
        }
        int iC = fVar.c(iB + 1);
        if (iC == -1 || (iD = fVar.d(iC)) <= aVar.b()) {
            return -1;
        }
        int iE = s9.g.e(iC, aVar.b());
        int iH = s9.g.h(iD, aVar.a());
        RectF rectF2 = new RectF(0.0f, i11, 0.0f, i12);
        while (true) {
            rectF2.left = aVar.c() ? a(iH - 1, i10, fArr) : a(iE, i10, fArr);
            rectF2.right = aVar.c() ? b(iE, i10, fArr) : b(iH - 1, i10, fArr);
            if (((Boolean) pVar.u(rectF2, rectF)).booleanValue()) {
                return iH;
            }
            iH = fVar.b(iH);
            if (iH == -1 || iH <= aVar.b()) {
                return -1;
            }
            iE = s9.g.e(fVar.c(iH), aVar.b());
        }
    }

    public static final int[] d(b2 b2Var, Layout layout, o0 o0Var, RectF rectF, int i10, l9.p pVar) {
        int i11;
        v2.f jVar = i10 == 1 ? new v2.j(b2Var.G(), b2Var.I()) : v2.g.a(b2Var.G(), b2Var.H());
        int lineForVertical = layout.getLineForVertical((int) rectF.top);
        if (rectF.top > b2Var.l(lineForVertical) && (lineForVertical = lineForVertical + 1) >= b2Var.m()) {
            return null;
        }
        int i12 = lineForVertical;
        int lineForVertical2 = layout.getLineForVertical((int) rectF.bottom);
        if (lineForVertical2 == 0 && rectF.bottom < b2Var.w(0)) {
            return null;
        }
        int iF = f(b2Var, layout, o0Var, i12, rectF, jVar, pVar, true);
        while (true) {
            i11 = i12;
            if (iF != -1 || i11 >= lineForVertical2) {
                break;
            }
            i12 = i11 + 1;
            iF = f(b2Var, layout, o0Var, i12, rectF, jVar, pVar, true);
        }
        if (iF == -1) {
            return null;
        }
        int iF2 = f(b2Var, layout, o0Var, lineForVertical2, rectF, jVar, pVar, false);
        while (iF2 == -1 && i11 < lineForVertical2) {
            int i13 = lineForVertical2 - 1;
            iF2 = f(b2Var, layout, o0Var, i13, rectF, jVar, pVar, false);
            lineForVertical2 = i13;
        }
        if (iF2 == -1) {
            return null;
        }
        return new int[]{jVar.c(iF + 1), jVar.d(iF2 - 1)};
    }

    private static final int e(o0.a aVar, RectF rectF, int i10, int i11, int i12, float f10, float f11, float[] fArr, v2.f fVar, l9.p pVar) {
        int iB;
        int iC;
        if (!g(rectF, f10, f11)) {
            return -1;
        }
        if ((aVar.c() || rectF.left > f10) && (!aVar.c() || rectF.right < f11)) {
            iB = aVar.b();
            int iA = aVar.a();
            while (iA - iB > 1) {
                int i13 = (iA + iB) / 2;
                float fA = a(i13, i10, fArr);
                if ((aVar.c() || fA <= rectF.left) && (!aVar.c() || fA >= rectF.right)) {
                    iB = i13;
                } else {
                    iA = i13;
                }
            }
            if (aVar.c()) {
                iB = iA;
            }
        } else {
            iB = aVar.b();
        }
        int iD = fVar.d(iB);
        if (iD == -1 || (iC = fVar.c(iD)) >= aVar.a()) {
            return -1;
        }
        int iE = s9.g.e(iC, aVar.b());
        int iH = s9.g.h(iD, aVar.a());
        RectF rectF2 = new RectF(0.0f, i11, 0.0f, i12);
        while (true) {
            rectF2.left = aVar.c() ? a(iH - 1, i10, fArr) : a(iE, i10, fArr);
            rectF2.right = aVar.c() ? b(iE, i10, fArr) : b(iH - 1, i10, fArr);
            if (((Boolean) pVar.u(rectF2, rectF)).booleanValue()) {
                return iE;
            }
            iE = fVar.a(iE);
            if (iE == -1 || iE >= aVar.a()) {
                return -1;
            }
            iH = s9.g.h(fVar.d(iE), aVar.a());
        }
    }

    private static final int f(b2 b2Var, Layout layout, o0 o0Var, int i10, RectF rectF, v2.f fVar, l9.p pVar, boolean z10) {
        int lineTop = layout.getLineTop(i10);
        int lineBottom = layout.getLineBottom(i10);
        int lineStart = layout.getLineStart(i10);
        int lineEnd = layout.getLineEnd(i10);
        if (lineStart == lineEnd) {
            return -1;
        }
        float[] fArr = new float[(lineEnd - lineStart) * 2];
        b2Var.b(i10, fArr);
        o0.a[] aVarArrD = o0Var.d(i10);
        s9.d dVarS = z10 ? z8.n.S(aVarArrD) : s9.g.n(z8.n.V(aVarArrD), 0);
        int iH = dVarS.h();
        int iJ = dVarS.j();
        int iM = dVarS.m();
        if ((iM > 0 && iH <= iJ) || (iM < 0 && iJ <= iH)) {
            int i11 = iH;
            while (true) {
                o0.a aVar = aVarArrD[i11];
                float fA = aVar.c() ? a(aVar.a() - 1, lineStart, fArr) : a(aVar.b(), lineStart, fArr);
                float fB = aVar.c() ? b(aVar.b(), lineStart, fArr) : b(aVar.a() - 1, lineStart, fArr);
                int iE = z10 ? e(aVar, rectF, lineStart, lineTop, lineBottom, fA, fB, fArr, fVar, pVar) : c(aVar, rectF, lineStart, lineTop, lineBottom, fA, fB, fArr, fVar, pVar);
                if (iE >= 0) {
                    return iE;
                }
                if (i11 != iJ) {
                    i11 += iM;
                }
            }
        }
        return -1;
    }

    private static final boolean g(RectF rectF, float f10, float f11) {
        return f11 >= rectF.left && f10 <= rectF.right;
    }
}

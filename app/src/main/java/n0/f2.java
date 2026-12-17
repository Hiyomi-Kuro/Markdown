package n0;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;
import t2.v2;
import t2.w2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f2 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    private static final CursorAnchorInfo.Builder a(CursorAnchorInfo.Builder builder, int i10, int i11, y2.m0 m0Var, t2.s2 s2Var, q1.g gVar) {
        int iB = m0Var.b(i10);
        int iB2 = m0Var.b(i11);
        float[] fArr = new float[(iB2 - iB) * 4];
        s2Var.w().c(w2.b(iB, iB2), fArr, 0);
        for (int i12 = i10; i12 < i11; i12++) {
            int iB3 = m0Var.b(i12);
            int i13 = (iB3 - iB) * 4;
            q1.g gVar2 = new q1.g(fArr[i13], fArr[i13 + 1], fArr[i13 + 2], fArr[i13 + 3]);
            boolean zP = gVar.p(gVar2);
            int i15 = zP ? 1 : 0;
            if (!c(gVar, gVar2.h(), gVar2.k()) || !c(gVar, gVar2.i(), gVar2.e())) {
                i15 |= 2;
            }
            if (s2Var.c(iB3) == e3.i.Rtl) {
                i15 |= 4;
            }
            builder.addCharacterBounds(i12, gVar2.h(), gVar2.k(), gVar2.i(), gVar2.e(), i15);
        }
        return builder;
    }

    public static final CursorAnchorInfo b(CursorAnchorInfo.Builder builder, y2.w0 w0Var, y2.m0 m0Var, t2.s2 s2Var, Matrix matrix, q1.g gVar, q1.g gVar2, boolean z10, boolean z11, boolean z12, boolean z13) {
        builder.reset();
        builder.setMatrix(matrix);
        int iL = v2.l(w0Var.k());
        builder.setSelectionRange(iL, v2.k(w0Var.k()));
        if (z10) {
            d(builder, iL, m0Var, s2Var, gVar);
        }
        if (z11) {
            v2 v2VarJ = w0Var.j();
            int iL2 = v2VarJ != null ? v2.l(v2VarJ.r()) : -1;
            v2 v2VarJ2 = w0Var.j();
            int iK = v2VarJ2 != null ? v2.k(v2VarJ2.r()) : -1;
            if (iL2 >= 0 && iL2 < iK) {
                builder.setComposingText(iL2, w0Var.l().subSequence(iL2, iK));
                a(builder, iL2, iK, m0Var, s2Var, gVar);
            }
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 33 && z12) {
            c0.a(builder, gVar2);
        }
        if (i10 >= 34 && z13) {
            e0.a(builder, s2Var, gVar);
        }
        return builder.build();
    }

    public static final boolean c(q1.g gVar, float f10, float f11) {
        float fH = gVar.h();
        if (f10 > gVar.i() || fH > f10) {
            return false;
        }
        return f11 <= gVar.e() && gVar.k() <= f11;
    }

    private static final CursorAnchorInfo.Builder d(CursorAnchorInfo.Builder builder, int i10, y2.m0 m0Var, t2.s2 s2Var, q1.g gVar) {
        if (i10 < 0) {
            return builder;
        }
        int iB = m0Var.b(i10);
        q1.g gVarE = s2Var.e(iB);
        float fK = s9.g.k(gVarE.h(), 0.0f, (int) (s2Var.B() >> 32));
        boolean zC = c(gVar, fK, gVarE.k());
        boolean zC2 = c(gVar, fK, gVarE.e());
        boolean z10 = s2Var.c(iB) == e3.i.Rtl;
        int i11 = (zC || zC2) ? 1 : 0;
        if (!zC || !zC2) {
            i11 |= 2;
        }
        if (z10) {
            i11 |= 4;
        }
        builder.setInsertionMarkerLocation(fK, gVarE.k(), gVarE.e(), gVarE.e(), i11);
        return builder;
    }
}

package r1;

import android.graphics.ColorSpace;
import android.os.Build;
import java.util.function.DoubleUnaryOperator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class __NativeAlias_q2_5573e3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final __NativeAlias_q2_5573e3 f17203a = new __NativeAlias_q2_5573e3();

    private __NativeAlias_q2_5573e3() {
    }

    public static final ColorSpace c(s1.c cVar) {
        ColorSpace.Rgb.TransferParameters transferParametersA;
        ColorSpace.Rgb rgbA;
        ColorSpace colorSpaceA;
        s1.k kVar = s1.k.f18063a;
        if (m9.t.a(cVar, kVar.G())) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (m9.t.a(cVar, kVar.m())) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (m9.t.a(cVar, kVar.n())) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (m9.t.a(cVar, kVar.o())) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (m9.t.a(cVar, kVar.p())) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (m9.t.a(cVar, kVar.s())) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (m9.t.a(cVar, kVar.t())) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (m9.t.a(cVar, kVar.u())) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (m9.t.a(cVar, kVar.w())) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (m9.t.a(cVar, kVar.x())) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (m9.t.a(cVar, kVar.y())) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (m9.t.a(cVar, kVar.z())) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (m9.t.a(cVar, kVar.A())) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (m9.t.a(cVar, kVar.B())) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (m9.t.a(cVar, kVar.E())) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (m9.t.a(cVar, kVar.F())) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (Build.VERSION.SDK_INT >= 34 && (colorSpaceA = t2.a(cVar)) != null) {
            return colorSpaceA;
        }
        if (!(cVar instanceof s1.f0)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        s1.f0 f0Var = (s1.f0) cVar;
        float[] fArrC = f0Var.F().c();
        s1.h0 h0VarD = f0Var.D();
        if (h0VarD != null) {
            e2.a();
            transferParametersA = a2.a(h0VarD.a(), h0VarD.b(), h0VarD.c(), h0VarD.d(), h0VarD.e(), h0VarD.f(), h0VarD.g());
        } else {
            transferParametersA = null;
        }
        if (transferParametersA != null) {
            f2.a();
            rgbA = b2.a(cVar.f(), f0Var.C(), fArrC, transferParametersA);
        } else {
            f2.a();
            String strF = cVar.f();
            float[] fArrC2 = f0Var.C();
            final l9.l lVarZ = f0Var.z();
            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: r1.o2
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d10) {
                    return __NativeAlias_q2_5573e3.d(lVarZ, d10);
                }
            };
            final l9.l lVarV = f0Var.v();
            rgbA = d2.a(strF, fArrC2, fArrC, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: r1.p2
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d10) {
                    return __NativeAlias_q2_5573e3.e(lVarV, d10);
                }
            }, f0Var.d(0), f0Var.c(0));
        }
        return w1.a(rgbA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double d(l9.l lVar, double d10) {
        return ((Number) lVar.m(Double.valueOf(d10))).doubleValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final double e(l9.l lVar, double d10) {
        return ((Number) lVar.m(Double.valueOf(d10))).doubleValue();
    }
}

package b3;

import android.graphics.Matrix;
import android.graphics.Shader;
import java.util.List;
import r1.d1;
import r1.e1;
import r1.g1;
import r1.s3;
import r1.t3;
import r1.w3;
import t2.x;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final void a(t2.n nVar, g1 g1Var, d1 d1Var, float f10, t3 t3Var, e3.k kVar, t1.h hVar, int i10) {
        g1Var.i();
        if (nVar.C().size() <= 1 || (d1Var instanceof w3)) {
            b(nVar, g1Var, d1Var, f10, t3Var, kVar, hVar, i10);
        } else {
            if (!(d1Var instanceof s3)) {
                throw new y8.t();
            }
            List listC = nVar.C();
            int size = listC.size();
            float fMax = 0.0f;
            float fA = 0.0f;
            for (int i11 = 0; i11 < size; i11++) {
                x xVar = (x) listC.get(i11);
                fA += xVar.e().a();
                fMax = Math.max(fMax, xVar.e().c());
            }
            Shader shaderB = ((s3) d1Var).b(q1.k.d((((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L)));
            Matrix matrix = new Matrix();
            shaderB.getLocalMatrix(matrix);
            List listC2 = nVar.C();
            int size2 = listC2.size();
            for (int i12 = 0; i12 < size2; i12++) {
                x xVar2 = (x) listC2.get(i12);
                xVar2.e().y(g1Var, e1.a(shaderB), f10, t3Var, kVar, hVar, i10);
                g1Var.d(0.0f, xVar2.e().a());
                matrix.setTranslate(0.0f, -xVar2.e().a());
                shaderB.setLocalMatrix(matrix);
            }
        }
        g1Var.q();
    }

    private static final void b(t2.n nVar, g1 g1Var, d1 d1Var, float f10, t3 t3Var, e3.k kVar, t1.h hVar, int i10) {
        List listC = nVar.C();
        int size = listC.size();
        for (int i11 = 0; i11 < size; i11++) {
            x xVar = (x) listC.get(i11);
            xVar.e().y(g1Var, d1Var, f10, t3Var, kVar, hVar, i10);
            g1Var.d(0.0f, xVar.e().a());
        }
    }
}

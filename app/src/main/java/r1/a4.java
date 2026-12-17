package r1;

import android.graphics.Matrix;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Matrix f17125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Shader f17126b;

    private final Matrix b() {
        Matrix matrix = this.f17125a;
        if (matrix != null) {
            return matrix;
        }
        Matrix matrix2 = new Matrix();
        this.f17125a = matrix2;
        return matrix2;
    }

    public final Shader a() {
        return this.f17126b;
    }

    public final void c(Shader shader) {
        Matrix matrix = this.f17125a;
        if (matrix != null && shader != null) {
            shader.setLocalMatrix(matrix);
        }
        this.f17126b = shader;
    }

    public final void d(float[] fArr) {
        Matrix matrix;
        if (fArr == null) {
            matrix = null;
            this.f17125a = null;
        } else {
            Matrix matrixB = b();
            p0.a(matrixB, fArr);
            matrix = matrixB;
        }
        Shader shader = this.f17126b;
        if (shader != null) {
            shader.setLocalMatrix(matrix);
        }
    }
}

package e8;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f9679i = new int[3];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float[] f9680j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f9681k = new int[4];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float[] f9682l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f9683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f9684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Paint f9685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f9689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Paint f9690h;

    public a() {
        this(-16777216);
    }

    public void a(Canvas canvas, Matrix matrix, RectF rectF, int i10, float f10, float f11) {
        float f12;
        boolean z10 = f11 < 0.0f;
        Path path = this.f9689g;
        if (z10) {
            int[] iArr = f9681k;
            iArr[0] = 0;
            iArr[1] = this.f9688f;
            iArr[2] = this.f9687e;
            iArr[3] = this.f9686d;
            f12 = f10;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f12 = f10;
            path.arcTo(rectF, f12, f11);
            path.close();
            float f13 = -i10;
            rectF.inset(f13, f13);
            int[] iArr2 = f9681k;
            iArr2[0] = 0;
            iArr2[1] = this.f9686d;
            iArr2[2] = this.f9687e;
            iArr2[3] = this.f9688f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f14 = 1.0f - (i10 / fWidth);
        float[] fArr = f9682l;
        fArr[1] = f14;
        fArr[2] = ((1.0f - f14) / 2.0f) + f14;
        this.f9684b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f9681k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z10) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f9690h);
        }
        canvas.drawArc(rectF, f12, f11, true, this.f9684b);
        canvas.restore();
    }

    public void b(Canvas canvas, Matrix matrix, RectF rectF, int i10) {
        rectF.bottom += i10;
        rectF.offset(0.0f, -i10);
        int[] iArr = f9679i;
        iArr[0] = this.f9688f;
        iArr[1] = this.f9687e;
        iArr[2] = this.f9686d;
        Paint paint = this.f9685c;
        float f10 = rectF.left;
        paint.setShader(new LinearGradient(f10, rectF.top, f10, rectF.bottom, iArr, f9680j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f9685c);
        canvas.restore();
    }

    public Paint c() {
        return this.f9683a;
    }

    public void d(int i10) {
        this.f9686d = u3.a.k(i10, 68);
        this.f9687e = u3.a.k(i10, 20);
        this.f9688f = u3.a.k(i10, 0);
        this.f9683a.setColor(this.f9686d);
    }

    public a(int i10) {
        this.f9689g = new Path();
        Paint paint = new Paint();
        this.f9690h = paint;
        this.f9683a = new Paint();
        d(i10);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f9684b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f9685c = new Paint(paint2);
    }
}

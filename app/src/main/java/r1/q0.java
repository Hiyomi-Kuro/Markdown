package r1;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f17200a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f17201b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int[] f17202c;

        static {
            int[] iArr = new int[Paint.Style.values().length];
            try {
                iArr[Paint.Style.STROKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f17200a = iArr;
            int[] iArr2 = new int[Paint.Cap.values().length];
            try {
                iArr2[Paint.Cap.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[Paint.Cap.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Paint.Cap.SQUARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            f17201b = iArr2;
            int[] iArr3 = new int[Paint.Join.values().length];
            try {
                iArr3[Paint.Join.MITER.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[Paint.Join.BEVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[Paint.Join.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f17202c = iArr3;
        }
    }

    public static final g3 a() {
        return new androidx.compose.ui.graphics.b();
    }

    public static final g3 b(Paint paint) {
        return new androidx.compose.ui.graphics.b(paint);
    }

    public static final float c(Paint paint) {
        return paint.getAlpha() / 255.0f;
    }

    public static final long d(Paint paint) {
        return p1.b(paint.getColor());
    }

    public static final int e(Paint paint) {
        return !paint.isFilterBitmap() ? u2.f17220a.b() : u2.f17220a.a();
    }

    public static final int f(Paint paint) {
        Paint.Cap strokeCap = paint.getStrokeCap();
        int i10 = strokeCap == null ? -1 : a.f17201b[strokeCap.ordinal()];
        if (i10 == 1) {
            return x3.f17229a.a();
        }
        if (i10 != 2) {
            return i10 != 3 ? x3.f17229a.a() : x3.f17229a.c();
        }
        return x3.f17229a.b();
    }

    public static final int g(Paint paint) {
        Paint.Join strokeJoin = paint.getStrokeJoin();
        int i10 = strokeJoin == null ? -1 : a.f17202c[strokeJoin.ordinal()];
        if (i10 == 1) {
            return y3.f17237a.b();
        }
        if (i10 != 2) {
            return i10 != 3 ? y3.f17237a.b() : y3.f17237a.c();
        }
        return y3.f17237a.a();
    }

    public static final float h(Paint paint) {
        return paint.getStrokeMiter();
    }

    public static final float i(Paint paint) {
        return paint.getStrokeWidth();
    }

    public static final Paint j() {
        return new Paint(7);
    }

    public static final void k(Paint paint, float f10) {
        paint.setAlpha((int) Math.rint(f10 * 255.0f));
    }

    public static final void l(Paint paint, int i10) {
        if (Build.VERSION.SDK_INT >= 29) {
            c4.f17132a.a(paint, i10);
        } else {
            paint.setXfermode(new PorterDuffXfermode(androidx.compose.ui.graphics.a.b(i10)));
        }
    }

    public static final void m(Paint paint, long j10) {
        paint.setColor(p1.i(j10));
    }

    public static final void n(Paint paint, androidx.compose.ui.graphics.d dVar) {
        paint.setColorFilter(dVar != null ? f0.b(dVar) : null);
    }

    public static final void o(Paint paint, int i10) {
        paint.setFilterBitmap(!u2.d(i10, u2.f17220a.b()));
    }

    public static final void p(Paint paint, k3 k3Var) {
        androidx.appcompat.app.g0.a(k3Var);
        paint.setPathEffect(null);
    }

    public static final void q(Paint paint, Shader shader) {
        paint.setShader(shader);
    }

    public static final void r(Paint paint, int i10) {
        Paint.Cap cap;
        x3.a aVar = x3.f17229a;
        if (x3.e(i10, aVar.c())) {
            cap = Paint.Cap.SQUARE;
        } else if (x3.e(i10, aVar.b())) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = x3.e(i10, aVar.a()) ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        paint.setStrokeCap(cap);
    }

    public static final void s(Paint paint, int i10) {
        Paint.Join join;
        y3.a aVar = y3.f17237a;
        if (y3.e(i10, aVar.b())) {
            join = Paint.Join.MITER;
        } else if (y3.e(i10, aVar.a())) {
            join = Paint.Join.BEVEL;
        } else {
            join = y3.e(i10, aVar.c()) ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        paint.setStrokeJoin(join);
    }

    public static final void t(Paint paint, float f10) {
        paint.setStrokeMiter(f10);
    }

    public static final void u(Paint paint, float f10) {
        paint.setStrokeWidth(f10);
    }

    public static final void v(Paint paint, int i10) {
        paint.setStyle(h3.d(i10, h3.f17145a.b()) ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}

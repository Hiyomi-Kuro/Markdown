package r1;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.DisplayMetrics;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {
    public static final y2 a(int i10, int i11, int i12, boolean z10, s1.c cVar) {
        Bitmap bitmapCreateBitmap;
        Bitmap.Config configD = d(i12);
        if (Build.VERSION.SDK_INT >= 26) {
            bitmapCreateBitmap = w0.a(i10, i11, i12, z10, cVar);
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i10, i11, configD);
            bitmapCreateBitmap.setHasAlpha(z10);
        }
        return new l0(bitmapCreateBitmap);
    }

    public static final Bitmap b(y2 y2Var) {
        if (y2Var instanceof l0) {
            return ((l0) y2Var).e();
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final y2 c(Bitmap bitmap) {
        return new l0(bitmap);
    }

    public static final Bitmap.Config d(int i10) {
        z2.a aVar = z2.f17241b;
        if (z2.i(i10, aVar.b())) {
            return Bitmap.Config.ARGB_8888;
        }
        if (z2.i(i10, aVar.a())) {
            return Bitmap.Config.ALPHA_8;
        }
        if (z2.i(i10, aVar.e())) {
            return Bitmap.Config.RGB_565;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 26 || !z2.i(i10, aVar.c())) {
            return (i11 < 26 || !z2.i(i10, aVar.d())) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.HARDWARE;
        }
        return Bitmap.Config.RGBA_F16;
    }

    public static final int e(Bitmap.Config config) {
        if (config == Bitmap.Config.ALPHA_8) {
            return z2.f17241b.a();
        }
        if (config == Bitmap.Config.RGB_565) {
            return z2.f17241b.e();
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return z2.f17241b.b();
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 26 || config != Bitmap.Config.RGBA_F16) {
            return (i10 < 26 || config != Bitmap.Config.HARDWARE) ? z2.f17241b.b() : z2.f17241b.d();
        }
        return z2.f17241b.c();
    }
}

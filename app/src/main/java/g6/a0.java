package g6;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.View;
import f4.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l0 f10741a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Property f10742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Property f10743c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends Property<View, Float> {
        a(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Float get(View view) {
            return Float.valueOf(a0.c(view));
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Float f10) {
            a0.g(view, f10.floatValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b extends Property<View, Rect> {
        b(Class cls, String str) {
            super(cls, str);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Rect get(View view) {
            return u0.v(view);
        }

        @Override // android.util.Property
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(View view, Rect rect) {
            u0.v0(view, rect);
        }
    }

    static {
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            f10741a = new k0();
        } else if (i10 >= 23) {
            f10741a = new j0();
        } else {
            f10741a = new h0();
        }
        f10742b = new a(Float.class, "translationAlpha");
        f10743c = new b(Rect.class, "clipBounds");
    }

    static void a(View view) {
        f10741a.a(view);
    }

    static z b(View view) {
        return new y(view);
    }

    static float c(View view) {
        return f10741a.b(view);
    }

    static o0 d(View view) {
        return new n0(view);
    }

    static void e(View view) {
        f10741a.c(view);
    }

    static void f(View view, int i10, int i11, int i12, int i13) {
        f10741a.d(view, i10, i11, i12, i13);
    }

    static void g(View view, float f10) {
        f10741a.e(view, f10);
    }

    static void h(View view, int i10) {
        f10741a.f(view, i10);
    }

    static void i(View view, Matrix matrix) {
        f10741a.g(view, matrix);
    }

    static void j(View view, Matrix matrix) {
        f10741a.h(view, matrix);
    }
}

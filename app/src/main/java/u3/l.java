package u3;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.CancellationSignal;
import android.os.Handler;
import java.util.List;
import p.z;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r f20229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final z f20230b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a extends a4.k.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private t3.h.e f20231a;

        public a(t3.h.e eVar) {
            this.f20231a = eVar;
        }

        @Override // a4.k.c
        public void a(int i10) {
            t3.h.e eVar = this.f20231a;
            if (eVar != null) {
                eVar.f(i10);
            }
        }

        @Override // a4.k.c
        public void b(Typeface typeface) {
            t3.h.e eVar = this.f20231a;
            if (eVar != null) {
                eVar.g(typeface);
            }
        }
    }

    static {
        f6.a.a("TypefaceCompat static init");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 29) {
            f20229a = new q();
        } else if (i10 >= 28) {
            f20229a = new p();
        } else if (i10 >= 26) {
            f20229a = new o();
        } else if (i10 < 24 || !n.k()) {
            f20229a = new m();
        } else {
            f20229a = new n();
        }
        f20230b = new z(16);
        f6.a.b();
    }

    public static Typeface a(Context context, Typeface typeface, int i10) {
        if (context != null) {
            return Typeface.create(typeface, i10);
        }
        throw new IllegalArgumentException("Context cannot be null");
    }

    public static Typeface b(Context context, CancellationSignal cancellationSignal, a4.k.b[] bVarArr, int i10) {
        f6.a.a("TypefaceCompat.createFromFontInfo");
        try {
            return f20229a.b(context, cancellationSignal, bVarArr, i10);
        } finally {
            f6.a.b();
        }
    }

    public static Typeface c(Context context, CancellationSignal cancellationSignal, List list, int i10) {
        f6.a.a("TypefaceCompat.createFromFontInfoWithFallback");
        try {
            return f20229a.c(context, cancellationSignal, list, i10);
        } finally {
            f6.a.b();
        }
    }

    public static Typeface d(Context context, t3.e.b bVar, Resources resources, int i10, String str, int i11, int i12, t3.h.e eVar, Handler handler, boolean z10) {
        Typeface typefaceA;
        if (bVar instanceof t3.e.C0351e) {
            t3.e.C0351e c0351e = (t3.e.C0351e) bVar;
            Typeface typefaceH = h(c0351e.d());
            if (typefaceH != null) {
                if (eVar != null) {
                    eVar.d(typefaceH, handler);
                }
                return typefaceH;
            }
            typefaceA = a4.k.c(context, c0351e.a() != null ? k.a(new Object[]{c0351e.c(), c0351e.a()}) : k.a(new Object[]{c0351e.c()}), i12, !z10 ? eVar != null : c0351e.b() != 0, z10 ? c0351e.e() : -1, t3.h.e.e(handler), new a(eVar));
        } else {
            typefaceA = f20229a.a(context, (t3.e.c) bVar, resources, i12);
            if (eVar != null) {
                if (typefaceA != null) {
                    eVar.d(typefaceA, handler);
                } else {
                    eVar.c(-3, handler);
                }
            }
        }
        if (typefaceA != null) {
            f20230b.d(f(resources, i10, str, i11, i12), typefaceA);
        }
        return typefaceA;
    }

    public static Typeface e(Context context, Resources resources, int i10, String str, int i11, int i12) {
        Typeface typefaceE = f20229a.e(context, resources, i10, str, i12);
        if (typefaceE != null) {
            f20230b.d(f(resources, i10, str, i11, i12), typefaceE);
        }
        return typefaceE;
    }

    private static String f(Resources resources, int i10, String str, int i11, int i12) {
        return resources.getResourcePackageName(i10) + '-' + str + '-' + i11 + '-' + i10 + '-' + i12;
    }

    public static Typeface g(Resources resources, int i10, String str, int i11, int i12) {
        return (Typeface) f20230b.c(f(resources, i10, str, i11, i12));
    }

    private static Typeface h(String str) {
        if (str != null && !str.isEmpty()) {
            Typeface typefaceCreate = Typeface.create(str, 0);
            Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
            if (typefaceCreate != null && !typefaceCreate.equals(typefaceCreate2)) {
                return typefaceCreate;
            }
        }
        return null;
    }
}

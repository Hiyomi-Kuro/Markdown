package m2;

import android.os.Build;
import android.os.Bundle;
import android.view.ViewStructure;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f14267a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class a {
        static Bundle a(ViewStructure viewStructure) {
            return viewStructure.getExtras();
        }

        static void b(ViewStructure viewStructure, String str) {
            viewStructure.setClassName(str);
        }

        static void c(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setContentDescription(charSequence);
        }

        static void d(ViewStructure viewStructure, int i10, int i11, int i12, int i13, int i14, int i15) {
            viewStructure.setDimens(i10, i11, i12, i13, i14, i15);
        }

        static void e(ViewStructure viewStructure, int i10, String str, String str2, String str3) {
            viewStructure.setId(i10, str, str2, str3);
        }

        static void f(ViewStructure viewStructure, CharSequence charSequence) {
            viewStructure.setText(charSequence);
        }

        static void g(ViewStructure viewStructure, float f10, int i10, int i11, int i12) {
            viewStructure.setTextStyle(f10, i10, i11, i12);
        }
    }

    private f(ViewStructure viewStructure) {
        this.f14267a = viewStructure;
    }

    public static f i(ViewStructure viewStructure) {
        return new f(viewStructure);
    }

    public Bundle a() {
        if (Build.VERSION.SDK_INT >= 23) {
            return a.a(l1.f.a(this.f14267a));
        }
        return null;
    }

    public void b(String str) {
        if (Build.VERSION.SDK_INT >= 23) {
            a.b(l1.f.a(this.f14267a), str);
        }
    }

    public void c(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 23) {
            a.c(l1.f.a(this.f14267a), charSequence);
        }
    }

    public void d(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (Build.VERSION.SDK_INT >= 23) {
            a.d(l1.f.a(this.f14267a), i10, i11, i12, i13, i14, i15);
        }
    }

    public void e(int i10, String str, String str2, String str3) {
        if (Build.VERSION.SDK_INT >= 23) {
            a.e(l1.f.a(this.f14267a), i10, str, str2, str3);
        }
    }

    public void f(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 23) {
            a.f(l1.f.a(this.f14267a), charSequence);
        }
    }

    public void g(float f10, int i10, int i11, int i12) {
        if (Build.VERSION.SDK_INT >= 23) {
            a.g(l1.f.a(this.f14267a), f10, i10, i11, i12);
        }
    }

    public ViewStructure h() {
        return l1.f.a(this.f14267a);
    }
}

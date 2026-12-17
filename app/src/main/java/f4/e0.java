package f4;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f10064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f10065b;

    public e0(ViewGroup viewGroup) {
    }

    public int a() {
        return this.f10064a | this.f10065b;
    }

    public void b(View view, View view2, int i10) {
        c(view, view2, i10, 0);
    }

    public void c(View view, View view2, int i10, int i11) {
        if (i11 == 1) {
            this.f10065b = i10;
        } else {
            this.f10064a = i10;
        }
    }

    public void d(View view, int i10) {
        if (i10 == 1) {
            this.f10065b = 0;
        } else {
            this.f10064a = 0;
        }
    }
}

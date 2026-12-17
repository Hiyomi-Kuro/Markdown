package l1;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j1 implements d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AutofillManager f13596a;

    public j1(AutofillManager autofillManager) {
        this.f13596a = autofillManager;
    }

    @Override // l1.d1
    public void a(View view, int i10, AutofillValue autofillValue) {
        this.f13596a.notifyValueChanged(view, i10, autofillValue);
    }

    @Override // l1.d1
    public void b(View view, int i10, Rect rect) {
        this.f13596a.requestAutofill(view, i10, rect);
    }

    @Override // l1.d1
    public void c(View view, int i10, boolean z10) {
        if (Build.VERSION.SDK_INT >= 27) {
            q0.f13601a.a(view, this.f13596a, i10, z10);
        }
    }

    @Override // l1.d1
    public void commit() {
        this.f13596a.commit();
    }

    @Override // l1.d1
    public void d(View view, int i10) {
        this.f13596a.notifyViewExited(view, i10);
    }

    @Override // l1.d1
    public void e(View view, int i10, Rect rect) {
        this.f13596a.notifyViewEntered(view, i10, rect);
    }
}

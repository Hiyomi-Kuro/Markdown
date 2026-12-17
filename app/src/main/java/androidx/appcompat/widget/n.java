package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TextView f1867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u4.f f1868b;

    n(TextView textView) {
        this.f1867a = textView;
        this.f1868b = new u4.f(textView, false);
    }

    InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f1868b.a(inputFilterArr);
    }

    void b(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f1867a.getContext().obtainStyledAttributes(attributeSet, h.j.f11239g0, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(h.j.f11309u0) ? typedArrayObtainStyledAttributes.getBoolean(h.j.f11309u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    void c(boolean z10) {
        this.f1868b.b(z10);
    }

    void d(boolean z10) {
        this.f1868b.c(z10);
    }
}

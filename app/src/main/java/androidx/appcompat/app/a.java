package androidx.appcompat.app;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public boolean f() {
        return false;
    }

    public abstract boolean g();

    public abstract void h(boolean z10);

    public abstract int i();

    public abstract Context j();

    public boolean k() {
        return false;
    }

    public abstract void l(Configuration configuration);

    void m() {
    }

    public abstract boolean n(int i10, KeyEvent keyEvent);

    public boolean o(KeyEvent keyEvent) {
        return false;
    }

    public boolean p() {
        return false;
    }

    public abstract void q(boolean z10);

    public abstract void r(boolean z10);

    public abstract void s(CharSequence charSequence);

    public abstract androidx.appcompat.view.b t(androidx.appcompat.view.b.a aVar);

    /* JADX INFO: renamed from: androidx.appcompat.app.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class C0019a extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f1109a;

        public C0019a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f1109a = 0;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.j.f11303t);
            this.f1109a = typedArrayObtainStyledAttributes.getInt(h.j.f11308u, 0);
            typedArrayObtainStyledAttributes.recycle();
        }

        public C0019a(int i10, int i11) {
            super(i10, i11);
            this.f1109a = 8388627;
        }

        public C0019a(C0019a c0019a) {
            super((ViewGroup.MarginLayoutParams) c0019a);
            this.f1109a = 0;
            this.f1109a = c0019a.f1109a;
        }

        public C0019a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f1109a = 0;
        }
    }
}

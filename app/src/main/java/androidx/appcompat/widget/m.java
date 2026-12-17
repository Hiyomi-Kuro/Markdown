package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EditText f1854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u4.a f1855b;

    m(EditText editText) {
        this.f1854a = editText;
        this.f1855b = new u4.a(editText, false);
    }

    KeyListener a(KeyListener keyListener) {
        return b(keyListener) ? this.f1855b.a(keyListener) : keyListener;
    }

    boolean b(KeyListener keyListener) {
        return !(keyListener instanceof NumberKeyListener);
    }

    void c(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.f1854a.getContext().obtainStyledAttributes(attributeSet, h.j.f11239g0, i10, 0);
        try {
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(h.j.f11309u0) ? typedArrayObtainStyledAttributes.getBoolean(h.j.f11309u0, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            e(z10);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    InputConnection d(InputConnection inputConnection, EditorInfo editorInfo) {
        return this.f1855b.b(inputConnection, editorInfo);
    }

    void e(boolean z10) {
        this.f1855b.c(z10);
    }
}

package u4;

import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f20250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20251b = IntCompanionObject.MAX_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20252c = 0;

    /* JADX INFO: renamed from: u4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class C0359a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EditText f20253a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final g f20254b;

        C0359a(EditText editText, boolean z10) {
            this.f20253a = editText;
            g gVar = new g(editText, z10);
            this.f20254b = gVar;
            editText.addTextChangedListener(gVar);
            editText.setEditableFactory(u4.b.getInstance());
        }

        @Override // u4.a.b
        KeyListener a(KeyListener keyListener) {
            if (keyListener instanceof e) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            return keyListener instanceof NumberKeyListener ? keyListener : new e(keyListener);
        }

        @Override // u4.a.b
        InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
            return inputConnection instanceof c ? inputConnection : new c(this.f20253a, inputConnection, editorInfo);
        }

        @Override // u4.a.b
        void c(boolean z10) {
            this.f20254b.c(z10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static abstract class b {
        b() {
        }

        abstract KeyListener a(KeyListener keyListener);

        abstract InputConnection b(InputConnection inputConnection, EditorInfo editorInfo);

        abstract void c(boolean z10);
    }

    public a(EditText editText, boolean z10) {
        e4.h.h(editText, "editText cannot be null");
        this.f20250a = new C0359a(editText, z10);
    }

    public KeyListener a(KeyListener keyListener) {
        return this.f20250a.a(keyListener);
    }

    public InputConnection b(InputConnection inputConnection, EditorInfo editorInfo) {
        if (inputConnection == null) {
            return null;
        }
        return this.f20250a.b(inputConnection, editorInfo);
    }

    public void c(boolean z10) {
        this.f20250a.c(z10);
    }
}

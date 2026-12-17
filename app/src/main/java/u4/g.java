package u4;

import android.os.Handler;
import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class g implements TextWatcher {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final EditText f20271p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f20272q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private androidx.emoji2.text.f.AbstractC0063f f20273r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f20274s = IntCompanionObject.MAX_VALUE;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f20275t = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f20276u = true;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a extends androidx.emoji2.text.f.AbstractC0063f implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Reference f20277p;

        a(EditText editText) {
            this.f20277p = new WeakReference(editText);
        }

        @Override // androidx.emoji2.text.f.AbstractC0063f
        public void b() {
            Handler handler;
            super.b();
            EditText editText = (EditText) this.f20277p.get();
            if (editText == null || (handler = editText.getHandler()) == null) {
                return;
            }
            handler.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            g.b((EditText) this.f20277p.get(), 1);
        }
    }

    g(EditText editText, boolean z10) {
        this.f20271p = editText;
        this.f20272q = z10;
    }

    static void b(EditText editText, int i10) {
        if (i10 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            androidx.emoji2.text.f.c().r(editableText);
            d.b(editableText, selectionStart, selectionEnd);
        }
    }

    private boolean d() {
        if (this.f20276u) {
            return (this.f20272q || androidx.emoji2.text.f.k()) ? false : true;
        }
        return true;
    }

    androidx.emoji2.text.f.AbstractC0063f a() {
        if (this.f20273r == null) {
            this.f20273r = new a(this.f20271p);
        }
        return this.f20273r;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    public void c(boolean z10) {
        if (this.f20276u != z10) {
            if (this.f20273r != null) {
                androidx.emoji2.text.f.c().w(this.f20273r);
            }
            this.f20276u = z10;
            if (z10) {
                b(this.f20271p, androidx.emoji2.text.f.c().g());
            }
        }
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.f20271p.isInEditMode() || d() || i11 > i12 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iG = androidx.emoji2.text.f.c().g();
        if (iG != 0) {
            if (iG == 1) {
                androidx.emoji2.text.f.c().u((Spannable) charSequence, i10, i10 + i12, this.f20274s, this.f20275t);
                return;
            } else if (iG != 3) {
                return;
            }
        }
        androidx.emoji2.text.f.c().v(a());
    }
}

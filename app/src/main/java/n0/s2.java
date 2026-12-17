package n0;

import android.view.inputmethod.ExtractedText;
import t2.v2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s2 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final ExtractedText b(y2.w0 w0Var) {
        ExtractedText extractedText = new ExtractedText();
        extractedText.text = w0Var.l();
        extractedText.startOffset = 0;
        extractedText.partialEndOffset = w0Var.l().length();
        extractedText.partialStartOffset = -1;
        extractedText.selectionStart = v2.l(w0Var.k());
        extractedText.selectionEnd = v2.k(w0Var.k());
        extractedText.flags = !lc.p.R(w0Var.l(), '\n', false, 2, null) ? 1 : 0;
        return extractedText;
    }
}

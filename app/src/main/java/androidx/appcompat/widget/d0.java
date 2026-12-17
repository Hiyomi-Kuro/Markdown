package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f1729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextClassifier f1730b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {
        static TextClassifier a(TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    d0(TextView textView) {
        this.f1729a = (TextView) e4.h.g(textView);
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f1730b;
        return textClassifier == null ? a.a(this.f1729a) : textClassifier;
    }

    public void b(TextClassifier textClassifier) {
        this.f1730b = textClassifier;
    }
}

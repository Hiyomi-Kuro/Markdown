package v2;

import android.text.TextPaint;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CharSequence f20792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextPaint f20793b;

    public d(CharSequence charSequence, TextPaint textPaint) {
        this.f20792a = charSequence;
        this.f20793b = textPaint;
    }

    @Override // v2.b
    public int e(int i10) {
        TextPaint textPaint = this.f20793b;
        CharSequence charSequence = this.f20792a;
        return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 0);
    }

    @Override // v2.b
    public int f(int i10) {
        TextPaint textPaint = this.f20793b;
        CharSequence charSequence = this.f20792a;
        return textPaint.getTextRunCursor(charSequence, 0, charSequence.length(), false, i10, 2);
    }
}

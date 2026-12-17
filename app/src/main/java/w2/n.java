package w2;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f22073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f22074b;

    public n(boolean z10, boolean z11) {
        this.f22073a = z10;
        this.f22074b = z11;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f22073a);
        textPaint.setStrikeThruText(this.f22074b);
    }
}

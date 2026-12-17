package w2;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f22069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f22070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f22071d;

    public l(int i10, float f10, float f11, float f12) {
        this.f22068a = i10;
        this.f22069b = f10;
        this.f22070c = f11;
        this.f22071d = f12;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f22071d, this.f22069b, this.f22070c, this.f22068a);
    }
}

package d3;

import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import m9.t;
import t1.h;
import t1.l;
import t1.m;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final h f9183p;

    public a(h hVar) {
        this.f9183p = hVar;
    }

    @Override // android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        if (textPaint != null) {
            h hVar = this.f9183p;
            if (t.a(hVar, l.f19099a)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (!(hVar instanceof m)) {
                throw new y8.t();
            }
            textPaint.setStyle(Paint.Style.STROKE);
            textPaint.setStrokeWidth(((m) this.f9183p).f());
            textPaint.setStrokeMiter(((m) this.f9183p).d());
            textPaint.setStrokeJoin(b.b(((m) this.f9183p).c()));
            textPaint.setStrokeCap(b.a(((m) this.f9183p).b()));
            ((m) this.f9183p).e();
            textPaint.setPathEffect(null);
        }
    }
}

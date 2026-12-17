package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j extends ReplacementSpan {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final __NativeAlias_p_e112dc f4272q;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Paint.FontMetricsInt f4271p = new Paint.FontMetricsInt();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private short f4273r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private short f4274s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f4275t = 1.0f;

    j(__NativeAlias_p_e112dc pVar) {
        e4.h.h(pVar, "rasterizer cannot be null");
        this.f4272q = pVar;
    }

    public final __NativeAlias_p_e112dc a() {
        return this.f4272q;
    }

    final int b() {
        return this.f4273r;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i10, int i11, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f4271p);
        Paint.FontMetricsInt fontMetricsInt2 = this.f4271p;
        this.f4275t = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f4272q.e();
        this.f4274s = (short) (this.f4272q.e() * this.f4275t);
        short sI = (short) (this.f4272q.i() * this.f4275t);
        this.f4273r = sI;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f4271p;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sI;
    }
}

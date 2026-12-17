package c4;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Drawable f7015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f7016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Path f7017c;

    public a(Drawable drawable, float f10) {
        m9.t.e(drawable, "drawable");
        this.f7015a = drawable;
        this.f7016b = f10;
        Path path = new Path();
        path.addCircle(0.0f, 0.0f, f10 / 2.0f, Path.Direction.CW);
        this.f7017c = path;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        m9.t.e(canvas, "canvas");
        canvas.clipPath(this.f7017c);
        this.f7015a.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f7015a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        m9.t.e(rect, "bounds");
        super.onBoundsChange(rect);
        this.f7015a.setBounds(rect);
        this.f7017c.offset(rect.exactCenterX(), rect.exactCenterY());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f7015a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f7015a.setColorFilter(colorFilter);
    }
}

package d8;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import f8.g;
import f8.k;
import f8.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements n, v3.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f9301p;

    @Override // android.graphics.drawable.Drawable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a mutate() {
        this.f9301p = new b(this.f9301p);
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        b bVar = this.f9301p;
        if (bVar.f9303b) {
            bVar.f9302a.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f9301p;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f9301p.f9302a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f9301p.f9302a.setBounds(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        if (this.f9301p.f9302a.setState(iArr)) {
            zOnStateChange = true;
        }
        boolean zC = d8.b.c(iArr);
        b bVar = this.f9301p;
        if (bVar.f9303b == zC) {
            return zOnStateChange;
        }
        bVar.f9303b = zC;
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f9301p.f9302a.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f9301p.f9302a.setColorFilter(colorFilter);
    }

    @Override // f8.n
    public void setShapeAppearanceModel(k kVar) {
        this.f9301p.f9302a.setShapeAppearanceModel(kVar);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        this.f9301p.f9302a.setTint(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f9301p.f9302a.setTintList(colorStateList);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f9301p.f9302a.setTintMode(mode);
    }

    public a(k kVar) {
        this(new b(new g(kVar)));
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        g f9302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f9303b;

        public b(g gVar) {
            this.f9302a = gVar;
            this.f9303b = false;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a newDrawable() {
            return new a(new b(this));
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        public b(b bVar) {
            this.f9302a = (g) bVar.f9302a.getConstantState().newDrawable();
            this.f9303b = bVar.f9303b;
        }
    }

    private a(b bVar) {
        this.f9301p = bVar;
    }
}

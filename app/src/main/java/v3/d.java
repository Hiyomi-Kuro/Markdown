package v3;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class d extends Drawable implements Drawable.Callback, c, b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    static final PorterDuff.Mode f20808v = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f20809p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private PorterDuff.Mode f20810q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f20811r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    f f20812s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f20813t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    Drawable f20814u;

    d(f fVar, Resources resources) {
        this.f20812s = fVar;
        e(resources);
    }

    private f d() {
        return new f(this.f20812s);
    }

    private void e(Resources resources) {
        Drawable.ConstantState constantState;
        f fVar = this.f20812s;
        if (fVar == null || (constantState = fVar.f20817b) == null) {
            return;
        }
        a(constantState.newDrawable(resources));
    }

    private boolean f(int[] iArr) {
        if (!c()) {
            return false;
        }
        f fVar = this.f20812s;
        ColorStateList colorStateList = fVar.f20818c;
        PorterDuff.Mode mode = fVar.f20819d;
        if (colorStateList == null || mode == null) {
            this.f20811r = false;
            clearColorFilter();
        } else {
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (!this.f20811r || colorForState != this.f20809p || mode != this.f20810q) {
                setColorFilter(colorForState, mode);
                this.f20809p = colorForState;
                this.f20810q = mode;
                this.f20811r = true;
                return true;
            }
        }
        return false;
    }

    @Override // v3.c
    public final void a(Drawable drawable) {
        Drawable drawable2 = this.f20814u;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f20814u = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            setVisible(drawable.isVisible(), true);
            setState(drawable.getState());
            setLevel(drawable.getLevel());
            setBounds(drawable.getBounds());
            f fVar = this.f20812s;
            if (fVar != null) {
                fVar.f20817b = drawable.getConstantState();
            }
        }
        invalidateSelf();
    }

    @Override // v3.c
    public final Drawable b() {
        return this.f20814u;
    }

    protected abstract boolean c();

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        this.f20814u.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        int changingConfigurations = super.getChangingConfigurations();
        f fVar = this.f20812s;
        return changingConfigurations | (fVar != null ? fVar.getChangingConfigurations() : 0) | this.f20814u.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        f fVar = this.f20812s;
        if (fVar == null || !fVar.a()) {
            return null;
        }
        this.f20812s.f20816a = getChangingConfigurations();
        return this.f20812s;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f20814u.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f20814u.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f20814u.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getLayoutDirection() {
        return a.f(this.f20814u);
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.f20814u.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.f20814u.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.f20814u.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        return this.f20814u.getPadding(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.f20814u.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.f20814u.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return a.h(this.f20814u);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        f fVar;
        ColorStateList colorStateList = (!c() || (fVar = this.f20812s) == null) ? null : fVar.f20818c;
        return (colorStateList != null && colorStateList.isStateful()) || this.f20814u.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        this.f20814u.jumpToCurrentState();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f20813t && super.mutate() == this) {
            this.f20812s = d();
            Drawable drawable = this.f20814u;
            if (drawable != null) {
                drawable.mutate();
            }
            f fVar = this.f20812s;
            if (fVar != null) {
                Drawable drawable2 = this.f20814u;
                fVar.f20817b = drawable2 != null ? drawable2.getConstantState() : null;
            }
            this.f20813t = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f20814u;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        return a.m(this.f20814u, i10);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        return this.f20814u.setLevel(i10);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        scheduleSelf(runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f20814u.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        a.j(this.f20814u, z10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i10) {
        this.f20814u.setChangingConfigurations(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f20814u.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        this.f20814u.setDither(z10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        this.f20814u.setFilterBitmap(z10);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        return f(iArr) || this.f20814u.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f20812s.f20818c = colorStateList;
        f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f20812s.f20819d = mode;
        f(getState());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        return super.setVisible(z10, z11) || this.f20814u.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        unscheduleSelf(runnable);
    }

    d(Drawable drawable) {
        this.f20812s = d();
        a(drawable);
    }
}

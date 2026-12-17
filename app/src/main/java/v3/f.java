package v3;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class f extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f20816a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Drawable.ConstantState f20817b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    ColorStateList f20818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    PorterDuff.Mode f20819d;

    f(f fVar) {
        this.f20818c = null;
        this.f20819d = d.f20808v;
        if (fVar != null) {
            this.f20816a = fVar.f20816a;
            this.f20817b = fVar.f20817b;
            this.f20818c = fVar.f20818c;
            this.f20819d = fVar.f20819d;
        }
    }

    boolean a() {
        return this.f20817b != null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        int i10 = this.f20816a;
        Drawable.ConstantState constantState = this.f20817b;
        return i10 | (constantState != null ? constantState.getChangingConfigurations() : 0);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        return newDrawable(null);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable(Resources resources) {
        return new e(this, resources);
    }
}

package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class d1 extends w0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final WeakReference f1731b;

    public d1(Context context, Resources resources) {
        super(resources);
        this.f1731b = new WeakReference(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i10) {
        Drawable drawableA = a(i10);
        Context context = (Context) this.f1731b.get();
        if (drawableA != null && context != null) {
            v0.h().x(context, i10, drawableA);
        }
        return drawableA;
    }
}

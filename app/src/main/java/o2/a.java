package o2;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import m9.t;
import r1.o0;
import r1.y2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final y2 a(y2.a aVar, Resources resources, int i10) {
        Drawable drawable = resources.getDrawable(i10, null);
        t.c(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
        return o0.c(((BitmapDrawable) drawable).getBitmap());
    }
}

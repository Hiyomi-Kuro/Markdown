package r1;

import android.graphics.Rect;
import android.graphics.RectF;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p3 {
    public static final Rect a(f3.r rVar) {
        return new Rect(rVar.f(), rVar.h(), rVar.g(), rVar.d());
    }

    public static final Rect b(q1.g gVar) {
        return new Rect((int) gVar.h(), (int) gVar.k(), (int) gVar.i(), (int) gVar.e());
    }

    public static final RectF c(q1.g gVar) {
        return new RectF(gVar.h(), gVar.k(), gVar.i(), gVar.e());
    }

    public static final f3.r d(Rect rect) {
        return new f3.r(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final q1.g e(Rect rect) {
        return new q1.g(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static final q1.g f(RectF rectF) {
        return new q1.g(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}

package f4;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a extends m9.q implements l9.l {

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public static final a f10196y = new a();

        a() {
            super(1, ViewParent.class, "getParent", "getParent()Landroid/view/ViewParent;", 0);
        }

        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public final ViewParent m(ViewParent viewParent) {
            return viewParent.getParent();
        }

        @Override
        public Object m(Object codexArg1) {
            return m((ViewParent) codexArg1);
        }
    }

    public static final kc.h a(View view) {
        return kc.k.n(view.getParent(), a.f10196y);
    }
}

package a5;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.RemoteViews;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d1 {
    public static final int a(RemoteViews remoteViews, c1 c1Var, int i10, int i11, Integer num) {
        if (i10 == -1) {
            throw new IllegalArgumentException("viewStubId must not be View.NO_ID");
        }
        int iIntValue = num != null ? num.intValue() : c1Var.s();
        if (iIntValue != -1) {
            androidx.core.widget.h.n(remoteViews, i10, iIntValue);
        }
        if (i11 != 0) {
            androidx.core.widget.h.o(remoteViews, i10, i11);
        }
        remoteViews.setViewVisibility(i10, 0);
        return iIntValue;
    }

    public static /* synthetic */ int b(RemoteViews remoteViews, c1 c1Var, int i10, int i11, Integer num, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i11 = 0;
        }
        if ((i12 & 8) != 0) {
            num = null;
        }
        return a(remoteViews, c1Var, i10, i11, num);
    }

    public static final float c(int i10, DisplayMetrics displayMetrics) {
        return f3.i.m(i10 / displayMetrics.density);
    }

    public static final int d(float f10, Context context) {
        return e(f10, context.getResources().getDisplayMetrics());
    }

    public static final int e(float f10, DisplayMetrics displayMetrics) {
        return (int) TypedValue.applyDimension(1, f10, displayMetrics);
    }
}

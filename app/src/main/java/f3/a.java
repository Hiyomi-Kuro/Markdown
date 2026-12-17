package f3;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final e a(Context context) {
        float f10 = context.getResources().getConfiguration().fontScale;
        float f11 = context.getResources().getDisplayMetrics().density;
        g3.a aVarB = g3.b.f10666a.b(f10);
        if (aVarB == null) {
            aVarB = new w(f10);
        }
        return new h(f11, f10, aVarB);
    }
}

package od;

import android.content.ComponentName;
import android.os.Build;
import android.os.Bundle;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final ComponentName a(Bundle bundle) {
        t.e(bundle, "<this>");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            return i10 >= 33 ? (ComponentName) bundle.getParcelable("android.intent.extra.COMPONENT_NAME", ComponentName.class) : (ComponentName) bundle.getParcelable("android.intent.extra.COMPONENT_NAME");
        }
        return null;
    }
}

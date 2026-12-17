package r4;

import android.content.Context;
import java.io.File;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final File a(Context context, String str) {
        t.e(context, "<this>");
        t.e(str, "name");
        return o4.a.a(context, str + ".preferences_pb");
    }
}

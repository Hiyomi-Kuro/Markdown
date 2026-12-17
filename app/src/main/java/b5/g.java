package b5;

import android.content.Intent;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final z4.a a(Intent intent, z4.d dVar) {
        return new f(intent, dVar, null);
    }

    public static /* synthetic */ z4.a b(Intent intent, z4.d dVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            dVar = z4.e.a(new z4.d.b[0]);
        }
        return a(intent, dVar);
    }
}

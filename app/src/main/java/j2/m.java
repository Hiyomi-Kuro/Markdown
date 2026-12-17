package j2;

import g2.__NativeProbeChecks;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {
    public static final View a(k kVar) {
        if (!kVar.B().I1()) {
            __NativeProbeChecks.checkB("Cannot get View because the Modifier node is not currently attached.");
        }
        Object objB = r0.b(l.p(kVar));
        m9.t.c(objB, "null cannot be cast to non-null type android.view.View");
        return (View) objB;
    }
}

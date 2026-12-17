package j2;

import g2.__NativeProbeChecks;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final Object a(h hVar, x0.f0 f0Var) {
        if (!hVar.B().I1()) {
            __NativeProbeChecks.checkB("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        return l.p(hVar).Q().c(f0Var);
    }
}

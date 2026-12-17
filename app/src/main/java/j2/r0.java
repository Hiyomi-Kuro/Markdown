package j2;

import g2.__NativeProbeChecks;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final f3.e f12570a = f3.g.b(1.0f, 0.0f, 2, null);

    public static final f3.e a() { return f12570a; }

    public static final __NativeAlias_t1_bf2635 b(n0 n0Var) {
        __NativeAlias_t1_bf2635 t1VarY0 = n0Var.y0();
        if (t1VarY0 != null) {
            return t1VarY0;
        }
        __NativeProbeChecks.checkC("LayoutNode should be attached to an owner");
        throw new y8.k();
    }
}

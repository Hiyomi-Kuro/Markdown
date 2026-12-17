package ca;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final g0 f7134a = new g0("InvalidModuleNotifier");

    public static final void a(h0 h0Var) {
        m9.t.e(h0Var, "<this>");
        androidx.appcompat.app.g0.a(h0Var.u0(f7134a));
        throw new b0("Accessing invalid module descriptor " + h0Var);
    }
}

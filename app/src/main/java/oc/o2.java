package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class o2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o2 f15010a = new o2();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f15011b = tc.k0.a(new tc.f0("ThreadLocalEventLoop"));

    private o2() {
    }

    public final c1 a() {
        return (c1) f15011b.get();
    }

    public final c1 b() {
        ThreadLocal threadLocal = f15011b;
        c1 c1Var = (c1) threadLocal.get();
        if (c1Var != null) {
            return c1Var;
        }
        c1 c1VarA = f1.a();
        threadLocal.set(c1VarA);
        return c1VarA;
    }

    public final void c() {
        f15011b.set(null);
    }

    public final void d(c1 c1Var) {
        f15011b.set(c1Var);
    }
}

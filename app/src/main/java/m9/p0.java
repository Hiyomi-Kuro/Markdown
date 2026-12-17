package m9;

import w9.m3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q0 f14425a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final t9.c[] f14426b;

    static {
        q0 q0Var = null;
        try {
            q0Var = (q0) m3.class.newInstance();
        } catch (ClassCastException | IllegalAccessException | InstantiationException unused) {
        }
        if (q0Var == null) {
            q0Var = new q0();
        }
        f14425a = q0Var;
        f14426b = new t9.c[0];
    }

    public static t9.f a(p pVar) {
        return f14425a.a(pVar);
    }

    public static t9.c b(Class cls) {
        return f14425a.b(cls);
    }

    public static t9.e c(Class cls) {
        return f14425a.c(cls, "");
    }

    public static t9.h d(x xVar) {
        return f14425a.d(xVar);
    }

    public static t9.i e(z zVar) {
        return f14425a.e(zVar);
    }

    public static t9.l f(d0 d0Var) {
        return f14425a.f(d0Var);
    }

    public static t9.m g(f0 f0Var) {
        return f14425a.g(f0Var);
    }

    public static t9.n h(h0 h0Var) {
        return f14425a.h(h0Var);
    }

    public static String i(o oVar) {
        return f14425a.i(oVar);
    }

    public static String j(v vVar) {
        return f14425a.j(vVar);
    }
}

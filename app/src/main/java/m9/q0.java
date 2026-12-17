package m9;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class q0 {
    public t9.f a(p pVar) {
        return pVar;
    }

    public t9.c b(Class cls) {
        return new i(cls);
    }

    public t9.e c(Class cls, String str) {
        return new c0(cls, str);
    }

    public t9.h d(x xVar) {
        return xVar;
    }

    public t9.i e(z zVar) {
        return zVar;
    }

    public t9.l f(d0 d0Var) {
        return d0Var;
    }

    public t9.m g(f0 f0Var) {
        return f0Var;
    }

    public t9.n h(h0 h0Var) {
        return h0Var;
    }

    public String i(o oVar) {
        String string = oVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }

    public String j(v vVar) {
        return i(vVar);
    }
}

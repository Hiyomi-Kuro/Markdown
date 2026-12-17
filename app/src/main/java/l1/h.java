package l1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d(q2.k kVar) {
        return kVar.v().b(q2.j.f16671a.k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e(q2.k kVar) {
        return kVar.v().b(q2.w.f16720a.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean f(q2.k kVar) {
        if (kVar.v().b(q2.j.f16671a.k())) {
            return true;
        }
        p.o0 o0VarV = kVar.v();
        q2.w wVar = q2.w.f16720a;
        return o0VarV.b(wVar.e()) || kVar.v().b(wVar.c());
    }
}

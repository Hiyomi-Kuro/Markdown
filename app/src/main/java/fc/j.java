package fc;

import ca.s1;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f10547a = new j();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f10548b = "second parameter must be of type KProperty<*> or its supertype";

    private j() {
    }

    @Override // fc.f
    public /* bridge */ String a(ca.z zVar) {
        return f.a.a(this, zVar);
    }

    @Override // fc.f
    public boolean b(ca.z zVar) {
        m9.t.e(zVar, "functionDescriptor");
        s1 s1Var = (s1) zVar.l().get(1);
        z9.n.b bVar = z9.n.f24395k;
        m9.t.b(s1Var);
        r0 r0VarA = bVar.a(ob.e.s(s1Var));
        if (r0VarA == null) {
            return false;
        }
        r0 type = s1Var.getType();
        m9.t.d(type, "getType(...)");
        return dc.d.w(r0VarA, dc.d.A(type));
    }

    @Override // fc.f
    public String getDescription() {
        return f10548b;
    }
}

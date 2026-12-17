package qa;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends u0 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final i f16907o = new i();

    private i() {
    }

    private final boolean k(ca.b bVar) {
        return z8.u.V(u0.f16995a.e(), za.c0.d(bVar));
    }

    public static final ca.z l(ca.z zVar) {
        m9.t.e(zVar, "functionDescriptor");
        i iVar = f16907o;
        gb.f name = zVar.getName();
        m9.t.d(name, "getName(...)");
        if (iVar.n(name)) {
            return (ca.z) ob.e.i(zVar, false, g.f16899p, 1, null);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(ca.b bVar) {
        m9.t.e(bVar, "it");
        return f16907o.k(bVar);
    }

    public static final u0.b o(ca.b bVar) {
        ca.b bVarI;
        String strD;
        m9.t.e(bVar, "<this>");
        u0.a aVar = u0.f16995a;
        if (!aVar.d().contains(bVar.getName()) || (bVarI = ob.e.i(bVar, false, h.f16901p, 1, null)) == null || (strD = za.c0.d(bVarI)) == null) {
            return null;
        }
        return aVar.l(strD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(ca.b bVar) {
        m9.t.e(bVar, "it");
        return (bVar instanceof ca.z) && f16907o.k(bVar);
    }

    public final boolean n(gb.f fVar) {
        m9.t.e(fVar, "<this>");
        return u0.f16995a.d().contains(fVar);
    }
}

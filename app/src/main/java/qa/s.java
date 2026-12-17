package qa;

import ca.y0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class s implements kb.j {
    @Override // kb.j
    public kb.j.a a() {
        return kb.j.a.BOTH;
    }

    @Override // kb.j
    public kb.j.b b(ca.a aVar, ca.a aVar2, ca.e eVar) {
        m9.t.e(aVar, "superDescriptor");
        m9.t.e(aVar2, "subDescriptor");
        if (!(aVar2 instanceof y0) || !(aVar instanceof y0)) {
            return kb.j.b.UNKNOWN;
        }
        y0 y0Var = (y0) aVar2;
        y0 y0Var2 = (y0) aVar;
        if (!m9.t.a(y0Var.getName(), y0Var2.getName())) {
            return kb.j.b.UNKNOWN;
        }
        if (ua.d.a(y0Var) && ua.d.a(y0Var2)) {
            return kb.j.b.OVERRIDABLE;
        }
        return (ua.d.a(y0Var) || ua.d.a(y0Var2)) ? kb.j.b.INCOMPATIBLE : kb.j.b.UNKNOWN;
    }
}

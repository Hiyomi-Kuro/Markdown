package mb;

import ca.h0;
import yb.c1;
import yb.r0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final gb.b f14475b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gb.f f14476c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(gb.b bVar, gb.f fVar) {
        super(y8.c0.a(bVar, fVar));
        m9.t.e(bVar, "enumClassId");
        m9.t.e(fVar, "enumEntryName");
        this.f14475b = bVar;
        this.f14476c = fVar;
    }

    @Override // mb.g
    public r0 a(h0 h0Var) {
        c1 c1VarW;
        m9.t.e(h0Var, "module");
        ca.e eVarB = ca.y.b(h0Var, this.f14475b);
        if (eVarB != null) {
            if (!kb.i.A(eVarB)) {
                eVarB = null;
            }
            if (eVarB != null && (c1VarW = eVarB.w()) != null) {
                return c1VarW;
            }
        }
        ac.k kVar = ac.k.M0;
        String string = this.f14475b.toString();
        String string2 = this.f14476c.toString();
        m9.t.d(string2, "toString(...)");
        return ac.l.d(kVar, string, string2);
    }

    public final gb.f c() {
        return this.f14476c;
    }

    @Override // mb.g
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f14475b.h());
        sb2.append('.');
        sb2.append(this.f14476c);
        return sb2.toString();
    }
}

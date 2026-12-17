package e9;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d extends a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c9.i f9693q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private transient c9.e f9694r;

    public d(c9.e eVar, c9.i iVar) {
        super(eVar);
        this.f9693q = iVar;
    }

    @Override // e9.a
    protected void A() {
        c9.e eVar = this.f9694r;
        if (eVar != null && eVar != this) {
            c9.i.b bVarC = getContext().c(c9.f.f7118d);
            t.b(bVarC);
            ((c9.f) bVarC).Z(eVar);
        }
        this.f9694r = c.f9692p;
    }

    public final c9.e C() {
        c9.e eVarF = this.f9694r;
        if (eVarF == null) {
            c9.f fVar = (c9.f) getContext().c(c9.f.f7118d);
            if (fVar == null || (eVarF = fVar.F(this)) == null) {
                eVarF = this;
            }
            this.f9694r = eVarF;
        }
        return eVarF;
    }

    @Override // c9.e
    public c9.i getContext() {
        c9.i iVar = this.f9693q;
        t.b(iVar);
        return iVar;
    }

    public d(c9.e eVar) {
        this(eVar, eVar != null ? eVar.getContext() : null);
    }
}

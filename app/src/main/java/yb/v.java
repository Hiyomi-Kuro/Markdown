package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class v implements u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f24020a;

    private final boolean h(ca.h hVar) {
        return (ac.l.m(hVar) || kb.i.E(hVar)) ? false : true;
    }

    @Override // yb.u1
    public abstract ca.h d();

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1) || obj.hashCode() != hashCode()) {
            return false;
        }
        u1 u1Var = (u1) obj;
        if (u1Var.a().size() != a().size()) {
            return false;
        }
        ca.h hVarD = d();
        ca.h hVarD2 = u1Var.d();
        if (hVarD2 != null && h(hVarD) && h(hVarD2)) {
            return j(hVarD2);
        }
        return false;
    }

    protected final boolean g(ca.h hVar, ca.h hVar2) {
        m9.t.e(hVar, "first");
        m9.t.e(hVar2, "second");
        if (!m9.t.a(hVar.getName(), hVar2.getName())) {
            return false;
        }
        ca.m mVarB = hVar.b();
        for (ca.m mVarB2 = hVar2.b(); mVarB != null && mVarB2 != null; mVarB2 = mVarB2.b()) {
            if (mVarB instanceof ca.h0) {
                return mVarB2 instanceof ca.h0;
            }
            if (mVarB2 instanceof ca.h0) {
                return false;
            }
            if (mVarB instanceof ca.n0) {
                return (mVarB2 instanceof ca.n0) && m9.t.a(((ca.n0) mVarB).e(), ((ca.n0) mVarB2).e());
            }
            if ((mVarB2 instanceof ca.n0) || !m9.t.a(mVarB.getName(), mVarB2.getName())) {
                return false;
            }
            mVarB = mVarB.b();
        }
        return true;
    }

    public int hashCode() {
        int i10 = this.f24020a;
        if (i10 != 0) {
            return i10;
        }
        ca.h hVarD = d();
        int iHashCode = h(hVarD) ? kb.i.m(hVarD).hashCode() : System.identityHashCode(this);
        this.f24020a = iHashCode;
        return iHashCode;
    }

    protected abstract boolean j(ca.h hVar);
}

package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f23873a = new d();

    private d() {
    }

    private final boolean a(cc.s sVar, cc.j jVar, cc.j jVar2) {
        if (sVar.z0(jVar) != sVar.z0(jVar2) || sVar.v0(jVar) != sVar.v0(jVar2) || sVar.S(jVar) != sVar.S(jVar2) || !sVar.B(sVar.g(jVar), sVar.g(jVar2))) {
            return false;
        }
        if (sVar.j0(jVar, jVar2)) {
            return true;
        }
        int iZ0 = sVar.z0(jVar);
        for (int i10 = 0; i10 < iZ0; i10++) {
            cc.m mVarX = sVar.x(jVar, i10);
            cc.m mVarX2 = sVar.x(jVar2, i10);
            if (sVar.b(mVarX) != sVar.b(mVarX2)) {
                return false;
            }
            if (!sVar.b(mVarX)) {
                if (sVar.c0(mVarX) != sVar.c0(mVarX2)) {
                    return false;
                }
                cc.i iVarY = sVar.Y(mVarX);
                m9.t.b(iVarY);
                cc.i iVarY2 = sVar.Y(mVarX2);
                m9.t.b(iVarY2);
                if (!c(sVar, iVarY, iVarY2)) {
                    return false;
                }
            }
        }
        return true;
    }

    private final boolean c(cc.s sVar, cc.i iVar, cc.i iVar2) {
        if (iVar == iVar2) {
            return true;
        }
        cc.j jVarH = sVar.h(iVar);
        cc.j jVarH2 = sVar.h(iVar2);
        if (jVarH != null && jVarH2 != null) {
            return a(sVar, jVarH, jVarH2);
        }
        cc.g gVarO0 = sVar.O0(iVar);
        cc.g gVarO1 = sVar.O0(iVar2);
        return gVarO0 != null && gVarO1 != null && a(sVar, sVar.d(gVarO0), sVar.d(gVarO1)) && a(sVar, sVar.c(gVarO0), sVar.c(gVarO1));
    }

    public final boolean b(cc.s sVar, cc.i iVar, cc.i iVar2) {
        m9.t.e(sVar, "context");
        m9.t.e(iVar, "a");
        m9.t.e(iVar2, "b");
        return c(sVar, iVar, iVar2);
    }
}

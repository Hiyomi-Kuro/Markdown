package ub;

import ca.g1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u extends r {
    private bb.n A;
    private rb.k B;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final db.a f20553w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final wb.s f20554x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final db.e f20555y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final n0 f20556z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(gb.c cVar, xb.n nVar, ca.h0 h0Var, bb.n nVar2, db.a aVar, wb.s sVar) {
        super(cVar, nVar, h0Var);
        m9.t.e(cVar, "fqName");
        m9.t.e(nVar, "storageManager");
        m9.t.e(h0Var, "module");
        m9.t.e(nVar2, "proto");
        m9.t.e(aVar, "metadataVersion");
        this.f20553w = aVar;
        this.f20554x = sVar;
        bb.q qVarO = nVar2.O();
        m9.t.d(qVarO, "getStrings(...)");
        bb.p pVarN = nVar2.N();
        m9.t.d(pVarN, "getQualifiedNames(...)");
        db.e eVar = new db.e(qVarO, pVarN);
        this.f20555y = eVar;
        this.f20556z = new n0(nVar2, eVar, aVar, new s(this));
        this.A = nVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g1 U0(u uVar, gb.b bVar) {
        m9.t.e(bVar, "it");
        wb.s sVar = uVar.f20554x;
        if (sVar != null) {
            return sVar;
        }
        g1 g1Var = g1.f7161a;
        m9.t.d(g1Var, "NO_SOURCE");
        return g1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Collection W0(u uVar) {
        Collection collectionB = uVar.L0().b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionB) {
            gb.b bVar = (gb.b) obj;
            if (!bVar.j() && !l.f20477c.a().contains(bVar)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(z8.u.w(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((gb.b) it.next()).h());
        }
        return arrayList2;
    }

    @Override // ub.r
    public void R0(n nVar) {
        m9.t.e(nVar, "components");
        bb.n nVar2 = this.A;
        if (nVar2 == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.A = null;
        bb.m mVarM = nVar2.M();
        m9.t.d(mVarM, "getPackage(...)");
        this.B = new wb.m0(this, mVarM, this.f20555y, this.f20553w, this.f20554x, nVar, "scope of " + this, new t(this));
    }

    @Override // ub.r
    /* JADX INFO: renamed from: V0, reason: merged with bridge method [inline-methods] */
    public n0 L0() {
        return this.f20556z;
    }

    @Override // ca.n0
    public rb.k u() {
        rb.k kVar = this.B;
        if (kVar != null) {
            return kVar;
        }
        m9.t.r("_memberScope");
        return null;
    }
}

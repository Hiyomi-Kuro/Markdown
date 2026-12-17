package ua;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements rb.k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f20316f = {m9.p0.g(new m9.g0(f.class, "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ta.k f20317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f20318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g0 f20319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final xb.i f20320e;

    public f(ta.k kVar, xa.u uVar, d0 d0Var) {
        m9.t.e(kVar, "c");
        m9.t.e(uVar, "jPackage");
        m9.t.e(d0Var, "packageFragment");
        this.f20317b = kVar;
        this.f20318c = d0Var;
        this.f20319d = new g0(kVar, uVar, d0Var);
        this.f20320e = kVar.e().f(new e(this));
    }

    private final rb.k[] j() {
        return (rb.k[]) xb.m.a(this.f20320e, this, f20316f[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final rb.k[] k(f fVar) {
        Collection collectionValues = fVar.f20318c.U0().values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            rb.k kVarC = fVar.f20317b.a().b().c(fVar.f20318c, (za.x) it.next());
            if (kVarC != null) {
                arrayList.add(kVarC);
            }
        }
        return (rb.k[]) hc.a.b(arrayList).toArray(new rb.k[0]);
    }

    @Override // rb.k
    public Set a() {
        rb.k[] kVarArrJ = j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (rb.k kVar : kVarArrJ) {
            z8.u.B(linkedHashSet, kVar.a());
        }
        linkedHashSet.addAll(this.f20319d.a());
        return linkedHashSet;
    }

    @Override // rb.k
    public Collection b(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        l(fVar, bVar);
        g0 g0Var = this.f20319d;
        rb.k[] kVarArrJ = j();
        Collection collectionB = g0Var.b(fVar, bVar);
        for (rb.k kVar : kVarArrJ) {
            collectionB = hc.a.a(collectionB, kVar.b(fVar, bVar));
        }
        return collectionB == null ? z8.x0.d() : collectionB;
    }

    @Override // rb.k
    public Set c() {
        rb.k[] kVarArrJ = j();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (rb.k kVar : kVarArrJ) {
            z8.u.B(linkedHashSet, kVar.c());
        }
        linkedHashSet.addAll(this.f20319d.c());
        return linkedHashSet;
    }

    @Override // rb.k
    public Collection d(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        l(fVar, bVar);
        g0 g0Var = this.f20319d;
        rb.k[] kVarArrJ = j();
        Collection collectionD = g0Var.d(fVar, bVar);
        for (rb.k kVar : kVarArrJ) {
            collectionD = hc.a.a(collectionD, kVar.d(fVar, bVar));
        }
        return collectionD == null ? z8.x0.d() : collectionD;
    }

    @Override // rb.n
    public ca.h e(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        l(fVar, bVar);
        ca.e eVarE = this.f20319d.e(fVar, bVar);
        if (eVarE != null) {
            return eVarE;
        }
        ca.h hVar = null;
        for (rb.k kVar : j()) {
            ca.h hVarE = kVar.e(fVar, bVar);
            if (hVarE != null) {
                if (!(hVarE instanceof ca.i) || !((ca.d0) hVarE).O()) {
                    return hVarE;
                }
                if (hVar == null) {
                    hVar = hVarE;
                }
            }
        }
        return hVar;
    }

    @Override // rb.n
    public Collection f(rb.d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        m9.t.e(lVar, "nameFilter");
        g0 g0Var = this.f20319d;
        rb.k[] kVarArrJ = j();
        Collection collectionF = g0Var.f(dVar, lVar);
        for (rb.k kVar : kVarArrJ) {
            collectionF = hc.a.a(collectionF, kVar.f(dVar, lVar));
        }
        return collectionF == null ? z8.x0.d() : collectionF;
    }

    @Override // rb.k
    public Set g() {
        Set setA = rb.m.a(z8.n.F(j()));
        if (setA == null) {
            return null;
        }
        setA.addAll(this.f20319d.g());
        return setA;
    }

    public final g0 i() {
        return this.f20319d;
    }

    public void l(gb.f fVar, ka.b bVar) {
        m9.t.e(fVar, "name");
        m9.t.e(bVar, "location");
        ja.a.b(this.f20317b.a().l(), bVar, this.f20318c, fVar);
    }

    public String toString() {
        return "scope for " + this.f20318c;
    }
}

package fa;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class p0 extends rb.l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ca.h0 f10413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gb.c f10414c;

    public p0(ca.h0 h0Var, gb.c cVar) {
        m9.t.e(h0Var, "moduleDescriptor");
        m9.t.e(cVar, "fqName");
        this.f10413b = h0Var;
        this.f10414c = cVar;
    }

    @Override // rb.l, rb.n
    public Collection f(rb.d dVar, l9.l lVar) {
        m9.t.e(dVar, "kindFilter");
        m9.t.e(lVar, "nameFilter");
        if (!dVar.a(rb.d.f17341c.f())) {
            return z8.u.l();
        }
        if (this.f10414c.c() && dVar.l().contains(rb.c.b.f17340a)) {
            return z8.u.l();
        }
        Collection collectionP = this.f10413b.p(this.f10414c, lVar);
        ArrayList arrayList = new ArrayList(collectionP.size());
        Iterator it = collectionP.iterator();
        while (it.hasNext()) {
            gb.f fVarF = ((gb.c) it.next()).f();
            if (((Boolean) lVar.m(fVarF)).booleanValue()) {
                ic.a.a(arrayList, h(fVarF));
            }
        }
        return arrayList;
    }

    @Override // rb.l, rb.k
    public Set g() {
        return z8.x0.d();
    }

    protected final ca.u0 h(gb.f fVar) {
        m9.t.e(fVar, "name");
        if (fVar.m()) {
            return null;
        }
        ca.u0 u0VarZ0 = this.f10413b.z0(this.f10414c.b(fVar));
        if (u0VarZ0.isEmpty()) {
            return null;
        }
        return u0VarZ0;
    }

    public String toString() {
        return "subpackages of " + this.f10414c + " from " + this.f10413b;
    }
}

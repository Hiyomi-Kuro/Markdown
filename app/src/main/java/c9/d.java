package c9;

import java.io.Serializable;
import l9.p;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements i, Serializable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final i f7116p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final i.b f7117q;

    public d(i iVar, i.b bVar) {
        t.e(iVar, "left");
        t.e(bVar, "element");
        this.f7116p = iVar;
        this.f7117q = bVar;
    }

    private final boolean g(i.b bVar) {
        return t.a(c(bVar.getKey()), bVar);
    }

    private final boolean h(d dVar) {
        while (g(dVar.f7117q)) {
            i iVar = dVar.f7116p;
            if (!(iVar instanceof d)) {
                t.c(iVar, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return g((i.b) iVar);
            }
            dVar = (d) iVar;
        }
        return false;
    }

    private final int j() {
        int i10 = 2;
        d dVar = this;
        while (true) {
            i iVar = dVar.f7116p;
            dVar = iVar instanceof d ? (d) iVar : null;
            if (dVar == null) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String k(String str, i.b bVar) {
        t.e(str, "acc");
        t.e(bVar, "element");
        if (str.length() == 0) {
            return bVar.toString();
        }
        return str + ", " + bVar;
    }

    @Override // c9.i
    public i R(i.c cVar) {
        t.e(cVar, "key");
        if (this.f7117q.c(cVar) != null) {
            return this.f7116p;
        }
        i iVarR = this.f7116p.R(cVar);
        if (iVarR == this.f7116p) {
            return this;
        }
        return iVarR == j.f7120p ? this.f7117q : new d(iVarR, this.f7117q);
    }

    @Override // c9.i
    public Object U(Object obj, p pVar) {
        t.e(pVar, "operation");
        return pVar.u(this.f7116p.U(obj, pVar), this.f7117q);
    }

    @Override // c9.i
    public i.b c(i.c cVar) {
        t.e(cVar, "key");
        d dVar = this;
        while (true) {
            i.b bVarC = dVar.f7117q.c(cVar);
            if (bVarC != null) {
                return bVarC;
            }
            i iVar = dVar.f7116p;
            if (!(iVar instanceof d)) {
                return iVar.c(cVar);
            }
            dVar = (d) iVar;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.j() == j() && dVar.h(this);
    }

    public int hashCode() {
        return this.f7116p.hashCode() + this.f7117q.hashCode();
    }

    public String toString() {
        return '[' + ((String) U("", new p() { // from class: c9.c
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return d.k((String) obj, (i.b) obj2);
            }
        })) + ']';
    }

    @Override // c9.i
    public /* bridge */ i y(i iVar) {
        return i.a.b(this, iVar);
    }
}

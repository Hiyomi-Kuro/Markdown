package da;

import c.j0;
import java.util.Iterator;
import java.util.List;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class o implements h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f9360p;

    public o(List list) {
        t.e(list, "delegates");
        this.f9360p = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c j(gb.c cVar, h hVar) {
        t.e(hVar, "it");
        return hVar.b(cVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kc.h m(h hVar) {
        t.e(hVar, "it");
        return u.U(hVar);
    }

    @Override // da.h
    public c b(gb.c cVar) {
        t.e(cVar, "fqName");
        return (c) kc.k.B(kc.k.I(u.U(this.f9360p), new m(cVar)));
    }

    @Override // da.h
    public boolean i(gb.c cVar) {
        t.e(cVar, "fqName");
        Iterator it = u.U(this.f9360p).iterator();
        while (it.hasNext()) {
            if (((h) it.next()).i(cVar)) {
                return true;
            }
        }
        return false;
    }

    @Override // da.h
    public boolean isEmpty() {
        List list = this.f9360p;
        if (j0.a(list) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((h) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return kc.k.C(u.U(this.f9360p), n.f9359p).iterator();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(h... hVarArr) {
        this(z8.n.B0(hVarArr));
        t.e(hVarArr, "delegates");
    }
}

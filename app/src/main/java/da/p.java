package da;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class p implements h {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final h f9361p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f9362q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final l9.l f9363r;

    public p(h hVar, boolean z10, l9.l lVar) {
        t.e(hVar, "delegate");
        t.e(lVar, "fqNameFilter");
        this.f9361p = hVar;
        this.f9362q = z10;
        this.f9363r = lVar;
    }

    private final boolean e(c cVar) {
        gb.c cVarE = cVar.e();
        return cVarE != null && ((Boolean) this.f9363r.m(cVarE)).booleanValue();
    }

    @Override // da.h
    public c b(gb.c cVar) {
        t.e(cVar, "fqName");
        if (((Boolean) this.f9363r.m(cVar)).booleanValue()) {
            return this.f9361p.b(cVar);
        }
        return null;
    }

    @Override // da.h
    public boolean i(gb.c cVar) {
        t.e(cVar, "fqName");
        if (((Boolean) this.f9363r.m(cVar)).booleanValue()) {
            return this.f9361p.i(cVar);
        }
        return false;
    }

    @Override // da.h
    public boolean isEmpty() {
        boolean z10;
        h hVar = this.f9361p;
        if (!(hVar instanceof Collection) || !((Collection) hVar).isEmpty()) {
            Iterator it = hVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                if (e((c) it.next())) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
        }
        if (this.f9362q) {
            return !z10;
        }
        return z10;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        h hVar = this.f9361p;
        ArrayList arrayList = new ArrayList();
        for (Object obj : hVar) {
            if (e((c) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList.iterator();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(h hVar, l9.l lVar) {
        this(hVar, false, lVar);
        t.e(hVar, "delegate");
        t.e(lVar, "fqNameFilter");
    }
}

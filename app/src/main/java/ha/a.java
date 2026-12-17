package ha;

import fa.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import m9.t;
import z8.u;
import za.n;
import za.w;
import za.x;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f11645a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f11646b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentHashMap f11647c;

    public a(n nVar, g gVar) {
        t.e(nVar, "resolver");
        t.e(gVar, "kotlinClassFinder");
        this.f11645a = nVar;
        this.f11646b = gVar;
        this.f11647c = new ConcurrentHashMap();
    }

    public final rb.k a(f fVar) {
        Collection collectionE;
        t.e(fVar, "fileClass");
        ConcurrentHashMap concurrentHashMap = this.f11647c;
        gb.b bVarI = fVar.i();
        Object obj = concurrentHashMap.get(bVarI);
        if (obj == null) {
            gb.c cVarF = fVar.i().f();
            if (fVar.b().c() == ab.a.EnumC0013a.MULTIFILE_CLASS) {
                List<String> listF = fVar.b().f();
                collectionE = new ArrayList();
                for (String str : listF) {
                    gb.b.a aVar = gb.b.f10911d;
                    gb.c cVarE = pb.d.d(str).e();
                    t.d(cVarE, "getFqNameForTopLevelClassMaybeWithDollars(...)");
                    x xVarA = w.a(this.f11646b, aVar.c(cVarE), this.f11645a.f().g().g());
                    if (xVarA != null) {
                        collectionE.add(xVarA);
                    }
                }
            } else {
                collectionE = u.e(fVar);
            }
            p pVar = new p(this.f11645a.f().q(), cVarF);
            ArrayList arrayList = new ArrayList();
            Iterator it = collectionE.iterator();
            while (it.hasNext()) {
                rb.k kVarC = this.f11645a.c(pVar, (x) it.next());
                if (kVarC != null) {
                    arrayList.add(kVarC);
                }
            }
            List listJ0 = u.J0(arrayList);
            rb.k kVarA = rb.b.f17335d.a("package " + cVarF + " (" + fVar + ')', listJ0);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(bVarI, kVarA);
            obj = objPutIfAbsent == null ? kVarA : objPutIfAbsent;
        }
        t.d(obj, "getOrPut(...)");
        return (rb.k) obj;
    }
}

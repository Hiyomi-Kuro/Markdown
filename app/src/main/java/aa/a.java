package aa;

import androidx.appcompat.app.g0;
import ca.h0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import lc.p;
import m9.t;
import xb.n;
import z8.u;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements ea.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h0 f833b;

    public a(n nVar, h0 h0Var) {
        t.e(nVar, "storageManager");
        t.e(h0Var, "module");
        this.f832a = nVar;
        this.f833b = h0Var;
    }

    @Override // ea.b
    public Collection a(gb.c cVar) {
        t.e(cVar, "packageFqName");
        return x0.d();
    }

    @Override // ea.b
    public ca.e b(gb.b bVar) {
        gb.c cVarF;
        g.b bVarC;
        t.e(bVar, "classId");
        if (bVar.i() || bVar.j()) {
            return null;
        }
        String strA = bVar.g().a();
        if (!p.S(strA, "Function", false, 2, null) || (bVarC = g.f858c.a().c((cVarF = bVar.f()), strA)) == null) {
            return null;
        }
        f fVarA = bVarC.a();
        int iB = bVarC.b();
        List listN = this.f833b.z0(cVarF).N();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN) {
            if (obj instanceof z9.c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
        }
        g0.a(u.d0(arrayList2));
        return new b(this.f832a, (z9.c) u.b0(arrayList), fVarA, iB);
    }

    @Override // ea.b
    public boolean c(gb.c cVar, gb.f fVar) {
        t.e(cVar, "packageFqName");
        t.e(fVar, "name");
        String strF = fVar.f();
        t.d(strF, "asString(...)");
        return (p.O(strF, "Function", false, 2, null) || p.O(strF, "KFunction", false, 2, null) || p.O(strF, "SuspendFunction", false, 2, null) || p.O(strF, "KSuspendFunction", false, 2, null)) && g.f858c.a().c(cVar, strF) != null;
    }
}

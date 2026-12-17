package uc;

import c9.e;
import l9.l;
import l9.p;
import tc.k;
import y8.n0;
import y8.x;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    @SuppressWarnings("unchecked")
    private static final <T extends Throwable> void a(e eVar, Throwable th) throws T {
        x.a aVar = x.f23732q;
        eVar.o(x.b(y.a(th)));
        throw (T) th;
    }

    public static final void b(e eVar, e eVar2) {
        try {
            e eVarC = d9.b.c(eVar);
            x.a aVar = x.f23732q;
            k.c(eVarC, x.b(n0.f23721a), null, 2, null);
        } catch (Throwable th) {
            uc.a.<RuntimeException>a(eVar2, th);
        }
    }

    public static final void c(p pVar, Object obj, e eVar, l lVar) {
        try {
            e eVarC = d9.b.c(d9.b.a(pVar, obj, eVar));
            x.a aVar = x.f23732q;
            k.b(eVarC, x.b(n0.f23721a), lVar);
        } catch (Throwable th) {
            uc.a.<RuntimeException>a(eVar, th);
        }
    }

    public static /* synthetic */ void d(p pVar, Object obj, e eVar, l lVar, int i10, Object obj2) {
        if ((i10 & 4) != 0) {
            lVar = null;
        }
        c(pVar, obj, eVar, lVar);
    }
}

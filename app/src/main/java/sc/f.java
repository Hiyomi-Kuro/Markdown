package sc;

import m9.v0;
import tc.j0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static final Object b(c9.i iVar, Object obj, Object obj2, l9.p pVar, c9.e eVar) {
        Object objC = j0.c(iVar, obj2);
        try {
            u uVar = new u(eVar, iVar);
            Object objD = !(pVar instanceof e9.a) ? d9.b.d(pVar, obj, uVar) : ((l9.p) v0.d(pVar, 2)).u(obj, uVar);
            j0.a(iVar, objC);
            if (objD == d9.b.f()) {
                e9.h.c(eVar);
            }
            return objD;
        } catch (Throwable th) {
            j0.a(iVar, objC);
            throw th;
        }
    }

    public static /* synthetic */ Object c(c9.i iVar, Object obj, Object obj2, l9.p pVar, c9.e eVar, int i10, Object obj3) {
        if ((i10 & 4) != 0) {
            obj2 = j0.b(iVar);
        }
        return b(iVar, obj, obj2, pVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final rc.e d(rc.e eVar, c9.i iVar) {
        return eVar instanceof t ? eVar : eVar instanceof o ? eVar : new w(eVar, iVar);
    }
}

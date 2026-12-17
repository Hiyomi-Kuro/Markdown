package rc;

import oc.q1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class j {
    public static final d a(d dVar, int i10, qc.a aVar) {
        int i11;
        if (i10 < 0 && i10 != -2 && i10 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i10).toString());
        }
        if (i10 == -1 && aVar != qc.a.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == -1) {
            aVar = qc.a.DROP_OLDEST;
            i11 = 0;
        } else {
            i11 = i10;
        }
        qc.a aVar2 = aVar;
        return dVar instanceof sc.m ? sc.m.a.a((sc.m) dVar, null, i11, aVar2, 1, null) : new sc.h(dVar, null, i11, aVar2, 2, null);
    }

    public static /* synthetic */ d b(d dVar, int i10, qc.a aVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = -2;
        }
        if ((i11 & 2) != 0) {
            aVar = qc.a.SUSPEND;
        }
        return f.a(dVar, i10, aVar);
    }

    private static final void c(c9.i iVar) {
        if (iVar.c(q1.f15017k) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + iVar).toString());
    }

    public static final d d(d dVar) {
        return b(dVar, -1, null, 2, null);
    }

    public static final d e(d dVar, c9.i iVar) {
        c(iVar);
        if (m9.t.a(iVar, c9.j.f7120p)) {
            return dVar;
        }
        return dVar instanceof sc.m ? sc.m.a.a((sc.m) dVar, iVar, 0, null, 6, null) : new sc.h(dVar, iVar, 0, null, 12, null);
    }
}

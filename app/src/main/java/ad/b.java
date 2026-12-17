package ad;

import cd.m1;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static final t9.c a(f fVar) {
        t.e(fVar, "<this>");
        if (fVar instanceof m1) {
            return a(((m1) fVar).b());
        }
        return null;
    }

    public static final f b(fd.b bVar, f fVar) {
        yc.b bVarB;
        t.e(bVar, "<this>");
        t.e(fVar, "descriptor");
        t9.c cVarA = a(fVar);
        if (cVarA == null || (bVarB = fd.b.b(bVar, cVarA, null, 2, null)) == null) {
            return null;
        }
        return bVarB.a();
    }
}

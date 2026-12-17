package db;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static final Object a(ib.i.d dVar, ib.i.f fVar) {
        t.e(dVar, "<this>");
        t.e(fVar, "extension");
        if (dVar.x(fVar)) {
            return dVar.u(fVar);
        }
        return null;
    }

    public static final Object b(ib.i.d dVar, ib.i.f fVar, int i10) {
        t.e(dVar, "<this>");
        t.e(fVar, "extension");
        if (i10 < dVar.w(fVar)) {
            return dVar.v(fVar, i10);
        }
        return null;
    }
}

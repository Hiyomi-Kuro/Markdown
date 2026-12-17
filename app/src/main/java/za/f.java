package za;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class f {
    public static final a0 a(bb.o oVar, db.d dVar, db.h hVar, boolean z10, boolean z11, boolean z12) {
        m9.t.e(oVar, "proto");
        m9.t.e(dVar, "nameResolver");
        m9.t.e(hVar, "typeTable");
        ib.i.f fVar = eb.a.f9710d;
        m9.t.d(fVar, "propertySignature");
        eb.a.d dVar2 = (eb.a.d) db.f.a(oVar, fVar);
        if (dVar2 == null) {
            return null;
        }
        if (z10) {
            fb.d.a aVarC = fb.h.f10520a.c(oVar, dVar, hVar, z12);
            if (aVarC == null) {
                return null;
            }
            return a0.f24512b.b(aVarC);
        }
        if (!z11 || !dVar2.I()) {
            return null;
        }
        a0.a aVar = a0.f24512b;
        eb.a.c cVarD = dVar2.D();
        m9.t.d(cVarD, "getSyntheticMethod(...)");
        return aVar.c(dVar, cVarD);
    }

    public static /* synthetic */ a0 b(bb.o oVar, db.d dVar, db.h hVar, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        if ((i10 & 16) != 0) {
            z11 = false;
        }
        if ((i10 & 32) != 0) {
            z12 = true;
        }
        return a(oVar, dVar, hVar, z10, z11, z12);
    }
}

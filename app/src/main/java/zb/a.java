package zb;

import yb.t1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    public static final t1 a(boolean z10, boolean z11, b bVar, f fVar, g gVar) {
        m9.t.e(bVar, "typeSystemContext");
        m9.t.e(fVar, "kotlinTypePreparator");
        m9.t.e(gVar, "kotlinTypeRefiner");
        return new t1(z10, z11, false, true, bVar, fVar, gVar);
    }

    public static /* synthetic */ t1 b(boolean z10, boolean z11, b bVar, f fVar, g gVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z11 = true;
        }
        if ((i10 & 4) != 0) {
            bVar = __NativeAlias_s_c65d8a.f24666a;
        }
        if ((i10 & 8) != 0) {
            fVar = f.a.f24640a;
        }
        if ((i10 & 16) != 0) {
            gVar = g.a.f24641a;
        }
        return a(z10, z11, bVar, fVar, gVar);
    }
}

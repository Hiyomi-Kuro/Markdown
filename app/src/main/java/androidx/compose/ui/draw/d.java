package androidx.compose.ui.draw;

import k1.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final n a(n nVar, v1.b bVar, boolean z10, k1.e eVar, h2.f fVar, float f10, androidx.compose.ui.graphics.d dVar) {
        return nVar.e(new PainterElement(bVar, z10, eVar, fVar, f10, dVar));
    }

    public static /* synthetic */ n b(n nVar, v1.b bVar, boolean z10, k1.e eVar, h2.f fVar, float f10, androidx.compose.ui.graphics.d dVar, int i10, Object obj) {
        boolean z11 = (i10 & 2) != 0 ? true : z10;
        if ((i10 & 4) != 0) {
            eVar = k1.e.f13092a.d();
        }
        k1.e eVar2 = eVar;
        if ((i10 & 8) != 0) {
            fVar = h2.f.f11493a.b();
        }
        h2.f fVar2 = fVar;
        float f11 = (i10 & 16) != 0 ? 1.0f : f10;
        if ((i10 & 32) != 0) {
            dVar = null;
        }
        return a(nVar, bVar, z11, eVar2, fVar2, f11, dVar);
    }
}

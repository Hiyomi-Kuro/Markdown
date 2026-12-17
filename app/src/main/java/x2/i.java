package x2;

import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i {
    public static /* synthetic */ n5 a(h.b bVar, h hVar, s sVar, int i10, int i11, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolve-DPcqOEQ");
        }
        if ((i12 & 1) != 0) {
            hVar = null;
        }
        if ((i12 & 2) != 0) {
            sVar = s.f23076q.c();
        }
        if ((i12 & 4) != 0) {
            i10 = q.f23066b.b();
        }
        if ((i12 & 8) != 0) {
            i11 = r.f23070b.a();
        }
        return bVar.a(hVar, sVar, i10, i11);
    }
}

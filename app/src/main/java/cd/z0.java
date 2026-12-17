package cd;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class z0 {
    public static final void a(int i10, int i11, ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        ArrayList arrayList = new ArrayList();
        int i12 = (~i10) & i11;
        for (int i13 = 0; i13 < 32; i13++) {
            if ((i12 & 1) != 0) {
                arrayList.add(fVar.r(i13));
            }
            i12 >>>= 1;
        }
        throw new yc.c(arrayList, fVar.n());
    }
}

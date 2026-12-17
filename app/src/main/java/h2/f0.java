package h2;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f0 {
    public static e0 a(androidx.compose.ui.layout.l lVar, int i10, int i11, Map map, l9.l lVar2) {
        return lVar.n0(i10, i11, map, null, lVar2);
    }

    public static /* synthetic */ e0 b(androidx.compose.ui.layout.l lVar, int i10, int i11, Map map, l9.l lVar2, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i12 & 4) != 0) {
            map = z8.p0.i();
        }
        return lVar.O(i10, i11, map, lVar2);
    }

    public static /* synthetic */ e0 c(androidx.compose.ui.layout.l lVar, int i10, int i11, Map map, l9.l lVar2, l9.l lVar3, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i12 & 4) != 0) {
            map = z8.p0.i();
        }
        Map map2 = map;
        if ((i12 & 8) != 0) {
            lVar2 = null;
        }
        return lVar.n0(i10, i11, map2, lVar2, lVar3);
    }
}

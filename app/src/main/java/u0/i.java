package u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final int a(androidx.compose.ui.layout.s sVar) {
        if (sVar != null) {
            return sVar.w0();
        }
        return 0;
    }

    public static final Object b(h2.l lVar) {
        Object objY = lVar.Y();
        h2.t tVar = objY instanceof h2.t ? (h2.t) objY : null;
        if (tVar != null) {
            return tVar.b0();
        }
        return null;
    }

    public static final int c(androidx.compose.ui.layout.s sVar) {
        if (sVar != null) {
            return sVar.E0();
        }
        return 0;
    }

    public static final int d(int i10, int i11) {
        return i10 == Integer.MAX_VALUE ? i10 : s9.g.e(i10 - i11, 0);
    }
}

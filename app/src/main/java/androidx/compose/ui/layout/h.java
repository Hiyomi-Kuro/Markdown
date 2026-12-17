package androidx.compose.ui.layout;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {
    public static final Object a(h2.b0 b0Var) {
        Object objY = b0Var.Y();
        h2.t tVar = objY instanceof h2.t ? (h2.t) objY : null;
        if (tVar != null) {
            return tVar.b0();
        }
        return null;
    }

    public static final k1.n b(k1.n nVar, Object obj) {
        return nVar.e(new LayoutIdElement(obj));
    }
}

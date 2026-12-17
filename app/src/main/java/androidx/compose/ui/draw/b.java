package androidx.compose.ui.draw;

import k1.n;
import l9.l;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final o1.c a(l lVar) {
        return new a(new o1.d(), lVar);
    }

    public static final n b(n nVar, l lVar) {
        return nVar.e(new DrawBehindElement(lVar));
    }

    public static final n c(n nVar, l lVar) {
        return nVar.e(new DrawWithCacheElement(lVar));
    }

    public static final n d(n nVar, l lVar) {
        return nVar.e(new DrawWithContentElement(lVar));
    }
}

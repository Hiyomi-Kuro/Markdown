package androidx.compose.ui.input.key;

import k1.n;
import l9.l;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final n a(n nVar, l lVar) {
        return nVar.e(new KeyInputElement(lVar, null));
    }

    public static final n b(n nVar, l lVar) {
        return nVar.e(new KeyInputElement(null, lVar));
    }
}

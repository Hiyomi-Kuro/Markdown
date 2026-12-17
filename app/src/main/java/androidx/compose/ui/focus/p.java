package androidx.compose.ui.focus;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {
    public static final o a(int i10, l9.p pVar) {
        return new q(i10, pVar, null, 4, null);
    }

    public static /* synthetic */ o b(int i10, l9.p pVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = t.f2386a.a();
        }
        if ((i11 & 2) != 0) {
            pVar = null;
        }
        return a(i10, pVar);
    }
}

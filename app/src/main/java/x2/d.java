package x2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final s a(s.a aVar) {
        return aVar.d();
    }

    public static final int b(boolean z10, boolean z11) {
        if (z11 && z10) {
            return 3;
        }
        if (z10) {
            return 1;
        }
        return z11 ? 2 : 0;
    }

    public static final int c(s sVar, int i10) {
        return b(sVar.compareTo(a(s.f23076q)) >= 0, q.f(i10, q.f23066b.a()));
    }
}

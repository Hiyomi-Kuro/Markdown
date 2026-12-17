package y8;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class u extends Error {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(String str) {
        super(str);
        m9.t.e(str, "message");
    }

    public /* synthetic */ u(String str, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? "An operation is not implemented." : str);
    }
}

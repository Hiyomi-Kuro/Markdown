package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f22723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0 f22724b;

    public m0(j1.l lVar, boolean z10, a0 a0Var) {
        this.f22723a = z10;
        this.f22724b = a0Var;
    }

    public final j1.l a() {
        if (this.f22723a) {
            return null;
        }
        this.f22724b.k();
        m9.t.a(null, null);
        return null;
    }

    public /* synthetic */ m0(j1.l lVar, boolean z10, a0 a0Var, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? null : lVar, (i10 & 2) != 0 ? false : z10, a0Var);
    }
}

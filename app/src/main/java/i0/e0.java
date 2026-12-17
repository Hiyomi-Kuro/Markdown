package i0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class e0 implements androidx.compose.ui.window.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.compose.ui.window.l f11700a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f3.t f11701b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f3.v f11702c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f3.t f11703d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f3.p f11704e;

    public e0(androidx.compose.ui.window.l lVar) {
        this.f11700a = lVar;
    }

    @Override // androidx.compose.ui.window.l
    public long a(f3.r rVar, long j10, f3.v vVar, long j11) {
        f3.p pVar = this.f11704e;
        if (pVar != null) {
            f3.t tVar = this.f11701b;
            if ((tVar == null ? false : f3.t.e(tVar.h(), j10)) && this.f11702c == vVar) {
                f3.t tVar2 = this.f11703d;
                if (tVar2 != null ? f3.t.e(tVar2.h(), j11) : false) {
                    return pVar.m();
                }
            }
        }
        long jA = this.f11700a.a(rVar, j10, vVar, j11);
        this.f11701b = f3.t.b(j10);
        this.f11702c = vVar;
        this.f11703d = f3.t.b(j11);
        this.f11704e = f3.p.c(jA);
        return jA;
    }
}

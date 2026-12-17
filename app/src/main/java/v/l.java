package v;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l implements androidx.compose.ui.window.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l9.a f20669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.p f20670b;

    public /* synthetic */ l(long j10, l9.p pVar, m9.k kVar) {
        this(j10, pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final f3.p c(long j10) {
        return f3.p.c(j10);
    }

    @Override // androidx.compose.ui.window.l
    public long a(f3.r rVar, long j10, f3.v vVar, long j11) {
        long jM = ((f3.p) this.f20669a.b()).m();
        long jD = f3.p.d((((long) m.b(rVar.f() + f3.p.g(jM), (int) (j11 >> 32), (int) (j10 >> 32), vVar == f3.v.Ltr)) << 32) | (4294967295L & ((long) m.c(rVar.h() + f3.p.h(jM), (int) (j11 & 4294967295L), (int) (j10 & 4294967295L), false, 8, null))));
        l9.p pVar = this.f20670b;
        if (pVar != null) {
            pVar.u(f3.p.c(jM), f3.s.a(jD, j11));
        }
        return jD;
    }

    public l(l9.a aVar, l9.p pVar) {
        this.f20669a = aVar;
        this.f20670b = pVar;
    }

    public /* synthetic */ l(l9.a aVar, l9.p pVar, int i10, m9.k kVar) {
        this(aVar, (i10 & 2) != 0 ? null : pVar);
    }

    public /* synthetic */ l(long j10, l9.p pVar, int i10, m9.k kVar) {
        this(j10, (i10 & 2) != 0 ? null : pVar, null);
    }

    private l(final long j10, l9.p pVar) {
        this(new l9.a() { // from class: v.k
            @Override // l9.a
            public final Object b() {
                return l.c(j10);
            }
        }, pVar);
    }
}

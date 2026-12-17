package z;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class f1 implements h2.d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f1 f24105a = new f1();

    private f1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 e(androidx.compose.ui.layout.s.a aVar) {
        return y8.n0.f23721a;
    }

    @Override // h2.d0
    public /* synthetic */ int b(h2.m mVar, List list, int i10) {
        return h2.c0.d(this, mVar, list, i10);
    }

    @Override // h2.d0
    public h2.e0 c(androidx.compose.ui.layout.l lVar, List list, long j10) {
        return h2.f0.b(lVar, f3.b.j(j10) ? f3.b.l(j10) : 0, f3.b.i(j10) ? f3.b.k(j10) : 0, null, new l9.l() { // from class: z.e1
            @Override // l9.l
            public final Object m(Object obj) {
                return f1.e((androidx.compose.ui.layout.s.a) obj);
            }
        }, 4, null);
    }

    @Override // h2.d0
    public /* synthetic */ int d(h2.m mVar, List list, int i10) {
        return h2.c0.c(this, mVar, list, i10);
    }

    @Override // h2.d0
    public /* synthetic */ int h(h2.m mVar, List list, int i10) {
        return h2.c0.a(this, mVar, list, i10);
    }

    @Override // h2.d0
    public /* synthetic */ int i(h2.m mVar, List list, int i10) {
        return h2.c0.b(this, mVar, list, i10);
    }
}

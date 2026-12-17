package d2;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p.x f9072a = new p.x(0, 1, null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f9073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f9074b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f9075c;

        public /* synthetic */ a(long j10, long j11, boolean z10, m9.k kVar) {
            this(j10, j11, z10);
        }

        public final boolean a() {
            return this.f9075c;
        }

        public final long b() {
            return this.f9074b;
        }

        public final long c() {
            return this.f9073a;
        }

        private a(long j10, long j11, boolean z10) {
            this.f9073a = j10;
            this.f9074b = j11;
            this.f9075c = z10;
        }
    }

    public final void a() {
        this.f9072a.b();
    }

    public final h b(f0 f0Var, n0 n0Var) {
        long jK;
        boolean zA;
        long jY;
        p.x xVar = new p.x(f0Var.b().size());
        List listB = f0Var.b();
        int size = listB.size();
        for (int i10 = 0; i10 < size; i10++) {
            g0 g0Var = (g0) listB.get(i10);
            a aVar = (a) this.f9072a.f(g0Var.d());
            if (aVar == null) {
                jK = g0Var.k();
                jY = g0Var.f();
                zA = false;
            } else {
                long jC = aVar.c();
                jK = jC;
                zA = aVar.a();
                jY = n0Var.y(aVar.b());
            }
            xVar.l(g0Var.d(), new d0(g0Var.d(), g0Var.k(), g0Var.f(), g0Var.b(), g0Var.h(), jK, jY, zA, false, g0Var.j(), g0Var.c(), g0Var.i(), g0Var.e(), null));
            if (g0Var.b()) {
                this.f9072a.l(g0Var.d(), new a(g0Var.k(), g0Var.g(), g0Var.b(), null));
            } else {
                this.f9072a.m(g0Var.d());
            }
        }
        return new h(xVar, f0Var);
    }
}

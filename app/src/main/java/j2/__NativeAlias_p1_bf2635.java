package j2;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_p1_bf2635 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f12560c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f12561d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final z0.c f12562a = new z0.c(new n0[16], 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private n0[] f12563b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: j2.p1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        private static final class C0232a implements Comparator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0232a f12564a = new C0232a();

            private C0232a() {
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public int a(n0 n0Var, n0 n0Var2) {
                int iG = m9.t.g(n0Var2.S(), n0Var.S());
                return iG != 0 ? iG : m9.t.g(n0Var.hashCode(), n0Var2.hashCode());
            }

            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                return a((n0) obj, (n0) obj2);
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    private final void b(n0 n0Var) {
        if (n0Var.U() > 0) {
            n0Var.H();
            n0Var.S1(false);
            z0.c cVarH0 = n0Var.H0();
            Object[] objArr = cVarH0.f24249p;
            int iN = cVarH0.n();
            for (int i10 = 0; i10 < iN; i10++) {
                b((n0) objArr[i10]);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a() {
        this.f12562a.z(a.C0232a.f12564a);
        int iN = this.f12562a.n();
        n0[] n0VarArr = this.f12563b;
        if (n0VarArr == null || n0VarArr.length < iN) {
            n0VarArr = new n0[Math.max(16, this.f12562a.n())];
        }
        this.f12563b = null;
        for (int i10 = 0; i10 < iN; i10++) {
            ((Object[]) n0VarArr)[i10] = this.f12562a.f24249p[i10];
        }
        this.f12562a.k();
        while (true) {
            iN--;
            if (-1 >= iN) {
                this.f12563b = n0VarArr;
                return;
            }
            n0 n0Var = n0VarArr[iN];
            m9.t.b(n0Var);
            if (n0Var.r0()) {
                b(n0Var);
            }
            n0VarArr[iN] = null;
        }
    }

    public final boolean c() {
        return this.f12562a.n() != 0;
    }

    public final void d(n0 n0Var) {
        if (n0Var.U() > 0) {
            this.f12562a.b(n0Var);
            n0Var.S1(true);
        }
    }

    public final void e(n0 n0Var) {
        if (n0Var.U() > 0) {
            this.f12562a.k();
            this.f12562a.b(n0Var);
            n0Var.S1(true);
        }
    }

    public final void f(n0 n0Var) {
        this.f12562a.r(n0Var);
    }
}

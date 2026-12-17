package androidx.compose.ui.layout;

import j2.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d0 f2517a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f2518b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l9.p f2519c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l9.p f2520d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final l9.p f2521e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {
        void a();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.p {
        final /* synthetic */ c0 q;

        b(c0 c0Var) {
            super(2);
            this.q = c0Var;
        }

        public final void a(n0 n0Var, x0.a0 a0Var) {
            this.q.h().M(a0Var);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((n0) obj, (x0.a0) obj2);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.p {
        final /* synthetic */ c0 q;

        c(c0 c0Var) {
            super(2);
            this.q = c0Var;
        }

        public final void a(n0 n0Var, l9.p pVar) {
            n0Var.e(this.q.h().t(pVar));
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((n0) obj, (l9.p) obj2);
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.p {
        final /* synthetic */ c0 q;

        d(c0 c0Var) {
            super(2);
            this.q = c0Var;
        }

        public final void a(n0 n0Var, c0 c0Var) {
            c0 c0Var2 = this.q;
            j jVarB0 = n0Var.B0();
            if (jVarB0 == null) {
                jVarB0 = new j(n0Var, this.q.f2517a);
                n0Var.Y1(jVarB0);
            }
            c0Var2.f2518b = jVarB0;
            this.q.h().E();
            this.q.h().N(this.q.f2517a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((n0) obj, (c0) obj2);
            return y8.n0.f23721a;
        }
    }

    public c0(d0 d0Var) {
        this.f2517a = d0Var;
        this.f2519c = new d(this);
        this.f2520d = new b(this);
        this.f2521e = new c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final j h() {
        j jVar = this.f2518b;
        if (jVar != null) {
            return jVar;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }

    public final void d() {
        h().B();
    }

    public final l9.p e() {
        return this.f2520d;
    }

    public final l9.p f() {
        return this.f2521e;
    }

    public final l9.p g() {
        return this.f2519c;
    }

    public c0() {
        this(m.f2622a);
    }
}

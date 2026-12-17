package s;

import java.util.concurrent.CancellationException;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q2 f17607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f17608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f17609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final n f17610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x0.g2 f17611e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final x0.g2 f17612f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final f1 f17613g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l1 f17614h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final __NativeAlias_t_a0f149 f17615i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final __NativeAlias_t_a0f149 f17616j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17617k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private __NativeAlias_t_a0f149 f17618l;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.m implements l9.l {
        final /* synthetic */ l9.l A;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f17619t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f17620u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f17621v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Object f17623x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ g f17624y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ long f17625z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object obj, g gVar, long j10, l9.l lVar, c9.e eVar) {
            super(1, eVar);
            this.f17623x = obj;
            this.f17624y = gVar;
            this.f17625z = j10;
            this.A = lVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 G(b bVar, n nVar, l9.l lVar, m9.k0 k0Var, k kVar) {
            y1.C(kVar, bVar.j());
            Object objH = bVar.h(kVar.e());
            if (!m9.t.a(objH, kVar.e())) {
                bVar.j().v(objH);
                nVar.v(objH);
                if (lVar != null) {
                    lVar.m(bVar);
                }
                kVar.a();
                k0Var.f14416p = true;
            } else if (lVar != null) {
                lVar.m(bVar);
            }
            return y8.n0.f23721a;
        }

        public final c9.e E(c9.e eVar) {
            return b.this.new a(this.f17623x, this.f17624y, this.f17625z, this.A, eVar);
        }

        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public final Object F(c9.e eVar) {
            return ((a) E(eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj1) {
            return F((c9.e) obj1);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            n nVar;
            m9.k0 k0Var;
            Object objF = d9.b.f();
            int i10 = this.f17621v;
            try {
                if (i10 == 0) {
                    y8.y.b(obj);
                    b.this.j().w((__NativeAlias_t_a0f149) b.this.l().a().m(this.f17623x));
                    b.this.r(this.f17624y.g());
                    b.this.q(true);
                    final n nVarF = o.f(b.this.j(), null, null, 0L, Long.MIN_VALUE, false, 23, null);
                    final m9.k0 k0Var2 = new m9.k0();
                    g gVar = this.f17624y;
                    long j10 = this.f17625z;
                    final b bVar = b.this;
                    final l9.l lVar = this.A;
                    l9.l lVar2 = new l9.l() { // from class: s.a
                        @Override // l9.l
                        public final Object m(Object obj2) {
                            return b.a.G(bVar, nVarF, lVar, k0Var2, (k) obj2);
                        }
                    };
                    this.f17619t = nVarF;
                    this.f17620u = k0Var2;
                    this.f17621v = 1;
                    if (y1.j(nVarF, gVar, j10, lVar2, this) == objF) {
                        return objF;
                    }
                    nVar = nVarF;
                    k0Var = k0Var2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    k0Var = (m9.k0) this.f17620u;
                    nVar = (n) this.f17619t;
                    y8.y.b(obj);
                }
                h hVar = k0Var.f14416p ? h.BoundReached : h.Finished;
                b.this.i();
                return new j(nVar, hVar);
            } catch (CancellationException e10) {
                b.this.i();
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: s.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class C0331b extends e9.m implements l9.l {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f17626t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Object f17628v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0331b(Object obj, c9.e eVar) {
            super(1, eVar);
            this.f17628v = obj;
        }

        public final c9.e D(c9.e eVar) {
            return b.this.new C0331b(this.f17628v, eVar);
        }

        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public final Object E(c9.e eVar) {
            return ((C0331b) D(eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj1) {
            return E((c9.e) obj1);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f17626t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            b.this.i();
            Object objH = b.this.h(this.f17628v);
            b.this.j().v(objH);
            b.this.r(objH);
            return y8.n0.f23721a;
        }
    }

    public b(Object obj, q2 q2Var, Object obj2, String str) {
        this.f17607a = q2Var;
        this.f17608b = obj2;
        this.f17609c = str;
        this.f17610d = new n(q2Var, obj, null, 0L, 0L, false, 60, null);
        this.f17611e = x0.a5.f(Boolean.FALSE, x0.a5.n());
        this.f17612f = x0.a5.f(obj, x0.a5.n());
        this.f17613g = new f1();
        this.f17614h = new l1(0.0f, 0.0f, obj2, 3, null);
        __NativeAlias_t_a0f149 tVarO = o();
        __NativeAlias_t_a0f149 tVar = tVarO instanceof __NativeAlias_p_a0f149 ? c.g() : tVarO instanceof q ? c.h() : tVarO instanceof r ? c.i() : c.j();
        m9.t.c(tVar, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.f17615i = tVar;
        __NativeAlias_t_a0f149 tVarO2 = o();
        __NativeAlias_t_a0f149 tVar2 = tVarO2 instanceof __NativeAlias_p_a0f149 ? c.c() : tVarO2 instanceof q ? c.d() : tVarO2 instanceof r ? c.e() : c.f();
        m9.t.c(tVar2, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.f17616j = tVar2;
        this.f17617k = tVar;
        this.f17618l = tVar2;
    }

    public static /* synthetic */ Object f(b bVar, Object obj, l lVar, Object obj2, l9.l lVar2, c9.e eVar, int i10, Object obj3) {
        if ((i10 & 2) != 0) {
            lVar = bVar.f17614h;
        }
        l lVar3 = lVar;
        if ((i10 & 4) != 0) {
            obj2 = bVar.n();
        }
        Object obj4 = obj2;
        if ((i10 & 8) != 0) {
            lVar2 = null;
        }
        return bVar.e(obj, lVar3, obj4, lVar2, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object h(Object obj) {
        if (m9.t.a(this.f17617k, this.f17615i) && m9.t.a(this.f17618l, this.f17616j)) {
            return obj;
        }
        __NativeAlias_t_a0f149 tVar = (__NativeAlias_t_a0f149) this.f17607a.a().m(obj);
        int iB = tVar.b();
        boolean z10 = false;
        for (int i10 = 0; i10 < iB; i10++) {
            if (tVar.a(i10) < this.f17617k.a(i10) || tVar.a(i10) > this.f17618l.a(i10)) {
                tVar.e(i10, s9.g.k(tVar.a(i10), this.f17617k.a(i10), this.f17618l.a(i10)));
                z10 = true;
            }
        }
        return z10 ? this.f17607a.b().m(tVar) : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        n nVar = this.f17610d;
        nVar.p().d();
        nVar.t(Long.MIN_VALUE);
        q(false);
    }

    private final Object p(g gVar, Object obj, l9.l lVar, c9.e eVar) {
        return f1.e(this.f17613g, null, new a(obj, gVar, this.f17610d.j(), lVar, null), eVar, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q(boolean z10) {
        this.f17611e.setValue(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r(Object obj) {
        this.f17612f.setValue(obj);
    }

    public final Object e(Object obj, l lVar, Object obj2, l9.l lVar2, c9.e eVar) {
        return p(i.a(lVar, this.f17607a, m(), obj, obj2), obj2, lVar2, eVar);
    }

    public final n5 g() {
        return this.f17610d;
    }

    public final n j() {
        return this.f17610d;
    }

    public final Object k() {
        return this.f17612f.getValue();
    }

    public final q2 l() {
        return this.f17607a;
    }

    public final Object m() {
        return this.f17610d.getValue();
    }

    public final Object n() {
        return this.f17607a.b().m(o());
    }

    public final __NativeAlias_t_a0f149 o() {
        return this.f17610d.p();
    }

    public final Object s(Object obj, c9.e eVar) {
        Object objE = f1.e(this.f17613g, null, new C0331b(obj, null), eVar, 1, null);
        return objE == d9.b.f() ? objE : y8.n0.f23721a;
    }

    public /* synthetic */ b(Object obj, q2 q2Var, Object obj2, String str, int i10, m9.k kVar) {
        this(obj, q2Var, (i10 & 4) != 0 ? null : obj2, (i10 & 8) != 0 ? "Animatable" : str);
    }
}

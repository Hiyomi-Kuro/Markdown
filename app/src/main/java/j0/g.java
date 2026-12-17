package j0;

import e9.m;
import h2.q;
import j2.n;
import k0.j;
import l9.l;
import l9.p;
import oc.j0;
import oc.k;
import oc.l0;
import x0.a5;
import x0.n5;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g extends n implements j2.h, k0.i {
    private h F;
    private l G;
    private l H;
    private l I;
    private oc.q1 J;
    private final n5 K = a5.c(new l9.a() { // from class: j0.f
        @Override // l9.a
        public final Object b() {
            return g.l2(g.this);
        }
    });
    private q1.g L = q1.g.f16611e.a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f12301t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f12302u;

        final /* synthetic */ g v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ j f12304w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g gVar, j jVar, c9.e eVar) {
            super(2, eVar);
            this.v = gVar;
            this.f12304w = jVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new a(this.v, this.f12304w, eVar);
        }

        @Override
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            int state = this.f12302u;
            if (state == 3) {
                y.b(obj);
                return n0.f23721a;
            }
            if (state == 4) {
                Throwable failure = (Throwable) this.f12301t;
                y.b(obj);
                throw sneakyThrow(failure);
            }
            if (state < 0 || state > 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (state == 0) {
                y.b(obj);
            }
            try {
                if (state == 0) {
                    l before = this.v.o2();
                    if (before != null) {
                        this.f12302u = 1;
                        if (before.m(this) == suspended) {
                            return suspended;
                        }
                    }
                } else {
                    y.b(obj);
                }
                if (state != 2) {
                    this.f12302u = 2;
                    if (this.f12304w.a(this.v, this) == suspended) {
                        return suspended;
                    }
                }
            } catch (Throwable failure) {
                l after = this.v.n2();
                if (after != null) {
                    this.f12301t = failure;
                    this.f12302u = 4;
                    if (after.m(this) == suspended) {
                        return suspended;
                    }
                }
                throw sneakyThrow(failure);
            }
            l after = this.v.n2();
            if (after != null) {
                this.f12302u = 3;
                if (after.m(this) == suspended) {
                    return suspended;
                }
            }
            return n0.f23721a;
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException sneakyThrow(Throwable throwable) throws T {
        throw (T) throwable;
    }

    public g(h hVar, l lVar, l lVar2, l lVar3) {
        this.F = hVar;
        this.G = lVar;
        this.H = lVar2;
        this.I = lVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g0.c l2(g gVar) {
        return gVar.I1() ? e.c(gVar) : g0.c.f10621b.a();
    }

    private final g0.c m2() {
        return (g0.c) this.K.getValue();
    }

    @Override // k0.i
    public g0.c B0() {
        return m2();
    }

    @Override // k0.i
    public q1.g J(q qVar) {
        if (!I1()) {
            return this.L;
        }
        q1.g gVar = (q1.g) this.I.m(qVar);
        if (gVar == null) {
            return this.L;
        }
        this.L = gVar;
        return gVar;
    }

    @Override // k1.n.c
    public void L1() {
        super.L1();
        this.F.d(this);
    }

    @Override // k1.n.c
    public void N1() {
        this.F.d(null);
        super.N1();
    }

    @Override // k0.i
    public long h0(q qVar) {
        return J(qVar).l();
    }

    public final l n2() {
        return this.H;
    }

    public final l o2() {
        return this.G;
    }

    public final h p2() {
        return this.F;
    }

    public final void q2() {
        oc.q1 q1Var = this.J;
        if (q1Var == null) {
            return;
        }
        oc.q1.a.a(q1Var, null, 1, null);
        this.J = null;
    }

    public final void r2(l lVar) {
        this.I = lVar;
    }

    public final void s2(l lVar) {
        this.H = lVar;
    }

    public final void t2(l lVar) {
        this.G = lVar;
    }

    public final void u2(h hVar) {
        this.F = hVar;
    }

    public final void v2() {
        j jVar;
        if (I1()) {
            oc.q1 q1Var = this.J;
            if ((q1Var == null || !q1Var.b()) && (jVar = (j) j2.i.a(this, k0.m.f())) != null) {
                this.J = k.d(B1(), null, l0.UNDISPATCHED, new a(this, jVar, null), 1, null);
            }
        }
    }
}

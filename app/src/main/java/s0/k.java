package s0;

import f3.u;
import h2.q;
import j2.f0;
import j2.g0;
import j2.v;
import j2.w;
import l9.p;
import oc.j0;
import p.l0;
import r1.__NativeAlias_q1_5573e3;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k extends k1.n.c implements j2.h, v, g0 {
    private final x.j D;
    private final boolean E;
    private final float F;
    private final __NativeAlias_q1_5573e3 G;
    private final l9.a H;
    private final boolean I;
    private m J;
    private float K;
    private long L;
    private boolean M;
    private final l0 N;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f17991t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f17992u;

        /* JADX INFO: renamed from: s0.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0333a implements rc.e {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ k f17994p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ j0 f17995q;

            C0333a(k kVar, j0 j0Var) {
                this.f17994p = kVar;
                this.f17995q = j0Var;
            }


            @Override // rc.e
            public Object c(Object obj, c9.e eVar) {
                return a((x.i) obj, eVar);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object a(x.i iVar, c9.e eVar) {
                if (!(iVar instanceof x.n)) {
                    this.f17994p.s2(iVar, this.f17995q);
                } else if (this.f17994p.M) {
                    this.f17994p.q2((x.n) iVar);
                } else {
                    this.f17994p.N.n(iVar);
                }
                return n0.f23721a;
            }
        }

        a(c9.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = k.this.new a(eVar);
            aVar.f17992u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f17991t;
            if (i10 == 0) {
                y.b(obj);
                j0 j0Var = (j0) this.f17992u;
                rc.d dVarC = k.this.D.c();
                C0333a c0333a = new C0333a(k.this, j0Var);
                this.f17991t = 1;
                if (dVarC.a(c0333a, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(obj);
            }
            return n0.f23721a;
        }
    }

    public /* synthetic */ k(x.j jVar, boolean z10, float f10, __NativeAlias_q1_5573e3 q1Var, l9.a aVar, m9.k kVar) {
        this(jVar, z10, f10, q1Var, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void q2(x.n nVar) {
        if (nVar instanceof x.n.b) {
            j2((x.n.b) nVar, this.L, this.K);
        } else if (nVar instanceof x.n.c) {
            r2(((x.n.c) nVar).a());
        } else if (nVar instanceof x.n.a) {
            r2(((x.n.a) nVar).a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s2(x.i iVar, j0 j0Var) {
        m mVar = this.J;
        if (mVar == null) {
            mVar = new m(this.E, this.H);
            w.a(this);
            this.J = mVar;
        }
        mVar.c(iVar, j0Var);
    }

    @Override // k1.n.c
    public final boolean G1() {
        return this.I;
    }

    @Override // k1.n.c
    public void L1() {
        oc.k.d(B1(), null, null, new a(null), 3, null);
    }

    @Override // j2.g0
    public /* synthetic */ void P(q qVar) {
        f0.a(this, qVar);
    }

    @Override // j2.g0
    public void X(long j10) {
        this.M = true;
        f3.e eVarL = j2.l.l(this);
        this.L = u.c(j10);
        this.K = Float.isNaN(this.F) ? d.a(eVarL, this.E, this.L) : eVarL.R0(this.F);
        l0 l0Var = this.N;
        Object[] objArr = l0Var.f15388a;
        int i10 = l0Var.f15389b;
        for (int i11 = 0; i11 < i10; i11++) {
            q2((x.n) objArr[i11]);
        }
        this.N.u();
    }

    @Override // j2.v
    public void h(t1.c cVar) {
        cVar.u1();
        m mVar = this.J;
        if (mVar != null) {
            mVar.b(cVar, this.K, n2());
        }
        k2(cVar);
    }

    public abstract void j2(x.n.b bVar, long j10, float f10);

    public abstract void k2(t1.g gVar);

    protected final boolean l2() {
        return this.E;
    }

    protected final l9.a m2() {
        return this.H;
    }

    public final long n2() {
        return this.G.a();
    }

    protected final long o2() {
        return this.L;
    }

    protected final float p2() {
        return this.K;
    }

    public abstract void r2(x.n.b bVar);

    @Override // j2.v
    public /* synthetic */ void w0() {
        j2.u.a(this);
    }

    private k(x.j jVar, boolean z10, float f10, __NativeAlias_q1_5573e3 q1Var, l9.a aVar) {
        this.D = jVar;
        this.E = z10;
        this.I = false;
        this.F = f10;
        this.G = q1Var;
        this.H = aVar;
        this.L = q1.k.f16627b.b();
        this.N = new l0(0, 1, null);
    }
}

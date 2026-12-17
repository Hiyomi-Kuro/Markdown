package androidx.compose.foundation;

import e9.m;
import j2.u;
import j2.v;
import j2.w;
import k1.n;
import l9.p;
import m9.m0;
import oc.j0;
import r1.o1;
import u.p0;
import u.r0;
import u.t0;
import x0.o;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class e implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f2110a = new e();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a extends n.c implements v {
        private final x.j D;
        private boolean E;
        private boolean F;
        private boolean G;

        /* JADX INFO: renamed from: androidx.compose.foundation.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0028a extends m implements p {

            final a u;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f2111t;

            /* JADX INFO: renamed from: androidx.compose.foundation.e$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0029a implements rc.e {

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ m0 f2113p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ m0 f2114q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ m0 f2115r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                final /* synthetic */ a f2116s;

                C0029a(m0 m0Var, m0 m0Var2, m0 m0Var3, a aVar) {
                    this.f2113p = m0Var;
                    this.f2114q = m0Var2;
                    this.f2115r = m0Var3;
                    this.f2116s = aVar;
                }


                @Override // rc.e
                public Object c(Object obj, c9.e eVar) {
                    return a((x.i) obj, eVar);
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object a(x.i iVar, c9.e eVar) {
                    boolean z10 = true;
                    if (iVar instanceof x.n.b) {
                        this.f2113p.f14420p++;
                    } else if (iVar instanceof x.n.c) {
                        this.f2113p.f14420p--;
                    } else if (iVar instanceof x.n.a) {
                        this.f2113p.f14420p--;
                    } else if (iVar instanceof x.g) {
                        this.f2114q.f14420p++;
                    } else if (iVar instanceof x.h) {
                        this.f2114q.f14420p--;
                    } else if (iVar instanceof x.d) {
                        this.f2115r.f14420p++;
                    } else if (iVar instanceof x.e) {
                        this.f2115r.f14420p--;
                    }
                    boolean z11 = false;
                    boolean z12 = this.f2113p.f14420p > 0;
                    boolean z13 = this.f2114q.f14420p > 0;
                    boolean z14 = this.f2115r.f14420p > 0;
                    if (this.f2116s.E != z12) {
                        this.f2116s.E = z12;
                        z11 = true;
                    }
                    if (this.f2116s.F != z13) {
                        this.f2116s.F = z13;
                        z11 = true;
                    }
                    if (this.f2116s.G != z14) {
                        this.f2116s.G = z14;
                    } else {
                        z10 = z11;
                    }
                    if (z10) {
                        w.a(this.f2116s);
                    }
                    return n0.f23721a;
                }
            }

            C0028a(a aVar, c9.e eVar) {
                super(2, eVar);
                this.u = aVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(j0 j0Var, c9.e eVar) {
                return ((C0028a) a(j0Var, eVar)).z(n0.f23721a);
            }

            @Override
            public Object u(Object codexArg1, Object codexArg2) {
                return u((j0) codexArg1, (c9.e) codexArg2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new C0028a(this.u, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f2111t;
                if (i10 == 0) {
                    y.b(obj);
                    m0 m0Var = new m0();
                    m0 m0Var2 = new m0();
                    m0 m0Var3 = new m0();
                    rc.d dVarC = this.u.D.c();
                    C0029a c0029a = new C0029a(m0Var, m0Var2, m0Var3, this.u);
                    this.f2111t = 1;
                    if (dVarC.a(c0029a, this) == objF) {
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

        public a(x.j jVar) {
            this.D = jVar;
        }

        @Override // k1.n.c
        public void L1() {
            oc.k.d(B1(), null, null, new C0028a(this, null), 3, null);
        }

        @Override // j2.v
        public void h(t1.c cVar) {
            cVar.u1();
            if (this.E) {
                t1.f.k(cVar, o1.k(o1.f17182b.a(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), 0L, cVar.c(), 0.0f, null, null, 0, 122, null);
            } else if (this.F || this.G) {
                t1.f.k(cVar, o1.k(o1.f17182b.a(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0L, cVar.c(), 0.0f, null, null, 0, 122, null);
            }
        }

        @Override // j2.v
        public /* synthetic */ void w0() {
            u.a(this);
        }
    }

    private e() {
    }

    @Override // u.t0
    public j2.k a(x.j jVar) {
        return new a(jVar);
    }

    @Override // u.q0
    public /* synthetic */ r0 b(x.j jVar, o oVar, int i10) {
        return p0.a(this, jVar, oVar, i10);
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // u.t0
    public int hashCode() {
        return -1;
    }
}

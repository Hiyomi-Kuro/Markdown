package n1;

import h2.q;
import j2.f0;
import j2.g0;
import j2.k;
import j2.m2;
import j2.__NativeAlias_n2_bf2635;
import j2.o2;
import k1.n;
import l9.l;
import l9.p;
import m9.k0;
import m9.o0;
import m9.t;
import m9.v;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends n.c implements __NativeAlias_n2_bf2635, k, f, g0 {
    private static final a J = new a(null);
    public static final int K = 8;
    private p D;
    private final l E;
    private final Object F;
    private d G;
    private f H;
    private long I;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: n1.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        private static final class C0279a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0279a a = new C0279a();

            private C0279a() {
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends v implements l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ n1.b q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ d r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ k0 s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(n1.b bVar, d dVar, k0 k0Var) {
            super(1);
            this.q = bVar;
            this.r = dVar;
            this.s = k0Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m2 a(d dVar) {
            if (!dVar.I1()) {
                return m2.SkipSubtreeAndContinueTraversal;
            }
            if (h2(dVar) != null) {
                g2.a.b("DragAndDropTarget self reference must be null at the start of a drag and drop session");
            }
            l lVar = g2(dVar);
            j2(dVar, lVar != null ? (f) lVar.m(this.q) : null);
            boolean z10 = h2(dVar) != null;
            if (z10) {
                f2(this.r).b(dVar);
            }
            k0 k0Var = this.s;
            k0Var.f14416p = k0Var.f14416p || z10;
            return m2.ContinueTraversal;
        }

        @Override
        public Object m(Object codexArg1) {
            return a((d) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends v implements l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ n1.b q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(n1.b bVar) {
            super(1);
            this.q = bVar;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m2 a(d dVar) {
            if (!dVar.B().I1()) {
                return m2.SkipSubtreeAndContinueTraversal;
            }
            f fVar = h2(dVar);
            if (fVar != null) {
                fVar.M(this.q);
            }
            j2(dVar, null);
            i2(dVar, null);
            return m2.ContinueTraversal;
        }

        @Override
        public Object m(Object codexArg1) {
            return a((d) codexArg1);
        }
    }

    /* JADX INFO: renamed from: n1.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0280d extends v implements l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ o0 q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ d r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ n1.b s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0280d(o0 o0Var, d dVar, n1.b bVar) {
            super(1);
            this.q = o0Var;
            this.r = dVar;
            this.s = bVar;
        }

        @Override
        public Object m(Object codexArg1) {
            return a((__NativeAlias_n2_bf2635) codexArg1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m2 a(__NativeAlias_n2_bf2635 n2Var) {
            d dVar = (d) n2Var;
            if (!f2(this.r).a(dVar) || !e.a(dVar, h.a(this.s))) {
                return m2.ContinueTraversal;
            }
            this.q.f14422p = n2Var;
            return m2.CancelTraversal;
        }
    }

    public /* synthetic */ d(p pVar, l lVar, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? null : pVar, (i10 & 2) != 0 ? null : lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    private final n1.c k2() {
        return j2.l.q(this).getDragAndDropManager();
    }

    public static final n1.c f2(d dVar) {
        return dVar.k2();
    }

    public static final l g2(d dVar) {
        return dVar.E;
    }

    public static final f h2(d dVar) {
        return dVar.H;
    }

    public static final void i2(d dVar, d dVar2) {
        dVar.G = dVar2;
    }

    public static final void j2(d dVar, f fVar) {
        dVar.H = fVar;
    }

    @Override // n1.f
    public void J0(n1.b bVar) {
        __NativeAlias_n2_bf2635 n2Var;
        d dVar;
        d dVar2 = this.G;
        if (dVar2 == null || !e.a(dVar2, h.a(bVar))) {
            if (B().I1()) {
                o0 o0Var = new o0();
                o2.e(this, new C0280d(o0Var, this, bVar));
                n2Var = (__NativeAlias_n2_bf2635) o0Var.f14422p;
            } else {
                n2Var = null;
            }
            dVar = (d) n2Var;
        } else {
            dVar = dVar2;
        }
        if (dVar != null && dVar2 == null) {
            e.b(dVar, bVar);
            f fVar = this.H;
            if (fVar != null) {
                fVar.e0(bVar);
            }
        } else if (dVar == null && dVar2 != null) {
            f fVar2 = this.H;
            if (fVar2 != null) {
                e.b(fVar2, bVar);
            }
            dVar2.e0(bVar);
        } else if (!t.a(dVar, dVar2)) {
            if (dVar != null) {
                e.b(dVar, bVar);
            }
            if (dVar2 != null) {
                dVar2.e0(bVar);
            }
        } else if (dVar != null) {
            dVar.J0(bVar);
        } else {
            f fVar3 = this.H;
            if (fVar3 != null) {
                fVar3.J0(bVar);
            }
        }
        this.G = dVar;
    }

    @Override // n1.f
    public void M(n1.b bVar) {
        e.c(this, new c(bVar));
    }

    @Override // n1.f
    public void M0(n1.b bVar) {
        f fVar = this.H;
        if (fVar != null) {
            fVar.M0(bVar);
            return;
        }
        d dVar = this.G;
        if (dVar != null) {
            dVar.M0(bVar);
        }
    }

    @Override // k1.n.c
    public void N1() {
        this.H = null;
        this.G = null;
    }

    @Override // j2.g0
    public /* synthetic */ void P(q qVar) {
        f0.a(this, qVar);
    }

    @Override // n1.f
    public boolean P0(n1.b bVar) {
        d dVar = this.G;
        if (dVar != null) {
            return dVar.P0(bVar);
        }
        f fVar = this.H;
        if (fVar != null) {
            return fVar.P0(bVar);
        }
        return false;
    }

    @Override // j2.n2
    public Object T() {
        return this.F;
    }

    @Override // j2.g0
    public void X(long j10) {
        this.I = j10;
    }

    @Override // n1.f
    public void e0(n1.b bVar) {
        f fVar = this.H;
        if (fVar != null) {
            fVar.e0(bVar);
        }
        d dVar = this.G;
        if (dVar != null) {
            dVar.e0(bVar);
        }
        this.G = null;
    }

    public boolean e2(n1.b bVar) {
        k0 k0Var = new k0();
        e.c(this, new b(bVar, this, k0Var));
        return k0Var.f14416p;
    }

    public final long l2() {
        return this.I;
    }

    @Override // n1.f
    public void y0(n1.b bVar) {
        f fVar = this.H;
        if (fVar != null) {
            fVar.y0(bVar);
            return;
        }
        d dVar = this.G;
        if (dVar != null) {
            dVar.y0(bVar);
        }
    }

    public d(p pVar, l lVar) {
        this.D = pVar;
        this.E = lVar;
        this.F = a.C0279a.a;
        this.I = f3.t.f10015b.a();
    }
}

package d2;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h2.q f9076a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9077b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9078c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f9079d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9080e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p.l0 f9081f = new p.l0(0, 1, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o f9082g = new o();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p.i0 f9083h = new p.i0(10);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.a {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ k1.n.c f9085r;

        final f owner;

        a(f owner, k1.n.c cVar) {
            super(0);
            this.owner = owner;
            this.f9085r = cVar;
        }

        public final void a() {
            this.owner.g(this.f9085r);
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    public f(h2.q qVar) {
        this.f9076a = qVar;
    }

    private final void f(long j10, p.l0 l0Var) {
        this.f9082g.h(j10, l0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(k1.n.c cVar) {
        if (!this.f9077b) {
            this.f9082g.i(cVar);
        } else {
            this.f9080e = true;
            this.f9081f.n(cVar);
        }
    }

    public final void b(long j10, List list, boolean z10) {
        Object obj;
        o oVar = this.f9082g;
        this.f9083h.g();
        int size = list.size();
        boolean z11 = true;
        for (int i10 = 0; i10 < size; i10++) {
            k1.n.c cVar = (k1.n.c) list.get(i10);
            if (cVar.I1()) {
                cVar.W1(new a(this, cVar));
                if (z11) {
                    z0.c cVarG = oVar.g();
                    Object[] objArr = cVarG.f24249p;
                    int iN = cVarG.n();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= iN) {
                            obj = null;
                            break;
                        }
                        obj = objArr[i11];
                        if (m9.t.a(((n) obj).k(), cVar)) {
                            break;
                        } else {
                            i11++;
                        }
                    }
                    n nVar = (n) obj;
                    if (nVar != null) {
                        nVar.n();
                        nVar.l().a(j10);
                        p.i0 i0Var = this.f9083h;
                        Object objB = i0Var.b(j10);
                        if (objB == null) {
                            objB = new p.l0(0, 1, null);
                            i0Var.q(j10, objB);
                        }
                        ((p.l0) objB).n(nVar);
                        oVar = nVar;
                    } else {
                        z11 = false;
                    }
                }
                n nVar2 = new n(cVar);
                nVar2.l().a(j10);
                p.i0 i0Var2 = this.f9083h;
                Object objB2 = i0Var2.b(j10);
                if (objB2 == null) {
                    objB2 = new p.l0(0, 1, null);
                    i0Var2.q(j10, objB2);
                }
                ((p.l0) objB2).n(nVar2);
                oVar.g().b(nVar2);
                oVar = nVar2;
            }
        }
        if (!z10) {
            return;
        }
        p.i0 i0Var3 = this.f9083h;
        long[] jArr = i0Var3.f15384b;
        Object[] objArr2 = i0Var3.f15385c;
        long[] jArr2 = i0Var3.f15383a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return;
        }
        int i12 = 0;
        while (true) {
            long j11 = jArr2[i12];
            if ((((~j11) << 7) & j11 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i13 = 8 - ((~(i12 - length)) >>> 31);
                for (int i14 = 0; i14 < i13; i14++) {
                    if ((255 & j11) < 128) {
                        int i15 = (i12 << 3) + i14;
                        f(jArr[i15], (p.l0) objArr2[i15]);
                    }
                    j11 >>= 8;
                }
                if (i13 != 8) {
                    return;
                }
            }
            if (i12 == length) {
                return;
            } else {
                i12++;
            }
        }
    }

    public final void c() {
        if (this.f9079d) {
            this.f9079d = true;
        } else {
            this.f9082g.c();
        }
    }

    public final boolean d(h hVar, boolean z10) {
        if (!this.f9082g.a(hVar.b(), this.f9076a, hVar, z10)) {
            return false;
        }
        boolean z11 = true;
        this.f9077b = true;
        boolean zF = this.f9082g.f(hVar.b(), this.f9076a, hVar, z10);
        if (!this.f9082g.e(hVar) && !zF) {
            z11 = false;
        }
        this.f9077b = false;
        if (this.f9080e) {
            this.f9080e = false;
            int iE = this.f9081f.e();
            for (int i10 = 0; i10 < iE; i10++) {
                g((k1.n.c) this.f9081f.d(i10));
            }
            this.f9081f.u();
        }
        if (this.f9078c) {
            this.f9078c = false;
            e();
        }
        if (this.f9079d) {
            this.f9079d = false;
            c();
        }
        return z11;
    }

    public final void e() {
        if (this.f9077b) {
            this.f9078c = true;
        } else {
            this.f9082g.d();
            c();
        }
    }
}

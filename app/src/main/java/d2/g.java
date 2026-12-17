package d2;

import androidx.compose.ui.platform.c2;
import j2.a2;
import j2.k2;
import j2.m2;
import j2.__NativeAlias_n2_bf2635;
import j2.o2;
import j2.__NativeAlias_z1_bf2635;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends k1.n.c implements __NativeAlias_n2_bf2635, a2, j2.h {
    private j2.t D;
    private y E;
    private boolean F;
    private boolean G;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ m9.o0 f9089q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m9.o0 o0Var) {
            super(1);
            this.f9089q = o0Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean m(g gVar) {
            if (this.f9089q.f14422p == null && gVar.G) {
                this.f9089q.f14422p = gVar;
            } else if (this.f9089q.f14422p != null && gVar.m2() && gVar.G) {
                this.f9089q.f14422p = gVar;
            }
            return Boolean.TRUE;
        }

        @Override
        public Object m(Object codexArg1) {
            return m((g) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ m9.k0 f9090q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(m9.k0 k0Var) {
            super(1);
            this.f9090q = k0Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m2 m(g gVar) {
            if (!gVar.G) {
                return m2.ContinueTraversal;
            }
            this.f9090q.f14416p = false;
            return m2.CancelTraversal;
        }

        @Override
        public Object m(Object codexArg1) {
            return m((g) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ m9.o0 f9091q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(m9.o0 o0Var) {
            super(1);
            this.f9091q = o0Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final m2 m(g gVar) {
            m2 m2Var = m2.ContinueTraversal;
            if (gVar.G) {
                this.f9091q.f14422p = gVar;
                if (gVar.m2()) {
                    return m2.SkipSubtreeAndContinueTraversal;
                }
            }
            return m2Var;
        }

        @Override
        public Object m(Object codexArg1) {
            return m((g) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends m9.v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ m9.o0 f9092q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(m9.o0 o0Var) {
            super(1);
            this.f9092q = o0Var;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean m(g gVar) {
            if (gVar.m2() && gVar.G) {
                this.f9092q.f14422p = gVar;
            }
            return Boolean.TRUE;
        }

        @Override
        public Object m(Object codexArg1) {
            return m((g) codexArg1);
        }
    }

    public /* synthetic */ g(y yVar, boolean z10, j2.t tVar, int i10, m9.k kVar) {
        this(yVar, (i10 & 2) != 0 ? false : z10, (i10 & 4) != 0 ? null : tVar);
    }

    private final void f2() {
        y yVar;
        g gVarL2 = l2();
        if (gVarL2 == null || (yVar = gVarL2.E) == null) {
            yVar = this.E;
        }
        g2(yVar);
    }

    private final void h2() {
        m9.o0 o0Var = new m9.o0();
        o2.d(this, new a(o0Var));
        g gVar = (g) o0Var.f14422p;
        if (gVar != null) {
            gVar.f2();
        } else {
            g2(null);
        }
    }

    private final void i2() {
        g gVarK2;
        if (this.G) {
            if (this.F || (gVarK2 = k2()) == null) {
                gVarK2 = this;
            }
            gVarK2.f2();
        }
    }

    private final void j2() {
        m9.k0 k0Var = new m9.k0();
        k0Var.f14416p = true;
        if (!this.F) {
            o2.e(this, new b(k0Var));
        }
        if (k0Var.f14416p) {
            f2();
        }
    }

    private final g k2() {
        m9.o0 o0Var = new m9.o0();
        o2.e(this, new c(o0Var));
        return (g) o0Var.f14422p;
    }

    private final g l2() {
        m9.o0 o0Var = new m9.o0();
        o2.d(this, new d(o0Var));
        return (g) o0Var.f14422p;
    }

    private final void p2() {
        this.G = true;
        j2();
    }

    private final void q2() {
        if (this.G) {
            this.G = false;
            if (I1()) {
                h2();
            }
        }
    }

    @Override // k1.n.c
    public /* synthetic */ void M1() {
        __NativeAlias_z1_bf2635.c(this);
    }

    @Override // k1.n.c
    public void N1() {
        q2();
        super.N1();
    }

    @Override // j2.a2
    public long W() {
        j2.t tVar = this.D;
        return tVar != null ? tVar.a(j2.l.l(this)) : k2.f12489a.b();
    }

    public abstract void g2(y yVar);

    @Override // j2.a2
    public /* synthetic */ boolean i1() {
        return __NativeAlias_z1_bf2635.e(this);
    }

    @Override // j2.a2
    public void l0(r rVar, t tVar, long j10) {
        if (tVar == t.Main) {
            List listC = rVar.c();
            int size = listC.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (o2(((d0) listC.get(i10)).n())) {
                    int iF = rVar.f();
                    v.a aVar = v.f9169a;
                    if (v.i(iF, aVar.a())) {
                        p2();
                        return;
                    } else {
                        if (v.i(rVar.f(), aVar.b())) {
                            q2();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }

    @Override // j2.a2
    public /* synthetic */ void m1() {
        __NativeAlias_z1_bf2635.d(this);
    }

    public final boolean m2() {
        return this.F;
    }

    protected final a0 n2() {
        return (a0) j2.i.a(this, c2.k());
    }

    public abstract boolean o2(int i10);

    public final void r2(j2.t tVar) {
        this.D = tVar;
    }

    @Override // j2.a2
    public void s0() {
        q2();
    }

    public final void s2(y yVar) {
        if (m9.t.a(this.E, yVar)) {
            return;
        }
        this.E = yVar;
        if (this.G) {
            j2();
        }
    }

    public final void t2(boolean z10) {
        if (this.F != z10) {
            this.F = z10;
            if (z10) {
                if (this.G) {
                    f2();
                }
            } else if (this.G) {
                i2();
            }
        }
    }

    @Override // j2.a2
    public /* synthetic */ boolean z0() {
        return __NativeAlias_z1_bf2635.b(this);
    }

    public g(y yVar, boolean z10, j2.t tVar) {
        this.D = tVar;
        this.E = yVar;
        this.F = z10;
    }
}

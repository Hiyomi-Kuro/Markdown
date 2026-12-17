package n0;

import androidx.compose.ui.platform.k3;
import androidx.compose.ui.platform.k4;
import androidx.compose.ui.platform.l3;
import androidx.compose.ui.platform.t4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e2 extends k1.n.c implements k3, j2.h, j2.x, __NativeAlias_h2_d8273e.a {
    private __NativeAlias_h2_d8273e D;
    private d0.__NativeAlias_p1_98c4c2 E;
    private p0.n2 F;
    private final x0.g2 G = x0.a5.f(null, x0.a5.n());

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {
        final e2 owner;


        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f14596t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ l9.p f14598v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e2 owner, l9.p pVar, c9.e eVar) {
            super(2, eVar);
            this.owner = owner;
            this.f14598v = pVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new a(this.owner, this.f14598v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f14596t;
            if (i10 == 0) {
                y8.y.b(obj);
                e2 e2Var = this.owner;
                l9.p pVar = this.f14598v;
                this.f14596t = 1;
                if (l3.b(e2Var, pVar, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            throw new y8.k();
        }
    }

    public e2(__NativeAlias_h2_d8273e h2Var, d0.__NativeAlias_p1_98c4c2 p1Var, p0.n2 n2Var) {
        this.D = h2Var;
        this.E = p1Var;
        this.F = n2Var;
    }

    private void e2(h2.q qVar) {
        this.G.setValue(qVar);
    }

    @Override // k1.n.c
    public void L1() {
        this.D.j(this);
    }

    @Override // k1.n.c
    public void N1() {
        this.D.l(this);
    }

    @Override // n0.h2.a
    public oc.q1 Q(l9.p pVar) {
        if (I1()) {
            return oc.k.d(B1(), null, oc.l0.UNDISPATCHED, new a(this, pVar, null), 1, null);
        }
        return null;
    }

    @Override // j2.x
    public void T0(h2.q qVar) {
        e2(qVar);
    }

    @Override // n0.h2.a
    public h2.q W0() {
        return (h2.q) this.G.getValue();
    }

    public void f2(d0.__NativeAlias_p1_98c4c2 p1Var) {
        this.E = p1Var;
    }

    public final void g2(__NativeAlias_h2_d8273e h2Var) {
        if (I1()) {
            this.D.d();
            this.D.l(this);
        }
        this.D = h2Var;
        if (I1()) {
            this.D.j(this);
        }
    }

    @Override // n0.h2.a
    public k4 getSoftwareKeyboardController() {
        return (k4) j2.i.a(this, androidx.compose.ui.platform.c2.n());
    }

    @Override // n0.h2.a
    public t4 getViewConfiguration() {
        return (t4) j2.i.a(this, androidx.compose.ui.platform.c2.p());
    }

    public void h2(p0.n2 n2Var) {
        this.F = n2Var;
    }

    @Override // n0.h2.a
    public d0.__NativeAlias_p1_98c4c2 q1() {
        return this.E;
    }

    @Override // n0.h2.a
    public p0.n2 r0() {
        return this.F;
    }
}

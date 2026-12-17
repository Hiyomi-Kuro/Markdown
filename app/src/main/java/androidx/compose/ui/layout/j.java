package androidx.compose.ui.layout;

import androidx.compose.ui.platform.__NativeAlias_l4_7ca6ee;
import j2.a1;
import j2.n0;
import j2.__NativeAlias_q1_bf2635;
import j2.r0;
import j2.__NativeAlias_x0_bf2635;
import j2.y0;
import java.util.List;
import java.util.Map;
import p.o0;
import x0.d4;
import x0.h4;
import x0.r2;
import x0.u2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements x0.j {
    private int C;
    private int D;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final n0 f2573p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private x0.a0 f2574q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private d0 f2575r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f2576s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f2577t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final o0 f2578u = p.z0.b();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final o0 f2579v = p.z0.b();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final c f2580w = new c();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final a f2581x = new a();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final o0 f2582y = p.z0.b();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final d0.a f2583z = new d0.a(null, 1, null);
    private final o0 A = p.z0.b();
    private final z0.c B = new z0.c(new Object[16], 0);
    private final String E = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class a implements h2.o0, l {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final /* synthetic */ c f2584p;

        public a() {
            this.f2584p = j.this.f2580w;
        }

        @Override // f3.e
        public float A0(int i10) {
            return this.f2584p.A0(i10);
        }

        @Override // f3.e
        public float C0(float f10) {
            return this.f2584p.C0(f10);
        }

        @Override // f3.n
        public float L0() {
            return this.f2584p.L0();
        }

        @Override // androidx.compose.ui.layout.l
        public h2.e0 O(int i10, int i11, Map map, l9.l lVar) {
            return this.f2584p.O(i10, i11, map, lVar);
        }

        @Override // h2.m
        public boolean O0() {
            return this.f2584p.O0();
        }

        @Override // f3.e
        public float R0(float f10) {
            return this.f2584p.R0(f10);
        }

        @Override // h2.o0
        public List U(Object obj, l9.p pVar) {
            n0 n0Var = (n0) j.this.f2579v.e(obj);
            return (n0Var == null || j.this.f2573p.T().indexOf(n0Var) >= j.this.f2576s) ? j.this.r(obj, pVar) : n0Var.O();
        }

        @Override // f3.n
        public long Z(float f10) {
            return this.f2584p.Z(f10);
        }

        @Override // f3.e
        public long a0(long j10) {
            return this.f2584p.a0(j10);
        }

        @Override // f3.e
        public int b1(float f10) {
            return this.f2584p.b1(f10);
        }

        @Override // f3.e
        public float getDensity() {
            return this.f2584p.getDensity();
        }

        @Override // h2.m
        public f3.v getLayoutDirection() {
            return this.f2584p.getLayoutDirection();
        }

        @Override // f3.n
        public float j0(long j10) {
            return this.f2584p.j0(j10);
        }

        @Override // f3.e
        public long k1(long j10) {
            return this.f2584p.k1(j10);
        }

        @Override // androidx.compose.ui.layout.l
        public h2.e0 n0(int i10, int i11, Map map, l9.l lVar, l9.l lVar2) {
            return this.f2584p.n0(i10, i11, map, lVar, lVar2);
        }

        @Override // f3.e
        public float o1(long j10) {
            return this.f2584p.o1(j10);
        }

        @Override // f3.e
        public long v0(float f10) {
            return this.f2584p.v0(f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private final class c implements h2.o0 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private f3.v f2594p = f3.v.Rtl;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private float f2595q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private float f2596r;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a implements h2.e0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ int f2598a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ int f2599b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Map f2600c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ l9.l f2601d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ c f2602e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ j f2603f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ l9.l f2604g;

            a(int i10, int i11, Map map, l9.l lVar, c cVar, j jVar, l9.l lVar2) {
                this.f2598a = i10;
                this.f2599b = i11;
                this.f2600c = map;
                this.f2601d = lVar;
                this.f2602e = cVar;
                this.f2603f = jVar;
                this.f2604g = lVar2;
            }

            @Override // h2.e0
            public int a() {
                return this.f2599b;
            }

            @Override // h2.e0
            public int c() {
                return this.f2598a;
            }

            @Override // h2.e0
            public Map h() {
                return this.f2600c;
            }

            @Override // h2.e0
            public void i() {
                __NativeAlias_x0_bf2635 x0VarR2;
                if (!this.f2602e.O0() || (x0VarR2 = this.f2603f.f2573p.X().r2()) == null) {
                    this.f2604g.m(this.f2603f.f2573p.X().x1());
                } else {
                    this.f2604g.m(x0VarR2.x1());
                }
            }

            @Override // h2.e0
            public l9.l j() {
                return this.f2601d;
            }
        }

        public c() {
        }

        @Override // f3.e
        public /* synthetic */ float A0(int i10) {
            return f3.d.c(this, i10);
        }

        @Override // f3.e
        public /* synthetic */ float C0(float f10) {
            return f3.d.b(this, f10);
        }

        @Override // f3.n
        public float L0() {
            return this.f2596r;
        }

        @Override // androidx.compose.ui.layout.l
        public /* synthetic */ h2.e0 O(int i10, int i11, Map map, l9.l lVar) {
            return h2.f0.a(this, i10, i11, map, lVar);
        }

        @Override // h2.m
        public boolean O0() {
            return j.this.f2573p.f0() == n0.e.LookaheadLayingOut || j.this.f2573p.f0() == n0.e.LookaheadMeasuring;
        }

        @Override // f3.e
        public /* synthetic */ float R0(float f10) {
            return f3.d.f(this, f10);
        }

        @Override // h2.o0
        public List U(Object obj, l9.p pVar) {
            return j.this.O(obj, pVar);
        }

        @Override // f3.n
        public /* synthetic */ long Z(float f10) {
            return f3.m.b(this, f10);
        }

        @Override // f3.e
        public /* synthetic */ long a0(long j10) {
            return f3.d.d(this, j10);
        }

        @Override // f3.e
        public /* synthetic */ int b1(float f10) {
            return f3.d.a(this, f10);
        }

        public void f(float f10) {
            this.f2595q = f10;
        }

        @Override // f3.e
        public float getDensity() {
            return this.f2595q;
        }

        @Override // h2.m
        public f3.v getLayoutDirection() {
            return this.f2594p;
        }

        public void h(float f10) {
            this.f2596r = f10;
        }

        @Override // f3.n
        public /* synthetic */ float j0(long j10) {
            return f3.m.a(this, j10);
        }

        @Override // f3.e
        public /* synthetic */ long k1(long j10) {
            return f3.d.g(this, j10);
        }

        @Override // androidx.compose.ui.layout.l
        public h2.e0 n0(int i10, int i11, Map map, l9.l lVar, l9.l lVar2) {
            if (!((i10 & (-16777216)) == 0 && ((-16777216) & i11) == 0)) {
                g2.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
            }
            return new a(i10, i11, map, lVar, this, j.this, lVar2);
        }

        public void o(f3.v vVar) {
            this.f2594p = vVar;
        }

        @Override // f3.e
        public /* synthetic */ float o1(long j10) {
            return f3.d.e(this, j10);
        }

        @Override // f3.e
        public /* synthetic */ long v0(float f10) {
            return f3.d.h(this, f10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends n0.f {

        final j f2605b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l9.p f2606c;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a implements h2.e0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ h2.e0 f2607a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j f2608b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f2609c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ h2.e0 f2610d;

            public a(h2.e0 e0Var, j jVar, int i10, h2.e0 e0Var2) {
                this.f2608b = jVar;
                this.f2609c = i10;
                this.f2610d = e0Var2;
                this.f2607a = e0Var;
            }

            @Override // h2.e0
            public int a() {
                return this.f2607a.a();
            }

            @Override // h2.e0
            public int c() {
                return this.f2607a.c();
            }

            @Override // h2.e0
            public Map h() {
                return this.f2607a.h();
            }

            @Override // h2.e0
            public void i() {
                this.f2608b.f2577t = this.f2609c;
                this.f2610d.i();
                this.f2608b.A();
            }

            @Override // h2.e0
            public l9.l j() {
                return this.f2607a.j();
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class b implements h2.e0 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ h2.e0 f2611a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ j f2612b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f2613c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ h2.e0 f2614d;

            public b(h2.e0 e0Var, j jVar, int i10, h2.e0 e0Var2) {
                this.f2612b = jVar;
                this.f2613c = i10;
                this.f2614d = e0Var2;
                this.f2611a = e0Var;
            }

            @Override // h2.e0
            public int a() {
                return this.f2611a.a();
            }

            @Override // h2.e0
            public int c() {
                return this.f2611a.c();
            }

            @Override // h2.e0
            public Map h() {
                return this.f2611a.h();
            }

            @Override // h2.e0
            public void i() {
                this.f2612b.f2576s = this.f2613c;
                this.f2614d.i();
                j jVar = this.f2612b;
                jVar.y(jVar.f2576s);
            }

            @Override // h2.e0
            public l9.l j() {
                return this.f2611a.j();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(j jVar, l9.p pVar, String str) {
            super(str);
            this.f2605b = jVar;
            this.f2606c = pVar;
        }

        @Override // h2.d0
        public h2.e0 c(l lVar, List list, long j10) {
            this.f2605b.f2580w.o(lVar.getLayoutDirection());
            this.f2605b.f2580w.f(lVar.getDensity());
            this.f2605b.f2580w.h(lVar.L0());
            if (lVar.O0() || this.f2605b.f2573p.j0() == null) {
                this.f2605b.f2576s = 0;
                h2.e0 e0Var = (h2.e0) this.f2606c.u(this.f2605b.f2580w, f3.b.a(j10));
                return new b(e0Var, this.f2605b, this.f2605b.f2576s, e0Var);
            }
            this.f2605b.f2577t = 0;
            h2.e0 e0Var2 = (h2.e0) this.f2606c.u(this.f2605b.f2581x, f3.b.a(j10));
            return new a(e0Var2, this.f2605b, this.f2605b.f2577t, e0Var2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e implements c0.a {
        e() {
        }

        @Override // androidx.compose.ui.layout.c0.a
        public void a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class f implements c0.a {

        final j f2616b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p.g0 f2615a = p.p.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f2617c;

        f(j jVar, Object obj) {
            this.f2616b = jVar;
            this.f2617c = obj;
        }

        @Override // androidx.compose.ui.layout.c0.a
        public void a() {
            this.f2616b.z(this.f2617c);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends m9.v implements l9.a {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ b f2618q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(b bVar) {
            super(0);
            this.f2618q = bVar;
        }

        public final void a() {
            d4 d4VarC;
            if (this.f2618q.a() || (d4VarC = this.f2618q.c()) == null) {
                return;
            }
            d4VarC.deactivate();
        }

        @Override // l9.a
        public /* bridge */ /* synthetic */ Object b() {
            a();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class h extends m9.v implements l9.p {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ b f2619q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l9.p f2620r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(b bVar, l9.p pVar) {
            super(2);
            this.f2619q = bVar;
            this.f2620r = pVar;
        }

        public final void a(x0.o oVar, int i10) {
            if (!oVar.C((i10 & 3) != 2, i10 & 1)) {
                oVar.z();
                return;
            }
            if (x0.y.L()) {
                x0.y.U(1524156494, i10, -1, "androidx.compose.ui.layout.LayoutNodeSubcompositionsState.subcompose.<anonymous>.<anonymous>.<anonymous> (SubcomposeLayout.kt:683)");
            }
            boolean zA = this.f2619q.a();
            l9.p pVar = this.f2620r;
            oVar.v(207, Boolean.valueOf(zA));
            boolean zC = oVar.c(zA);
            if (zA) {
                pVar.u(oVar, 0);
            } else {
                oVar.n(zC);
            }
            oVar.d();
            if (x0.y.L()) {
                x0.y.T();
            }
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            a((x0.o) obj, ((Number) obj2).intValue());
            return y8.n0.f23721a;
        }
    }

    public j(n0 n0Var, d0 d0Var) {
        this.f2573p = n0Var;
        this.f2575r = d0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A() {
        o0 o0Var = this.A;
        long[] jArr = o0Var.f15415a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        Object obj = o0Var.f15416b[i13];
                        c0.a aVar = (c0.a) o0Var.f15417c[i13];
                        int iO = this.B.o(obj);
                        if (iO < 0 || iO >= this.f2577t) {
                            aVar.a();
                            o0Var.v(i13);
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }

    private final __NativeAlias_q1_bf2635 C() {
        if (k1.i.f13126h) {
            return r0.b(this.f2573p).getOutOfFrameExecutor();
        }
        return null;
    }

    private final Object D(List list, int i10) {
        Object objE = this.f2578u.e((n0) list.get(i10));
        m9.t.b(objE);
        return ((b) objE).h();
    }

    private final void F(boolean z10) {
        this.D = 0;
        this.f2582y.k();
        List listT = this.f2573p.T();
        int size = listT.size();
        if (this.C != size) {
            this.C = size;
            h1.l.a aVar = h1.l.f11412e;
            h1.l lVarD = aVar.d();
            l9.l lVarG = lVarD != null ? lVarD.g() : null;
            h1.l lVarE = aVar.e(lVarD);
            for (int i10 = 0; i10 < size; i10++) {
                try {
                    n0 n0Var = (n0) listT.get(i10);
                    b bVar = (b) this.f2578u.e(n0Var);
                    if (bVar != null && bVar.a()) {
                        K(n0Var);
                        L(bVar, z10);
                        bVar.q(b0.c());
                    }
                } catch (Throwable th) {
                    aVar.l(lVarD, lVarE, lVarG);
                    throw th;
                }
            }
            y8.n0 n0Var2 = y8.n0.f23721a;
            aVar.l(lVarD, lVarE, lVarG);
            this.f2579v.k();
        }
        E();
    }

    private final void G(int i10, int i11, int i12) {
        n0 n0Var = this.f2573p;
        n0.y(n0Var, true);
        this.f2573p.n1(i10, i11, i12);
        y8.n0 n0Var2 = y8.n0.f23721a;
        n0.y(n0Var, false);
    }

    static /* synthetic */ void H(j jVar, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i12 = 1;
        }
        jVar.G(i10, i11, i12);
    }

    private final void J(Object obj, l9.p pVar, boolean z10) {
        if (this.f2573p.f()) {
            E();
            if (this.f2579v.c(obj)) {
                return;
            }
            this.A.u(obj);
            o0 o0Var = this.f2582y;
            Object objE = o0Var.e(obj);
            if (objE == null) {
                objE = R(obj);
                if (objE != null) {
                    G(this.f2573p.T().indexOf(objE), this.f2573p.T().size(), 1);
                    this.D++;
                } else {
                    objE = u(this.f2573p.T().size());
                    this.D++;
                }
                o0Var.x(obj, objE);
            }
            Q((n0) objE, obj, z10, pVar);
        }
    }

    private final void K(n0 n0Var) {
        a1 a1VarL0 = n0Var.l0();
        n0.g gVar = n0.g.NotUsed;
        a1VarL0.Y1(gVar);
        y0 y0VarI0 = n0Var.i0();
        if (y0VarI0 != null) {
            y0VarI0.W1(gVar);
        }
    }

    private final void L(b bVar, boolean z10) {
        d4 d4VarC;
        if (z10 || !bVar.b()) {
            bVar.j(x0.a5.f(Boolean.FALSE, x0.a5.n()));
        } else {
            bVar.i(false);
        }
        if (bVar.g() != null) {
            s(bVar);
            return;
        }
        if (z10) {
            d4 d4VarC2 = bVar.c();
            if (d4VarC2 != null) {
                d4VarC2.deactivate();
                return;
            }
            return;
        }
        __NativeAlias_q1_bf2635 q1VarC = C();
        if (q1VarC != null) {
            w(bVar, q1VarC);
        } else {
            if (bVar.b() || (d4VarC = bVar.c()) == null) {
                return;
            }
            d4VarC.deactivate();
        }
    }

    private final void P(n0 n0Var, b bVar, boolean z10) {
        if (!(bVar.g() == null)) {
            g2.a.a("new subcompose call while paused composition is still active");
        }
        h1.l.a aVar = h1.l.f11412e;
        h1.l lVarD = aVar.d();
        l9.l lVarG = lVarD != null ? lVarD.g() : null;
        h1.l lVarE = aVar.e(lVarD);
        try {
            n0 n0Var2 = this.f2573p;
            n0.y(n0Var2, true);
            d4 d4VarC = bVar.c();
            x0.a0 a0Var = this.f2574q;
            if (a0Var == null) {
                g2.a.c("parent composition reference not set");
                throw new y8.k();
            }
            if (d4VarC == null || d4VarC.k()) {
                d4VarC = z10 ? __NativeAlias_l4_7ca6ee.a(n0Var, a0Var) : __NativeAlias_l4_7ca6ee.b(n0Var, a0Var);
            }
            bVar.l(d4VarC);
            l9.p pVarD = bVar.d();
            if (C() != null) {
                bVar.k(false);
            } else {
                bVar.k(true);
                pVarD = f1.g.c(1524156494, true, new h(bVar, pVarD));
            }
            if (z10) {
                m9.t.c(d4VarC, "null cannot be cast to non-null type androidx.compose.runtime.PausableComposition");
                if (bVar.f()) {
                    bVar.p(((r2) d4VarC).d(pVarD));
                } else {
                    bVar.p(((r2) d4VarC).q(pVarD));
                }
            } else if (bVar.f()) {
                d4VarC.x(pVarD);
            } else {
                d4VarC.s(pVarD);
            }
            bVar.o(false);
            y8.n0 n0Var3 = y8.n0.f23721a;
            n0.y(n0Var2, false);
            aVar.l(lVarD, lVarE, lVarG);
        } catch (Throwable th) {
            aVar.l(lVarD, lVarE, lVarG);
            throw th;
        }
    }

    private final void Q(n0 n0Var, Object obj, boolean z10, l9.p pVar) {
        o0 o0Var = this.f2578u;
        Object objE = o0Var.e(n0Var);
        if (objE == null) {
            b bVar = new b(obj, h2.e.f11490a.a(), null, 4, null);
            o0Var.x(n0Var, bVar);
            objE = bVar;
        }
        b bVar2 = (b) objE;
        boolean z11 = bVar2.d() != pVar;
        if (bVar2.g() != null) {
            if (z11) {
                s(bVar2);
            } else if (z10) {
                return;
            } else {
                p(bVar2, true);
            }
        }
        d4 d4VarC = bVar2.c();
        boolean zW = d4VarC != null ? d4VarC.w() : true;
        if (z11 || zW || bVar2.e()) {
            bVar2.m(pVar);
            P(n0Var, bVar2, z10);
            bVar2.n(false);
        }
    }

    private final n0 R(Object obj) {
        int i10;
        if (this.C == 0) {
            return null;
        }
        List listT = this.f2573p.T();
        int size = listT.size() - this.D;
        int i11 = size - this.C;
        int i12 = size - 1;
        int i13 = i12;
        while (true) {
            if (i13 < i11) {
                i10 = -1;
                break;
            }
            if (m9.t.a(D(listT, i13), obj)) {
                i10 = i13;
                break;
            }
            i13--;
        }
        if (i10 == -1) {
            while (true) {
                if (i12 < i11) {
                    i13 = i12;
                    break;
                }
                Object objE = this.f2578u.e((n0) listT.get(i12));
                m9.t.b(objE);
                b bVar = (b) objE;
                if (bVar.h() == b0.c() || this.f2575r.b(obj, bVar.h())) {
                    bVar.q(obj);
                    i13 = i12;
                    i10 = i13;
                    break;
                }
                i12--;
            }
        }
        if (i10 == -1) {
            return null;
        }
        if (i13 != i11) {
            G(i13, i11, 1);
        }
        this.C--;
        n0 n0Var = (n0) listT.get(i11);
        Object objE2 = this.f2578u.e(n0Var);
        m9.t.b(objE2);
        b bVar2 = (b) objE2;
        bVar2.j(x0.a5.f(Boolean.TRUE, x0.a5.n()));
        bVar2.o(true);
        bVar2.n(true);
        return n0Var;
    }

    private final void p(b bVar, boolean z10) {
        u2 u2VarG = bVar.g();
        if (u2VarG != null) {
            h1.l.a aVar = h1.l.f11412e;
            h1.l lVarD = aVar.d();
            l9.l lVarG = lVarD != null ? lVarD.g() : null;
            h1.l lVarE = aVar.e(lVarD);
            try {
                n0 n0Var = this.f2573p;
                n0.y(n0Var, true);
                if (z10) {
                    while (!u2VarG.b()) {
                        u2VarG.a(new h4() { // from class: h2.y
                            @Override // x0.h4
                            public final boolean a() {
                                return androidx.compose.ui.layout.j.q();
                            }
                        });
                    }
                }
                u2VarG.apply();
                bVar.p(null);
                y8.n0 n0Var2 = y8.n0.f23721a;
                n0.y(n0Var, false);
            } finally {
                aVar.l(lVarD, lVarE, lVarG);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean q() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List r(Object obj, l9.p pVar) {
        if (!(this.B.n() >= this.f2577t)) {
            g2.a.a("Error: currentApproachIndex cannot be greater than the size of theapproachComposedSlotIds list.");
        }
        int iN = this.B.n();
        int i10 = this.f2577t;
        if (iN == i10) {
            this.B.b(obj);
        } else {
            this.B.x(i10, obj);
        }
        this.f2577t++;
        if (this.f2582y.b(obj)) {
            n0 n0Var = (n0) this.f2582y.e(obj);
            b bVar = n0Var != null ? (b) this.f2578u.e(n0Var) : null;
            if (bVar != null && bVar.e()) {
                Q(n0Var, obj, false, pVar);
            }
        } else {
            this.A.x(obj, I(obj, pVar));
            if (this.f2573p.f0() == n0.e.LayingOut) {
                this.f2573p.A1(true);
            } else {
                n0.D1(this.f2573p, true, false, false, 6, null);
            }
        }
        n0 n0Var2 = (n0) this.f2582y.e(obj);
        if (n0Var2 != null) {
            List listL1 = n0Var2.l0().l1();
            int size = listL1.size();
            for (int i11 = 0; i11 < size; i11++) {
                ((a1) listL1.get(i11)).H1();
            }
            if (listL1 != null) {
                return listL1;
            }
        }
        return z8.u.l();
    }

    private final void s(b bVar) {
        u2 u2VarG = bVar.g();
        if (u2VarG != null) {
            u2VarG.cancel();
            bVar.p(null);
            d4 d4VarC = bVar.c();
            if (d4VarC != null) {
                d4VarC.a();
            }
            bVar.l(null);
        }
    }

    private final n0 u(int i10) {
        n0 n0Var = new n0(true, 0, 2, null);
        n0 n0Var2 = this.f2573p;
        n0.y(n0Var2, true);
        this.f2573p.M0(i10, n0Var);
        y8.n0 n0Var3 = y8.n0.f23721a;
        n0.y(n0Var2, false);
        return n0Var;
    }

    private final c0.a v(Object obj) {
        return !this.f2573p.f() ? new e() : new f(this, obj);
    }

    private final void w(b bVar, __NativeAlias_q1_bf2635 q1Var) {
        q1Var.x(new g(bVar));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0050 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0052 A[LOOP:0: B:5:0x0015->B:17:0x0052, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0055 A[EDGE_INSN: B:21:0x0055->B:18:0x0055 BREAK  A[LOOP:0: B:5:0x0015->B:17:0x0052], SYNTHETIC] */
    private final void x() {
        d4 d4VarC;
        n0 n0Var = this.f2573p;
        n0.y(n0Var, true);
        o0 o0Var = this.f2578u;
        Object[] objArr = o0Var.f15417c;
        long[] jArr = o0Var.f15415a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i10 != length) {
                        break;
                    }
                    i10++;
                } else {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128 && (d4VarC = ((b) objArr[(i10 << 3) + i12]).c()) != null) {
                            d4VarC.a();
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    } else if (i10 != length) {
                        break;
                    } else {
                        i10++;
                    }
                }
            }
        }
        this.f2573p.w1();
        y8.n0 n0Var2 = y8.n0.f23721a;
        n0.y(n0Var, false);
        this.f2578u.k();
        this.f2579v.k();
        this.D = 0;
        this.C = 0;
        this.f2582y.k();
        E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z(Object obj) {
        E();
        n0 n0Var = (n0) this.f2582y.u(obj);
        if (n0Var != null) {
            if (!(this.D > 0)) {
                g2.a.b("No pre-composed items to dispose");
            }
            int iIndexOf = this.f2573p.T().indexOf(n0Var);
            if (!(iIndexOf >= this.f2573p.T().size() - this.D)) {
                g2.a.b("Item is not in pre-composed item range");
            }
            this.C++;
            this.D--;
            b bVar = (b) this.f2578u.e(n0Var);
            if (bVar != null) {
                s(bVar);
            }
            int size = (this.f2573p.T().size() - this.D) - this.C;
            G(iIndexOf, size, 1);
            y(size);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0053 A[LOOP:0: B:7:0x001b->B:17:0x0053, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0056 A[EDGE_INSN: B:28:0x0056->B:18:0x0056 BREAK  A[LOOP:0: B:7:0x001b->B:17:0x0053], SYNTHETIC] */
    public final void B() {
        if (this.C != this.f2573p.T().size()) {
            o0 o0Var = this.f2578u;
            Object[] objArr = o0Var.f15417c;
            long[] jArr = o0Var.f15415a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                ((b) objArr[(i10 << 3) + i12]).n(true);
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
            if (this.f2573p.j0() != null) {
                if (this.f2573p.h0()) {
                    return;
                }
                n0.D1(this.f2573p, false, false, false, 7, null);
            } else {
                if (this.f2573p.m0()) {
                    return;
                }
                n0.H1(this.f2573p, false, false, false, 7, null);
            }
        }
    }

    public final void E() {
        int size = this.f2573p.T().size();
        if (!(this.f2578u.g() == size)) {
            g2.a.a("Inconsistency between the count of nodes tracked by the state (" + this.f2578u.g() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if (!((size - this.C) - this.D >= 0)) {
            g2.a.a("Incorrect state. Total children " + size + ". Reusable children " + this.C + ". Precomposed children " + this.D);
        }
        if (this.f2582y.g() == this.D) {
            return;
        }
        g2.a.a("Incorrect state. Precomposed children " + this.D + ". Map size " + this.f2582y.g());
    }

    public final c0.a I(Object obj, l9.p pVar) {
        J(obj, pVar, false);
        return v(obj);
    }

    public final void M(x0.a0 a0Var) {
        this.f2574q = a0Var;
    }

    public final void N(d0 d0Var) {
        if (this.f2575r != d0Var) {
            this.f2575r = d0Var;
            F(false);
            n0.H1(this.f2573p, false, false, false, 7, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a4  */
    public final List O(Object obj, l9.p pVar) {
        j jVar;
        E();
        n0.e eVarF0 = this.f2573p.f0();
        n0.e eVar = n0.e.Measuring;
        if (!(eVarF0 == eVar || eVarF0 == n0.e.LayingOut || eVarF0 == n0.e.LookaheadMeasuring || eVarF0 == n0.e.LookaheadLayingOut)) {
            g2.a.b("subcompose can only be used inside the measure or layout blocks");
        }
        o0 o0Var = this.f2579v;
        Object objE = o0Var.e(obj);
        if (objE == null) {
            objE = (n0) this.f2582y.u(obj);
            if (objE != null) {
                if (!(this.D > 0)) {
                    g2.a.b("Check failed.");
                }
                this.D--;
            } else {
                objE = R(obj);
                if (objE == null) {
                    objE = u(this.f2576s);
                }
            }
            o0Var.x(obj, objE);
        }
        n0 n0Var = (n0) objE;
        if (z8.u.e0(this.f2573p.T(), this.f2576s) == n0Var) {
            jVar = this;
        } else {
            int iIndexOf = this.f2573p.T().indexOf(n0Var);
            if (!(iIndexOf >= this.f2576s)) {
                g2.a.a("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.");
            }
            int i10 = this.f2576s;
            if (i10 != iIndexOf) {
                jVar = this;
                H(jVar, iIndexOf, i10, 0, 4, null);
            } else {
                jVar = this;
            }
        }
        jVar.f2576s++;
        Q(n0Var, obj, false, pVar);
        return (eVarF0 == eVar || eVarF0 == n0.e.LayingOut) ? n0Var.O() : n0Var.N();
    }

    @Override // x0.j
    public void h() {
        x();
    }

    @Override // x0.j
    public void j() {
        F(true);
    }

    @Override // x0.j
    public void o() {
        F(false);
    }

    public final h2.d0 t(l9.p pVar) {
        return new d(this, pVar, this.E);
    }

    public final void y(int i10) {
        boolean z10 = false;
        this.C = 0;
        List listT = this.f2573p.T();
        int size = (listT.size() - this.D) - 1;
        if (i10 <= size) {
            this.f2583z.clear();
            if (i10 <= size) {
                int i11 = i10;
                while (true) {
                    this.f2583z.add(D(listT, i11));
                    if (i11 == size) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            this.f2575r.a(this.f2583z);
            h1.l.a aVar = h1.l.f11412e;
            h1.l lVarD = aVar.d();
            l9.l lVarG = lVarD != null ? lVarD.g() : null;
            h1.l lVarE = aVar.e(lVarD);
            boolean z11 = false;
            while (size >= i10) {
                try {
                    n0 n0Var = (n0) listT.get(size);
                    Object objE = this.f2578u.e(n0Var);
                    m9.t.b(objE);
                    b bVar = (b) objE;
                    Object objH = bVar.h();
                    if (this.f2583z.contains(objH)) {
                        this.C++;
                        if (bVar.a()) {
                            K(n0Var);
                            L(bVar, false);
                            if (bVar.b()) {
                                z11 = true;
                            }
                        }
                    } else {
                        n0 n0Var2 = this.f2573p;
                        n0.y(n0Var2, true);
                        this.f2578u.u(n0Var);
                        d4 d4VarC = bVar.c();
                        if (d4VarC != null) {
                            d4VarC.a();
                        }
                        this.f2573p.x1(size, 1);
                        y8.n0 n0Var3 = y8.n0.f23721a;
                        n0.y(n0Var2, false);
                    }
                    this.f2579v.u(objH);
                    size--;
                } catch (Throwable th) {
                    aVar.l(lVarD, lVarE, lVarG);
                    throw th;
                }
            }
            y8.n0 n0Var4 = y8.n0.f23721a;
            aVar.l(lVarD, lVarE, lVarG);
            z10 = z11;
        }
        if (z10) {
            h1.l.f11412e.m();
        }
        E();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f2586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private l9.p f2587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d4 f2588c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f2589d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f2590e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private u2 f2591f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private x0.g2 f2592g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f2593h;

        public b(Object obj, l9.p pVar, d4 d4Var) {
            this.f2586a = obj;
            this.f2587b = pVar;
            this.f2588c = d4Var;
            this.f2592g = x0.a5.f(Boolean.TRUE, x0.a5.n());
        }

        public final boolean a() {
            return ((Boolean) this.f2592g.getValue()).booleanValue();
        }

        public final boolean b() {
            return this.f2593h;
        }

        public final d4 c() {
            return this.f2588c;
        }

        public final l9.p d() {
            return this.f2587b;
        }

        public final boolean e() {
            return this.f2589d;
        }

        public final boolean f() {
            return this.f2590e;
        }

        public final u2 g() {
            return this.f2591f;
        }

        public final Object h() {
            return this.f2586a;
        }

        public final void i(boolean z10) {
            this.f2592g.setValue(Boolean.valueOf(z10));
        }

        public final void j(x0.g2 g2Var) {
            this.f2592g = g2Var;
        }

        public final void k(boolean z10) {
            this.f2593h = z10;
        }

        public final void l(d4 d4Var) {
            this.f2588c = d4Var;
        }

        public final void m(l9.p pVar) {
            this.f2587b = pVar;
        }

        public final void n(boolean z10) {
            this.f2589d = z10;
        }

        public final void o(boolean z10) {
            this.f2590e = z10;
        }

        public final void p(u2 u2Var) {
            this.f2591f = u2Var;
        }

        public final void q(Object obj) {
            this.f2586a = obj;
        }

        public /* synthetic */ b(Object obj, l9.p pVar, d4 d4Var, int i10, m9.k kVar) {
            this(obj, pVar, (i10 & 4) != 0 ? null : d4Var);
        }
    }
}

package t2;

import java.util.ArrayList;
import java.util.List;
import r1.i3;
import r1.j3;
import r1.t3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q f19239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f19240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f19241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f19242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f19243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f19244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f19245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f19246h;

    public /* synthetic */ n(q qVar, long j10, int i10, int i11, m9.k kVar) {
        this(qVar, j10, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 E(j3 j3Var, int i10, int i11, x xVar) {
        i3.a(j3Var, xVar.j(xVar.e().B(xVar.r(i10), xVar.r(i11))), 0L, 2, null);
        return y8.n0.f23721a;
    }

    private final void N(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < e().h().length()) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        __nativeprobe.T2ErrorBridge.illegalArgument("offset(" + i10 + ") is out of bounds [0, " + e().length() + ')');
    }

    private final void O(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= e().h().length()) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        __nativeprobe.T2ErrorBridge.illegalArgument("offset(" + i10 + ") is out of bounds [0, " + e().length() + ']');
    }

    private final void P(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f19244f) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        __nativeprobe.T2ErrorBridge.illegalArgument("lineIndex(" + i10 + ") is out of bounds [0, " + this.f19244f + ')');
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 d(long j10, float[] fArr, m9.m0 m0Var, m9.l0 l0Var, x xVar) {
        long jB = t2.w2.b(xVar.r(xVar.f() > t2.v2.l(j10) ? xVar.f() : t2.v2.l(j10)), xVar.r(xVar.b() < t2.v2.k(j10) ? xVar.b() : t2.v2.k(j10)));
        xVar.e().e(jB, fArr, m0Var.f14420p);
        int iJ = m0Var.f14420p + (t2.v2.j(jB) * 4);
        for (int i10 = m0Var.f14420p; i10 < iJ; i10 += 4) {
            int i11 = i10 + 1;
            float f10 = fArr[i11];
            float f11 = l0Var.f14418p;
            fArr[i11] = f10 + f11;
            int i12 = i10 + 3;
            fArr[i12] = fArr[i12] + f11;
        }
        m0Var.f14420p = iJ;
        l0Var.f14418p += xVar.e().a();
        return y8.n0.f23721a;
    }

    private final e e() {
        return this.f19239a.g();
    }

    public static /* synthetic */ int r(n nVar, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return nVar.q(i10, z10);
    }

    public final int A(long j10) {
        x xVar = (x) this.f19246h.get(t.e(this.f19246h, Float.intBitsToFloat((int) (4294967295L & j10))));
        return xVar.d() == 0 ? xVar.f() : xVar.m(xVar.e().p(xVar.q(j10)));
    }

    public final e3.i B(int i10) {
        O(i10);
        x xVar = (x) this.f19246h.get(i10 == e().length() ? z8.u.n(this.f19246h) : t.b(this.f19246h, i10));
        return xVar.e().f(xVar.r(i10));
    }

    public final List C() {
        return this.f19246h;
    }

    public final j3 D(final int i10, final int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= e().h().length())) {
            __nativeprobe.T2ErrorBridge.illegalArgument("Start(" + i10 + ") or End(" + i11 + ") is out of range [0.." + e().h().length() + "), or start > end!");
        }
        if (i10 == i11) {
            return r1.u0.a();
        }
        final j3 j3VarA = r1.u0.a();
        t.f(this.f19246h, t2.w2.b(i10, i11), new l9.l() { // from class: t2.l
            @Override // l9.l
            public final Object m(Object obj) {
                return n.E(j3VarA, i10, i11, (x) obj);
            }
        });
        return j3VarA;
    }

    public final List F() {
        return this.f19245g;
    }

    public final long G(q1.g gVar, int i10, q2 q2Var) {
        t2.v2.a aVar;
        t2.v2.a aVar2;
        int iE = t.e(this.f19246h, gVar.k());
        if (((x) this.f19246h.get(iE)).a() >= gVar.e() || iE == z8.u.n(this.f19246h)) {
            x xVar = (x) this.f19246h.get(iE);
            return x.l(xVar, xVar.e().x(xVar.p(gVar), i10, q2Var), false, 1, null);
        }
        int iE2 = t.e(this.f19246h, gVar.e());
        long jA = v2.f19282b.a();
        while (true) {
            aVar = t2.v2.f19282b;
            if (!t2.v2.g(jA, aVar.a()) || iE > iE2) {
                break;
            }
            x xVar2 = (x) this.f19246h.get(iE);
            jA = x.l(xVar2, xVar2.e().x(xVar2.p(gVar), i10, q2Var), false, 1, null);
            iE++;
        }
        if (t2.v2.g(jA, aVar.a())) {
            return aVar.a();
        }
        long jA2 = aVar.a();
        while (true) {
            aVar2 = t2.v2.f19282b;
            if (!t2.v2.g(jA2, aVar2.a()) || iE > iE2) {
                break;
            }
            x xVar3 = (x) this.f19246h.get(iE2);
            jA2 = x.l(xVar3, xVar3.e().x(xVar3.p(gVar), i10, q2Var), false, 1, null);
            iE2--;
        }
        return t2.v2.g(jA2, aVar2.a()) ? jA : t2.w2.b(t2.v2.n(jA), t2.v2.i(jA2));
    }

    public final float H() {
        return this.f19242d;
    }

    public final long I(int i10) {
        O(i10);
        x xVar = (x) this.f19246h.get(i10 == e().length() ? z8.u.n(this.f19246h) : t.b(this.f19246h, i10));
        return xVar.k(xVar.e().j(xVar.r(i10)), false);
    }

    public final void J(r1.g1 g1Var, long j10, t3 t3Var, e3.k kVar, t1.h hVar, int i10) {
        g1Var.i();
        List list = this.f19246h;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            x xVar = (x) list.get(i11);
            xVar.e().m(g1Var, j10, t3Var, kVar, hVar, i10);
            g1Var.d(0.0f, xVar.e().a());
        }
        g1Var.q();
    }

    public final void L(r1.g1 g1Var, r1.d1 d1Var, float f10, t3 t3Var, e3.k kVar, t1.h hVar, int i10) {
        b3.b.a(this, g1Var, d1Var, f10, t3Var, kVar, hVar, i10);
    }

    public final float[] c(final long j10, final float[] fArr, int i10) {
        N(t2.v2.l(j10));
        O(t2.v2.k(j10));
        final m9.m0 m0Var = new m9.m0();
        m0Var.f14420p = i10;
        final m9.l0 l0Var = new m9.l0();
        t.f(this.f19246h, j10, new l9.l() { // from class: t2.m
            @Override // l9.l
            public final Object m(Object obj) {
                return n.d(j10, fArr, m0Var, l0Var, (x) obj);
            }
        });
        return fArr;
    }

    public final e3.i f(int i10) {
        O(i10);
        x xVar = (x) this.f19246h.get(i10 == e().length() ? z8.u.n(this.f19246h) : t.b(this.f19246h, i10));
        return xVar.e().n(xVar.r(i10));
    }

    public final q1.g g(int i10) {
        N(i10);
        x xVar = (x) this.f19246h.get(t.b(this.f19246h, i10));
        return xVar.i(xVar.e().q(xVar.r(i10)));
    }

    public final q1.g h(int i10) {
        O(i10);
        x xVar = (x) this.f19246h.get(i10 == e().length() ? z8.u.n(this.f19246h) : t.b(this.f19246h, i10));
        return xVar.i(xVar.e().i(xVar.r(i10)));
    }

    public final boolean i() {
        return this.f19241c;
    }

    public final float j() {
        if (this.f19246h.isEmpty()) {
            return 0.0f;
        }
        return ((x) this.f19246h.get(0)).e().l();
    }

    public final float k() {
        return this.f19243e;
    }

    public final float l(int i10, boolean z10) {
        O(i10);
        x xVar = (x) this.f19246h.get(i10 == e().length() ? z8.u.n(this.f19246h) : t.b(this.f19246h, i10));
        return xVar.e().C(xVar.r(i10), z10);
    }

    public final q m() {
        return this.f19239a;
    }

    public final float n() {
        if (this.f19246h.isEmpty()) {
            return 0.0f;
        }
        x xVar = (x) z8.u.m0(this.f19246h);
        return xVar.o(xVar.e().h());
    }

    public final float o(int i10) {
        P(i10);
        x xVar = (x) this.f19246h.get(t.d(this.f19246h, i10));
        return xVar.o(xVar.e().o(xVar.s(i10)));
    }

    public final int p() {
        return this.f19244f;
    }

    public final int q(int i10, boolean z10) {
        P(i10);
        x xVar = (x) this.f19246h.get(t.d(this.f19246h, i10));
        return xVar.m(xVar.e().t(xVar.s(i10), z10));
    }

    public final int s(int i10) {
        int iB;
        if (i10 >= e().length()) {
            iB = z8.u.n(this.f19246h);
        } else {
            iB = i10 < 0 ? 0 : t.b(this.f19246h, i10);
        }
        x xVar = (x) this.f19246h.get(iB);
        return xVar.n(xVar.e().k(xVar.r(i10)));
    }

    public final int t(float f10) {
        x xVar = (x) this.f19246h.get(t.e(this.f19246h, f10));
        return xVar.d() == 0 ? xVar.g() : xVar.n(xVar.e().A(xVar.t(f10)));
    }

    public final float u(int i10) {
        P(i10);
        x xVar = (x) this.f19246h.get(t.d(this.f19246h, i10));
        return xVar.e().w(xVar.s(i10));
    }

    public final float v(int i10) {
        P(i10);
        x xVar = (x) this.f19246h.get(t.d(this.f19246h, i10));
        return xVar.e().D(xVar.s(i10));
    }

    public final float w(int i10) {
        P(i10);
        x xVar = (x) this.f19246h.get(t.d(this.f19246h, i10));
        return xVar.e().v(xVar.s(i10));
    }

    public final int x(int i10) {
        P(i10);
        x xVar = (x) this.f19246h.get(t.d(this.f19246h, i10));
        return xVar.m(xVar.e().s(xVar.s(i10)));
    }

    public final float y(int i10) {
        P(i10);
        x xVar = (x) this.f19246h.get(t.d(this.f19246h, i10));
        return xVar.o(xVar.e().g(xVar.s(i10)));
    }

    public final int z() {
        return this.f19240b;
    }

    private n(q qVar, long j10, int i10, int i11) {
        this.f19239a = qVar;
        this.f19240b = i10;
        boolean z10 = true;
        if (!(f3.b.n(j10) == 0 && f3.b.m(j10) == 0)) {
            __nativeprobe.T2ErrorBridge.illegalArgument("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        List listH = qVar.h();
        int size = listH.size();
        int i12 = 0;
        int i13 = 0;
        float f10 = 0.0f;
        while (true) {
            if (i12 >= size) {
                z10 = false;
                break;
            }
            y yVar = (y) listH.get(i12);
            w wVarC = b0.c(yVar.b(), f3.c.b(0, f3.b.l(j10), 0, f3.b.g(j10) ? s9.g.e(f3.b.k(j10) - b0.d(f10), 0) : f3.b.k(j10), 5, null), this.f19240b - i13, i11);
            float fA = f10 + wVarC.a();
            int iU = i13 + wVarC.u();
            arrayList.add(new x(wVarC, yVar.c(), yVar.a(), i13, iU, f10, fA));
            if (wVarC.z() || (iU == this.f19240b && i12 != z8.u.n(this.f19239a.h()))) {
                i13 = iU;
                f10 = fA;
                break;
            } else {
                i12++;
                i13 = iU;
                f10 = fA;
            }
        }
        this.f19243e = f10;
        this.f19244f = i13;
        this.f19241c = z10;
        this.f19246h = arrayList;
        this.f19242d = f3.b.l(j10);
        List arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i14 = 0; i14 < size2; i14++) {
            x xVar = (x) arrayList.get(i14);
            List listR = xVar.e().r();
            ArrayList arrayList3 = new ArrayList(listR.size());
            int size3 = listR.size();
            for (int i15 = 0; i15 < size3; i15++) {
                q1.g gVar = (q1.g) listR.get(i15);
                arrayList3.add(gVar != null ? xVar.i(gVar) : null);
            }
            z8.u.B(arrayList2, arrayList3);
        }
        if (arrayList2.size() < this.f19239a.i().size()) {
            int size4 = this.f19239a.i().size() - arrayList2.size();
            ArrayList arrayList4 = new ArrayList(size4);
            for (int i16 = 0; i16 < size4; i16++) {
                arrayList4.add(null);
            }
            arrayList2 = z8.u.u0(arrayList2, arrayList4);
        }
        this.f19245g = arrayList2;
    }
}

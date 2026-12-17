package androidx.glance.appwidget.protobuf;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class j implements k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f4768a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4769a;

        static {
            int[] iArr = new int[j1.b.values().length];
            f4769a = iArr;
            try {
                iArr[j1.b.f4781y.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4769a[j1.b.f4780x.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4769a[j1.b.f4778v.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4769a[j1.b.F.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4769a[j1.b.H.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4769a[j1.b.D.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4769a[j1.b.f4779w.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f4769a[j1.b.f4776t.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4769a[j1.b.G.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f4769a[j1.b.I.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f4769a[j1.b.f4777u.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f4769a[j1.b.f4782z.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    private j(i iVar) {
        i iVar2 = (i) u.b(iVar, "output");
        this.f4768a = iVar2;
        iVar2.f4760a = this;
    }

    public static j P(i iVar) {
        j jVar = iVar.f4760a;
        return jVar != null ? jVar : new j(iVar);
    }

    private void Q(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f4768a.X(i10, ((Boolean) list.get(i11)).booleanValue());
                i11++;
            }
            return;
        }
        this.f4768a.C0(i10, 2);
        int iD = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iD += i.d(((Boolean) list.get(i12)).booleanValue());
        }
        this.f4768a.E0(iD);
        while (i11 < list.size()) {
            this.f4768a.Y(((Boolean) list.get(i11)).booleanValue());
            i11++;
        }
    }

    private void R(int i10, c0.a aVar, Map map) {
        int[] iArr = a.f4769a;
        throw null;
    }

    private void S(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f4768a.a0(i10, ((Double) list.get(i11)).doubleValue());
                i11++;
            }
            return;
        }
        this.f4768a.C0(i10, 2);
        int iH = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iH += i.h(((Double) list.get(i12)).doubleValue());
        }
        this.f4768a.E0(iH);
        while (i11 < list.size()) {
            this.f4768a.b0(((Double) list.get(i11)).doubleValue());
            i11++;
        }
    }

    private void T(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f4768a.c0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f4768a.C0(i10, 2);
        int iJ = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iJ += i.j(((Integer) list.get(i12)).intValue());
        }
        this.f4768a.E0(iJ);
        while (i11 < list.size()) {
            this.f4768a.d0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    private void U(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f4768a.e0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f4768a.C0(i10, 2);
        int iL = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iL += i.l(((Integer) list.get(i12)).intValue());
        }
        this.f4768a.E0(iL);
        while (i11 < list.size()) {
            this.f4768a.f0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    private void V(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f4768a.g0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f4768a.C0(i10, 2);
        int iN = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iN += i.n(((Long) list.get(i12)).longValue());
        }
        this.f4768a.E0(iN);
        while (i11 < list.size()) {
            this.f4768a.h0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    private void W(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f4768a.i0(i10, ((Float) list.get(i11)).floatValue());
                i11++;
            }
            return;
        }
        this.f4768a.C0(i10, 2);
        int iP = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iP += i.p(((Float) list.get(i12)).floatValue());
        }
        this.f4768a.E0(iP);
        while (i11 < list.size()) {
            this.f4768a.j0(((Float) list.get(i11)).floatValue());
            i11++;
        }
    }

    private void X(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f4768a.m0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f4768a.C0(i10, 2);
        int iT = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iT += i.t(((Integer) list.get(i12)).intValue());
        }
        this.f4768a.E0(iT);
        while (i11 < list.size()) {
            this.f4768a.n0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    private void Y(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f4768a.o0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f4768a.C0(i10, 2);
        int iV = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iV += i.v(((Long) list.get(i12)).longValue());
        }
        this.f4768a.E0(iV);
        while (i11 < list.size()) {
            this.f4768a.p0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    private void Z(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f4768a.t0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f4768a.C0(i10, 2);
        int iC = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iC += i.C(((Integer) list.get(i12)).intValue());
        }
        this.f4768a.E0(iC);
        while (i11 < list.size()) {
            this.f4768a.u0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    private void a0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f4768a.v0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f4768a.C0(i10, 2);
        int iE = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iE += i.E(((Long) list.get(i12)).longValue());
        }
        this.f4768a.E0(iE);
        while (i11 < list.size()) {
            this.f4768a.w0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    private void c0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f4768a.z0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f4768a.C0(i10, 2);
        int I = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            I += i.I(((Long) list.get(i12)).longValue());
        }
        this.f4768a.E0(I);
        while (i11 < list.size()) {
            this.f4768a.A0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    private void e0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f4768a.F0(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        this.f4768a.C0(i10, 2);
        int iP = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iP += i.P(((Long) list.get(i12)).longValue());
        }
        this.f4768a.E0(iP);
        while (i11 < list.size()) {
            this.f4768a.G0(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void A(int i10, float f10) {
        this.f4768a.i0(i10, f10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void B(int i10) {
        this.f4768a.C0(i10, 4);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void C(int i10, List list, boolean z10) {
        b0(i10, list, z10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void D(int i10, int i11) {
        this.f4768a.c0(i10, i11);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void E(int i10, List list, boolean z10) {
        Y(i10, list, z10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void F(int i10, List list, boolean z10) {
        T(i10, list, z10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void G(int i10, List list, boolean z10) {
        S(i10, list, z10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void H(int i10, int i11) {
        this.f4768a.x0(i10, i11);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void I(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f4768a.Z(i10, (f) list.get(i11));
        }
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void J(int i10, Object obj, y0 y0Var) {
        this.f4768a.q0(i10, (j0) obj, y0Var);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void K(int i10, Object obj, y0 y0Var) {
        this.f4768a.k0(i10, (j0) obj, y0Var);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void L(int i10, f fVar) {
        this.f4768a.Z(i10, fVar);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void M(int i10, List list, y0 y0Var) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            K(i10, list.get(i11), y0Var);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void N(int i10, c0.a aVar, Map map) {
        if (this.f4768a.U()) {
            R(i10, aVar, map);
            return;
        }
        for (Object entryObject : map.entrySet()) {
            Map.Entry entry = (Map.Entry) entryObject;
            this.f4768a.C0(i10, 2);
            this.f4768a.E0(c0.a(aVar, entry.getKey(), entry.getValue()));
            c0.b(this.f4768a, aVar, entry.getKey(), entry.getValue());
        }
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void O(int i10, List list, y0 y0Var) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            J(i10, list.get(i11), y0Var);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void a(int i10, List list, boolean z10) {
        W(i10, list, z10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void b(int i10, int i11) {
        this.f4768a.D0(i10, i11);
    }

    public void b0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f4768a.x0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f4768a.C0(i10, 2);
        int iG = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iG += i.G(((Integer) list.get(i12)).intValue());
        }
        this.f4768a.E0(iG);
        while (i11 < list.size()) {
            this.f4768a.y0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public final void c(int i10, Object obj) {
        if (obj instanceof f) {
            this.f4768a.s0(i10, (f) obj);
        } else {
            this.f4768a.r0(i10, (j0) obj);
        }
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void d(int i10, int i11) {
        this.f4768a.e0(i10, i11);
    }

    public void d0(int i10, List list, boolean z10) {
        int i11 = 0;
        if (!z10) {
            while (i11 < list.size()) {
                this.f4768a.D0(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        this.f4768a.C0(i10, 2);
        int iN = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            iN += i.N(((Integer) list.get(i12)).intValue());
        }
        this.f4768a.E0(iN);
        while (i11 < list.size()) {
            this.f4768a.E0(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void e(int i10, double d10) {
        this.f4768a.a0(i10, d10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void f(int i10, List list, boolean z10) {
        a0(i10, list, z10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void g(int i10, List list, boolean z10) {
        e0(i10, list, z10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void h(int i10, long j10) {
        this.f4768a.g0(i10, j10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public k1.a i() {
        return k1.a.ASCENDING;
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void j(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f4768a.B0(i10, (String) list.get(i11));
        }
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void k(int i10, String str) {
        this.f4768a.B0(i10, str);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void l(int i10, long j10) {
        this.f4768a.F0(i10, j10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void m(int i10, List list, boolean z10) {
        X(i10, list, z10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void n(int i10, long j10) {
        this.f4768a.o0(i10, j10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void o(int i10, boolean z10) {
        this.f4768a.X(i10, z10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void p(int i10, int i11) {
        this.f4768a.t0(i10, i11);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void q(int i10) {
        this.f4768a.C0(i10, 3);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void r(int i10, int i11) {
        this.f4768a.m0(i10, i11);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void s(int i10, List list, boolean z10) {
        V(i10, list, z10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void t(int i10, List list, boolean z10) {
        Z(i10, list, z10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void u(int i10, long j10) {
        this.f4768a.v0(i10, j10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void v(int i10, List list, boolean z10) {
        U(i10, list, z10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void w(int i10, List list, boolean z10) {
        Q(i10, list, z10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void x(int i10, List list, boolean z10) {
        d0(i10, list, z10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void y(int i10, List list, boolean z10) {
        c0(i10, list, z10);
    }

    @Override // androidx.glance.appwidget.protobuf.k1
    public void z(int i10, long j10) {
        this.f4768a.z0(i10, j10);
    }
}

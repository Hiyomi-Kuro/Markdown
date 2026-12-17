package d2;

import j2.a2;
import j2.__NativeAlias_b2_bf2635;
import j2.__NativeAlias_j1_bf2635;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k1.n.c f9126c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h2.q f9129f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private r f9130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9131h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e2.b f9127d = new e2.b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p.x f9128e = new p.x(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f9132i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f9133j = true;

    public n(k1.n.c cVar) {
        this.f9126c = cVar;
    }

    private final void j() {
        this.f9128e.b();
        this.f9129f = null;
    }

    private final boolean m(r rVar, r rVar2) {
        if (rVar == null || rVar.c().size() != rVar2.c().size()) {
            return true;
        }
        int size = rVar2.c().size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!q1.e.j(((d0) rVar.c().get(i10)).h(), ((d0) rVar2.c().get(i10)).h())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0278  */
    /* JADX WARN: Code duplicated, block: B:107:0x0286  */
    /* JADX WARN: Code duplicated, block: B:98:0x0258  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r5v2, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r5v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v3, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v34 */
    @Override // d2.o
    public boolean a(p.x xVar, h2.q qVar, h hVar, boolean z10) {
        Object obj;
        int iF;
        v.a aVar;
        int i10;
        boolean zA = super.a(xVar, qVar, hVar, z10);
        if (!this.f9126c.I1()) {
            return true;
        }
        var I = this.f9126c;
        int iA = __NativeAlias_j1_bf2635.a(16);
        z0.c cVar = null;
        while (I != null) {
            if (I instanceof a2) {
                this.f9129f = __NativeAlias_b2_bf2635.a((a2) I);
            } else if ((I.D1() & iA) != 0 && (I instanceof j2.n)) {
                k1.n.c cVarF2 = ((j2.n) I).f2();
                int i11 = 0;
                while (cVarF2 != null) {
                    if ((cVarF2.D1() & iA) != 0) {
                        i11++;
                        if (i11 == 1) {
                            I = I;
                            cVar = cVar;
                            cVar = cVar;
                            I = cVarF2;
                        } else {
                            if (cVar == null) {
                                cVar = new z0.c(new k1.n.c[16], 0);
                            }
                            if (I != null) {
                                cVar.b(I);
                                I = null;
                            }
                            cVar.b(cVarF2);
                        }
                    } else {
                        I = I;
                        cVar = cVar;
                    }
                    cVarF2 = cVarF2.z1();
                    I = I;
                    cVar = cVar;
                }
                if (i11 == 1) {
                    I = I;
                    cVar = cVar;
                } else {
                    I = I;
                    cVar = cVar;
                }
            }
            I = j2.l.i(cVar);
        }
        if (this.f9129f == null) {
            return true;
        }
        int i12 = 0;
        for (int iO = xVar.o(); i12 < iO; iO = iO) {
            long jK = xVar.k(i12);
            d0 d0Var = (d0) xVar.p(i12);
            if (this.f9127d.c(jK)) {
                int i13 = i12;
                long jK2 = d0Var.k();
                long jH = d0Var.h();
                if ((((jK2 & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0 && (((jH & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                    ArrayList arrayList = new ArrayList(d0Var.e().size());
                    List listE = d0Var.e();
                    int size = listE.size();
                    int i14 = 0;
                    while (i14 < size) {
                        e eVar = (e) listE.get(i14);
                        int i15 = size;
                        int i16 = i14;
                        long jB = eVar.b();
                        if ((((jB & 9223372034707292159L) + 36028792732385279L) & (-9223372034707292160L)) == 0) {
                            long jC = eVar.c();
                            h2.q qVar2 = this.f9129f;
                            m9.t.b(qVar2);
                            arrayList.add(new e(jC, qVar2.K(qVar, jB), eVar.a(), null));
                        }
                        i14 = i16 + 1;
                        size = i15;
                        i13 = i13;
                    }
                    i10 = i13;
                    p.x xVar2 = this.f9128e;
                    h2.q qVar3 = this.f9129f;
                    m9.t.b(qVar3);
                    long jK3 = qVar3.K(qVar, jK2);
                    h2.q qVar4 = this.f9129f;
                    m9.t.b(qVar4);
                    xVar2.l(jK, d0.c(d0Var, 0L, 0L, qVar4.K(qVar, jH), false, 0L, jK3, false, 0, arrayList, 0L, 731, null));
                } else {
                    i10 = i13;
                }
            } else {
                i10 = i12;
            }
            i12 = i10 + 1;
            zA = zA;
        }
        boolean z11 = zA;
        if (this.f9128e.j()) {
            this.f9127d.b();
            g().k();
            return true;
        }
        int iE = this.f9127d.e();
        while (true) {
            iE--;
            if (-1 >= iE) {
                break;
            }
            if (!xVar.d(this.f9127d.d(iE))) {
                this.f9127d.h(iE);
            }
        }
        ArrayList arrayList2 = new ArrayList(this.f9128e.o());
        int iO2 = this.f9128e.o();
        for (int i17 = 0; i17 < iO2; i17++) {
            arrayList2.add(this.f9128e.p(i17));
        }
        r rVar = new r(arrayList2, hVar);
        List listC = rVar.c();
        int size2 = listC.size();
        int i18 = 0;
        while (true) {
            if (i18 >= size2) {
                obj = null;
                break;
            }
            Object obj2 = listC.get(i18);
            if (hVar.a(((d0) obj2).f())) {
                obj = obj2;
                break;
            }
            i18++;
        }
        d0 d0Var2 = (d0) obj;
        if (d0Var2 != null) {
            if (!z10) {
                this.f9132i = false;
            } else if (!this.f9132i && (d0Var2.i() || d0Var2.l())) {
                h2.q qVar5 = this.f9129f;
                m9.t.b(qVar5);
                this.f9132i = !s.e(d0Var2, qVar5.a());
            }
            if (this.f9132i != this.f9131h) {
                int iF2 = rVar.f();
                v.a aVar2 = v.f9169a;
                if (v.i(iF2, aVar2.c()) || v.i(rVar.f(), aVar2.a()) || v.i(rVar.f(), aVar2.b())) {
                    rVar.g(this.f9132i ? aVar2.a() : aVar2.b());
                } else {
                    iF = rVar.f();
                    aVar = v.f9169a;
                    if (!v.i(iF, aVar.a()) && this.f9131h && !this.f9133j) {
                        rVar.g(aVar.c());
                    } else if (v.i(rVar.f(), aVar.b()) && this.f9132i && d0Var2.i()) {
                        rVar.g(aVar.c());
                    }
                }
            } else {
                iF = rVar.f();
                aVar = v.f9169a;
                if (!v.i(iF, aVar.a())) {
                    if (v.i(rVar.f(), aVar.b())) {
                        rVar.g(aVar.c());
                    }
                } else if (v.i(rVar.f(), aVar.b())) {
                    rVar.g(aVar.c());
                }
            }
        }
        boolean z12 = z11 || !v.i(rVar.f(), v.f9169a.c()) || m(this.f9130g, rVar);
        this.f9130g = rVar;
        return z12;
    }

    @Override // d2.o
    public void b(h hVar) {
        super.b(hVar);
        r rVar = this.f9130g;
        if (rVar == null) {
            return;
        }
        this.f9131h = this.f9132i;
        List listC = rVar.c();
        int size = listC.size();
        for (int i10 = 0; i10 < size; i10++) {
            d0 d0Var = (d0) listC.get(i10);
            boolean zI = d0Var.i();
            boolean zA = hVar.a(d0Var.f());
            boolean z10 = this.f9132i;
            if ((!zI && !zA) || (!zI && !z10)) {
                this.f9127d.g(d0Var.f());
            }
        }
        this.f9132i = false;
        this.f9133j = v.i(rVar.f(), v.f9169a.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r0v3, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // d2.o
    public void d() {
        z0.c cVarG = g();
        Object[] objArr = cVarG.f24249p;
        int iN = cVarG.n();
        for (int i10 = 0; i10 < iN; i10++) {
            ((n) objArr[i10]).d();
        }
        var I = this.f9126c;
        int iA = __NativeAlias_j1_bf2635.a(16);
        z0.c cVar = null;
        while (I != null) {
            if (I instanceof a2) {
                ((a2) I).s0();
            } else if ((I.D1() & iA) != 0 && (I instanceof j2.n)) {
                k1.n.c cVarF2 = ((j2.n) I).f2();
                int i11 = 0;
                I = I;
                cVar = cVar;
                while (cVarF2 != null) {
                    if ((cVarF2.D1() & iA) != 0) {
                        i11++;
                        if (i11 == 1) {
                            cVar = cVar;
                            I = cVarF2;
                        } else {
                            if (cVar == null) {
                                cVar = new z0.c(new k1.n.c[16], 0);
                            }
                            if (I != null) {
                                cVar.b(I);
                                I = null;
                            }
                            cVar.b(cVarF2);
                        }
                    }
                    cVarF2 = cVarF2.z1();
                    I = I;
                    cVar = cVar;
                }
                if (i11 == 1) {
                }
            }
            I = j2.l.i(cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r4v0, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v1, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // d2.o
    public boolean e(h hVar) {
        boolean z10 = false;
        z10 = false;
        if (!this.f9128e.j() && this.f9126c.I1()) {
            r rVar = this.f9130g;
            m9.t.b(rVar);
            h2.q qVar = this.f9129f;
            m9.t.b(qVar);
            long jA = qVar.a();
            var I = this.f9126c;
            int iA = __NativeAlias_j1_bf2635.a(16);
            z0.c cVar = null;
            while (I != null) {
                if (I instanceof a2) {
                    ((a2) I).l0(rVar, t.Final, jA);
                } else if ((I.D1() & iA) != 0 && (I instanceof j2.n)) {
                    k1.n.c cVarF2 = ((j2.n) I).f2();
                    int i10 = 0;
                    while (cVarF2 != null) {
                        if ((cVarF2.D1() & iA) != 0) {
                            i10++;
                            if (i10 == 1) {
                                I = I;
                                cVar = cVar;
                                cVar = cVar;
                                I = cVarF2;
                            } else {
                                if (cVar == null) {
                                    cVar = new z0.c(new k1.n.c[16], 0);
                                }
                                if (I != null) {
                                    cVar.b(I);
                                    I = null;
                                }
                                cVar.b(cVarF2);
                            }
                        } else {
                            I = I;
                            cVar = cVar;
                        }
                        cVarF2 = cVarF2.z1();
                        I = I;
                        cVar = cVar;
                    }
                    if (i10 == 1) {
                        I = I;
                        cVar = cVar;
                    } else {
                        I = I;
                        cVar = cVar;
                    }
                }
                I = j2.l.i(cVar);
            }
            if (this.f9126c.I1()) {
                z0.c cVarG = g();
                Object[] objArr = cVarG.f24249p;
                int iN = cVarG.n();
                for (int i11 = 0; i11 < iN; i11++) {
                    ((n) objArr[i11]).e(hVar);
                }
            }
            z10 = true;
        }
        b(hVar);
        j();
        return z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v3, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r14v4, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r14v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r2v1, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r2v10, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [k1.n$c] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [z0.c] */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // d2.o
    public boolean f(p.x xVar, h2.q qVar, h hVar, boolean z10) {
        if (this.f9128e.j() || !this.f9126c.I1()) {
            return false;
        }
        r rVar = this.f9130g;
        m9.t.b(rVar);
        h2.q qVar2 = this.f9129f;
        m9.t.b(qVar2);
        long jA = qVar2.a();
        var I = this.f9126c;
        int iA = __NativeAlias_j1_bf2635.a(16);
        z0.c cVar = null;
        while (I != null) {
            if (I instanceof a2) {
                ((a2) I).l0(rVar, t.Initial, jA);
            } else if ((I.D1() & iA) != 0 && (I instanceof j2.n)) {
                k1.n.c cVarF2 = ((j2.n) I).f2();
                int i10 = 0;
                while (cVarF2 != null) {
                    if ((cVarF2.D1() & iA) != 0) {
                        i10++;
                        if (i10 == 1) {
                            I = I;
                            cVar = cVar;
                            cVar = cVar;
                            I = cVarF2;
                        } else {
                            if (cVar == null) {
                                cVar = new z0.c(new k1.n.c[16], 0);
                            }
                            if (I != null) {
                                cVar.b(I);
                                I = null;
                            }
                            cVar.b(cVarF2);
                        }
                    } else {
                        I = I;
                        cVar = cVar;
                    }
                    cVarF2 = cVarF2.z1();
                    I = I;
                    cVar = cVar;
                }
                if (i10 == 1) {
                    I = I;
                    cVar = cVar;
                } else {
                    I = I;
                    cVar = cVar;
                }
            }
            I = j2.l.i(cVar);
        }
        if (this.f9126c.I1()) {
            z0.c cVarG = g();
            Object[] objArr = cVarG.f24249p;
            int iN = cVarG.n();
            for (int i11 = 0; i11 < iN; i11++) {
                n nVar = (n) objArr[i11];
                p.x xVar2 = this.f9128e;
                h2.q qVar3 = this.f9129f;
                m9.t.b(qVar3);
                nVar.f(xVar2, qVar3, hVar, z10);
            }
        }
        if (this.f9126c.I1()) {
            var I2 = this.f9126c;
            int iA2 = __NativeAlias_j1_bf2635.a(16);
            z0.c cVar2 = null;
            while (I2 != null) {
                if (I2 instanceof a2) {
                    ((a2) I2).l0(rVar, t.Main, jA);
                } else if ((I2.D1() & iA2) != 0 && (I2 instanceof j2.n)) {
                    k1.n.c cVarF3 = ((j2.n) I2).f2();
                    int i12 = 0;
                    while (cVarF3 != null) {
                        if ((cVarF3.D1() & iA2) != 0) {
                            i12++;
                            if (i12 == 1) {
                                cVar2 = cVar2;
                                I2 = I2;
                                cVar2 = cVar2;
                                I2 = cVarF3;
                            } else {
                                if (cVar2 == null) {
                                    cVar2 = new z0.c(new k1.n.c[16], 0);
                                }
                                if (I2 != null) {
                                    cVar2.b(I2);
                                    I2 = null;
                                }
                                cVar2.b(cVarF3);
                            }
                        } else {
                            cVar2 = cVar2;
                            I2 = I2;
                        }
                        cVarF3 = cVarF3.z1();
                        cVar2 = cVar2;
                        I2 = I2;
                    }
                    if (i12 == 1) {
                        cVar2 = cVar2;
                        I2 = I2;
                    } else {
                        cVar2 = cVar2;
                        I2 = I2;
                    }
                }
                I2 = j2.l.i(cVar2);
            }
        }
        return true;
    }

    @Override // d2.o
    public void h(long j10, p.l0 l0Var) {
        if (this.f9127d.c(j10) && !l0Var.a(this)) {
            this.f9127d.g(j10);
            this.f9128e.m(j10);
        }
        z0.c cVarG = g();
        Object[] objArr = cVarG.f24249p;
        int iN = cVarG.n();
        for (int i10 = 0; i10 < iN; i10++) {
            ((n) objArr[i10]).h(j10, l0Var);
        }
    }

    public final k1.n.c k() {
        return this.f9126c;
    }

    public final e2.b l() {
        return this.f9127d;
    }

    public final void n() {
        this.f9132i = true;
    }

    public String toString() {
        return "Node(modifierNode=" + this.f9126c + ", children=" + g() + ", pointerIds=" + this.f9127d + ')';
    }
}

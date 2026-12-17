package l3;

import migration.probe.alias.__NativeAliasL3B;
import java.util.Spliterator;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class f extends m {
    private int O0;
    int S0;
    int T0;
    int U0;
    int V0;
    m3.b M0 = new m3.b(this);
    public m3.e N0 = new m3.e(this);
    protected m3.b.InterfaceC0265b P0 = null;
    private boolean Q0 = false;
    protected i3.d R0 = new i3.d();
    public int W0 = 0;
    public int X0 = 0;
    c[] Y0 = new c[4];
    c[] Z0 = new c[4];

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public boolean f13733a1 = false;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public boolean f13734b1 = false;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public boolean f13735c1 = false;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public int f13736d1 = 0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public int f13737e1 = 0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private int f13738f1 = 257;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public boolean f13739g1 = false;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private boolean f13740h1 = false;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private boolean f13741i1 = false;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    int f13742j1 = 0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private WeakReference f13743k1 = null;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private WeakReference f13744l1 = null;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private WeakReference f13745m1 = null;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private WeakReference f13746n1 = null;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    HashSet f13747o1 = new HashSet();

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public m3.b.a f13748p1 = new m3.b.a();

    private void A1(d dVar, i3.i iVar) {
        this.R0.h(iVar, this.R0.q(dVar), 0, 5);
    }

    private void B1(d dVar, i3.i iVar) {
        this.R0.h(this.R0.q(dVar), iVar, 0, 5);
    }

    private void C1(e eVar) {
        int i10 = this.X0 + 1;
        c[] cVarArr = this.Y0;
        if (i10 >= cVarArr.length) {
            this.Y0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.Y0[this.X0] = new c(eVar, 1, P1());
        this.X0++;
    }

    public static boolean S1(int i10, e eVar, m3.b.InterfaceC0265b interfaceC0265b, m3.b.a aVar, int i11) {
        int i12;
        int i13;
        if (interfaceC0265b == null) {
            return false;
        }
        if (eVar.V() == 8 || (eVar instanceof h) || (((Object) eVar) instanceof l3.a)) {
            aVar.f14278e = 0;
            aVar.f14279f = 0;
            return false;
        }
        aVar.f14274a = eVar.A();
        aVar.f14275b = eVar.T();
        aVar.f14276c = eVar.W();
        aVar.f14277d = eVar.x();
        aVar.f14282i = false;
        aVar.f14283j = i11;
        e.b bVar = aVar.f14274a;
        e.b bVar2 = e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar == bVar2;
        boolean z11 = aVar.f14275b == bVar2;
        boolean z12 = z10 && eVar.f13681d0 > 0.0f;
        boolean z13 = z11 && eVar.f13681d0 > 0.0f;
        if (z10 && eVar.a0(0) && eVar.f13718w == 0 && !z12) {
            aVar.f14274a = e.b.WRAP_CONTENT;
            if (z11 && eVar.f13720x == 0) {
                aVar.f14274a = e.b.FIXED;
            }
            z10 = false;
        }
        if (z11 && eVar.a0(1) && eVar.f13720x == 0 && !z13) {
            aVar.f14275b = e.b.WRAP_CONTENT;
            if (z10 && eVar.f13718w == 0) {
                aVar.f14275b = e.b.FIXED;
            }
            z11 = false;
        }
        if (eVar.n0()) {
            aVar.f14274a = e.b.FIXED;
            z10 = false;
        }
        if (eVar.o0()) {
            aVar.f14275b = e.b.FIXED;
            z11 = false;
        }
        if (z12) {
            if (eVar.f13722y[0] == 4) {
                aVar.f14274a = e.b.FIXED;
            } else if (!z11) {
                e.b bVar3 = aVar.f14275b;
                e.b bVar4 = e.b.FIXED;
                if (bVar3 == bVar4) {
                    i13 = aVar.f14277d;
                } else {
                    aVar.f14274a = e.b.WRAP_CONTENT;
                    interfaceC0265b.b(eVar, aVar);
                    i13 = aVar.f14279f;
                }
                aVar.f14274a = bVar4;
                aVar.f14276c = (int) (eVar.v() * i13);
            }
        }
        if (z13) {
            if (eVar.f13722y[1] == 4) {
                aVar.f14275b = e.b.FIXED;
            } else if (!z10) {
                e.b bVar5 = aVar.f14274a;
                e.b bVar6 = e.b.FIXED;
                if (bVar5 == bVar6) {
                    i12 = aVar.f14276c;
                } else {
                    aVar.f14275b = e.b.WRAP_CONTENT;
                    interfaceC0265b.b(eVar, aVar);
                    i12 = aVar.f14278e;
                }
                aVar.f14275b = bVar6;
                if (eVar.w() == -1) {
                    aVar.f14277d = (int) (i12 / eVar.v());
                } else {
                    aVar.f14277d = (int) (eVar.v() * i12);
                }
            }
        }
        interfaceC0265b.b(eVar, aVar);
        eVar.k1(aVar.f14278e);
        eVar.L0(aVar.f14279f);
        eVar.K0(aVar.f14281h);
        eVar.A0(aVar.f14280g);
        aVar.f14283j = m3.b.a.f14271k;
        return aVar.f14282i;
    }

    private void U1() {
        this.W0 = 0;
        this.X0 = 0;
    }

    private void x1(e eVar) {
        int i10 = this.W0 + 1;
        c[] cVarArr = this.Z0;
        if (i10 >= cVarArr.length) {
            this.Z0 = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        this.Z0[this.W0] = new c(eVar, 0, P1());
        this.W0++;
    }

    void D1(d dVar) {
        WeakReference weakReference = this.f13745m1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > ((d) this.f13745m1.get()).e()) {
            this.f13745m1 = new WeakReference(dVar);
        }
    }

    void E1(d dVar) {
        WeakReference weakReference = this.f13743k1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > ((d) this.f13743k1.get()).e()) {
            this.f13743k1 = new WeakReference(dVar);
        }
    }

    public boolean F1(boolean z10) {
        return this.N0.f(z10);
    }

    public boolean G1(boolean z10) {
        return this.N0.g(z10);
    }

    public boolean H1(boolean z10, int i10) {
        return this.N0.h(z10, i10);
    }

    public m3.b.InterfaceC0265b I1() {
        return this.P0;
    }

    public int J1() {
        return this.f13738f1;
    }

    public i3.d K1() {
        return this.R0;
    }

    public boolean L1() {
        return false;
    }

    public void M1() {
        this.N0.j();
    }

    public void N1() {
        this.N0.k();
    }

    @Override // l3.e
    public void O(StringBuilder sb2) {
        sb2.append(this.f13702o + ":{\n");
        sb2.append("  actualWidth:" + this.f13677b0);
        sb2.append("\n");
        sb2.append("  actualHeight:" + this.f13679c0);
        sb2.append("\n");
        Iterator it = r1().iterator();
        while (it.hasNext()) {
            ((e) it.next()).O(sb2);
            sb2.append(",\n");
        }
        sb2.append("}");
    }

    public boolean O1() {
        return this.f13741i1;
    }

    public boolean P1() {
        return this.Q0;
    }

    public boolean Q1() {
        return this.f13740h1;
    }

    public long R1(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.S0 = i17;
        this.T0 = i18;
        return this.M0.d(this, i10, i17, i18, i11, i12, i13, i14, i15, i16);
    }

    public boolean T1(int i10) {
        return (this.f13738f1 & i10) == i10;
    }

    public void V1(m3.b.InterfaceC0265b interfaceC0265b) {
        this.P0 = interfaceC0265b;
        this.N0.n(interfaceC0265b);
    }

    public void W1(int i10) {
        this.f13738f1 = i10;
        i3.d.f11844r = T1(ConstantsKt.MINIMUM_BLOCK_SIZE);
    }

    public void X1(int i10) {
        this.O0 = i10;
    }

    public void Y1(boolean z10) {
        this.Q0 = z10;
    }

    public boolean Z1(i3.d dVar, boolean[] zArr) {
        zArr[2] = false;
        boolean zT1 = T1(64);
        q1(dVar, zT1);
        int size = this.L0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = (e) this.L0.get(i10);
            eVar.q1(dVar, zT1);
            if (eVar.c0()) {
                z10 = true;
            }
        }
        return z10;
    }

    public void a2() {
        this.M0.e(this);
    }

    @Override // l3.e
    public void p1(boolean z10, boolean z11) {
        super.p1(z10, z11);
        int size = this.L0.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((e) this.L0.get(i10)).p1(z10, z11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0210  */
    /* JADX WARN: Code duplicated, block: B:122:0x0219  */
    /* JADX WARN: Code duplicated, block: B:124:0x0221 A[LOOP:5: B:123:0x021f->B:124:0x0221, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:128:0x0236 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:143:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:149:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:151:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:153:0x02e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:157:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:160:0x0303 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:164:0x031c A[PHI: r13 r19
  0x031c: PHI (r13v9 boolean) = (r13v8 boolean), (r13v11 boolean), (r13v11 boolean), (r13v11 boolean) binds: [B:150:0x02da, B:159:0x0301, B:160:0x0303, B:162:0x0309] A[DONT_GENERATE, DONT_INLINE]
  0x031c: PHI (r19v4 boolean) = (r19v3 boolean), (r19v6 boolean), (r19v6 boolean), (r19v6 boolean) binds: [B:150:0x02da, B:159:0x0301, B:160:0x0303, B:162:0x0309] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:166:0x0320  */
    /* JADX WARN: Code duplicated, block: B:167:0x0322  */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // l3.m
    public void s1() {
        int i10;
        int i11;
        boolean z10;
        char c10;
        char c11 = 2;
        char c12 = 1;
        boolean zZ1;
        boolean z11;
        int iMax;
        int iMax2;
        int i13;
        e.b bVar;
        e.b bVar2;
        Object r10;
        e.b bVar3;
        this.f13685f0 = 0;
        this.f13687g0 = 0;
        this.f13740h1 = false;
        this.f13741i1 = false;
        int size = this.L0.size();
        int iMax3 = Math.max(0, W());
        int iMax4 = Math.max(0, x());
        e.b[] bVarArr = this.Z;
        e.b bVar4 = bVarArr[1];
        e.b bVar5 = bVarArr[0];
        if (this.O0 == 0 && k.b(this.f13738f1, 1)) {
            m3.h.h(this, I1());
            for (int i14 = 0; i14 < size; i14++) {
                e eVar = (e) this.L0.get(i14);
                if (eVar.m0() && !(eVar instanceof h) && !(((Object) eVar) instanceof l3.a) && !(eVar instanceof l) && !eVar.l0()) {
                    e.b bVarU = eVar.u(0);
                    e.b bVarU2 = eVar.u(1);
                    e.b bVar6 = e.b.MATCH_CONSTRAINT;
                    if (bVarU != bVar6 || eVar.f13718w == 1 || bVarU2 != bVar6 || eVar.f13720x == 1) {
                        S1(0, eVar, this.P0, new m3.b.a(), m3.b.a.f14271k);
                    }
                }
            }
        }
        if (size <= 2 || !((bVar5 == (bVar3 = e.b.WRAP_CONTENT) || bVar4 == bVar3) && k.b(this.f13738f1, Spliterator.IMMUTABLE) && m3.i.c(this, I1()))) {
            i10 = iMax4;
            i11 = iMax3;
            z10 = false;
        } else {
            if (bVar5 == bVar3) {
                if (iMax3 >= W() || iMax3 <= 0) {
                    iMax3 = W();
                } else {
                    k1(iMax3);
                    this.f13740h1 = true;
                }
            }
            if (bVar4 == bVar3) {
                if (iMax4 >= x() || iMax4 <= 0) {
                    iMax4 = x();
                } else {
                    L0(iMax4);
                    this.f13741i1 = true;
                }
            }
            i10 = iMax4;
            i11 = iMax3;
            z10 = true;
        }
        boolean z12 = T1(64) || T1(Uuid.SIZE_BITS);
        i3.d dVar = this.R0;
        dVar.f11859h = false;
        dVar.f11860i = false;
        if (this.f13738f1 != 0 && z12) {
            dVar.f11860i = true;
        }
        ArrayList arrayList = this.L0;
        e.b bVarA = A();
        e.b bVar7 = e.b.WRAP_CONTENT;
        boolean z13 = bVarA == bVar7 || T() == bVar7;
        U1();
        for (int i15 = 0; i15 < size; i15++) {
            e eVar2 = (e) this.L0.get(i15);
            if (eVar2 instanceof m) {
                ((m) eVar2).s1();
            }
        }
        boolean zT1 = T1(64);
        boolean z14 = z10;
        int i16 = 0;
        boolean zW1 = true;
        while (zW1) {
            int i17 = i16 + 1;
            try {
                this.R0.D();
                U1();
                m(this.R0);
                for (int i18 = 0; i18 < size; i18++) {
                    c10 = 0;
                    try {
                        c11 = 2;
                        try {
                            ((e) this.L0.get(i18)).m(this.R0);
                        } catch (Exception e10) {
                                                        c12 = 1;
                            e10.printStackTrace();
                            System.out.println("EXCEPTION : " + e10);
                            if (zW1) {
                                zZ1 = Z1(this.R0, k.f13793a);
                            } else {
                                q1(this.R0, zT1);
                                for (int i12 = 0; i12 < size; i12++) {
                                    ((e) this.L0.get(i12)).q1(this.R0, zT1);
                                }
                                zZ1 = false;
                            }
                            if (z13) {
                                z11 = zZ1;
                            } else {
                                z11 = zZ1;
                            }
                            iMax = Math.max(this.f13699m0, W());
                            if (iMax > W()) {
                                k1(iMax);
                                this.Z[c10] = e.b.FIXED;
                                z14 = true;
                                z11 = true;
                            }
                            iMax2 = Math.max(this.f13701n0, x());
                            if (iMax2 > x()) {
                                L0(iMax2);
                                this.Z[c12] = e.b.FIXED;
                                z14 = true;
                                z11 = true;
                            }
                            if (z14) {
                                i13 = 8;
                            } else {
                                bVar = this.Z[c10];
                                bVar2 = e.b.WRAP_CONTENT;
                                if (bVar == bVar2) {
                                    r10 = 1;
                                } else {
                                    r10 = 1;
                                }
                                if (this.Z[1] == bVar2) {
                                    i13 = 8;
                                } else {
                                    i13 = 8;
                                }
                            }
                            if (i17 > i13) {
                                zW1 = false;
                            } else {
                                zW1 = z11;
                            }
                            i16 = i17;
                        }
                    } catch (Exception e11) {
                                                c11 = 2;
                        c12 = 1;
                        e11.printStackTrace();
                        System.out.println("EXCEPTION : " + e11);
                        if (zW1) {
                            zZ1 = Z1(this.R0, k.f13793a);
                        } else {
                            q1(this.R0, zT1);
                            for (int i12 = 0; i12 < size; i12++) {
                                ((e) this.L0.get(i12)).q1(this.R0, zT1);
                            }
                            zZ1 = false;
                        }
                        if (z13) {
                            z11 = zZ1;
                        } else {
                            z11 = zZ1;
                        }
                        iMax = Math.max(this.f13699m0, W());
                        if (iMax > W()) {
                            k1(iMax);
                            this.Z[c10] = e.b.FIXED;
                            z14 = true;
                            z11 = true;
                        }
                        iMax2 = Math.max(this.f13701n0, x());
                        if (iMax2 > x()) {
                            L0(iMax2);
                            this.Z[c12] = e.b.FIXED;
                            z14 = true;
                            z11 = true;
                        }
                        if (z14) {
                            bVar = this.Z[c10];
                            bVar2 = e.b.WRAP_CONTENT;
                            if (bVar == bVar2) {
                                r10 = 1;
                            } else {
                                r10 = 1;
                            }
                            if (this.Z[1] == bVar2) {
                                i13 = 8;
                            } else {
                                i13 = 8;
                            }
                        } else {
                            i13 = 8;
                        }
                        if (i17 > i13) {
                            zW1 = false;
                        } else {
                            zW1 = z11;
                        }
                        i16 = i17;
                    }
                }
                c10 = 0;
                c11 = 2;
                zW1 = w1(this.R0);
                WeakReference weakReference = this.f13743k1;
                if (weakReference == null || weakReference.get() == null) {
                    c12 = 1;
                } else {
                    c12 = 1;
                    try {
                        B1((d) this.f13743k1.get(), this.R0.q(this.P));
                        this.f13743k1 = null;
                    } catch (Exception e12) {
                                                e12.printStackTrace();
                        System.out.println("EXCEPTION : " + e12);
                    }
                }
                WeakReference weakReference2 = this.f13745m1;
                if (weakReference2 != null && weakReference2.get() != null) {
                    A1((d) this.f13745m1.get(), this.R0.q(this.R));
                    this.f13745m1 = null;
                }
                WeakReference weakReference3 = this.f13744l1;
                if (weakReference3 != null && weakReference3.get() != null) {
                    B1((d) this.f13744l1.get(), this.R0.q(this.O));
                    this.f13744l1 = null;
                }
                WeakReference weakReference4 = this.f13746n1;
                if (weakReference4 != null && weakReference4.get() != null) {
                    A1((d) this.f13746n1.get(), this.R0.q(this.Q));
                    this.f13746n1 = null;
                }
                if (zW1) {
                    this.R0.z();
                }
            } catch (Exception e13) {
                c10 = 0;
            }
            if (zW1) {
                zZ1 = Z1(this.R0, k.f13793a);
            } else {
                q1(this.R0, zT1);
                for (int i12 = 0; i12 < size; i12++) {
                    ((e) this.L0.get(i12)).q1(this.R0, zT1);
                }
                zZ1 = false;
            }
            if (z13 || i17 >= 8 || !k.f13793a[c11]) {
                z11 = zZ1;
            } else {
                int i19 = 0;
                int iMax5 = 0;
                int iMax6 = 0;
                while (i19 < size) {
                    e eVar3 = (e) this.L0.get(i19);
                    iMax5 = Math.max(iMax5, eVar3.f13685f0 + eVar3.W());
                    iMax6 = Math.max(iMax6, eVar3.f13687g0 + eVar3.x());
                    i19++;
                    zZ1 = zZ1;
                }
                z11 = zZ1;
                int iMax7 = Math.max(this.f13699m0, iMax5);
                int iMax8 = Math.max(this.f13701n0, iMax6);
                e.b bVar8 = e.b.WRAP_CONTENT;
                if (bVar5 == bVar8 && W() < iMax7) {
                    k1(iMax7);
                    this.Z[c10] = bVar8;
                    z14 = true;
                    z11 = true;
                }
                if (bVar4 == bVar8 && x() < iMax8) {
                    L0(iMax8);
                    this.Z[c12] = bVar8;
                    z14 = true;
                    z11 = true;
                }
            }
            iMax = Math.max(this.f13699m0, W());
            if (iMax > W()) {
                k1(iMax);
                this.Z[c10] = e.b.FIXED;
                z14 = true;
                z11 = true;
            }
            iMax2 = Math.max(this.f13701n0, x());
            if (iMax2 > x()) {
                L0(iMax2);
                this.Z[c12] = e.b.FIXED;
                z14 = true;
                z11 = true;
            }
            if (z14) {
                bVar = this.Z[c10];
                bVar2 = e.b.WRAP_CONTENT;
                if (bVar == bVar2 || i11 <= 0 || W() <= i11) {
                    r10 = 1;
                } else {
                    r10 = 1;
                    this.f13740h1 = true;
                    this.Z[c10] = e.b.FIXED;
                    k1(i11);
                    z14 = true;
                    z11 = true;
                }
                if (this.Z[1] == bVar2 || i10 <= 0 || x() <= i10) {
                    i13 = 8;
                } else {
                    this.f13741i1 = true;
                    this.Z[1] = e.b.FIXED;
                    L0(i10);
                    i13 = 8;
                    z14 = true;
                    z11 = true;
                }
            } else {
                i13 = 8;
            }
            if (i17 > i13) {
                zW1 = false;
            } else {
                zW1 = z11;
            }
            i16 = i17;
        }
        this.L0 = arrayList;
        if (z14) {
            e.b[] bVarArr2 = this.Z;
            bVarArr2[0] = bVar5;
            bVarArr2[1] = bVar4;
        }
        w0(this.R0.v());
    }

    @Override // l3.m, l3.e
    public void t0() {
        this.R0.D();
        this.S0 = 0;
        this.U0 = 0;
        this.T0 = 0;
        this.V0 = 0;
        this.f13739g1 = false;
        super.t0();
    }

    void v1(e eVar, int i10) {
        if (i10 == 0) {
            x1(eVar);
        } else if (i10 == 1) {
            C1(eVar);
        }
    }

    public boolean w1(i3.d dVar) {
        f fVar;
        i3.d dVar2;
        boolean zT1 = T1(64);
        g(dVar, zT1);
        int size = this.L0.size();
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = (e) this.L0.get(i10);
            eVar.S0(0, false);
            eVar.S0(1, false);
            if (((Object) eVar) instanceof l3.a) {
                z10 = true;
            }
        }
        if (z10) {
            for (int i11 = 0; i11 < size; i11++) {
                e eVar2 = (e) this.L0.get(i11);
                if (((Object) eVar2) instanceof l3.a) {
                    ((l3.a) (Object) eVar2).y1();
                }
            }
        }
        this.f13747o1.clear();
        for (int i12 = 0; i12 < size; i12++) {
            e eVar3 = (e) this.L0.get(i12);
            if (eVar3.f()) {
                if (eVar3 instanceof l) {
                    this.f13747o1.add(eVar3);
                } else {
                    eVar3.g(dVar, zT1);
                }
            }
        }
        while (this.f13747o1.size() > 0) {
            int size2 = this.f13747o1.size();
            Iterator it = this.f13747o1.iterator();
            while (it.hasNext()) {
                l lVar = (l) ((e) it.next());
                if (lVar.v1(this.f13747o1)) {
                    lVar.g(dVar, zT1);
                    this.f13747o1.remove(lVar);
                    break;
                }
            }
            if (size2 == this.f13747o1.size()) {
                Iterator it2 = this.f13747o1.iterator();
                while (it2.hasNext()) {
                    ((e) it2.next()).g(dVar, zT1);
                }
                this.f13747o1.clear();
            }
        }
        if (i3.d.f11844r) {
            HashSet<e> hashSet = new HashSet();
            for (int i13 = 0; i13 < size; i13++) {
                e eVar4 = (e) this.L0.get(i13);
                if (!eVar4.f()) {
                    hashSet.add(eVar4);
                }
            }
            fVar = this;
            dVar2 = dVar;
            fVar.e(this, dVar2, hashSet, A() == e.b.WRAP_CONTENT ? 0 : 1, false);
            for (e eVar5 : hashSet) {
                k.a(this, dVar2, eVar5);
                eVar5.g(dVar2, zT1);
            }
        } else {
            fVar = this;
            dVar2 = dVar;
            for (int i14 = 0; i14 < size; i14++) {
                e eVar6 = (e) fVar.L0.get(i14);
                if (eVar6 instanceof f) {
                    e.b[] bVarArr = eVar6.Z;
                    e.b bVar = bVarArr[0];
                    e.b bVar2 = bVarArr[1];
                    e.b bVar3 = e.b.WRAP_CONTENT;
                    if (bVar == bVar3) {
                        eVar6.P0(e.b.FIXED);
                    }
                    if (bVar2 == bVar3) {
                        eVar6.g1(e.b.FIXED);
                    }
                    eVar6.g(dVar2, zT1);
                    if (bVar == bVar3) {
                        eVar6.P0(bVar);
                    }
                    if (bVar2 == bVar3) {
                        eVar6.g1(bVar2);
                    }
                } else {
                    k.a(this, dVar2, eVar6);
                    if (!eVar6.f()) {
                        eVar6.g(dVar2, zT1);
                    }
                }
            }
        }
        if (fVar.W0 > 0) {
            __NativeAliasL3B.bridge(this, dVar2, null, 0);
        }
        if (fVar.X0 > 0) {
            __NativeAliasL3B.bridge(this, dVar2, null, 1);
        }
        return true;
    }

    public void y1(d dVar) {
        WeakReference weakReference = this.f13746n1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > ((d) this.f13746n1.get()).e()) {
            this.f13746n1 = new WeakReference(dVar);
        }
    }

    public void z1(d dVar) {
        WeakReference weakReference = this.f13744l1;
        if (weakReference == null || weakReference.get() == null || dVar.e() > ((d) this.f13744l1.get()).e()) {
            this.f13744l1 = new WeakReference(dVar);
        }
    }
}

package m3;

import java.util.ArrayList;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList f14268a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f14269b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private l3.f f14270c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static int f14271k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static int f14272l = 1;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public static int f14273m = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public l3.e.b f14274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public l3.e.b f14275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f14276c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f14277d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f14278e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f14279f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f14280g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f14281h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f14282i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f14283j;
    }

    /* JADX INFO: renamed from: m3.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface InterfaceC0265b {
        void a();

        void b(l3.e eVar, a aVar);
    }

    public b(l3.f fVar) {
        this.f14270c = fVar;
    }

    private boolean a(InterfaceC0265b interfaceC0265b, l3.e eVar, int i10) {
        this.f14269b.f14274a = eVar.A();
        this.f14269b.f14275b = eVar.T();
        this.f14269b.f14276c = eVar.W();
        this.f14269b.f14277d = eVar.x();
        a aVar = this.f14269b;
        aVar.f14282i = false;
        aVar.f14283j = i10;
        l3.e.b bVar = aVar.f14274a;
        l3.e.b bVar2 = l3.e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar == bVar2;
        boolean z11 = aVar.f14275b == bVar2;
        boolean z12 = z10 && eVar.f13681d0 > 0.0f;
        boolean z13 = z11 && eVar.f13681d0 > 0.0f;
        if (z12 && eVar.f13722y[0] == 4) {
            aVar.f14274a = l3.e.b.FIXED;
        }
        if (z13 && eVar.f13722y[1] == 4) {
            aVar.f14275b = l3.e.b.FIXED;
        }
        interfaceC0265b.b(eVar, aVar);
        eVar.k1(this.f14269b.f14278e);
        eVar.L0(this.f14269b.f14279f);
        eVar.K0(this.f14269b.f14281h);
        eVar.A0(this.f14269b.f14280g);
        a aVar2 = this.f14269b;
        aVar2.f14283j = a.f14271k;
        return aVar2.f14282i;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0097 A[PHI: r10
  0x0097: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0061, B:34:0x0067, B:36:0x006b, B:54:0x0094, B:52:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    private void b(l3.f fVar) {
        l lVar;
        n nVar;
        int size = fVar.L0.size();
        boolean zT1 = fVar.T1(64);
        InterfaceC0265b interfaceC0265bI1 = fVar.I1();
        for (int i10 = 0; i10 < size; i10++) {
            l3.e eVar = (l3.e) fVar.L0.get(i10);
            if (!(eVar instanceof l3.h) && !(eVar instanceof l3.a) && !eVar.l0() && (!zT1 || (lVar = eVar.f13682e) == null || (nVar = eVar.f13684f) == null || !lVar.f14352e.f14304j || !nVar.f14352e.f14304j)) {
                l3.e.b bVarU = eVar.u(0);
                l3.e.b bVarU2 = eVar.u(1);
                l3.e.b bVar = l3.e.b.MATCH_CONSTRAINT;
                boolean z11 = bVarU == bVar && eVar.f13718w != 1 && bVarU2 == bVar && eVar.f13720x != 1;
                boolean z10 = z11;
                if (!z11 && fVar.T1(1) && !(eVar instanceof l3.l)) {
                    if (bVarU == bVar && eVar.f13718w == 0 && bVarU2 != bVar && !eVar.i0()) {
                        z11 = true;
                    }
                    if (bVarU2 == bVar && eVar.f13720x == 0 && bVarU != bVar && !eVar.i0()) {
                        z11 = true;
                    }
                    z10 = (!(bVarU == bVar || bVarU2 == bVar) || eVar.f13681d0 <= 0.0f) ? z11 : true;
                }
                if (!z10) {
                    a(interfaceC0265bI1, eVar, a.f14271k);
                }
            }
        }
        interfaceC0265bI1.a();
    }

    private void c(l3.f fVar, String str, int i10, int i11, int i12) {
        int I = fVar.I();
        int iH = fVar.H();
        fVar.a1(0);
        fVar.Z0(0);
        fVar.k1(i11);
        fVar.L0(i12);
        fVar.a1(I);
        fVar.Z0(iH);
        this.f14270c.X1(i10);
        this.f14270c.s1();
    }

    public long d(l3.f fVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        boolean zH1;
        int i19;
        int i20;
        int i21;
        long j10;
        int i22;
        b bVar = this;
        InterfaceC0265b interfaceC0265bI1 = fVar.I1();
        int size = fVar.L0.size();
        int iW = fVar.W();
        int iX = fVar.x();
        boolean zB = l3.k.b(i10, Uuid.SIZE_BITS);
        boolean z10 = zB || l3.k.b(i10, 64);
        if (z10) {
            for (int i23 = 0; i23 < size; i23++) {
                l3.e eVar = (l3.e) fVar.L0.get(i23);
                l3.e.b bVarA = eVar.A();
                l3.e.b bVar2 = l3.e.b.MATCH_CONSTRAINT;
                boolean z11 = (bVarA == bVar2) && (eVar.T() == bVar2) && eVar.v() > 0.0f;
                if ((eVar.i0() && z11) || ((eVar.k0() && z11) || (eVar instanceof l3.l) || eVar.i0() || eVar.k0())) {
                    z10 = false;
                    break;
                }
            }
        }
        if (z10) {
            boolean z12 = i3.d.f11844r;
        }
        boolean z13 = z10 & ((i13 == 1073741824 && i15 == 1073741824) || zB);
        if (z13) {
            int iMin = Math.min(fVar.G(), i14);
            int iMin2 = Math.min(fVar.F(), i16);
            if (i13 == 1073741824 && fVar.W() != iMin) {
                fVar.k1(iMin);
                fVar.M1();
            }
            if (i15 == 1073741824 && fVar.x() != iMin2) {
                fVar.L0(iMin2);
                fVar.M1();
            }
            if (i13 == 1073741824 && i15 == 1073741824) {
                zH1 = fVar.F1(zB);
                i19 = 2;
            } else {
                boolean zG1 = fVar.G1(zB);
                if (i13 == 1073741824) {
                    zG1 &= fVar.H1(zB, 0);
                    i19 = 1;
                } else {
                    i19 = 0;
                }
                if (i15 == 1073741824) {
                    zH1 = fVar.H1(zB, 1) & zG1;
                    i19++;
                } else {
                    zH1 = zG1;
                }
            }
            if (zH1) {
                fVar.p1(i13 == 1073741824, i15 == 1073741824);
            }
        } else {
            zH1 = false;
            i19 = 0;
        }
        long j11 = 0;
        if (zH1 && i19 == 2) {
            return 0L;
        }
        int iJ1 = fVar.J1();
        if (size > 0) {
            b(fVar);
        }
        e(fVar);
        int size2 = bVar.f14268a.size();
        if (size > 0) {
            bVar.c(fVar, "First pass", 0, iW, iX);
            i20 = iW;
            i21 = iX;
        } else {
            i20 = iW;
            i21 = iX;
        }
        if (size2 > 0) {
            l3.e.b bVarA2 = fVar.A();
            l3.e.b bVar3 = l3.e.b.WRAP_CONTENT;
            boolean z14 = bVarA2 == bVar3;
            boolean z15 = fVar.T() == bVar3;
            int iMax = Math.max(fVar.W(), bVar.f14270c.I());
            int iMax2 = Math.max(fVar.x(), bVar.f14270c.H());
            int i24 = 0;
            boolean zF1 = false;
            while (i24 < size2) {
                long j12 = j11;
                l3.e eVar2 = (l3.e) bVar.f14268a.get(i24);
                if (eVar2 instanceof l3.l) {
                    int iW2 = eVar2.W();
                    int iX2 = eVar2.x();
                    boolean zA = zF1 | bVar.a(interfaceC0265bI1, eVar2, a.f14272l);
                    int iW3 = eVar2.W();
                    int iX3 = eVar2.x();
                    if (iW3 != iW2) {
                        eVar2.k1(iW3);
                        if (z14 && eVar2.M() > iMax) {
                            iMax = Math.max(iMax, eVar2.M() + eVar2.o(l3.d.b.RIGHT).f());
                        }
                        zA = true;
                    }
                    if (iX3 != iX2) {
                        eVar2.L0(iX3);
                        if (z15 && eVar2.r() > iMax2) {
                            iMax2 = Math.max(iMax2, eVar2.r() + eVar2.o(l3.d.b.BOTTOM).f());
                        }
                        zA = true;
                    }
                    zF1 = zA | ((l3.l) eVar2).F1();
                }
                i24++;
                i20 = i20;
                j11 = j12;
                z13 = z13;
            }
            int i25 = i20;
            boolean z16 = z13;
            j10 = j11;
            int i26 = 0;
            while (i26 < 2) {
                int i27 = 0;
                while (i27 < size2) {
                    l3.e eVar3 = (l3.e) bVar.f14268a.get(i27);
                    if (((eVar3 instanceof l3.i) && !(eVar3 instanceof l3.l)) || (eVar3 instanceof l3.h) || eVar3.V() == 8 || ((z16 && eVar3.f13682e.f14352e.f14304j && eVar3.f13684f.f14352e.f14304j) || (eVar3 instanceof l3.l))) {
                        i22 = i26;
                    } else {
                        int iW4 = eVar3.W();
                        int iX4 = eVar3.x();
                        int iP = eVar3.p();
                        int i28 = a.f14272l;
                        if (i26 == 1) {
                            i28 = a.f14273m;
                        }
                        boolean zA2 = zF1 | bVar.a(interfaceC0265bI1, eVar3, i28);
                        int iW5 = eVar3.W();
                        i22 = i26;
                        int iX5 = eVar3.x();
                        if (iW5 != iW4) {
                            eVar3.k1(iW5);
                            if (z14 && eVar3.M() > iMax) {
                                iMax = Math.max(iMax, eVar3.M() + eVar3.o(l3.d.b.RIGHT).f());
                            }
                            zA2 = true;
                        }
                        if (iX5 != iX4) {
                            eVar3.L0(iX5);
                            if (z15 && eVar3.r() > iMax2) {
                                iMax2 = Math.max(iMax2, eVar3.r() + eVar3.o(l3.d.b.BOTTOM).f());
                            }
                            zA2 = true;
                        }
                        zF1 = (!eVar3.Z() || iP == eVar3.p()) ? zA2 : true;
                    }
                    i27++;
                    bVar = this;
                    i26 = i22;
                }
                int i29 = i26;
                if (!zF1) {
                    break;
                }
                i26 = i29 + 1;
                c(fVar, "intermediate pass", i26, i25, i21);
                zF1 = false;
                bVar = this;
            }
        } else {
            j10 = 0;
        }
        fVar.W1(iJ1);
        return j10;
    }

    public void e(l3.f fVar) {
        this.f14268a.clear();
        int size = fVar.L0.size();
        for (int i10 = 0; i10 < size; i10++) {
            l3.e eVar = (l3.e) fVar.L0.get(i10);
            l3.e.b bVarA = eVar.A();
            l3.e.b bVar = l3.e.b.MATCH_CONSTRAINT;
            if (bVarA == bVar || eVar.T() == bVar) {
                this.f14268a.add(eVar);
            }
        }
        fVar.M1();
    }
}

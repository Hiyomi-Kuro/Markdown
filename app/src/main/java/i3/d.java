package i3;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f11844r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f11845s = true;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f11846t = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static boolean f11847u = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static boolean f11848v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static int f11849w = 1000;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static long f11850x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static long f11851y;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f11855d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    i3.b[] f11858g;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final c f11865n;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private a f11868q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11852a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f11853b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap f11854c = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f11856e = 32;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f11857f = 32;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11859h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f11860i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean[] f11861j = new boolean[32];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f11862k = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f11863l = 0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f11864m = 32;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private i[] f11866o = new i[f11849w];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f11867p = 0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    interface a {
        void a(i iVar);

        void b(a aVar);

        i c(d dVar, boolean[] zArr);

        void clear();

        i getKey();

        boolean isEmpty();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b extends i3.b {
        public b(c cVar) {
            this.f11838e = new j(this, cVar);
        }
    }

    public d() {
        this.f11858g = null;
        this.f11858g = new i3.b[32];
        C();
        c cVar = new c();
        this.f11865n = cVar;
        this.f11855d = new h(cVar);
        if (f11848v) {
            this.f11868q = new b(cVar);
        } else {
            this.f11868q = new i3.b(cVar);
        }
    }

    private final int B(a aVar, boolean z10) {
        for (int i10 = 0; i10 < this.f11862k; i10++) {
            this.f11861j[i10] = false;
        }
        boolean z11 = false;
        int i11 = 0;
        while (!z11) {
            i11++;
            if (i11 < this.f11862k * 2) {
                if (aVar.getKey() != null) {
                    this.f11861j[aVar.getKey().f11884r] = true;
                }
                i iVarC = aVar.c(this, this.f11861j);
                if (iVarC != null) {
                    boolean[] zArr = this.f11861j;
                    int i12 = iVarC.f11884r;
                    if (!zArr[i12]) {
                        zArr[i12] = true;
                    }
                }
                if (iVarC != null) {
                    float f10 = Float.MAX_VALUE;
                    int i13 = -1;
                    for (int i14 = 0; i14 < this.f11863l; i14++) {
                        i3.b bVar = this.f11858g[i14];
                        if (bVar.f11834a.f11891y != i.a.UNRESTRICTED && !bVar.f11839f && bVar.t(iVarC)) {
                            float f11 = bVar.f11838e.f(iVarC);
                            if (f11 < 0.0f) {
                                float f12 = (-bVar.f11835b) / f11;
                                if (f12 < f10) {
                                    i13 = i14;
                                    f10 = f12;
                                }
                            }
                        }
                    }
                    if (i13 > -1) {
                        i3.b bVar2 = this.f11858g[i13];
                        bVar2.f11834a.f11885s = -1;
                        bVar2.x(iVarC);
                        i iVar = bVar2.f11834a;
                        iVar.f11885s = i13;
                        iVar.n(this, bVar2);
                    }
                } else {
                    z11 = true;
                }
            }
            return i11;
        }
        return i11;
    }

    private void C() {
        int i10 = 0;
        if (f11848v) {
            while (i10 < this.f11863l) {
                i3.b bVar = this.f11858g[i10];
                if (bVar != null) {
                    this.f11865n.f11840a.a(bVar);
                }
                this.f11858g[i10] = null;
                i10++;
            }
            return;
        }
        while (i10 < this.f11863l) {
            i3.b bVar2 = this.f11858g[i10];
            if (bVar2 != null) {
                this.f11865n.f11841b.a(bVar2);
            }
            this.f11858g[i10] = null;
            i10++;
        }
    }

    private i a(i.a aVar, String str) {
        i iVar = (i) this.f11865n.f11842c.b();
        if (iVar == null) {
            iVar = new i(aVar, str);
            iVar.m(aVar, str);
        } else {
            iVar.j();
            iVar.m(aVar, str);
        }
        int i10 = this.f11867p;
        int i11 = f11849w;
        if (i10 >= i11) {
            int i12 = i11 * 2;
            f11849w = i12;
            this.f11866o = (i[]) Arrays.copyOf(this.f11866o, i12);
        }
        i[] iVarArr = this.f11866o;
        int i13 = this.f11867p;
        this.f11867p = i13 + 1;
        iVarArr[i13] = iVar;
        return iVar;
    }

    private final void l(i3.b bVar) {
        int i10;
        if (f11846t && bVar.f11839f) {
            bVar.f11834a.l(this, bVar.f11835b);
        } else {
            i3.b[] bVarArr = this.f11858g;
            int i11 = this.f11863l;
            bVarArr[i11] = bVar;
            i iVar = bVar.f11834a;
            iVar.f11885s = i11;
            this.f11863l = i11 + 1;
            iVar.n(this, bVar);
        }
        if (f11846t && this.f11852a) {
            int i12 = 0;
            while (i12 < this.f11863l) {
                if (this.f11858g[i12] == null) {
                    System.out.println("WTF");
                }
                i3.b bVar2 = this.f11858g[i12];
                if (bVar2 != null && bVar2.f11839f) {
                    bVar2.f11834a.l(this, bVar2.f11835b);
                    if (f11848v) {
                        this.f11865n.f11840a.a(bVar2);
                    } else {
                        this.f11865n.f11841b.a(bVar2);
                    }
                    this.f11858g[i12] = null;
                    int i13 = i12 + 1;
                    int i14 = i13;
                    while (true) {
                        i10 = this.f11863l;
                        if (i13 >= i10) {
                            break;
                        }
                        i3.b[] bVarArr2 = this.f11858g;
                        int i15 = i13 - 1;
                        i3.b bVar3 = bVarArr2[i13];
                        bVarArr2[i15] = bVar3;
                        i iVar2 = bVar3.f11834a;
                        if (iVar2.f11885s == i13) {
                            iVar2.f11885s = i15;
                        }
                        i14 = i13;
                        i13++;
                    }
                    if (i14 < i10) {
                        this.f11858g[i14] = null;
                    }
                    this.f11863l = i10 - 1;
                    i12--;
                }
                i12++;
            }
            this.f11852a = false;
        }
    }

    private void n() {
        for (int i10 = 0; i10 < this.f11863l; i10++) {
            i3.b bVar = this.f11858g[i10];
            bVar.f11834a.f11887u = bVar.f11835b;
        }
    }

    public static i3.b s(d dVar, i iVar, i iVar2, float f10) {
        return dVar.r().j(iVar, iVar2, f10);
    }

    private int u(a aVar) {
        for (int i10 = 0; i10 < this.f11863l; i10++) {
            i3.b bVar = this.f11858g[i10];
            if (bVar.f11834a.f11891y != i.a.UNRESTRICTED) {
                float f10 = 0.0f;
                if (bVar.f11835b < 0.0f) {
                    boolean z10 = false;
                    int i11 = 0;
                    while (!z10) {
                        i11++;
                        float f11 = Float.MAX_VALUE;
                        int i12 = 0;
                        int i13 = -1;
                        int i14 = -1;
                        int i15 = 0;
                        while (true) {
                            if (i12 >= this.f11863l) {
                                break;
                            }
                            i3.b bVar2 = this.f11858g[i12];
                            if (bVar2.f11834a.f11891y != i.a.UNRESTRICTED && !bVar2.f11839f && bVar2.f11835b < f10) {
                                if (f11847u) {
                                    int iB = bVar2.f11838e.b();
                                    int i16 = 0;
                                    while (i16 < iB) {
                                        i iVarD = bVar2.f11838e.d(i16);
                                        float f12 = bVar2.f11838e.f(iVarD);
                                        if (f12 > f10) {
                                            for (int i17 = 0; i17 < 9; i17++) {
                                                float f13 = iVarD.f11889w[i17] / f12;
                                                if ((f13 < f11 && i17 == i15) || i17 > i15) {
                                                    i15 = i17;
                                                    i14 = iVarD.f11884r;
                                                    i13 = i12;
                                                    f11 = f13;
                                                }
                                            }
                                        }
                                        i16++;
                                        f10 = 0.0f;
                                    }
                                } else {
                                    for (int i18 = 1; i18 < this.f11862k; i18++) {
                                        i iVar = this.f11865n.f11843d[i18];
                                        float f14 = bVar2.f11838e.f(iVar);
                                        if (f14 > 0.0f) {
                                            for (int i19 = 0; i19 < 9; i19++) {
                                                float f15 = iVar.f11889w[i19] / f14;
                                                if ((f15 < f11 && i19 == i15) || i19 > i15) {
                                                    i15 = i19;
                                                    i13 = i12;
                                                    i14 = i18;
                                                    f11 = f15;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            i12++;
                            f10 = 0.0f;
                        }
                        if (i13 != -1) {
                            i3.b bVar3 = this.f11858g[i13];
                            bVar3.f11834a.f11885s = -1;
                            bVar3.x(this.f11865n.f11843d[i14]);
                            i iVar2 = bVar3.f11834a;
                            iVar2.f11885s = i13;
                            iVar2.n(this, bVar3);
                        } else {
                            z10 = true;
                        }
                        if (i11 > this.f11862k / 2) {
                            z10 = true;
                        }
                        f10 = 0.0f;
                    }
                    return i11;
                }
            }
        }
        return 0;
    }

    public static e w() {
        return null;
    }

    private void y() {
        int i10 = this.f11856e * 2;
        this.f11856e = i10;
        this.f11858g = (i3.b[]) Arrays.copyOf(this.f11858g, i10);
        c cVar = this.f11865n;
        cVar.f11843d = (i[]) Arrays.copyOf(cVar.f11843d, this.f11856e);
        int i11 = this.f11856e;
        this.f11861j = new boolean[i11];
        this.f11857f = i11;
        this.f11864m = i11;
    }

    void A(a aVar) {
        u(aVar);
        B(aVar, false);
        n();
    }

    public void D() {
        c cVar;
        int i10 = 0;
        while (true) {
            cVar = this.f11865n;
            i[] iVarArr = cVar.f11843d;
            if (i10 >= iVarArr.length) {
                break;
            }
            i iVar = iVarArr[i10];
            if (iVar != null) {
                iVar.j();
            }
            i10++;
        }
        cVar.f11842c.c(this.f11866o, this.f11867p);
        this.f11867p = 0;
        Arrays.fill(this.f11865n.f11843d, (Object) null);
        HashMap map = this.f11854c;
        if (map != null) {
            map.clear();
        }
        this.f11853b = 0;
        this.f11855d.clear();
        this.f11862k = 1;
        for (int i11 = 0; i11 < this.f11863l; i11++) {
            i3.b bVar = this.f11858g[i11];
            if (bVar != null) {
                bVar.f11836c = false;
            }
        }
        C();
        this.f11863l = 0;
        if (f11848v) {
            this.f11868q = new b(this.f11865n);
        } else {
            this.f11868q = new i3.b(this.f11865n);
        }
    }

    public void b(l3.e eVar, l3.e eVar2, float f10, int i10) {
        l3.d.b bVar = l3.d.b.LEFT;
        i iVarQ = q(eVar.o(bVar));
        l3.d.b bVar2 = l3.d.b.TOP;
        i iVarQ2 = q(eVar.o(bVar2));
        l3.d.b bVar3 = l3.d.b.RIGHT;
        i iVarQ3 = q(eVar.o(bVar3));
        l3.d.b bVar4 = l3.d.b.BOTTOM;
        i iVarQ4 = q(eVar.o(bVar4));
        i iVarQ5 = q(eVar2.o(bVar));
        i iVarQ6 = q(eVar2.o(bVar2));
        i iVarQ7 = q(eVar2.o(bVar3));
        i iVarQ8 = q(eVar2.o(bVar4));
        i3.b bVarR = r();
        double d10 = f10;
        double d11 = i10;
        bVarR.q(iVarQ2, iVarQ4, iVarQ6, iVarQ8, (float) (Math.sin(d10) * d11));
        d(bVarR);
        i3.b bVarR2 = r();
        bVarR2.q(iVarQ, iVarQ3, iVarQ5, iVarQ7, (float) (Math.cos(d10) * d11));
        d(bVarR2);
    }

    public void c(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11, int i12) {
        i3.b bVarR = r();
        bVarR.h(iVar, iVar2, i10, f10, iVar3, iVar4, i11);
        if (i12 != 8) {
            bVarR.d(this, i12);
        }
        d(bVarR);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007c  */
    public void d(i3.b bVar) {
        i iVarV;
        if (bVar == null) {
            return;
        }
        boolean z10 = true;
        if (this.f11863l + 1 >= this.f11864m || this.f11862k + 1 >= this.f11857f) {
            y();
        }
        boolean z11 = false;
        if (!bVar.f11839f) {
            bVar.D(this);
            if (bVar.isEmpty()) {
                return;
            }
            bVar.r();
            if (bVar.f(this)) {
                i iVarP = p();
                bVar.f11834a = iVarP;
                int i10 = this.f11863l;
                l(bVar);
                if (this.f11863l == i10 + 1) {
                    this.f11868q.b(bVar);
                    B(this.f11868q, true);
                    if (iVarP.f11885s == -1) {
                        if (bVar.f11834a == iVarP && (iVarV = bVar.v(iVarP)) != null) {
                            bVar.x(iVarV);
                        }
                        if (!bVar.f11839f) {
                            bVar.f11834a.n(this, bVar);
                        }
                        if (f11848v) {
                            this.f11865n.f11840a.a(bVar);
                        } else {
                            this.f11865n.f11841b.a(bVar);
                        }
                        this.f11863l--;
                    }
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
            }
            if (!bVar.s()) {
                return;
            } else {
                z11 = z10;
            }
        }
        if (z11) {
            return;
        }
        l(bVar);
    }

    public i3.b e(i iVar, i iVar2, int i10, int i11) {
        if (f11845s && i11 == 8 && iVar2.f11888v && iVar.f11885s == -1) {
            iVar.l(this, iVar2.f11887u + i10);
            return null;
        }
        i3.b bVarR = r();
        bVarR.n(iVar, iVar2, i10);
        if (i11 != 8) {
            bVarR.d(this, i11);
        }
        d(bVarR);
        return bVarR;
    }

    public void f(i iVar, int i10) {
        if (f11845s && iVar.f11885s == -1) {
            float f10 = i10;
            iVar.l(this, f10);
            for (int i11 = 0; i11 < this.f11853b + 1; i11++) {
                i iVar2 = this.f11865n.f11843d[i11];
                if (iVar2 != null && iVar2.C && iVar2.D == iVar.f11884r) {
                    iVar2.l(this, iVar2.E + f10);
                }
            }
            return;
        }
        int i12 = iVar.f11885s;
        if (i12 == -1) {
            i3.b bVarR = r();
            bVarR.i(iVar, i10);
            d(bVarR);
            return;
        }
        i3.b bVar = this.f11858g[i12];
        if (bVar.f11839f) {
            bVar.f11835b = i10;
            return;
        }
        if (bVar.f11838e.b() == 0) {
            bVar.f11839f = true;
            bVar.f11835b = i10;
        } else {
            i3.b bVarR2 = r();
            bVarR2.m(iVar, i10);
            d(bVarR2);
        }
    }

    public void g(i iVar, i iVar2, int i10, boolean z10) {
        i3.b bVarR = r();
        i iVarT = t();
        iVarT.f11886t = 0;
        bVarR.o(iVar, iVar2, iVarT, i10);
        d(bVarR);
    }

    public void h(i iVar, i iVar2, int i10, int i11) {
        i3.b bVarR = r();
        i iVarT = t();
        iVarT.f11886t = 0;
        bVarR.o(iVar, iVar2, iVarT, i10);
        if (i11 != 8) {
            m(bVarR, (int) (bVarR.f11838e.f(iVarT) * (-1.0f)), i11);
        }
        d(bVarR);
    }

    public void i(i iVar, i iVar2, int i10, boolean z10) {
        i3.b bVarR = r();
        i iVarT = t();
        iVarT.f11886t = 0;
        bVarR.p(iVar, iVar2, iVarT, i10);
        d(bVarR);
    }

    public void j(i iVar, i iVar2, int i10, int i11) {
        i3.b bVarR = r();
        i iVarT = t();
        iVarT.f11886t = 0;
        bVarR.p(iVar, iVar2, iVarT, i10);
        if (i11 != 8) {
            m(bVarR, (int) (bVarR.f11838e.f(iVarT) * (-1.0f)), i11);
        }
        d(bVarR);
    }

    public void k(i iVar, i iVar2, i iVar3, i iVar4, float f10, int i10) {
        i3.b bVarR = r();
        bVarR.k(iVar, iVar2, iVar3, iVar4, f10);
        if (i10 != 8) {
            bVarR.d(this, i10);
        }
        d(bVarR);
    }

    void m(i3.b bVar, int i10, int i11) {
        bVar.e(o(i11, null), i10);
    }

    public i o(int i10, String str) {
        if (this.f11862k + 1 >= this.f11857f) {
            y();
        }
        i iVarA = a(i.a.ERROR, str);
        int i11 = this.f11853b + 1;
        this.f11853b = i11;
        this.f11862k++;
        iVarA.f11884r = i11;
        iVarA.f11886t = i10;
        this.f11865n.f11843d[i11] = iVarA;
        this.f11855d.a(iVarA);
        return iVarA;
    }

    public i p() {
        if (this.f11862k + 1 >= this.f11857f) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i10 = this.f11853b + 1;
        this.f11853b = i10;
        this.f11862k++;
        iVarA.f11884r = i10;
        this.f11865n.f11843d[i10] = iVarA;
        return iVarA;
    }

    public i q(Object obj) {
        i iVarI = null;
        if (obj == null) {
            return null;
        }
        if (this.f11862k + 1 >= this.f11857f) {
            y();
        }
        if (obj instanceof l3.d) {
            l3.d dVar = (l3.d) obj;
            iVarI = dVar.i();
            if (iVarI == null) {
                dVar.s(this.f11865n);
                iVarI = dVar.i();
            }
            int i10 = iVarI.f11884r;
            if (i10 != -1 && i10 <= this.f11853b && this.f11865n.f11843d[i10] != null) {
                return iVarI;
            }
            if (i10 != -1) {
                iVarI.j();
            }
            int i11 = this.f11853b + 1;
            this.f11853b = i11;
            this.f11862k++;
            iVarI.f11884r = i11;
            iVarI.f11891y = i.a.UNRESTRICTED;
            this.f11865n.f11843d[i11] = iVarI;
        }
        return iVarI;
    }

    public i3.b r() {
        i3.b bVar;
        if (f11848v) {
            bVar = (i3.b) this.f11865n.f11840a.b();
            if (bVar == null) {
                bVar = new b(this.f11865n);
                f11851y++;
            } else {
                bVar.y();
            }
        } else {
            bVar = (i3.b) this.f11865n.f11841b.b();
            if (bVar == null) {
                bVar = new i3.b(this.f11865n);
                f11850x++;
            } else {
                bVar.y();
            }
        }
        i.g();
        return bVar;
    }

    public i t() {
        if (this.f11862k + 1 >= this.f11857f) {
            y();
        }
        i iVarA = a(i.a.SLACK, null);
        int i10 = this.f11853b + 1;
        this.f11853b = i10;
        this.f11862k++;
        iVarA.f11884r = i10;
        this.f11865n.f11843d[i10] = iVarA;
        return iVarA;
    }

    public c v() {
        return this.f11865n;
    }

    public int x(Object obj) {
        i iVarI = ((l3.d) obj).i();
        if (iVarI != null) {
            return (int) (iVarI.f11887u + 0.5f);
        }
        return 0;
    }

    public void z() {
        if (this.f11855d.isEmpty()) {
            n();
            return;
        }
        if (!this.f11859h && !this.f11860i) {
            A(this.f11855d);
            return;
        }
        for (int i10 = 0; i10 < this.f11863l; i10++) {
            if (!this.f11858g[i10].f11839f) {
                A(this.f11855d);
                return;
            }
        }
        n();
    }
}

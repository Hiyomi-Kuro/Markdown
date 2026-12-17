package l3;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected e f13632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected e f13633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f13634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f13635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected e f13636e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected e f13637f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected e f13638g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected ArrayList f13639h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f13640i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected int f13641j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected float f13642k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f13643l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f13644m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f13645n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    boolean f13646o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f13647p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f13648q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected boolean f13649r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected boolean f13650s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected boolean f13651t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected boolean f13652u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f13653v;

    public c(e eVar, int i10, boolean z10) {
        this.f13632a = eVar;
        this.f13647p = i10;
        this.f13648q = z10;
    }

    private void b() {
        int i10 = this.f13647p * 2;
        e eVar = this.f13632a;
        this.f13646o = true;
        e eVar2 = eVar;
        boolean z10 = false;
        while (!z10) {
            this.f13640i++;
            e[] eVarArr = eVar.F0;
            int i11 = this.f13647p;
            e eVar3 = null;
            eVarArr[i11] = null;
            eVar.E0[i11] = null;
            if (eVar.V() != 8) {
                this.f13643l++;
                e.b bVarU = eVar.u(this.f13647p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (bVarU != bVar) {
                    this.f13644m += eVar.E(this.f13647p);
                }
                int iF = this.f13644m + eVar.W[i10].f();
                this.f13644m = iF;
                int i12 = i10 + 1;
                this.f13644m = iF + eVar.W[i12].f();
                int iF2 = this.f13645n + eVar.W[i10].f();
                this.f13645n = iF2;
                this.f13645n = iF2 + eVar.W[i12].f();
                if (this.f13633b == null) {
                    this.f13633b = eVar;
                }
                this.f13635d = eVar;
                e.b[] bVarArr = eVar.Z;
                int i13 = this.f13647p;
                if (bVarArr[i13] == bVar) {
                    int i14 = eVar.f13722y[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f13641j++;
                        float f10 = eVar.D0[i13];
                        if (f10 > 0.0f) {
                            this.f13642k += f10;
                        }
                        if (c(eVar, i13)) {
                            if (f10 < 0.0f) {
                                this.f13649r = true;
                            } else {
                                this.f13650s = true;
                            }
                            if (this.f13639h == null) {
                                this.f13639h = new ArrayList();
                            }
                            this.f13639h.add(eVar);
                        }
                        if (this.f13637f == null) {
                            this.f13637f = eVar;
                        }
                        e eVar4 = this.f13638g;
                        if (eVar4 != null) {
                            eVar4.E0[this.f13647p] = eVar;
                        }
                        this.f13638g = eVar;
                    }
                    if (this.f13647p == 0) {
                        if (eVar.f13718w != 0 || eVar.f13724z != 0 || eVar.A != 0) {
                            this.f13646o = false;
                        }
                    } else if (eVar.f13720x != 0 || eVar.C != 0 || eVar.D != 0) {
                        this.f13646o = false;
                    }
                    if (eVar.f13681d0 != 0.0f) {
                        this.f13646o = false;
                        this.f13652u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.F0[this.f13647p] = eVar;
            }
            d dVar = eVar.W[i10 + 1].f13659f;
            if (dVar != null) {
                e eVar5 = dVar.f13657d;
                d dVar2 = eVar5.W[i10].f13659f;
                if (dVar2 != null && dVar2.f13657d == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z10 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f13633b;
        if (eVar6 != null) {
            this.f13644m -= eVar6.W[i10].f();
        }
        e eVar7 = this.f13635d;
        if (eVar7 != null) {
            this.f13644m -= eVar7.W[i10 + 1].f();
        }
        this.f13634c = eVar;
        if (this.f13647p == 0 && this.f13648q) {
            this.f13636e = eVar;
        } else {
            this.f13636e = this.f13632a;
        }
        this.f13651t = this.f13650s && this.f13649r;
    }

    private static boolean c(e eVar, int i10) {
        if (eVar.V() == 8 || eVar.Z[i10] != e.b.MATCH_CONSTRAINT) {
            return false;
        }
        int i11 = eVar.f13722y[i10];
        return i11 == 0 || i11 == 3;
    }

    public void a() {
        if (!this.f13653v) {
            b();
        }
        this.f13653v = true;
    }
}

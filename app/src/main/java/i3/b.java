package i3;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class b implements d.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f11838e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    i f11834a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f11835b = 0.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f11836c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList f11837d = new ArrayList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    boolean f11839f = false;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {
        float a(i iVar, boolean z10);

        int b();

        void c(i iVar, float f10);

        void clear();

        i d(int i10);

        float e(b bVar, boolean z10);

        float f(i iVar);

        void g(i iVar, float f10, boolean z10);

        void h();

        float i(int i10);

        boolean j(i iVar);

        void k(float f10);
    }

    public b() {
    }

    private boolean u(i iVar, d dVar) {
        return iVar.B <= 1;
    }

    private i w(boolean[] zArr, i iVar) {
        i.a aVar;
        int iB = this.f11838e.b();
        i iVar2 = null;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < iB; i10++) {
            float fI = this.f11838e.i(i10);
            if (fI < 0.0f) {
                i iVarD = this.f11838e.d(i10);
                if ((zArr == null || !zArr[iVarD.f11884r]) && iVarD != iVar && (((aVar = iVarD.f11891y) == i.a.SLACK || aVar == i.a.ERROR) && fI < f10)) {
                    f10 = fI;
                    iVar2 = iVarD;
                }
            }
        }
        return iVar2;
    }

    public void A(d dVar, i iVar, boolean z10) {
        if (iVar == null || !iVar.f11888v) {
            return;
        }
        this.f11835b += iVar.f11887u * this.f11838e.f(iVar);
        this.f11838e.a(iVar, z10);
        if (z10) {
            iVar.i(this);
        }
        if (d.f11846t && this.f11838e.b() == 0) {
            this.f11839f = true;
            dVar.f11852a = true;
        }
    }

    public void B(d dVar, b bVar, boolean z10) {
        this.f11835b += bVar.f11835b * this.f11838e.e(bVar, z10);
        if (z10) {
            bVar.f11834a.i(this);
        }
        if (d.f11846t && this.f11834a != null && this.f11838e.b() == 0) {
            this.f11839f = true;
            dVar.f11852a = true;
        }
    }

    public void C(d dVar, i iVar, boolean z10) {
        if (iVar == null || !iVar.C) {
            return;
        }
        float f10 = this.f11838e.f(iVar);
        this.f11835b += iVar.E * f10;
        this.f11838e.a(iVar, z10);
        if (z10) {
            iVar.i(this);
        }
        this.f11838e.g(dVar.f11865n.f11843d[iVar.D], f10, z10);
        if (d.f11846t && this.f11838e.b() == 0) {
            this.f11839f = true;
            dVar.f11852a = true;
        }
    }

    public void D(d dVar) {
        if (dVar.f11858g.length == 0) {
            return;
        }
        boolean z10 = false;
        while (!z10) {
            int iB = this.f11838e.b();
            for (int i10 = 0; i10 < iB; i10++) {
                i iVarD = this.f11838e.d(i10);
                if (iVarD.f11885s != -1 || iVarD.f11888v || iVarD.C) {
                    this.f11837d.add(iVarD);
                }
            }
            int size = this.f11837d.size();
            if (size > 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    i iVar = (i) this.f11837d.get(i11);
                    if (iVar.f11888v) {
                        A(dVar, iVar, true);
                    } else if (iVar.C) {
                        C(dVar, iVar, true);
                    } else {
                        B(dVar, dVar.f11858g[iVar.f11885s], true);
                    }
                }
                this.f11837d.clear();
            } else {
                z10 = true;
            }
        }
        if (d.f11846t && this.f11834a != null && this.f11838e.b() == 0) {
            this.f11839f = true;
            dVar.f11852a = true;
        }
    }

    @Override // i3.d.a
    public void a(i iVar) {
        int i10 = iVar.f11886t;
        float f10 = 1.0f;
        if (i10 != 1) {
            if (i10 == 2) {
                f10 = 1000.0f;
            } else if (i10 == 3) {
                f10 = 1000000.0f;
            } else if (i10 == 4) {
                f10 = 1.0E9f;
            } else if (i10 == 5) {
                f10 = 1.0E12f;
            }
        }
        this.f11838e.c(iVar, f10);
    }

    @Override // i3.d.a
    public void b(d.a aVar) {
        if (aVar instanceof b) {
            b bVar = (b) aVar;
            this.f11834a = null;
            this.f11838e.clear();
            for (int i10 = 0; i10 < bVar.f11838e.b(); i10++) {
                this.f11838e.g(bVar.f11838e.d(i10), bVar.f11838e.i(i10), true);
            }
        }
    }

    @Override // i3.d.a
    public i c(d dVar, boolean[] zArr) {
        return w(zArr, null);
    }

    @Override // i3.d.a
    public void clear() {
        this.f11838e.clear();
        this.f11834a = null;
        this.f11835b = 0.0f;
    }

    public b d(d dVar, int i10) {
        this.f11838e.c(dVar.o(i10, "ep"), 1.0f);
        this.f11838e.c(dVar.o(i10, "em"), -1.0f);
        return this;
    }

    b e(i iVar, int i10) {
        this.f11838e.c(iVar, i10);
        return this;
    }

    boolean f(d dVar) {
        boolean z10;
        i iVarG = g(dVar);
        if (iVarG == null) {
            z10 = true;
        } else {
            x(iVarG);
            z10 = false;
        }
        if (this.f11838e.b() == 0) {
            this.f11839f = true;
        }
        return z10;
    }

    i g(d dVar) {
        int iB = this.f11838e.b();
        i iVar = null;
        i iVar2 = null;
        boolean z10 = false;
        boolean z11 = false;
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (int i10 = 0; i10 < iB; i10++) {
            float fI = this.f11838e.i(i10);
            i iVarD = this.f11838e.d(i10);
            if (iVarD.f11891y == i.a.UNRESTRICTED) {
                if (iVar == null || f10 > fI) {
                    boolean zU = u(iVarD, dVar);
                    z10 = zU;
                    f10 = fI;
                    iVar = iVarD;
                } else if (!z10 && u(iVarD, dVar)) {
                    f10 = fI;
                    iVar = iVarD;
                    z10 = true;
                }
            } else if (iVar == null && fI < 0.0f) {
                if (iVar2 == null || f11 > fI) {
                    boolean zU2 = u(iVarD, dVar);
                    z11 = zU2;
                    f11 = fI;
                    iVar2 = iVarD;
                } else if (!z11 && u(iVarD, dVar)) {
                    f11 = fI;
                    iVar2 = iVarD;
                    z11 = true;
                }
            }
        }
        return iVar != null ? iVar : iVar2;
    }

    @Override // i3.d.a
    public i getKey() {
        return this.f11834a;
    }

    b h(i iVar, i iVar2, int i10, float f10, i iVar3, i iVar4, int i11) {
        if (iVar2 == iVar3) {
            this.f11838e.c(iVar, 1.0f);
            this.f11838e.c(iVar4, 1.0f);
            this.f11838e.c(iVar2, -2.0f);
            return this;
        }
        if (f10 == 0.5f) {
            this.f11838e.c(iVar, 1.0f);
            this.f11838e.c(iVar2, -1.0f);
            this.f11838e.c(iVar3, -1.0f);
            this.f11838e.c(iVar4, 1.0f);
            if (i10 > 0 || i11 > 0) {
                this.f11835b = (-i10) + i11;
                return this;
            }
        } else {
            if (f10 <= 0.0f) {
                this.f11838e.c(iVar, -1.0f);
                this.f11838e.c(iVar2, 1.0f);
                this.f11835b = i10;
                return this;
            }
            if (f10 >= 1.0f) {
                this.f11838e.c(iVar4, -1.0f);
                this.f11838e.c(iVar3, 1.0f);
                this.f11835b = -i11;
                return this;
            }
            float f11 = 1.0f - f10;
            this.f11838e.c(iVar, f11 * 1.0f);
            this.f11838e.c(iVar2, f11 * (-1.0f));
            this.f11838e.c(iVar3, (-1.0f) * f10);
            this.f11838e.c(iVar4, 1.0f * f10);
            if (i10 > 0 || i11 > 0) {
                this.f11835b = ((-i10) * f11) + (i11 * f10);
                return this;
            }
        }
        return this;
    }

    b i(i iVar, int i10) {
        this.f11834a = iVar;
        float f10 = i10;
        iVar.f11887u = f10;
        this.f11835b = f10;
        this.f11839f = true;
        return this;
    }

    @Override // i3.d.a
    public boolean isEmpty() {
        return this.f11834a == null && this.f11835b == 0.0f && this.f11838e.b() == 0;
    }

    b j(i iVar, i iVar2, float f10) {
        this.f11838e.c(iVar, -1.0f);
        this.f11838e.c(iVar2, f10);
        return this;
    }

    public b k(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f11838e.c(iVar, -1.0f);
        this.f11838e.c(iVar2, 1.0f);
        this.f11838e.c(iVar3, f10);
        this.f11838e.c(iVar4, -f10);
        return this;
    }

    public b l(float f10, float f11, float f12, i iVar, i iVar2, i iVar3, i iVar4) {
        this.f11835b = 0.0f;
        if (f11 == 0.0f || f10 == f12) {
            this.f11838e.c(iVar, 1.0f);
            this.f11838e.c(iVar2, -1.0f);
            this.f11838e.c(iVar4, 1.0f);
            this.f11838e.c(iVar3, -1.0f);
            return this;
        }
        if (f10 == 0.0f) {
            this.f11838e.c(iVar, 1.0f);
            this.f11838e.c(iVar2, -1.0f);
            return this;
        }
        if (f12 == 0.0f) {
            this.f11838e.c(iVar3, 1.0f);
            this.f11838e.c(iVar4, -1.0f);
            return this;
        }
        float f13 = (f10 / f11) / (f12 / f11);
        this.f11838e.c(iVar, 1.0f);
        this.f11838e.c(iVar2, -1.0f);
        this.f11838e.c(iVar4, f13);
        this.f11838e.c(iVar3, -f13);
        return this;
    }

    public b m(i iVar, int i10) {
        if (i10 < 0) {
            this.f11835b = i10 * (-1);
            this.f11838e.c(iVar, 1.0f);
            return this;
        }
        this.f11835b = i10;
        this.f11838e.c(iVar, -1.0f);
        return this;
    }

    public b n(i iVar, i iVar2, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f11835b = i10;
        }
        if (z10) {
            this.f11838e.c(iVar, 1.0f);
            this.f11838e.c(iVar2, -1.0f);
            return this;
        }
        this.f11838e.c(iVar, -1.0f);
        this.f11838e.c(iVar2, 1.0f);
        return this;
    }

    public b o(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f11835b = i10;
        }
        if (z10) {
            this.f11838e.c(iVar, 1.0f);
            this.f11838e.c(iVar2, -1.0f);
            this.f11838e.c(iVar3, -1.0f);
            return this;
        }
        this.f11838e.c(iVar, -1.0f);
        this.f11838e.c(iVar2, 1.0f);
        this.f11838e.c(iVar3, 1.0f);
        return this;
    }

    public b p(i iVar, i iVar2, i iVar3, int i10) {
        boolean z10 = false;
        if (i10 != 0) {
            if (i10 < 0) {
                i10 *= -1;
                z10 = true;
            }
            this.f11835b = i10;
        }
        if (z10) {
            this.f11838e.c(iVar, 1.0f);
            this.f11838e.c(iVar2, -1.0f);
            this.f11838e.c(iVar3, 1.0f);
            return this;
        }
        this.f11838e.c(iVar, -1.0f);
        this.f11838e.c(iVar2, 1.0f);
        this.f11838e.c(iVar3, -1.0f);
        return this;
    }

    public b q(i iVar, i iVar2, i iVar3, i iVar4, float f10) {
        this.f11838e.c(iVar3, 0.5f);
        this.f11838e.c(iVar4, 0.5f);
        this.f11838e.c(iVar, -0.5f);
        this.f11838e.c(iVar2, -0.5f);
        this.f11835b = -f10;
        return this;
    }

    void r() {
        float f10 = this.f11835b;
        if (f10 < 0.0f) {
            this.f11835b = f10 * (-1.0f);
            this.f11838e.h();
        }
    }

    boolean s() {
        i iVar = this.f11834a;
        if (iVar != null) {
            return iVar.f11891y == i.a.UNRESTRICTED || this.f11835b >= 0.0f;
        }
        return false;
    }

    boolean t(i iVar) {
        return this.f11838e.j(iVar);
    }

    public String toString() {
        return z();
    }

    public i v(i iVar) {
        return w(null, iVar);
    }

    void x(i iVar) {
        i iVar2 = this.f11834a;
        if (iVar2 != null) {
            this.f11838e.c(iVar2, -1.0f);
            this.f11834a.f11885s = -1;
            this.f11834a = null;
        }
        float fA = this.f11838e.a(iVar, true) * (-1.0f);
        this.f11834a = iVar;
        if (fA == 1.0f) {
            return;
        }
        this.f11835b /= fA;
        this.f11838e.k(fA);
    }

    public void y() {
        this.f11834a = null;
        this.f11838e.clear();
        this.f11835b = 0.0f;
        this.f11839f = false;
    }

    String z() {
        boolean z10;
        String str = (this.f11834a == null ? "0" : "" + this.f11834a) + " = ";
        if (this.f11835b != 0.0f) {
            str = str + this.f11835b;
            z10 = true;
        } else {
            z10 = false;
        }
        int iB = this.f11838e.b();
        for (int i10 = 0; i10 < iB; i10++) {
            i iVarD = this.f11838e.d(i10);
            if (iVarD != null) {
                float fI = this.f11838e.i(i10);
                if (fI != 0.0f) {
                    String string = iVarD.toString();
                    if (z10) {
                        if (fI > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fI *= -1.0f;
                        }
                    } else if (fI < 0.0f) {
                        str = str + "- ";
                        fI *= -1.0f;
                    }
                    str = fI == 1.0f ? str + string : str + fI + " " + string;
                    z10 = true;
                }
            }
        }
        if (z10) {
            return str;
        }
        return str + "0.0";
    }

    public b(c cVar) {
        this.f11838e = new i3.a(this, cVar);
    }
}

package i3;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class j implements b.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static float f11899n = 0.001f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f11900a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f11901b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f11902c = 16;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int[] f11903d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int[] f11904e = new int[16];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int[] f11905f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    float[] f11906g = new float[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int[] f11907h = new int[16];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int[] f11908i = new int[16];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    int f11909j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f11910k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f11911l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    protected final c f11912m;

    j(b bVar, c cVar) {
        this.f11911l = bVar;
        this.f11912m = cVar;
        clear();
    }

    private void l(i iVar, int i10) {
        int[] iArr;
        int i11 = iVar.f11884r % this.f11902c;
        int[] iArr2 = this.f11903d;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            iArr2[i11] = i10;
        } else {
            while (true) {
                iArr = this.f11904e;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    break;
                } else {
                    i12 = i13;
                }
            }
            iArr[i12] = i10;
        }
        this.f11904e[i10] = -1;
    }

    private void m(int i10, i iVar, float f10) {
        this.f11905f[i10] = iVar.f11884r;
        this.f11906g[i10] = f10;
        this.f11907h[i10] = -1;
        this.f11908i[i10] = -1;
        iVar.a(this.f11911l);
        iVar.B++;
        this.f11909j++;
    }

    private int n() {
        for (int i10 = 0; i10 < this.f11901b; i10++) {
            if (this.f11905f[i10] == -1) {
                return i10;
            }
        }
        return -1;
    }

    private void o() {
        int i10 = this.f11901b * 2;
        this.f11905f = Arrays.copyOf(this.f11905f, i10);
        this.f11906g = Arrays.copyOf(this.f11906g, i10);
        this.f11907h = Arrays.copyOf(this.f11907h, i10);
        this.f11908i = Arrays.copyOf(this.f11908i, i10);
        this.f11904e = Arrays.copyOf(this.f11904e, i10);
        for (int i11 = this.f11901b; i11 < i10; i11++) {
            this.f11905f[i11] = -1;
            this.f11904e[i11] = -1;
        }
        this.f11901b = i10;
    }

    private void q(int i10, i iVar, float f10) {
        int iN = n();
        m(iN, iVar, f10);
        if (i10 != -1) {
            this.f11907h[iN] = i10;
            int[] iArr = this.f11908i;
            iArr[iN] = iArr[i10];
            iArr[i10] = iN;
        } else {
            this.f11907h[iN] = -1;
            if (this.f11909j > 0) {
                this.f11908i[iN] = this.f11910k;
                this.f11910k = iN;
            } else {
                this.f11908i[iN] = -1;
            }
        }
        int i11 = this.f11908i[iN];
        if (i11 != -1) {
            this.f11907h[i11] = iN;
        }
        l(iVar, iN);
    }

    private void r(i iVar) {
        int[] iArr;
        int i10;
        int i11 = iVar.f11884r;
        int i12 = i11 % this.f11902c;
        int[] iArr2 = this.f11903d;
        int i13 = iArr2[i12];
        if (i13 == -1) {
            return;
        }
        if (this.f11905f[i13] == i11) {
            int[] iArr3 = this.f11904e;
            iArr2[i12] = iArr3[i13];
            iArr3[i13] = -1;
            return;
        }
        while (true) {
            iArr = this.f11904e;
            i10 = iArr[i13];
            if (i10 == -1 || this.f11905f[i10] == i11) {
                break;
            } else {
                i13 = i10;
            }
        }
        if (i10 == -1 || this.f11905f[i10] != i11) {
            return;
        }
        iArr[i13] = iArr[i10];
        iArr[i10] = -1;
    }

    @Override // i3.b.a
    public float a(i iVar, boolean z10) {
        int iP = p(iVar);
        if (iP == -1) {
            return 0.0f;
        }
        r(iVar);
        float f10 = this.f11906g[iP];
        if (this.f11910k == iP) {
            this.f11910k = this.f11908i[iP];
        }
        this.f11905f[iP] = -1;
        int[] iArr = this.f11907h;
        int i10 = iArr[iP];
        if (i10 != -1) {
            int[] iArr2 = this.f11908i;
            iArr2[i10] = iArr2[iP];
        }
        int i11 = this.f11908i[iP];
        if (i11 != -1) {
            iArr[i11] = iArr[iP];
        }
        this.f11909j--;
        iVar.B--;
        if (z10) {
            iVar.i(this.f11911l);
        }
        return f10;
    }

    @Override // i3.b.a
    public int b() {
        return this.f11909j;
    }

    @Override // i3.b.a
    public void c(i iVar, float f10) {
        float f11 = f11899n;
        if (f10 > (-f11) && f10 < f11) {
            a(iVar, true);
            return;
        }
        if (this.f11909j == 0) {
            m(0, iVar, f10);
            l(iVar, 0);
            this.f11910k = 0;
            return;
        }
        int iP = p(iVar);
        if (iP != -1) {
            this.f11906g[iP] = f10;
            return;
        }
        if (this.f11909j + 1 >= this.f11901b) {
            o();
        }
        int i10 = this.f11909j;
        int i11 = this.f11910k;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f11905f[i11];
            int i15 = iVar.f11884r;
            if (i14 == i15) {
                this.f11906g[i11] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f11908i[i11];
            if (i11 == -1) {
                break;
            }
        }
        q(i12, iVar, f10);
    }

    @Override // i3.b.a
    public void clear() {
        int i10 = this.f11909j;
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarD = d(i11);
            if (iVarD != null) {
                iVarD.i(this.f11911l);
            }
        }
        for (int i12 = 0; i12 < this.f11901b; i12++) {
            this.f11905f[i12] = -1;
            this.f11904e[i12] = -1;
        }
        for (int i13 = 0; i13 < this.f11902c; i13++) {
            this.f11903d[i13] = -1;
        }
        this.f11909j = 0;
        this.f11910k = -1;
    }

    @Override // i3.b.a
    public i d(int i10) {
        int i11 = this.f11909j;
        if (i11 == 0) {
            return null;
        }
        int i12 = this.f11910k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10 && i12 != -1) {
                return this.f11912m.f11843d[this.f11905f[i12]];
            }
            i12 = this.f11908i[i12];
            if (i12 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // i3.b.a
    public float e(b bVar, boolean z10) {
        float f10 = f(bVar.f11834a);
        a(bVar.f11834a, z10);
        j jVar = (j) bVar.f11838e;
        int iB = jVar.b();
        int i10 = 0;
        int i11 = 0;
        while (i10 < iB) {
            int i12 = jVar.f11905f[i11];
            if (i12 != -1) {
                g(this.f11912m.f11843d[i12], jVar.f11906g[i11] * f10, z10);
                i10++;
            }
            i11++;
        }
        return f10;
    }

    @Override // i3.b.a
    public float f(i iVar) {
        int iP = p(iVar);
        if (iP != -1) {
            return this.f11906g[iP];
        }
        return 0.0f;
    }

    @Override // i3.b.a
    public void g(i iVar, float f10, boolean z10) {
        float f11 = f11899n;
        if (f10 <= (-f11) || f10 >= f11) {
            int iP = p(iVar);
            if (iP == -1) {
                c(iVar, f10);
                return;
            }
            float[] fArr = this.f11906g;
            float f12 = fArr[iP] + f10;
            fArr[iP] = f12;
            float f13 = f11899n;
            if (f12 <= (-f13) || f12 >= f13) {
                return;
            }
            fArr[iP] = 0.0f;
            a(iVar, z10);
        }
    }

    @Override // i3.b.a
    public void h() {
        int i10 = this.f11909j;
        int i11 = this.f11910k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f11906g;
            fArr[i11] = fArr[i11] * (-1.0f);
            i11 = this.f11908i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    @Override // i3.b.a
    public float i(int i10) {
        int i11 = this.f11909j;
        int i12 = this.f11910k;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 == i10) {
                return this.f11906g[i12];
            }
            i12 = this.f11908i[i12];
            if (i12 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // i3.b.a
    public boolean j(i iVar) {
        return p(iVar) != -1;
    }

    @Override // i3.b.a
    public void k(float f10) {
        int i10 = this.f11909j;
        int i11 = this.f11910k;
        for (int i12 = 0; i12 < i10; i12++) {
            float[] fArr = this.f11906g;
            fArr[i11] = fArr[i11] / f10;
            i11 = this.f11908i[i11];
            if (i11 == -1) {
                return;
            }
        }
    }

    public int p(i iVar) {
        if (this.f11909j != 0 && iVar != null) {
            int i10 = iVar.f11884r;
            int i11 = this.f11903d[i10 % this.f11902c];
            if (i11 == -1) {
                return -1;
            }
            if (this.f11905f[i11] == i10) {
                return i11;
            }
            do {
                i11 = this.f11904e[i11];
                if (i11 == -1) {
                    break;
                }
            } while (this.f11905f[i11] != i10);
            if (i11 != -1 && this.f11905f[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i10 = this.f11909j;
        for (int i11 = 0; i11 < i10; i11++) {
            i iVarD = d(i11);
            if (iVarD != null) {
                String str2 = str + iVarD + " = " + i(i11) + " ";
                int iP = p(iVarD);
                String str3 = str2 + "[p: ";
                String str4 = (this.f11907h[iP] != -1 ? str3 + this.f11912m.f11843d[this.f11905f[this.f11907h[iP]]] : str3 + "none") + ", n: ";
                str = (this.f11908i[iP] != -1 ? str4 + this.f11912m.f11843d[this.f11905f[this.f11908i[iP]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }
}

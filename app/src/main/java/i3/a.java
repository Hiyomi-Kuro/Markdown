package i3;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class a implements b.a {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static float f11822l = 0.001f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f11824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final c f11825c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f11823a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11826d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private i f11827e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int[] f11828f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int[] f11829g = new int[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float[] f11830h = new float[8];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f11831i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f11832j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f11833k = false;

    a(b bVar, c cVar) {
        this.f11824b = bVar;
        this.f11825c = cVar;
    }

    @Override // i3.b.a
    public final float a(i iVar, boolean z10) {
        if (this.f11827e == iVar) {
            this.f11827e = null;
        }
        int i10 = this.f11831i;
        if (i10 == -1) {
            return 0.0f;
        }
        int i11 = 0;
        int i12 = -1;
        while (i10 != -1 && i11 < this.f11823a) {
            if (this.f11828f[i10] == iVar.f11884r) {
                if (i10 == this.f11831i) {
                    this.f11831i = this.f11829g[i10];
                } else {
                    int[] iArr = this.f11829g;
                    iArr[i12] = iArr[i10];
                }
                if (z10) {
                    iVar.i(this.f11824b);
                }
                iVar.B--;
                this.f11823a--;
                this.f11828f[i10] = -1;
                if (this.f11833k) {
                    this.f11832j = i10;
                }
                return this.f11830h[i10];
            }
            i11++;
            i12 = i10;
            i10 = this.f11829g[i10];
        }
        return 0.0f;
    }

    @Override // i3.b.a
    public int b() {
        return this.f11823a;
    }

    @Override // i3.b.a
    public final void c(i iVar, float f10) {
        if (f10 == 0.0f) {
            a(iVar, true);
            return;
        }
        int i10 = this.f11831i;
        if (i10 == -1) {
            this.f11831i = 0;
            this.f11830h[0] = f10;
            this.f11828f[0] = iVar.f11884r;
            this.f11829g[0] = -1;
            iVar.B++;
            iVar.a(this.f11824b);
            this.f11823a++;
            if (this.f11833k) {
                return;
            }
            int i11 = this.f11832j + 1;
            this.f11832j = i11;
            int[] iArr = this.f11828f;
            if (i11 >= iArr.length) {
                this.f11833k = true;
                this.f11832j = iArr.length - 1;
                return;
            }
            return;
        }
        int i12 = -1;
        for (int i13 = 0; i10 != -1 && i13 < this.f11823a; i13++) {
            int i14 = this.f11828f[i10];
            int i15 = iVar.f11884r;
            if (i14 == i15) {
                this.f11830h[i10] = f10;
                return;
            }
            if (i14 < i15) {
                i12 = i10;
            }
            i10 = this.f11829g[i10];
        }
        int length = this.f11832j;
        int i16 = length + 1;
        if (this.f11833k) {
            int[] iArr2 = this.f11828f;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i16;
        }
        int[] iArr3 = this.f11828f;
        if (length >= iArr3.length && this.f11823a < iArr3.length) {
            int i17 = 0;
            while (true) {
                int[] iArr4 = this.f11828f;
                if (i17 >= iArr4.length) {
                    break;
                }
                if (iArr4[i17] == -1) {
                    length = i17;
                    break;
                }
                i17++;
            }
        }
        int[] iArr5 = this.f11828f;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i18 = this.f11826d * 2;
            this.f11826d = i18;
            this.f11833k = false;
            this.f11832j = length - 1;
            this.f11830h = Arrays.copyOf(this.f11830h, i18);
            this.f11828f = Arrays.copyOf(this.f11828f, this.f11826d);
            this.f11829g = Arrays.copyOf(this.f11829g, this.f11826d);
        }
        this.f11828f[length] = iVar.f11884r;
        this.f11830h[length] = f10;
        if (i12 != -1) {
            int[] iArr6 = this.f11829g;
            iArr6[length] = iArr6[i12];
            iArr6[i12] = length;
        } else {
            this.f11829g[length] = this.f11831i;
            this.f11831i = length;
        }
        iVar.B++;
        iVar.a(this.f11824b);
        int i19 = this.f11823a + 1;
        this.f11823a = i19;
        if (!this.f11833k) {
            this.f11832j++;
        }
        int[] iArr7 = this.f11828f;
        if (i19 >= iArr7.length) {
            this.f11833k = true;
        }
        if (this.f11832j >= iArr7.length) {
            this.f11833k = true;
            this.f11832j = iArr7.length - 1;
        }
    }

    @Override // i3.b.a
    public final void clear() {
        int i10 = this.f11831i;
        for (int i11 = 0; i10 != -1 && i11 < this.f11823a; i11++) {
            i iVar = this.f11825c.f11843d[this.f11828f[i10]];
            if (iVar != null) {
                iVar.i(this.f11824b);
            }
            i10 = this.f11829g[i10];
        }
        this.f11831i = -1;
        this.f11832j = -1;
        this.f11833k = false;
        this.f11823a = 0;
    }

    @Override // i3.b.a
    public i d(int i10) {
        int i11 = this.f11831i;
        for (int i12 = 0; i11 != -1 && i12 < this.f11823a; i12++) {
            if (i12 == i10) {
                return this.f11825c.f11843d[this.f11828f[i11]];
            }
            i11 = this.f11829g[i11];
        }
        return null;
    }

    @Override // i3.b.a
    public float e(b bVar, boolean z10) {
        float f10 = f(bVar.f11834a);
        a(bVar.f11834a, z10);
        b.a aVar = bVar.f11838e;
        int iB = aVar.b();
        for (int i10 = 0; i10 < iB; i10++) {
            i iVarD = aVar.d(i10);
            g(iVarD, aVar.f(iVarD) * f10, z10);
        }
        return f10;
    }

    @Override // i3.b.a
    public final float f(i iVar) {
        int i10 = this.f11831i;
        for (int i11 = 0; i10 != -1 && i11 < this.f11823a; i11++) {
            if (this.f11828f[i10] == iVar.f11884r) {
                return this.f11830h[i10];
            }
            i10 = this.f11829g[i10];
        }
        return 0.0f;
    }

    @Override // i3.b.a
    public void g(i iVar, float f10, boolean z10) {
        float f11 = f11822l;
        if (f10 <= (-f11) || f10 >= f11) {
            int i10 = this.f11831i;
            if (i10 == -1) {
                this.f11831i = 0;
                this.f11830h[0] = f10;
                this.f11828f[0] = iVar.f11884r;
                this.f11829g[0] = -1;
                iVar.B++;
                iVar.a(this.f11824b);
                this.f11823a++;
                if (this.f11833k) {
                    return;
                }
                int i11 = this.f11832j + 1;
                this.f11832j = i11;
                int[] iArr = this.f11828f;
                if (i11 >= iArr.length) {
                    this.f11833k = true;
                    this.f11832j = iArr.length - 1;
                    return;
                }
                return;
            }
            int i12 = -1;
            for (int i13 = 0; i10 != -1 && i13 < this.f11823a; i13++) {
                int i14 = this.f11828f[i10];
                int i15 = iVar.f11884r;
                if (i14 == i15) {
                    float[] fArr = this.f11830h;
                    float f12 = fArr[i10] + f10;
                    float f13 = f11822l;
                    if (f12 > (-f13) && f12 < f13) {
                        f12 = 0.0f;
                    }
                    fArr[i10] = f12;
                    if (f12 == 0.0f) {
                        if (i10 == this.f11831i) {
                            this.f11831i = this.f11829g[i10];
                        } else {
                            int[] iArr2 = this.f11829g;
                            iArr2[i12] = iArr2[i10];
                        }
                        if (z10) {
                            iVar.i(this.f11824b);
                        }
                        if (this.f11833k) {
                            this.f11832j = i10;
                        }
                        iVar.B--;
                        this.f11823a--;
                        return;
                    }
                    return;
                }
                if (i14 < i15) {
                    i12 = i10;
                }
                i10 = this.f11829g[i10];
            }
            int length = this.f11832j;
            int i16 = length + 1;
            if (this.f11833k) {
                int[] iArr3 = this.f11828f;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i16;
            }
            int[] iArr4 = this.f11828f;
            if (length >= iArr4.length && this.f11823a < iArr4.length) {
                int i17 = 0;
                while (true) {
                    int[] iArr5 = this.f11828f;
                    if (i17 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i17] == -1) {
                        length = i17;
                        break;
                    }
                    i17++;
                }
            }
            int[] iArr6 = this.f11828f;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i18 = this.f11826d * 2;
                this.f11826d = i18;
                this.f11833k = false;
                this.f11832j = length - 1;
                this.f11830h = Arrays.copyOf(this.f11830h, i18);
                this.f11828f = Arrays.copyOf(this.f11828f, this.f11826d);
                this.f11829g = Arrays.copyOf(this.f11829g, this.f11826d);
            }
            this.f11828f[length] = iVar.f11884r;
            this.f11830h[length] = f10;
            if (i12 != -1) {
                int[] iArr7 = this.f11829g;
                iArr7[length] = iArr7[i12];
                iArr7[i12] = length;
            } else {
                this.f11829g[length] = this.f11831i;
                this.f11831i = length;
            }
            iVar.B++;
            iVar.a(this.f11824b);
            this.f11823a++;
            if (!this.f11833k) {
                this.f11832j++;
            }
            int i19 = this.f11832j;
            int[] iArr8 = this.f11828f;
            if (i19 >= iArr8.length) {
                this.f11833k = true;
                this.f11832j = iArr8.length - 1;
            }
        }
    }

    @Override // i3.b.a
    public void h() {
        int i10 = this.f11831i;
        for (int i11 = 0; i10 != -1 && i11 < this.f11823a; i11++) {
            float[] fArr = this.f11830h;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.f11829g[i10];
        }
    }

    @Override // i3.b.a
    public float i(int i10) {
        int i11 = this.f11831i;
        for (int i12 = 0; i11 != -1 && i12 < this.f11823a; i12++) {
            if (i12 == i10) {
                return this.f11830h[i11];
            }
            i11 = this.f11829g[i11];
        }
        return 0.0f;
    }

    @Override // i3.b.a
    public boolean j(i iVar) {
        int i10 = this.f11831i;
        if (i10 == -1) {
            return false;
        }
        for (int i11 = 0; i10 != -1 && i11 < this.f11823a; i11++) {
            if (this.f11828f[i10] == iVar.f11884r) {
                return true;
            }
            i10 = this.f11829g[i10];
        }
        return false;
    }

    @Override // i3.b.a
    public void k(float f10) {
        int i10 = this.f11831i;
        for (int i11 = 0; i10 != -1 && i11 < this.f11823a; i11++) {
            float[] fArr = this.f11830h;
            fArr[i10] = fArr[i10] / f10;
            i10 = this.f11829g[i10];
        }
    }

    public String toString() {
        int i10 = this.f11831i;
        String str = "";
        for (int i11 = 0; i10 != -1 && i11 < this.f11823a; i11++) {
            str = ((str + " -> ") + this.f11830h[i10] + " : ") + this.f11825c.f11843d[this.f11828f[i10]];
            i10 = this.f11829g[i10];
        }
        return str;
    }
}

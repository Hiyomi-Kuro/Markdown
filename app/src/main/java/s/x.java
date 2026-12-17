package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a[][] f17894a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f17895b = true;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f17896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f17897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f17898c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f17899d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final float f17900e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final float f17901f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private float f17902g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private float f17903h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private float f17904i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final float[] f17905j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final float f17906k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final float f17907l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final float f17908m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final float f17909n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final float f17910o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public final boolean f17911p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final float f17912q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public final float f17913r;

        public a(int i10, float f10, float f11, float f12, float f13, float f14, float f15) {
            this.f17896a = f10;
            this.f17897b = f11;
            this.f17898c = f12;
            this.f17899d = f13;
            this.f17900e = f14;
            this.f17901f = f15;
            float f16 = f14 - f12;
            float f17 = f15 - f13;
            boolean z10 = true;
            boolean z11 = i10 == 1 || (i10 == 4 ? f17 > 0.0f : !(i10 != 5 || f17 >= 0.0f));
            float f18 = z11 ? -1.0f : 1.0f;
            this.f17908m = f18;
            float f19 = 1 / (f11 - f10);
            this.f17906k = f19;
            this.f17905j = new float[101];
            boolean z12 = i10 == 3;
            if (z12 || Math.abs(f16) < 0.001f || Math.abs(f17) < 0.001f) {
                float fHypot = (float) Math.hypot(f17, f16);
                this.f17902g = fHypot;
                this.f17907l = fHypot * f19;
                this.f17912q = f16 * f19;
                this.f17913r = f17 * f19;
                this.f17909n = Float.NaN;
                this.f17910o = Float.NaN;
            } else {
                this.f17909n = f16 * f18;
                this.f17910o = f17 * (-f18);
                this.f17912q = z11 ? f14 : f12;
                this.f17913r = z11 ? f13 : f15;
                c(f12, f13, f14, f15);
                this.f17907l = this.f17902g * f19;
                z10 = z12;
            }
            this.f17911p = z10;
        }

        private final float j(float f10) {
            if (f10 <= 0.0f) {
                return 0.0f;
            }
            if (f10 >= 1.0f) {
                return 1.0f;
            }
            float f11 = f10 * 100;
            int i10 = (int) f11;
            float f12 = f11 - i10;
            float[] fArr = this.f17905j;
            float f13 = fArr[i10];
            return f13 + (f12 * (fArr[i10 + 1] - f13));
        }

        public final void c(float f10, float f11, float f12, float f13) {
            float f14;
            float f15;
            float fHypot;
            float f16 = f12 - f10;
            float f17 = f11 - f13;
            float[] fArr = y.a();
            int length = fArr.length - 1;
            float f18 = length;
            float[] fArr2 = this.f17905j;
            if (1 <= length) {
                float f19 = f17;
                int i10 = 1;
                fHypot = 0.0f;
                float f20 = 0.0f;
                while (true) {
                    f15 = 0.0f;
                    double radians = (float) Math.toRadians((((double) i10) * 90.0d) / ((double) length));
                    float fSin = ((float) Math.sin(radians)) * f16;
                    float fCos = ((float) Math.cos(radians)) * f17;
                    f14 = f18;
                    fHypot += (float) Math.hypot(fSin - f20, fCos - f19);
                    fArr[i10] = fHypot;
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                    f19 = fCos;
                    f18 = f14;
                    f20 = fSin;
                }
            } else {
                f14 = f18;
                f15 = 0.0f;
                fHypot = 0.0f;
            }
            this.f17902g = fHypot;
            if (1 <= length) {
                int i11 = 1;
                while (true) {
                    fArr[i11] = fArr[i11] / fHypot;
                    if (i11 == length) {
                        break;
                    } else {
                        i11++;
                    }
                }
            }
            int length2 = fArr2.length;
            for (int i12 = 0; i12 < length2; i12++) {
                float f21 = i12 / 100.0f;
                int iF = z8.n.f(fArr, f21, 0, 0, 6, null);
                if (iF >= 0) {
                    fArr2[i12] = iF / f14;
                } else {
                    if (iF == -1) {
                        fArr2[i12] = f15;
                    } else {
                        int i13 = -iF;
                        int i14 = i13 - 2;
                        float f22 = i14;
                        float f23 = fArr[i14];
                        fArr2[i12] = (f22 + ((f21 - f23) / (fArr[i13 - 1] - f23))) / f14;
                    }
                }
            }
        }

        public final float d() {
            float f10 = this.f17909n * this.f17904i;
            return f10 * this.f17908m * (this.f17907l / ((float) Math.hypot(f10, (-this.f17910o) * this.f17903h)));
        }

        public final float e() {
            float f10 = this.f17909n * this.f17904i;
            float f11 = (-this.f17910o) * this.f17903h;
            return f11 * this.f17908m * (this.f17907l / ((float) Math.hypot(f10, f11)));
        }

        public final float f(float f10) {
            float f11 = (f10 - this.f17896a) * this.f17906k;
            float f12 = this.f17898c;
            return f12 + (f11 * (this.f17900e - f12));
        }

        public final float g(float f10) {
            float f11 = (f10 - this.f17896a) * this.f17906k;
            float f12 = this.f17899d;
            return f12 + (f11 * (this.f17901f - f12));
        }

        public final float h() {
            return this.f17896a;
        }

        public final float i() {
            return this.f17897b;
        }

        public final void k(float f10) {
            double dJ = j((this.f17908m == -1.0f ? this.f17897b - f10 : f10 - this.f17896a) * this.f17906k) * 1.5707964f;
            this.f17903h = (float) Math.sin(dJ);
            this.f17904i = (float) Math.cos(dJ);
        }
    }

    public x(int[] iArr, float[] fArr, float[][] fArr2) {
        int i10;
        int i11 = 1;
        int length = fArr.length - 1;
        a[][] aVarArr = new a[length][];
        int i12 = 0;
        int i13 = 1;
        int i14 = 1;
        while (i12 < length) {
            int i15 = iArr[i12];
            if (i15 == 0) {
                i10 = 3;
            } else if (i15 == i11) {
                i13 = 1;
                i10 = 1;
            } else if (i15 == 2) {
                i13 = 2;
                i10 = 2;
            } else if (i15 != 3) {
                i10 = i15 != 4 ? i15 != 5 ? i14 : 5 : 4;
            } else {
                i13 = i13 == i11 ? 2 : 1;
                i10 = i13;
            }
            float[] fArr3 = fArr2[i12];
            int i16 = i12 + 1;
            float[] fArr4 = fArr2[i16];
            float f10 = fArr[i12];
            float f11 = fArr[i16];
            int length2 = (fArr3.length % 2) + (fArr3.length / 2);
            a[] aVarArr2 = new a[length2];
            int i17 = 0;
            while (i17 < length2) {
                int i18 = i17 * 2;
                int i19 = i17;
                int i20 = i18 + 1;
                aVarArr2[i19] = new a(i10, f10, f11, fArr3[i18], fArr3[i20], fArr4[i18], fArr4[i20]);
                i17 = i19 + 1;
            }
            aVarArr[i12] = aVarArr2;
            i12 = i16;
            i14 = i10;
            i11 = 1;
        }
        this.f17894a = aVarArr;
    }

    public final void a(float f10, float[] fArr) {
        a[][] aVarArr = this.f17894a;
        int length = aVarArr.length - 1;
        int i10 = 0;
        float fH = aVarArr[0][0].h();
        float fI = aVarArr[length][0].i();
        int length2 = fArr.length;
        if (!this.f17895b) {
            f10 = Math.min(Math.max(f10, fH), fI);
        } else if (f10 < fH || f10 > fI) {
            if (f10 > fI) {
                fH = fI;
            } else {
                length = 0;
            }
            float f11 = f10 - fH;
            int i11 = 0;
            while (i10 < length2 - 1) {
                a aVar = aVarArr[length][i11];
                if (aVar.f17911p) {
                    fArr[i10] = aVar.f(fH) + (aVar.f17912q * f11);
                    fArr[i10 + 1] = aVar.g(fH) + (aVar.f17913r * f11);
                } else {
                    aVar.k(fH);
                    fArr[i10] = aVar.f17912q + (aVar.f17909n * aVar.f17903h) + (aVar.d() * f11);
                    fArr[i10 + 1] = aVar.f17913r + (aVar.f17910o * aVar.f17904i) + (aVar.e() * f11);
                }
                i10 += 2;
                i11++;
            }
            return;
        }
        boolean z10 = false;
        for (a[] aVarArr2 : aVarArr) {
            int i12 = 0;
            int i13 = 0;
            while (i12 < length2 - 1) {
                a aVar2 = aVarArr2[i13];
                if (f10 <= aVar2.i()) {
                    if (aVar2.f17911p) {
                        fArr[i12] = aVar2.f(f10);
                        fArr[i12 + 1] = aVar2.g(f10);
                    } else {
                        aVar2.k(f10);
                        fArr[i12] = aVar2.f17912q + (aVar2.f17909n * aVar2.f17903h);
                        fArr[i12 + 1] = aVar2.f17913r + (aVar2.f17910o * aVar2.f17904i);
                    }
                    z10 = true;
                }
                i12 += 2;
                i13++;
            }
            if (z10) {
                return;
            }
        }
    }

    public final void b(float f10, float[] fArr) {
        a[][] aVarArr = this.f17894a;
        float fH = aVarArr[0][0].h();
        float fI = aVarArr[aVarArr.length - 1][0].i();
        if (f10 < fH) {
            f10 = fH;
        }
        if (f10 <= fI) {
            fI = f10;
        }
        int length = fArr.length;
        boolean z10 = false;
        for (a[] aVarArr2 : aVarArr) {
            int i10 = 0;
            int i11 = 0;
            while (i10 < length - 1) {
                a aVar = aVarArr2[i11];
                if (fI <= aVar.i()) {
                    if (aVar.f17911p) {
                        fArr[i10] = aVar.f17912q;
                        fArr[i10 + 1] = aVar.f17913r;
                    } else {
                        aVar.k(fI);
                        fArr[i10] = aVar.d();
                        fArr[i10 + 1] = aVar.e();
                    }
                    z10 = true;
                }
                i10 += 2;
                i11++;
            }
            if (z10) {
                return;
            }
        }
    }
}

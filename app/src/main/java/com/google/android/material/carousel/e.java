package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f7984b = {1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f7985c = {1, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f7986d = {0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7987a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f7988a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        float f7989b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f7990c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f7991d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        float f7992e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        float f7993f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final int f7994g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final float f7995h;

        a(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
            this.f7988a = i10;
            this.f7989b = x3.a.a(f10, f11, f12);
            this.f7990c = i11;
            this.f7992e = f13;
            this.f7991d = i12;
            this.f7993f = f14;
            this.f7994g = i13;
            c(f15, f11, f12, f14);
            this.f7995h = b(f14);
        }

        private float a(float f10, int i10, float f11, int i11, int i12) {
            if (i10 <= 0) {
                f11 = 0.0f;
            }
            float f12 = i11 / 2.0f;
            return (f10 - ((i10 + f12) * f11)) / (i12 + f12);
        }

        private float b(float f10) {
            if (e()) {
                return Math.abs(f10 - this.f7993f) * this.f7988a;
            }
            return Float.MAX_VALUE;
        }

        private void c(float f10, float f11, float f12, float f13) {
            float fD = f10 - d();
            int i10 = this.f7990c;
            if (i10 > 0 && fD > 0.0f) {
                float f14 = this.f7989b;
                this.f7989b = f14 + Math.min(fD / i10, f12 - f14);
            } else if (i10 > 0 && fD < 0.0f) {
                float f15 = this.f7989b;
                this.f7989b = f15 + Math.max(fD / i10, f11 - f15);
            }
            float fA = a(f10, this.f7990c, this.f7989b, this.f7991d, this.f7994g);
            this.f7993f = fA;
            float f16 = (this.f7989b + fA) / 2.0f;
            this.f7992e = f16;
            int i11 = this.f7991d;
            if (i11 <= 0 || fA == f13) {
                return;
            }
            float f17 = (f13 - fA) * this.f7994g;
            float fMin = Math.min(Math.abs(f17), f16 * 0.1f * i11);
            if (f17 > 0.0f) {
                this.f7992e -= fMin / this.f7991d;
                this.f7993f += fMin / this.f7994g;
            } else {
                this.f7992e += fMin / this.f7991d;
                this.f7993f -= fMin / this.f7994g;
            }
        }

        private float d() {
            return (this.f7993f * this.f7994g) + (this.f7992e * this.f7991d) + (this.f7989b * this.f7990c);
        }

        private boolean e() {
            int i10 = this.f7994g;
            if (i10 <= 0 || this.f7990c <= 0 || this.f7991d <= 0) {
                return i10 <= 0 || this.f7990c <= 0 || this.f7993f > this.f7989b;
            }
            float f10 = this.f7993f;
            float f11 = this.f7992e;
            return f10 > f11 && f11 > this.f7989b;
        }

        public String toString() {
            return "Arrangement [priority=" + this.f7988a + ", smallCount=" + this.f7990c + ", smallSize=" + this.f7989b + ", mediumCount=" + this.f7991d + ", mediumSize=" + this.f7992e + ", largeCount=" + this.f7994g + ", largeSize=" + this.f7993f + ", cost=" + this.f7995h + "]";
        }
    }

    public e() {
        this(false);
    }

    private static a c(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        a aVar = null;
        int i10 = 1;
        for (int i11 : iArr3) {
            int length = iArr2.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr2[i12];
                int length2 = iArr.length;
                int i14 = 0;
                while (i14 < length2) {
                    int i15 = length;
                    int i16 = i12;
                    int i17 = i10;
                    int i18 = length2;
                    int i19 = i14;
                    a aVar2 = new a(i17, f11, f12, f13, iArr[i14], f14, i13, f15, i11, f10);
                    if (aVar == null || aVar2.f7995h < aVar.f7995h) {
                        if (aVar2.f7995h == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    int i20 = i17 + 1;
                    i14 = i19 + 1;
                    i12 = i16;
                    i10 = i20;
                    length = i15;
                    length2 = i18;
                }
                i12++;
                i10 = i10;
                length = length;
            }
        }
        return aVar;
    }

    private float d(Context context) {
        return context.getResources().getDimension(p7.c.f16200g);
    }

    private float e(Context context) {
        return context.getResources().getDimension(p7.c.f16201h);
    }

    private float f(Context context) {
        return context.getResources().getDimension(p7.c.f16202i);
    }

    private static int g(int[] iArr) {
        int i10 = IntCompanionObject.MIN_VALUE;
        for (int i11 : iArr) {
            if (i11 > i10) {
                i10 = i11;
            }
        }
        return i10;
    }

    @Override // com.google.android.material.carousel.b
    c b(com.google.android.material.carousel.a aVar, View view) {
        float fA = aVar.a();
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        float f10 = ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        float f11 = f(view.getContext()) + f10;
        float fE = e(view.getContext()) + f10;
        float measuredWidth = view.getMeasuredWidth();
        float fMin = Math.min(measuredWidth + f10, fA);
        float fA2 = x3.a.a((measuredWidth / 3.0f) + f10, f(view.getContext()) + f10, e(view.getContext()) + f10);
        float f12 = (fMin + fA2) / 2.0f;
        int[] iArr = f7984b;
        int[] iArr2 = this.f7987a ? f7986d : f7985c;
        int iMax = (int) Math.max(1.0d, Math.floor(((fA - (g(iArr2) * f12)) - (g(iArr) * fE)) / fMin));
        int iCeil = (int) Math.ceil(fA / fMin);
        int i10 = (iCeil - iMax) + 1;
        int[] iArr3 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr3[i11] = iCeil - i11;
        }
        a aVarC = c(fA, fA2, f11, fE, iArr, f12, iArr2, fMin, iArr3);
        float fD = d(view.getContext()) + f10;
        float f13 = fD / 2.0f;
        float f14 = 0.0f - f13;
        float f15 = (aVarC.f7993f / 2.0f) + 0.0f;
        float fMax = Math.max(0, aVarC.f7994g - 1);
        float f16 = aVarC.f7993f;
        float f17 = f15 + (fMax * f16);
        float f18 = (f16 / 2.0f) + f17;
        int i12 = aVarC.f7991d;
        if (i12 > 0) {
            f17 = (aVarC.f7992e / 2.0f) + f18;
        }
        if (i12 > 0) {
            f18 = (aVarC.f7992e / 2.0f) + f17;
        }
        float f19 = aVarC.f7990c > 0 ? f18 + (aVarC.f7989b / 2.0f) : f17;
        float fA3 = aVar.a() + f13;
        float fA4 = b.a(fD, aVarC.f7993f, f10);
        float fA5 = b.a(aVarC.f7989b, aVarC.f7993f, f10);
        float fA6 = b.a(aVarC.f7992e, aVarC.f7993f, f10);
        c.b bVarD = new c.b(aVarC.f7993f).a(f14, fA4, fD).d(f15, 0.0f, aVarC.f7993f, aVarC.f7994g, true);
        if (aVarC.f7991d > 0) {
            bVarD.a(f17, fA6, aVarC.f7992e);
        }
        int i13 = aVarC.f7990c;
        if (i13 > 0) {
            bVarD.c(f19, fA5, aVarC.f7989b, i13);
        }
        bVarD.a(fA3, fA4, fD);
        return bVarD.e();
    }

    public e(boolean z10) {
        this.f7987a = z10;
    }
}

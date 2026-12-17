package r;

import s.b0;
import s.d0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void b(float[] fArr, float[] fArr2, int i10) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18 = 0.0f;
        float f19 = 0.0f;
        int i11 = 0;
        while (true) {
            float f20 = 1.0f;
            if (i11 >= i10) {
                fArr2[i10] = 1.0f;
                fArr[i10] = 1.0f;
                return;
            }
            float f21 = (float) i11 / i10;
            float f22 = 1.0f;
            while (true) {
                f10 = ((f22 - f18) / 2.0f) + f18;
                f11 = f20 - f10;
                f12 = f10 * 3.0f * f11;
                f13 = f10 * f10 * f10;
                float f23 = (((f11 * 0.175f) + (f10 * 0.35000002f)) * f12) + f13;
                if (Math.abs(f23 - f21) < 1.0E-5d) {
                    break;
                }
                if (f23 > f21) {
                    f22 = f10;
                } else {
                    f18 = f10;
                }
                f20 = 1.0f;
            }
            float f24 = 0.5f;
            fArr[i11] = (f12 * ((f11 * 0.5f) + f10)) + f13;
            float f25 = 1.0f;
            while (true) {
                f14 = ((f25 - f19) / 2.0f) + f19;
                f15 = 1.0f - f14;
                f16 = f14 * 3.0f * f15;
                f17 = f14 * f14 * f14;
                float f26 = (((f15 * f24) + f14) * f16) + f17;
                float f27 = f21;
                if (Math.abs(f26 - f21) >= 1.0E-5d) {
                    if (f26 > f27) {
                        f25 = f14;
                    } else {
                        f19 = f14;
                    }
                    f21 = f27;
                    f24 = 0.5f;
                } else break;
            }
            fArr2[i11] = (f16 * ((f15 * 0.175f) + (f14 * 0.35000002f))) + f17;
            i11++;
        }
    }

    public static final b0 c(f3.e eVar) {
        return d0.a(new g(eVar));
    }
}

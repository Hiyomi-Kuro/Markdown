package r1;

import kotlin.KotlinVersion;
import kotlin.io.ConstantsKt;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class p1 {
    /* JADX WARN: Code duplicated, block: B:102:0x014c  */
    /* JADX WARN: Code duplicated, block: B:103:0x014e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0154  */
    /* JADX WARN: Code duplicated, block: B:107:0x015e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0176  */
    /* JADX WARN: Code duplicated, block: B:116:0x017d  */
    /* JADX WARN: Code duplicated, block: B:119:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x018c  */
    /* JADX WARN: Code duplicated, block: B:122:0x0192  */
    /* JADX WARN: Code duplicated, block: B:124:0x0196  */
    /* JADX WARN: Code duplicated, block: B:125:0x019a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x019c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:127:0x019e  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:131:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:132:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:134:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:136:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:141:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:145:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:81:0x0113  */
    /* JADX WARN: Code duplicated, block: B:85:0x011a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0128 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x012a  */
    /* JADX WARN: Code duplicated, block: B:90:0x012d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0131  */
    /* JADX WARN: Code duplicated, block: B:94:0x0135  */
    /* JADX WARN: Code duplicated, block: B:95:0x0139 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x013d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0146  */
    public static final long a(float f10, float f11, float f12, float f13, s1.c cVar) {
        if (cVar.g()) {
            float f15 = f13 < 0.0f ? 0.0f : f13;
            if (f15 > 1.0f) {
                f15 = 1.0f;
            }
            int i29 = ((int) ((f15 * 255.0f) + 0.5f)) << 24;
            float f16 = f10 < 0.0f ? 0.0f : f10;
            if (f16 > 1.0f) {
                f16 = 1.0f;
            }
            int i30 = i29 | (((int) ((f16 * 255.0f) + 0.5f)) << 16);
            float f17 = f11 < 0.0f ? 0.0f : f11;
            if (f17 > 1.0f) {
                f17 = 1.0f;
            }
            int i31 = i30 | (((int) ((f17 * 255.0f) + 0.5f)) << 8);
            float f18 = f12 >= 0.0f ? f12 : 0.0f;
            return o1.h(y8.h0.f(y8.h0.f(i31 | ((int) (((f18 <= 1.0f ? f18 : 1.0f) * 255.0f) + 0.5f))) << 32));
        }
        if (cVar.a() != 3) {
            b3.a("Color only works with ColorSpaces with 3 components");
        }
        int iB = cVar.b();
        if (iB == -1) {
            b3.a("Unknown color space, please use a color space in ColorSpaces");
        }

        float fD3 = cVar.d(0);
        float fC3 = cVar.c(0);
        if (f10 >= fD3) {
            fD3 = f10;
        }
        if (fD3 <= fC3) {
            fC3 = fD3;
        }
        short s10 = (short) __nativeFloatToHalfBits(fC3);

        float fD = cVar.d(1);
        float fC = cVar.c(1);
        if (f11 >= fD) {
            fD = f11;
        }
        if (fD <= fC) {
            fC = fD;
        }
        short s11 = (short) __nativeFloatToHalfBits(fC);

        float fD2 = cVar.d(2);
        float fC2 = cVar.c(2);
        if (f12 >= fD2) {
            fD2 = f12;
        }
        if (fD2 <= fC2) {
            fC2 = fD2;
        }
        short s12 = (short) __nativeFloatToHalfBits(fC2);

        float f14 = f13 >= 0.0f ? f13 : 0.0f;
        int iAlpha = (int) (((f14 <= 1.0f ? f14 : 1.0f) * 1023.0f) + 0.5f);
        long packed = (((long) iB) & 63L)
                | ((((long) s10) & 65535L) << 48)
                | ((((long) s11) & 65535L) << 32)
                | ((((long) s12) & 65535L) << 16)
                | ((((long) iAlpha) & 1023L) << 6);
        return o1.h(y8.h0.f(packed));
    }

    public static final long b(int i10) {
        return o1.h(y8.h0.f(y8.h0.f(i10) << 32));
    }

    public static final long c(int i10, int i11, int i12, int i13) {
        return b(((i10 & KotlinVersion.MAX_COMPONENT_VALUE) << 16) | ((i13 & KotlinVersion.MAX_COMPONENT_VALUE) << 24) | ((i11 & KotlinVersion.MAX_COMPONENT_VALUE) << 8) | (i12 & KotlinVersion.MAX_COMPONENT_VALUE));
    }

    public static final long d(long j10) {
        return o1.h(y8.h0.f(j10 << 32));
    }

    public static /* synthetic */ long e(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            i13 = KotlinVersion.MAX_COMPONENT_VALUE;
        }
        return c(i10, i11, i12, i13);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:65:0x0109  */
    /* JADX WARN: Code duplicated, block: B:68:0x0110  */
    /* JADX WARN: Code duplicated, block: B:70:0x0116  */
    /* JADX WARN: Code duplicated, block: B:72:0x0120  */
    public static final long f(float f10, float f11, float f12, float f13, s1.c cVar) {
        if (cVar.g()) {
            return o1.h(y8.h0.f(y8.h0.f((((((int) ((f13 * 255.0f) + 0.5f)) << 24) | (((int) ((f10 * 255.0f) + 0.5f)) << 16)) | (((int) ((f11 * 255.0f) + 0.5f)) << 8)) | ((int) ((255.0f * f12) + 0.5f))) << 32));
        }
        short s10 = (short) __nativeFloatToHalfBits(f10);
        short s11 = (short) __nativeFloatToHalfBits(f11);
        short s12 = (short) __nativeFloatToHalfBits(f12);
        int iAlpha = (int) ((Math.max(0.0f, Math.min(f13, 1.0f)) * 1023.0f) + 0.5f);
        int iB = cVar.b();
        long packed = ((((long) s12) & 65535L) << 16)
                | ((((long) s10) & 65535L) << 48)
                | ((((long) s11) & 65535L) << 32)
                | ((((long) iAlpha) & 1023L) << 6)
                | (((long) iB) & 63L);
        return o1.h(y8.h0.f(packed));
    }

    public static final long g(long j10, long j11) {
        long jI = o1.i(j10, o1.p(j11));
        float fN = o1.n(j11);
        float fN2 = o1.n(jI);
        float f10 = 1.0f - fN2;
        float f11 = (fN * f10) + fN2;
        return f(f11 == 0.0f ? 0.0f : ((o1.r(jI) * fN2) + ((o1.r(j11) * fN) * f10)) / f11, f11 == 0.0f ? 0.0f : ((o1.q(jI) * fN2) + ((o1.q(j11) * fN) * f10)) / f11, f11 != 0.0f ? ((o1.o(jI) * fN2) + ((o1.o(j11) * fN) * f10)) / f11 : 0.0f, f11, o1.p(j11));
    }

    public static final long h(long j10, long j11, float f10) {
        s1.c cVarD = s1.k.f18063a.D();
        long jI = o1.i(j10, cVarD);
        long jI2 = o1.i(j11, cVarD);
        float fN = o1.n(jI);
        float fR = o1.r(jI);
        float fQ = o1.q(jI);
        float fO = o1.o(jI);
        float fN2 = o1.n(jI2);
        float fR2 = o1.r(jI2);
        float fQ2 = o1.q(jI2);
        float fO2 = o1.o(jI2);
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 > 1.0f) {
            f10 = 1.0f;
        }
        return o1.i(f(migration.probe.alias.__NativeAliasRootH3B.b(fR, fR2, f10), migration.probe.alias.__NativeAliasRootH3B.b(fQ, fQ2, f10), migration.probe.alias.__NativeAliasRootH3B.b(fO, fO2, f10), migration.probe.alias.__NativeAliasRootH3B.b(fN, fN2, f10), cVarD), o1.p(j11));
    }

    public static final int i(long j10) {
        return (int) y8.h0.f(o1.i(j10, s1.k.f18063a.G()) >>> 32);
    }
    private static int __nativeFloatToHalfBits(float value) {
        int floatBits = Float.floatToRawIntBits(value);
        int sign = floatBits >>> 31;
        int exponent = (floatBits >>> 23) & 255;
        int mantissa = floatBits & 8388607;
        int halfExponent;
        if (exponent == 255) {
            mantissa = mantissa != 0 ? 512 : 0;
            halfExponent = 31;
        } else {
            halfExponent = exponent - 112;
            if (halfExponent >= 31) {
                mantissa = 0;
                halfExponent = 49;
            } else if (halfExponent <= 0) {
                if (halfExponent >= -10) {
                    mantissa = (mantissa | 8388608) >> (1 - halfExponent);
                    if ((mantissa & 4096) != 0) {
                        mantissa += 8192;
                    }
                    mantissa >>= 13;
                } else {
                    mantissa = 0;
                }
                halfExponent = 0;
            } else {
                mantissa >>= 13;
                if ((floatBits & 4096) != 0) {
                    return ((((halfExponent << 10) | mantissa) + 1) | (sign << 15));
                }
            }
        }
        return mantissa | (sign << 15) | (halfExponent << 10);
    }

}

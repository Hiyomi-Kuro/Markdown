package f3;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class d {
    public static int a(e eVar, float f10) {
        float fR0 = eVar.R0(f10);
        return Float.isInfinite(fR0) ? IntCompanionObject.MAX_VALUE : Math.round(fR0);
    }

    public static float b(e eVar, float f10) {
        return i.m(f10 / eVar.getDensity());
    }

    public static float c(e eVar, int i10) {
        return i.m(i10 / eVar.getDensity());
    }

    public static long d(e eVar, long j10) {
        return j10 != 9205357640488583168L ? j.a(eVar.C0(Float.intBitsToFloat((int) (j10 >> 32))), eVar.C0(Float.intBitsToFloat((int) (j10 & 4294967295L)))) : l.f10001b.a();
    }

    public static float e(e eVar, long j10) {
        if (!z.g(x.g(j10), z.f10027b.b())) {
            o.b("Only Sp can convert to Px");
        }
        return eVar.R0(eVar.j0(j10));
    }

    public static float f(e eVar, float f10) {
        return f10 * eVar.getDensity();
    }

    public static long g(e eVar, long j10) {
        if (j10 == 9205357640488583168L) {
            return q1.k.f16627b.a();
        }
        float fR0 = eVar.R0(l.h(j10));
        float fR1 = eVar.R0(l.g(j10));
        return q1.k.d((((long) Float.floatToRawIntBits(fR0)) << 32) | (((long) Float.floatToRawIntBits(fR1)) & 4294967295L));
    }

    public static long h(e eVar, float f10) {
        return eVar.Z(eVar.C0(f10));
    }
}

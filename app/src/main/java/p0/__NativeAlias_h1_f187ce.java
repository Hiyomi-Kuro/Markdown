package p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_h1_f187ce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f15554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f15555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final q2.a0 f15556c = new q2.a0("SelectionHandleInfo", (l9.p) null, 2, (m9.k) null);

    static {
        float f10 = 25;
        f15554a = f3.i.m(f10);
        f15555b = f3.i.m(f10);
    }

    public static final long a(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        return q1.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) - 1.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32));
    }

    public static final float b() {
        return f15555b;
    }

    public static final float c() {
        return f15554a;
    }

    public static final q2.a0 d() {
        return f15556c;
    }

    public static final boolean e(e3.i iVar, boolean z10) {
        if (iVar != e3.i.Ltr || z10) {
            return iVar == e3.i.Rtl && z10;
        }
        return true;
    }

    public static final boolean f(boolean z10, e3.i iVar, boolean z11) {
        if (z10) {
            return e(iVar, z11);
        }
        return !e(iVar, z11);
    }
}

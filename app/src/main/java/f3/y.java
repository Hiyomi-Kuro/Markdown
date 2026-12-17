package f3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public static final long a(float f10, long j10) {
        return h(j10, f10);
    }

    public static final void b(long j10) {
        if (x.f(j10) == 0) {
            o.a("Cannot perform operation for Unspecified type.");
        }
    }

    public static final void c(long j10, long j11) {
        if (!((x.f(j10) == 0 || x.f(j11) == 0) ? false : true)) {
            o.a("Cannot perform operation for Unspecified type.");
        }
        if (z.g(x.g(j10), x.g(j11))) {
            return;
        }
        o.a("Cannot perform operation for " + ((Object) z.i(x.g(j10))) + " and " + ((Object) z.i(x.g(j11))));
    }

    public static final long d(double d10) {
        return h(4294967296L, (float) d10);
    }

    public static final long e(float f10) {
        return h(4294967296L, f10);
    }

    public static final long f(int i10) {
        return h(4294967296L, i10);
    }

    public static final long g(long j10, long j11, float f10) {
        c(j10, j11);
        return h(x.f(j10), h3.b.b(x.h(j10), x.h(j11), f10));
    }

    public static final long h(long j10, float f10) {
        return x.c(j10 | (((long) Float.floatToRawIntBits(f10)) & 4294967295L));
    }
}

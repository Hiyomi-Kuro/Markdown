package t2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class w2 {
    public static final long a(int i10) {
        return b(i10, i10);
    }

    public static final long b(int i10, int i11) {
        return t2.v2.c(d(i10, i11));
    }

    public static final long c(long j10, int i10, int i11) {
        int iN = t2.v2.n(j10);
        if (iN < i10) {
            iN = i10;
        }
        if (iN > i11) {
            iN = i11;
        }
        int i12 = t2.v2.i(j10);
        if (i12 >= i10) {
            i10 = i12;
        }
        if (i10 <= i11) {
            i11 = i10;
        }
        return (iN == t2.v2.n(j10) && i11 == t2.v2.i(j10)) ? j10 : b(iN, i11);
    }

    private static final long d(int i10, int i11) {
        if (!(i10 >= 0 && i11 >= 0)) {
            __nativeprobe.T2ErrorBridge.illegalArgument("start and end cannot be negative. [start: " + i10 + ", end: " + i11 + ']');
        }
        return (((long) i11) & 4294967295L) | (((long) i10) << 32);
    }

    public static final String e(CharSequence charSequence, long j10) {
        return charSequence.subSequence(t2.v2.l(j10), t2.v2.k(j10)).toString();
    }
}

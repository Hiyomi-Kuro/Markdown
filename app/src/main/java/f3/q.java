package f3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public static final long a(long j10, long j11) {
        return q1.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32)) - p.g(j11))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) - p.h(j11))) & 4294967295L));
    }

    public static final long b(long j10, long j11) {
        return q1.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 >> 32)) + p.g(j11))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) + p.h(j11))) & 4294967295L));
    }

    public static final long c(long j10) {
        int iRound = Math.round(Float.intBitsToFloat((int) (j10 >> 32)));
        return p.d((((long) Math.round(Float.intBitsToFloat((int) (j10 & 4294967295L)))) & 4294967295L) | (((long) iRound) << 32));
    }
}

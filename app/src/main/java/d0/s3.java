package d0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s3 {
    /* JADX INFO: Access modifiers changed from: private */
    public static final long b(long j10, q1.g gVar) {
        float fI;
        float fE;
        int i10 = (int) (j10 >> 32);
        if (Float.intBitsToFloat(i10) < gVar.h()) {
            fI = gVar.h();
        } else {
            fI = Float.intBitsToFloat(i10) > gVar.i() ? gVar.i() : Float.intBitsToFloat(i10);
        }
        int i11 = (int) (j10 & 4294967295L);
        if (Float.intBitsToFloat(i11) < gVar.k()) {
            fE = gVar.k();
        } else {
            fE = Float.intBitsToFloat(i11) > gVar.e() ? gVar.e() : Float.intBitsToFloat(i11);
        }
        return q1.e.e((((long) Float.floatToRawIntBits(fI)) << 32) | (((long) Float.floatToRawIntBits(fE)) & 4294967295L));
    }
}

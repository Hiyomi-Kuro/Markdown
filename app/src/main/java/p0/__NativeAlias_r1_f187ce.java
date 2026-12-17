package p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class __NativeAlias_r1_f187ce {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final q1.g f15727a = new q1.g(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    public static final boolean a(q1.g gVar, long j10) {
        float fH = gVar.h();
        float fI = gVar.i();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        if (fH > fIntBitsToFloat || fIntBitsToFloat > fI) {
            return false;
        }
        float fK = gVar.k();
        float fE = gVar.e();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        return fK <= fIntBitsToFloat2 && fIntBitsToFloat2 <= fE;
    }

    public static final q1.g b(h2.q qVar) {
        q1.g gVarC = h2.r.c(qVar);
        return q1.h.a(qVar.W(gVarC.l()), qVar.W(gVarC.f()));
    }
}

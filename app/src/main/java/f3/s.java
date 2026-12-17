package f3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    public static final r a(long j10, long j11) {
        return new r(p.g(j10), p.h(j10), p.g(j10) + ((int) (j11 >> 32)), p.h(j10) + ((int) (j11 & 4294967295L)));
    }

    public static final r b(q1.g gVar) {
        return new r(Math.round(gVar.h()), Math.round(gVar.k()), Math.round(gVar.i()), Math.round(gVar.e()));
    }

    public static final q1.g c(r rVar) {
        return new q1.g(rVar.f(), rVar.h(), rVar.g(), rVar.d());
    }
}

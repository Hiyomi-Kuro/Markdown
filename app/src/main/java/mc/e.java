package mc;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract class e {
    public static final double a(double d10, d dVar, d dVar2) {
        t.e(dVar, "sourceUnit");
        t.e(dVar2, "targetUnit");
        long jConvert = dVar2.f().convert(1L, dVar.f());
        return jConvert > 0 ? d10 * jConvert : d10 / dVar.f().convert(1L, dVar2.f());
    }

    public static final long b(long j10, d dVar, d dVar2) {
        t.e(dVar, "sourceUnit");
        t.e(dVar2, "targetUnit");
        return dVar2.f().convert(j10, dVar.f());
    }

    public static final long c(long j10, d dVar, d dVar2) {
        t.e(dVar, "sourceUnit");
        t.e(dVar2, "targetUnit");
        return dVar2.f().convert(j10, dVar.f());
    }
}

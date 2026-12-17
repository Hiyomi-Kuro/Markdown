package u;

import r1.e3;
import r1.v3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class o0 implements v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f19840a = new o0();

    private o0() {
    }

    @Override // r1.v3
    public e3 a(long j10, f3.v vVar, f3.e eVar) {
        float fB1 = eVar.b1(b0.b());
        return new e3.b(new q1.g(0.0f, -fB1, Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)) + fB1));
    }
}

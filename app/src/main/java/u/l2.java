package u;

import r1.e3;
import r1.v3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class l2 implements v3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l2 f19820a = new l2();

    private l2() {
    }

    @Override // r1.v3
    public e3 a(long j10, f3.v vVar, f3.e eVar) {
        float fB1 = eVar.b1(b0.b());
        return new e3.b(new q1.g(-fB1, 0.0f, Float.intBitsToFloat((int) (j10 >> 32)) + fB1, Float.intBitsToFloat((int) (j10 & 4294967295L))));
    }
}

package androidx.compose.ui.layout;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class q extends k1.n.c implements j2.g0 {
    private l9.l D;
    private final boolean E = true;
    private long F;

    public q(l9.l lVar) {
        this.D = lVar;
        long j10 = IntCompanionObject.MIN_VALUE;
        this.F = f3.t.c((j10 & 4294967295L) | (j10 << 32));
    }

    @Override // k1.n.c
    public boolean G1() {
        return this.E;
    }

    @Override // j2.g0
    public /* synthetic */ void P(h2.q qVar) {
        j2.f0.a(this, qVar);
    }

    @Override // j2.g0
    public void X(long j10) {
        if (f3.t.e(this.F, j10)) {
            return;
        }
        this.D.m(f3.t.b(j10));
        this.F = j10;
    }

    public final void e2(l9.l lVar) {
        this.D = lVar;
        long j10 = IntCompanionObject.MIN_VALUE;
        this.F = f3.t.c((j10 & 4294967295L) | (j10 << 32));
    }
}

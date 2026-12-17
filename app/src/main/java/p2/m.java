package p2;

import h2.q;
import q2.r;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r f15838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f15839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f3.r f15840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f15841d;

    public m(r rVar, int i10, f3.r rVar2, q qVar) {
        this.f15838a = rVar;
        this.f15839b = i10;
        this.f15840c = rVar2;
        this.f15841d = qVar;
    }

    public final q a() {
        return this.f15841d;
    }

    public final int b() {
        return this.f15839b;
    }

    public final r c() {
        return this.f15838a;
    }

    public final f3.r d() {
        return this.f15840c;
    }

    public String toString() {
        return "ScrollCaptureCandidate(node=" + this.f15838a + ", depth=" + this.f15839b + ", viewportBoundsInWindow=" + this.f15840c + ", coordinates=" + this.f15841d + ')';
    }
}

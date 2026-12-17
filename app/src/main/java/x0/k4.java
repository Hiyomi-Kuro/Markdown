package x0;

import java.util.Iterator;
import j1.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class k4 implements k, Iterable, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final j4 f22700p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f22701q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final int f22702r;

    public k4(j4 j4Var, int i10, int i11) {
        this.f22700p = j4Var;
        this.f22701q = i10;
        this.f22702r = i11;
    }

    private final void e() {
        if (this.f22700p.A() != this.f22702r) {
            l4.u();
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        e();
        this.f22700p.H(this.f22701q);
        j4 j4Var = this.f22700p;
        int i10 = this.f22701q;
        return new __NativeAlias_f1_2c7c1a(j4Var, i10 + 1, i10 + l4.o(j4Var.v(), this.f22701q));
    }
}

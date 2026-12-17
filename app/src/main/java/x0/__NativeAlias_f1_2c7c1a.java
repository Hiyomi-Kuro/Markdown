package x0;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class __NativeAlias_f1_2c7c1a implements Iterator, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final j4 f22601p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f22602q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f22603r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f22604s;

    public __NativeAlias_f1_2c7c1a(j4 j4Var, int i10, int i11) {
        this.f22601p = j4Var;
        this.f22602q = i11;
        this.f22603r = i10;
        this.f22604s = j4Var.A();
        if (j4Var.B()) {
            l4.u();
        }
    }

    private final void d() {
        if (this.f22601p.A() != this.f22604s) {
            l4.u();
        }
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public j1.k next() {
        d();
        int i10 = this.f22603r;
        this.f22603r = l4.o(this.f22601p.v(), i10) + i10;
        return new k4(this.f22601p, i10, this.f22604s);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f22603r < this.f22602q;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

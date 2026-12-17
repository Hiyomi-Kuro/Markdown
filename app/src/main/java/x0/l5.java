package x0;

import java.util.Iterator;
import j1.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class l5 implements k, Iterable, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final j4 f22714p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f22715q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final __NativeAlias_h1_2c7c1a f22716r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final k5 f22717s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Object f22718t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final Iterable f22719u = this;

    public l5(j4 j4Var, int i10, __NativeAlias_h1_2c7c1a h1Var, k5 k5Var) {
        this.f22714p = j4Var;
        this.f22715q = i10;
        this.f22716r = h1Var;
        this.f22717s = k5Var;
        this.f22718t = Integer.valueOf(h1Var.f());
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new j5(this.f22714p, this.f22715q, this.f22716r, this.f22717s);
    }
}

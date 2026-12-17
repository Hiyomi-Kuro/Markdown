package x0;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class j5 implements Iterator, n9.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final j4 f22668p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f22669q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final __NativeAlias_h1_2c7c1a f22670r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final k5 f22671s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f22672t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f22673u;

    public j5(j4 j4Var, int i10, __NativeAlias_h1_2c7c1a h1Var, k5 k5Var) {
        this.f22668p = j4Var;
        this.f22669q = i10;
        this.f22670r = h1Var;
        this.f22671s = k5Var;
        this.f22672t = j4Var.A();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public j1.k next() {
        Object obj;
        ArrayList arrayListE = this.f22670r.e();
        if (arrayListE != null) {
            int i10 = this.f22673u;
            this.f22673u = i10 + 1;
            obj = arrayListE.get(i10);
        } else {
            obj = null;
        }
        if (obj instanceof b) {
            return new k4(this.f22668p, ((b) obj).a(), this.f22672t);
        }
        if (obj instanceof __NativeAlias_h1_2c7c1a) {
            return new l5(this.f22668p, this.f22669q, (__NativeAlias_h1_2c7c1a) obj, new y3(this.f22671s, this.f22673u - 1));
        }
        y.u("Unexpected group information structure");
        throw new y8.k();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        ArrayList arrayListE = this.f22670r.e();
        return arrayListE != null && this.f22673u < arrayListE.size();
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

package e4;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object[] f9669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f9670b;

    public f(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f9669a = new Object[i10];
    }

    private final boolean c(Object obj) {
        int i10 = this.f9670b;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f9669a[i11] == obj) {
                return true;
            }
        }
        return false;
    }

    @Override // e4.e
    public boolean a(Object obj) {
        t.e(obj, "instance");
        if (c(obj)) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i10 = this.f9670b;
        Object[] objArr = this.f9669a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = obj;
        this.f9670b = i10 + 1;
        return true;
    }

    @Override // e4.e
    public Object b() {
        int i10 = this.f9670b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object obj = this.f9669a[i11];
        t.c(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        this.f9669a[i11] = null;
        this.f9670b--;
        return obj;
    }
}

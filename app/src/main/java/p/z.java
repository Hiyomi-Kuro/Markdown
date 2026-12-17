package p;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f15420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q.c f15421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q.b f15422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f15423d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f15424e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15425f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f15426g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f15427h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f15428i;

    public z(int i10) {
        this.f15420a = i10;
        if (!(i10 > 0)) {
            q.d.a("maxSize <= 0");
        }
        this.f15421b = new q.c(0, 0.75f);
        this.f15422c = new q.b();
    }

    private final int f(Object obj, Object obj2) {
        int iG = g(obj, obj2);
        if (!(iG >= 0)) {
            q.d.b("Negative size: " + obj + '=' + obj2);
        }
        return iG;
    }

    protected Object a(Object obj) {
        m9.t.e(obj, "key");
        return null;
    }

    protected void b(boolean z10, Object obj, Object obj2, Object obj3) {
        m9.t.e(obj, "key");
        m9.t.e(obj2, "oldValue");
    }

    public final Object c(Object obj) {
        Object objD;
        m9.t.e(obj, "key");
        synchronized (this.f15422c) {
            Object objA = this.f15421b.a(obj);
            if (objA != null) {
                this.f15427h++;
                return objA;
            }
            this.f15428i++;
            Object objA2 = a(obj);
            if (objA2 == null) {
                return null;
            }
            synchronized (this.f15422c) {
                try {
                    this.f15425f++;
                    objD = this.f15421b.d(obj, objA2);
                    if (objD != null) {
                        this.f15421b.d(obj, objD);
                    } else {
                        this.f15423d += f(obj, objA2);
                        y8.n0 n0Var = y8.n0.f23721a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objD != null) {
                b(false, obj, objA2, objD);
                return objD;
            }
            h(this.f15420a);
            return objA2;
        }
    }

    public final Object d(Object obj, Object obj2) {
        Object objD;
        m9.t.e(obj, "key");
        m9.t.e(obj2, "value");
        synchronized (this.f15422c) {
            try {
                this.f15424e++;
                this.f15423d += f(obj, obj2);
                objD = this.f15421b.d(obj, obj2);
                if (objD != null) {
                    this.f15423d -= f(obj, objD);
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objD != null) {
            b(false, obj, objD, obj2);
        }
        h(this.f15420a);
        return objD;
    }

    public final Object e(Object obj) {
        Object objE;
        m9.t.e(obj, "key");
        synchronized (this.f15422c) {
            try {
                objE = this.f15421b.e(obj);
                if (objE != null) {
                    this.f15423d -= f(obj, objE);
                }
                y8.n0 n0Var = y8.n0.f23721a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objE != null) {
            b(false, obj, objE, null);
        }
        return objE;
    }

    protected int g(Object obj, Object obj2) {
        m9.t.e(obj, "key");
        m9.t.e(obj2, "value");
        return 1;
    }

    public void h(int i10) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.f15422c) {
                try {
                    if (!(this.f15423d >= 0 && (!this.f15421b.c() || this.f15423d == 0))) {
                        q.d.b("LruCache.sizeOf() is reporting inconsistent results!");
                    }
                    if (this.f15423d <= i10 || this.f15421b.c()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) z8.u.c0(this.f15421b.b());
                    if (entry == null) {
                        return;
                    }
                    key = entry.getKey();
                    value = entry.getValue();
                    this.f15421b.e(key);
                    this.f15423d -= f(key, value);
                    this.f15426g++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            b(true, key, value, null);
        }
    }

    public String toString() {
        String str;
        synchronized (this.f15422c) {
            try {
                int i10 = this.f15427h;
                int i11 = this.f15428i + i10;
                str = "LruCache[maxSize=" + this.f15420a + ",hits=" + this.f15427h + ",misses=" + this.f15428i + ",hitRate=" + (i11 != 0 ? (i10 * 100) / i11 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}

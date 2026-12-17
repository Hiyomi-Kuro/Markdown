package tc;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f19603e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f19604f = AtomicReferenceFieldUpdater.newUpdater(s.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final /* synthetic */ AtomicLongFieldUpdater f19605g = AtomicLongFieldUpdater.newUpdater(s.class, "_state$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f0 f19606h = new f0("REMOVE_FROZEN");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f19607a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f19608b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f19609c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final /* synthetic */ AtomicReferenceArray f19610d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final int a(long j10) {
            return (j10 & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long b(long j10, int i10) {
            return d(j10, 1073741823L) | ((long) i10);
        }

        public final long c(long j10, int i10) {
            return d(j10, 1152921503533105152L) | (((long) i10) << 30);
        }

        public final long d(long j10, long j11) {
            return j10 & (~j11);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19611a;

        public b(int i10) {
            this.f19611a = i10;
        }
    }

    public s(int i10, boolean z10) {
        this.f19607a = i10;
        this.f19608b = z10;
        int i11 = i10 - 1;
        this.f19609c = i11;
        this.f19610d = new AtomicReferenceArray(i10);
        if (i11 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i10 & i11) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    private final s b(long j10) {
        s sVar = new s(this.f19607a * 2, this.f19608b);
        int i10 = (int) (1073741823 & j10);
        int i11 = (int) ((1152921503533105152L & j10) >> 30);
        while (true) {
            int i12 = this.f19609c;
            if ((i10 & i12) == (i12 & i11)) {
                f19605g.set(sVar, f19603e.d(j10, 1152921504606846976L));
                return sVar;
            }
            Object bVar = f().get(this.f19609c & i10);
            if (bVar == null) {
                bVar = new b(i10);
            }
            sVar.f().set(sVar.f19609c & i10, bVar);
            i10++;
        }
    }

    private final s c(long j10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f19604f;
        while (true) {
            s sVar = (s) atomicReferenceFieldUpdater.get(this);
            if (sVar != null) {
                return sVar;
            }
            androidx.concurrent.futures.b.a(f19604f, this, null, b(j10));
        }
    }

    private final s e(int i10, Object obj) {
        Object obj2 = f().get(this.f19609c & i10);
        if (!(obj2 instanceof b) || ((b) obj2).f19611a != i10) {
            return null;
        }
        f().set(i10 & this.f19609c, obj);
        return this;
    }

    private final /* synthetic */ AtomicReferenceArray f() {
        return this.f19610d;
    }

    private final long k() {
        long j10;
        long j11;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f19605g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 1152921504606846976L) != 0) {
                return j10;
            }
            j11 = 1152921504606846976L | j10;
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, j11));
        return j11;
    }

    private final s n(int i10, int i11) {
        long j10;
        int i12;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f19605g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            i12 = (int) (1073741823 & j10);
            if ((1152921504606846976L & j10) != 0) {
                return l();
            }
        } while (!f19605g.compareAndSet(this, j10, f19603e.b(j10, i11)));
        f().set(this.f19609c & i12, null);
        return null;
    }

    public final int a(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f19605g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j10) != 0) {
                return f19603e.a(j10);
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.f19609c;
            if (((i11 + 2) & i12) == (i10 & i12)) {
                return 1;
            }
            if (!this.f19608b && f().get(i11 & i12) != null) {
                int i13 = this.f19607a;
                if (i13 < 1024 || ((i11 - i10) & 1073741823) > (i13 >> 1)) {
                    return 1;
                }
            } else if (f19605g.compareAndSet(this, j10, f19603e.c(j10, (i11 + 1) & 1073741823))) {
                f().set(i11 & i12, obj);
                s sVarE = this;
                while ((f19605g.get(sVarE) & 1152921504606846976L) != 0 && (sVarE = sVarE.l().e(i11, obj)) != null) {
                }
                return 0;
            }
        }
    }

    public final boolean d() {
        long j10;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f19605g;
        do {
            j10 = atomicLongFieldUpdater.get(this);
            if ((j10 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j10) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j10, 2305843009213693952L | j10));
        return true;
    }

    public final int g() {
        long j10 = f19605g.get(this);
        return 1073741823 & (((int) ((j10 & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j10)));
    }

    public final boolean j() {
        long j10 = f19605g.get(this);
        return ((int) (1073741823 & j10)) == ((int) ((j10 & 1152921503533105152L) >> 30));
    }

    public final s l() {
        return c(k());
    }

    public final Object m() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f19605g;
        while (true) {
            long j10 = atomicLongFieldUpdater.get(this);
            if ((1152921504606846976L & j10) != 0) {
                return f19606h;
            }
            int i10 = (int) (1073741823 & j10);
            int i11 = (int) ((1152921503533105152L & j10) >> 30);
            int i12 = this.f19609c;
            if ((i11 & i12) == (i12 & i10)) {
                return null;
            }
            Object obj = f().get(this.f19609c & i10);
            if (obj == null) {
                if (this.f19608b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i13 = (i10 + 1) & 1073741823;
                if (f19605g.compareAndSet(this, j10, f19603e.b(j10, i13))) {
                    f().set(this.f19609c & i10, null);
                    return obj;
                }
                if (this.f19608b) {
                    s sVarN = this;
                    do {
                        sVarN = sVarN.n(i10, i13);
                    } while (sVarN != null);
                    return obj;
                }
            }
        }
    }
}

package e3;

import f3.x;
import f3.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f9647c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final t f9648d = new t(0, 0, 3, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9650b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final t a() {
            return t.f9648d;
        }

        private a() {
        }
    }

    public /* synthetic */ t(long j10, long j11, m9.k kVar) {
        this(j10, j11);
    }

    public final long b() {
        return this.f9649a;
    }

    public final long c() {
        return this.f9650b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return x.e(this.f9649a, tVar.f9649a) && x.e(this.f9650b, tVar.f9650b);
    }

    public int hashCode() {
        return (x.i(this.f9649a) * 31) + x.i(this.f9650b);
    }

    public String toString() {
        return "TextIndent(firstLine=" + ((Object) x.k(this.f9649a)) + ", restLine=" + ((Object) x.k(this.f9650b)) + ')';
    }

    private t(long j10, long j11) {
        this.f9649a = j10;
        this.f9650b = j11;
    }

    public /* synthetic */ t(long j10, long j11, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? y.f(0) : j10, (i10 & 2) != 0 ? y.f(0) : j11, null);
    }
}

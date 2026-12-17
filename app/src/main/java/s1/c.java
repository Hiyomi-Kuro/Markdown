package s1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f18028d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f18029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f18030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f18031c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ c(String str, long j10, int i10, m9.k kVar) {
        this(str, j10, i10);
    }

    public final int a() {
        return b.f(this.f18030b);
    }

    public final int b() {
        return this.f18031c;
    }

    public abstract float c(int i10);

    public abstract float d(int i10);

    public final long e() {
        return this.f18030b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f18031c == cVar.f18031c && m9.t.a(this.f18029a, cVar.f18029a)) {
            return b.e(this.f18030b, cVar.f18030b);
        }
        return false;
    }

    public final String f() {
        return this.f18029a;
    }

    public boolean g() {
        return false;
    }

    public abstract long h(float f10, float f11, float f12);

    public int hashCode() {
        return (((this.f18029a.hashCode() * 31) + b.g(this.f18030b)) * 31) + this.f18031c;
    }

    public abstract float i(float f10, float f11, float f12);

    public abstract long j(float f10, float f11, float f12, float f13, c cVar);

    public String toString() {
        return this.f18029a + " (id=" + this.f18031c + ", model=" + ((Object) b.h(this.f18030b)) + ')';
    }

    private c(String str, long j10, int i10) {
        this.f18029a = str;
        this.f18030b = j10;
        this.f18031c = i10;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i10 < -1 || i10 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }
}

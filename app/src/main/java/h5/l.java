package h5;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f11606c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f11607d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final l f11608e = new l(0.0f, null, 3, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f11609a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f11610b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ l(float f10, List list, m9.k kVar) {
        this(f10, list);
    }

    public final float a() {
        return this.f11609a;
    }

    public final List b() {
        return this.f11610b;
    }

    public final l c(l lVar) {
        return new l(f3.i.m(this.f11609a + lVar.f11609a), z8.u.u0(this.f11610b, lVar.f11610b), null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return f3.i.o(this.f11609a, lVar.f11609a) && m9.t.a(this.f11610b, lVar.f11610b);
    }

    public int hashCode() {
        return (f3.i.p(this.f11609a) * 31) + this.f11610b.hashCode();
    }

    public String toString() {
        return "PaddingDimension(dp=" + ((Object) f3.i.q(this.f11609a)) + ", resourceIds=" + this.f11610b + ')';
    }

    private l(float f10, List list) {
        this.f11609a = f10;
        this.f11610b = list;
    }

    public /* synthetic */ l(float f10, List list, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? f3.i.m(0) : f10, (i10 & 2) != 0 ? z8.u.l() : list, null);
    }
}

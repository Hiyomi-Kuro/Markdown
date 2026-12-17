package j2;

import u.__NativeAlias_w_51e698;

import g2.__NativeProbeChecks;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f12588f = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f12589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f12590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f12591c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f12592d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f12593e;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ t(float f10, float f11, float f12, float f13, boolean z10, m9.k kVar) {
        this(f10, f11, f12, f13, z10);
    }

    public final long a(f3.e eVar) {
        return k2.d(k2.f12489a.c(eVar.b1(this.f12589a), eVar.b1(this.f12590b), eVar.b1(this.f12591c), eVar.b1(this.f12592d), this.f12593e));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return f3.i.o(this.f12589a, tVar.f12589a) && f3.i.o(this.f12590b, tVar.f12590b) && f3.i.o(this.f12591c, tVar.f12591c) && f3.i.o(this.f12592d, tVar.f12592d) && this.f12593e == tVar.f12593e;
    }

    public int hashCode() {
        return (((((((f3.i.p(this.f12589a) * 31) + f3.i.p(this.f12590b)) * 31) + f3.i.p(this.f12591c)) * 31) + f3.i.p(this.f12592d)) * 31) + __NativeAlias_w_51e698.a(this.f12593e);
    }

    public String toString() {
        return "DpTouchBoundsExpansion(start=" + ((Object) f3.i.q(this.f12589a)) + ", top=" + ((Object) f3.i.q(this.f12590b)) + ", end=" + ((Object) f3.i.q(this.f12591c)) + ", bottom=" + ((Object) f3.i.q(this.f12592d)) + ", isLayoutDirectionAware=" + this.f12593e + ')';
    }

    private t(float f10, float f11, float f12, float f13, boolean z10) {
        this.f12589a = f10;
        this.f12590b = f11;
        this.f12591c = f12;
        this.f12592d = f13;
        this.f12593e = z10;
        if (!(f10 >= 0.0f)) {
            __NativeProbeChecks.checkA("Left must be non-negative");
        }
        if (!(f11 >= 0.0f)) {
            __NativeProbeChecks.checkA("Top must be non-negative");
        }
        if (!(f12 >= 0.0f)) {
            __NativeProbeChecks.checkA("Right must be non-negative");
        }
        if (f13 >= 0.0f) {
            return;
        }
        __NativeProbeChecks.checkA("Bottom must be non-negative");
    }
}

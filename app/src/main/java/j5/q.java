package j5;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f12823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f12824b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f12825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f12826d;

    public /* synthetic */ q(long j10, long j11, long j12, o oVar, m9.k kVar) {
        this(j10, j11, j12, oVar);
    }

    public final long a() {
        return this.f12824b;
    }

    public final long b() {
        return this.f12825c;
    }

    public final long c() {
        return this.f12823a;
    }

    public final o d() {
        return this.f12826d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return mc.a.p(this.f12823a, qVar.f12823a) && mc.a.p(this.f12824b, qVar.f12824b) && mc.a.p(this.f12825c, qVar.f12825c) && t.a(this.f12826d, qVar.f12826d);
    }

    public int hashCode() {
        return (((((mc.a.C(this.f12823a) * 31) + mc.a.C(this.f12824b)) * 31) + mc.a.C(this.f12825c)) * 31) + this.f12826d.hashCode();
    }

    public String toString() {
        return "TimeoutOptions(initialTimeout=" + ((Object) mc.a.M(this.f12823a)) + ", additionalTime=" + ((Object) mc.a.M(this.f12824b)) + ", idleTimeout=" + ((Object) mc.a.M(this.f12825c)) + ", timeSource=" + this.f12826d + ')';
    }

    private q(long j10, long j11, long j12, o oVar) {
        this.f12823a = j10;
        this.f12824b = j11;
        this.f12825c = j12;
        this.f12826d = oVar;
    }

    private static long defaultDuration(int seconds) {
        mc.a.C0273a c0273a = mc.a.f14497q;
        return mc.c.s(seconds, mc.d.SECONDS);
    }

    public /* synthetic */ q(long j10, long j11, long j12, o oVar, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? defaultDuration(45) : j10, (i10 & 2) != 0 ? defaultDuration(5) : j11, (i10 & 4) != 0 ? defaultDuration(5) : j12, (i10 & 8) != 0 ? o.f12818a.c() : oVar, null);
    }
}

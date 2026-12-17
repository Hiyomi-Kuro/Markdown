package r;

import static r.a.f17103a;

import p.r;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f17113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f3.e f17114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f17115c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f17116a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f17117b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f17118c;

        public a(float f10, float f11, long j10) {
            this.f17116a = f10;
            this.f17117b = f11;
            this.f17118c = j10;
        }

        public final float a(long j10) {
            long j11 = this.f17118c;
            return this.f17117b * Math.signum(this.f17116a) * f17103a.b(j11 > 0 ? j10 / j11 : 1.0f).a();
        }

        public final float b(long j10) {
            long j11 = this.f17118c;
            return (((f17103a.b(j11 > 0 ? j10 / j11 : 1.0f).b() * Math.signum(this.f17116a)) * this.f17117b) / this.f17118c) * 1000.0f;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Float.compare(this.f17116a, aVar.f17116a) == 0 && Float.compare(this.f17117b, aVar.f17117b) == 0 && this.f17118c == aVar.f17118c;
        }

        public int hashCode() {
            return (((Float.floatToIntBits(this.f17116a) * 31) + Float.floatToIntBits(this.f17117b)) * 31) + r.a(this.f17118c);
        }

        public String toString() {
            return "FlingInfo(initialVelocity=" + this.f17116a + ", distance=" + this.f17117b + ", duration=" + this.f17118c + ')';
        }
    }

    public c(float f10, f3.e eVar) {
        this.f17113a = f10;
        this.f17114b = eVar;
        this.f17115c = a(eVar);
    }

    private final float a(f3.e eVar) {
        return d.c(0.84f, eVar.getDensity());
    }

    private final double e(float f10) {
        return f17103a.a(f10, this.f17113a * this.f17115c);
    }

    public final float b(float f10) {
        return (float) (((double) (this.f17113a * this.f17115c)) * Math.exp((((double) d.b()) / (((double) d.b()) - 1.0d)) * e(f10)));
    }

    public final long c(float f10) {
        return (long) (Math.exp(e(f10) / (((double) d.b()) - 1.0d)) * 1000.0d);
    }

    public final a d(float f10) {
        double dE = e(f10);
        double d10 = ((double) d.b()) - 1.0d;
        return new a(f10, (float) (((double) (this.f17113a * this.f17115c)) * Math.exp((((double) d.b()) / d10) * dE)), (long) (Math.exp(dE / d10) * 1000.0d));
    }
}

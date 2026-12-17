package e2;

import f3.a0;
import f3.b0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c.a f9550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f9551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f9552c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f9553d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f9554e;

    public d() {
        c.a aVar = e.i() ? c.a.Impulse : c.a.Lsq2;
        this.f9550a = aVar;
        this.f9551b = new c(false, aVar, 1, null);
        this.f9552c = new c(false, aVar, 1, null);
        this.f9553d = q1.e.f16606b.c();
    }

    public final void a(long j10, long j11) {
        this.f9551b.a(j10, Float.intBitsToFloat((int) (j11 >> 32)));
        this.f9552c.a(j10, Float.intBitsToFloat((int) (j11 & 4294967295L)));
    }

    public final long b(long j10) {
        if (!(a0.h(j10) > 0.0f && a0.i(j10) > 0.0f)) {
            g2.a.b("maximumVelocity should be a positive value. You specified=" + ((Object) a0.m(j10)));
        }
        return b0.a(this.f9551b.d(a0.h(j10)), this.f9552c.d(a0.i(j10)));
    }

    public final long c() {
        return this.f9553d;
    }

    public final long d() {
        return this.f9554e;
    }

    public final void e() {
        this.f9551b.e();
        this.f9552c.e();
        this.f9554e = 0L;
    }

    public final void f(long j10) {
        this.f9553d = j10;
    }

    public final void g(long j10) {
        this.f9554e = j10;
    }
}

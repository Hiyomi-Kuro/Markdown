package r;

import s.l0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f17121a;

    public g(f3.e eVar) {
        this.f17121a = new c(h.a(), eVar);
    }

    private final float f(float f10) {
        return this.f17121a.b(f10) * Math.signum(f10);
    }

    @Override // s.l0
    public float a() {
        return 0.0f;
    }

    @Override // s.l0
    public float b(long j10, float f10, float f11) {
        return this.f17121a.d(f11).b(j10 / 1000000);
    }

    @Override // s.l0
    public long c(float f10, float f11) {
        return this.f17121a.c(f11) * 1000000;
    }

    @Override // s.l0
    public float d(float f10, float f11) {
        return f10 + f(f11);
    }

    @Override // s.l0
    public float e(long j10, float f10, float f11) {
        return f10 + this.f17121a.d(f11).a(j10 / 1000000);
    }
}

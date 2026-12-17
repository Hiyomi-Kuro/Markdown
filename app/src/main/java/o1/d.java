package o1;

import f3.m;
import l9.l;
import m9.v;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements f3.e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f14856p = i.f14862p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private h f14857q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private t1.c f14858r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private l9.a f14859s;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends v implements l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l f14860q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l lVar) {
            super(1);
            this.f14860q = lVar;
        }

        public final void a(t1.c cVar) {
            this.f14860q.m(cVar);
            cVar.u1();
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((t1.c) obj);
            return n0.f23721a;
        }
    }

    @Override // f3.e
    public /* synthetic */ float A0(int i10) {
        return f3.d.c(this, i10);
    }

    public final void B(h hVar) {
        this.f14857q = hVar;
    }

    @Override // f3.e
    public /* synthetic */ float C0(float f10) {
        return f3.d.b(this, f10);
    }

    public final void H(l9.a aVar) {
        this.f14859s = aVar;
    }

    @Override // f3.n
    public float L0() {
        return this.f14856p.getDensity().L0();
    }

    @Override // f3.e
    public /* synthetic */ float R0(float f10) {
        return f3.d.f(this, f10);
    }

    @Override // f3.n
    public /* synthetic */ long Z(float f10) {
        return m.b(this, f10);
    }

    @Override // f3.e
    public /* synthetic */ long a0(long j10) {
        return f3.d.d(this, j10);
    }

    @Override // f3.e
    public /* synthetic */ int b1(float f10) {
        return f3.d.a(this, f10);
    }

    public final long c() {
        return this.f14856p.c();
    }

    public final h f() {
        return this.f14857q;
    }

    @Override // f3.e
    public float getDensity() {
        return this.f14856p.getDensity().getDensity();
    }

    public final f3.v getLayoutDirection() {
        return this.f14856p.getLayoutDirection();
    }

    public final h h(l lVar) {
        return o(new a(lVar));
    }

    @Override // f3.n
    public /* synthetic */ float j0(long j10) {
        return m.a(this, j10);
    }

    @Override // f3.e
    public /* synthetic */ long k1(long j10) {
        return f3.d.g(this, j10);
    }

    public final h o(l lVar) {
        h hVar = new h(lVar);
        this.f14857q = hVar;
        return hVar;
    }

    @Override // f3.e
    public /* synthetic */ float o1(long j10) {
        return f3.d.e(this, j10);
    }

    public final void u(b bVar) {
        this.f14856p = bVar;
    }

    @Override // f3.e
    public /* synthetic */ long v0(float f10) {
        return f3.d.h(this, f10);
    }

    public final void y(t1.c cVar) {
        this.f14858r = cVar;
    }
}

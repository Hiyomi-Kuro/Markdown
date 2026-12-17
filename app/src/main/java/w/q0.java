package w;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class q0 implements p0, f3.e {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final /* synthetic */ f3.e f21284p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f21285q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f21286r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final xc.a f21287s = xc.c.a(false);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f21288s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21290u;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f21288s = obj;
            this.f21290u |= IntCompanionObject.MIN_VALUE;
            return q0.this.o(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class b extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f21291s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f21293u;

        b(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f21291s = obj;
            this.f21293u |= IntCompanionObject.MIN_VALUE;
            return q0.this.a1(this);
        }
    }

    public q0(f3.e eVar) {
        this.f21284p = eVar;
    }

    @Override // f3.e
    public float A0(int i10) {
        return this.f21284p.A0(i10);
    }

    @Override // f3.e
    public float C0(float f10) {
        return this.f21284p.C0(f10);
    }

    @Override // f3.n
    public float L0() {
        return this.f21284p.L0();
    }

    @Override // f3.e
    public float R0(float f10) {
        return this.f21284p.R0(f10);
    }

    @Override // f3.n
    public long Z(float f10) {
        return this.f21284p.Z(f10);
    }

    @Override // f3.e
    public long a0(long j10) {
        return this.f21284p.a0(j10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // w.p0
    public Object a1(c9.e eVar) {
        b bVar;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f21293u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                bVar.f21293u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.f21291s;
        Object objF = d9.b.f();
        int i11 = bVar.f21293u;
        if (i11 == 0) {
            y8.y.b(obj);
            if (!this.f21285q && !this.f21286r) {
                xc.a aVar = this.f21287s;
                bVar.f21293u = 1;
                if (xc.a.C0396a.a(aVar, null, bVar, 1, null) == objF) {
                    return objF;
                }
            }
            return e9.b.a(this.f21285q);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        y8.y.b(obj);
        xc.a.C0396a.c(this.f21287s, null, 1, null);
        return e9.b.a(this.f21285q);
    }

    @Override // f3.e
    public int b1(float f10) {
        return this.f21284p.b1(f10);
    }

    public final void f() {
        this.f21286r = true;
        if (this.f21287s.b()) {
            xc.a.C0396a.c(this.f21287s, null, 1, null);
        }
    }

    @Override // f3.e
    public float getDensity() {
        return this.f21284p.getDensity();
    }

    public final void h() {
        this.f21285q = true;
        if (this.f21287s.b()) {
            xc.a.C0396a.c(this.f21287s, null, 1, null);
        }
    }

    @Override // f3.n
    public float j0(long j10) {
        return this.f21284p.j0(j10);
    }

    @Override // f3.e
    public long k1(long j10) {
        return this.f21284p.k1(j10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(c9.e eVar) {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f21290u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f21290u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(eVar);
            }
        } else {
            aVar = new a(eVar);
        }
        Object obj = aVar.f21288s;
        Object objF = d9.b.f();
        int i11 = aVar.f21290u;
        if (i11 == 0) {
            y8.y.b(obj);
            xc.a aVar2 = this.f21287s;
            aVar.f21290u = 1;
            if (xc.a.C0396a.a(aVar2, null, aVar, 1, null) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
        }
        this.f21285q = false;
        this.f21286r = false;
        return y8.n0.f23721a;
    }

    @Override // f3.e
    public float o1(long j10) {
        return this.f21284p.o1(j10);
    }

    @Override // f3.e
    public long v0(float f10) {
        return this.f21284p.v0(f10);
    }
}

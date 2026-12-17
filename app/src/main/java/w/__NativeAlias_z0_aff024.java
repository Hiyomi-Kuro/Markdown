package w;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_z0_aff024 implements c2.b {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final t0 f21383p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f21384q;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        long f21385s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f21386t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f21388v;

        final __NativeAlias_z0_aff024 owner;

        a(__NativeAlias_z0_aff024 owner, c9.e eVar) {
            super(eVar);
            this.owner = owner;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f21386t = obj;
            this.f21388v |= IntCompanionObject.MIN_VALUE;
            return this.owner.r1(0L, 0L, this);
        }
    }

    public __NativeAlias_z0_aff024(t0 t0Var, boolean z10) {
        this.f21383p = t0Var;
        this.f21384q = z10;
    }

    @Override // c2.b
    public /* synthetic */ long I0(long j10, int i10) {
        return c2.a.b(this, j10, i10);
    }

    @Override // c2.b
    public /* synthetic */ Object S(long j10, c9.e eVar) {
        return c2.a.a(this, j10, eVar);
    }

    public final void a(boolean z10) {
        this.f21384q = z10;
    }

    @Override // c2.b
    public long l1(long j10, long j11, int i10) {
        return this.f21384q ? this.f21383p.c(j11) : q1.e.f16606b.c();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // c2.b
    public Object r1(long j10, long j11, c9.e eVar) {
        a aVar;
        long jA;
        long jA2;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f21388v;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f21388v = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        Object objB = aVar.f21386t;
        Object objF = d9.b.f();
        int i11 = aVar.f21388v;
        if (i11 == 0) {
            y8.y.b(objB);
            if (this.f21384q) {
                if (this.f21383p.a()) {
                    jA2 = f3.a0.f9982b.a();
                } else {
                    t0 t0Var = this.f21383p;
                    aVar.f21385s = j11;
                    aVar.f21388v = 1;
                    objB = t0Var.b(j11, aVar);
                    if (objB == objF) {
                        return objF;
                    }
                    jA2 = ((f3.a0) objB).n();
                }
                jA = f3.a0.k(j11, jA2);
            } else {
                jA = f3.a0.f9982b.a();
            }
            return f3.a0.b(jA);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j11 = aVar.f21385s;
        y8.y.b(objB);
        jA2 = ((f3.a0) objB).n();
        jA = f3.a0.k(j11, jA2);
        return f3.a0.b(jA);
    }
}

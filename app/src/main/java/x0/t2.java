package x0;

import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class t2 implements u1 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final u1 f22814p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final o1 f22815q = new o1();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f22816s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f22817t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f22819v;

        final t2 owner;

        a(t2 owner, c9.e eVar) {
            super(eVar);
            this.owner = owner;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f22817t = obj;
            this.f22819v |= IntCompanionObject.MIN_VALUE;
            return this.owner.p(null, this);
        }
    }

    public t2(u1 u1Var) {
        this.f22814p = u1Var;
    }

    @Override // c9.i
    public c9.i R(c9.i.c cVar) {
        return u1.a.c(this, cVar);
    }

    @Override // c9.i
    public Object U(Object obj, l9.p pVar) {
        return u1.a.a(this, obj, pVar);
    }

    @Override // c9.i.b, c9.i
    public c9.i.b c(c9.i.c cVar) {
        return u1.a.b(this, cVar);
    }

    public final void e() {
        this.f22815q.d();
    }

    public final void g() {
        this.f22815q.f();
    }

    @Override // c9.i.b
    public /* synthetic */ c9.i.c getKey() {
        return t1.a(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // x0.u1
    public Object p(l9.l lVar, c9.e eVar) {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f22819v;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f22819v = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        Object obj = aVar.f22817t;
        Object objF = d9.b.f();
        int i11 = aVar.f22819v;
        if (i11 == 0) {
            y8.y.b(obj);
            o1 o1Var = this.f22815q;
            aVar.f22816s = lVar;
            aVar.f22819v = 1;
            if (o1Var.c(aVar) != objF) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            return obj;
        }
        lVar = (l9.l) aVar.f22816s;
        y8.y.b(obj);
        u1 u1Var = this.f22814p;
        aVar.f22816s = null;
        aVar.f22819v = 2;
        Object objP = u1Var.p(lVar, aVar);
        return objP == objF ? objF : objP;
    }

    @Override // c9.i
    public c9.i y(c9.i iVar) {
        return u1.a.d(this, iVar);
    }
}

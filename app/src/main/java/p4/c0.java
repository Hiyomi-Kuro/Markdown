package p4;

import kotlin.jvm.internal.IntCompanionObject;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c0 implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f15909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final xc.a f15910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p4.b f15911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final rc.d f15912d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f15913s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f15914t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f15915u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f15917w;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f15915u = obj;
            this.f15917w |= IntCompanionObject.MIN_VALUE;
            return c0.this.d(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class b extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f15918s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f15919t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f15920u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f15922w;

        b(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f15920u = obj;
            this.f15922w |= IntCompanionObject.MIN_VALUE;
            return c0.this.b(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f15923t;

        c(c9.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(rc.e eVar, c9.e eVar2) {
            return ((c) a(eVar, eVar2)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((rc.e) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new c(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f15923t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            return n0.f23721a;
        }
    }

    public c0(String str) {
        m9.t.e(str, "filePath");
        this.f15909a = str;
        this.f15910b = xc.c.b(false, 1, null);
        this.f15911c = new p4.b(0);
        this.f15912d = rc.f.o(new c(null));
    }

    @Override // p4.t
    public Object a(c9.e eVar) {
        return e9.b.c(this.f15911c.d());
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p4.t
    public Object b(l9.p pVar, c9.e eVar) {
        try {
        b bVar;
        xc.a aVar;
        Throwable th;
        boolean z10;
        if (eVar instanceof b) {
            bVar = (b) eVar;
            int i10 = bVar.f15922w;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                bVar.f15922w = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                bVar = new b(eVar);
            }
        } else {
            bVar = new b(eVar);
        }
        Object obj = bVar.f15920u;
        Object objF = d9.b.f();
        int i11 = bVar.f15922w;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = bVar.f15919t;
            aVar = (xc.a) bVar.f15918s;
            try {
                y8.y.b(obj);
                if (z10) {
                    aVar.c(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z10) {
                    aVar.c(null);
                }
                throw th;
            }
        }
        y8.y.b(obj);
        xc.a aVar2 = this.f15910b;
        boolean zA = aVar2.a(null);
        try {
            Object objA = e9.b.a(zA);
            bVar.f15918s = aVar2;
            bVar.f15919t = zA;
            bVar.f15922w = 1;
            Object objU = pVar.u(objA, bVar);
            if (objU == objF) {
                return objF;
            }
            aVar = aVar2;
            obj = objU;
            z10 = zA;
            if (z10) {
                aVar.c(null);
            }
            return obj;
        } catch (Throwable th3) {
            aVar = aVar2;
            th = th3;
            z10 = zA;
            if (z10) {
                aVar.c(null);
            }
            throw th;
        }

        } catch (Throwable failure) {
            throw y8.y.nativeRethrow(failure);
        }
    }

    @Override // p4.t
    public Object c(c9.e eVar) {
        return e9.b.c(this.f15911c.b());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p4.t
    public Object d(l9.l callback, c9.e continuation) {
        a state;
        if (continuation instanceof a && ((((a) continuation).f15917w & IntCompanionObject.MIN_VALUE) != 0)) {
            state = (a) continuation; state.f15917w &= ~IntCompanionObject.MIN_VALUE;
        } else state = new a(continuation);
        Object result = state.f15915u, suspended = d9.b.f();
        xc.a lock;
        int label = state.f15917w;
        if (label == 0) {
            y8.y.b(result); lock = this.f15910b;
            state.f15913s = callback; state.f15914t = lock; state.f15917w = 1;
            if (lock.d(null, state) == suspended) return suspended;
        } else if (label == 1) {
            lock = (xc.a) state.f15914t; callback = (l9.l) state.f15913s; y8.y.b(result);
        } else if (label == 2) {
            lock = (xc.a) state.f15913s;
            try { y8.y.b(result); return result; } finally { lock.c(null); }
        } else throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        state.f15913s = lock; state.f15914t = null; state.f15917w = 2;
        try { result = callback.m(state); } catch (Throwable failure) { lock.c(null); throw y8.y.nativeRethrow(failure); }
        if (result == suspended) return suspended;
        lock.c(null); return result;
    }

    @Override // p4.t
    public rc.d e() {
        return this.f15912d;
    }
}

package j5;

import android.content.Context;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import k6.u;
import kotlin.jvm.internal.IntCompanionObject;
import m9.t;
import y8.c0;
import y8.n0;
import y8.v;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f12746d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f12747e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f12748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final xc.a f12749b = xc.c.b(false, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f12750c = new c(this);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.d {

        final j w;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f12751s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f12752t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f12753u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f12754v;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f12756x;

        b(j jVar, c9.e eVar) {
            super(eVar);
            this.w = jVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f12754v = obj;
            this.f12756x |= IntCompanionObject.MIN_VALUE;
            return this.w.b(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f12757a = new LinkedHashMap();

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.d {

            final c v;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f12759s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f12760t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            /* synthetic */ Object f12761u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            int f12763w;

            a(c cVar, c9.e eVar) {
                super(eVar);
                this.v = cVar;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                this.f12761u = obj;
                this.f12763w |= IntCompanionObject.MIN_VALUE;
                return this.v.c(null, null, this);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends e9.d {

            final c v;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f12764s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f12765t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            /* synthetic */ Object f12766u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            int f12768w;

            b(c cVar, c9.e eVar) {
                super(eVar);
                this.v = cVar;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                this.f12766u = obj;
                this.f12768w |= IntCompanionObject.MIN_VALUE;
                return this.v.a(null, null, this);
            }
        }

        final j b;

        c(j jVar) {
            this.b = jVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // j5.l
        public Object a(Context context, g gVar, c9.e eVar) {
        try {
            b bVar;
            c cVar;
            if (eVar instanceof b) {
                bVar = (b) eVar;
                int i10 = bVar.f12768w;
                if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                    bVar.f12768w = i10 - IntCompanionObject.MIN_VALUE;
                } else {
                    bVar = new b(this, eVar);
                }
            } else {
                bVar = new b(this, eVar);
            }
            Object obj = bVar.f12766u;
            Object objF = d9.b.f();
            int i11 = bVar.f12768w;
            if (i11 == 0) {
                y.b(obj);
                g gVar2 = (g) this.f12757a.put(gVar.c(), gVar);
                if (gVar2 != null) {
                    gVar2.a();
                }
                k6.m.a aVar = new k6.m.a(this.b.f12748a);
                v[] vVarArr = {c0.a(this.b.a(), gVar.c())};
                androidx.work.b.a aVar2 = new androidx.work.b.a();
                v vVar = vVarArr[0];
                aVar2.b((String) vVar.c(), vVar.d());
                androidx.work.b bVarA = aVar2.a();
                t.d(bVarA, "dataBuilder.build()");
                m8.a aVarA = u.e(context).d(gVar.c(), k6.d.REPLACE, (k6.m) ((k6.m.a) aVar.g(bVarA)).b()).a();
                bVar.f12764s = this;
                bVar.f12765t = context;
                bVar.f12768w = 1;
                if (androidx.concurrent.futures.d.b(aVarA, bVar) == objF) {
                    return objF;
                }
                cVar = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                context = (Context) bVar.f12765t;
                cVar = (c) bVar.f12764s;
                y.b(obj);
            }
            this.b.e(context);
            return n0.f23721a;

        } catch (Throwable failure) {
            throw y8.y.nativeRethrow(failure);
        }
    }

        @Override // j5.l
        public g b(String str) {
            return (g) this.f12757a.get(str);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // j5.l
        public Object c(Context context, String str, c9.e eVar) {
        try {
            a aVar;
            c cVar;
            boolean z10;
            if (eVar instanceof a) {
                aVar = (a) eVar;
                int i10 = aVar.f12763w;
                if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                    aVar.f12763w = i10 - IntCompanionObject.MIN_VALUE;
                } else {
                    aVar = new a(this, eVar);
                }
            } else {
                aVar = new a(this, eVar);
            }
            Object objB = aVar.f12761u;
            Object objF = d9.b.f();
            int i11 = aVar.f12763w;
            if (i11 == 0) {
                y.b(objB);
                m8.a aVarF = u.e(context).f(str);
                aVar.f12759s = this;
                aVar.f12760t = str;
                aVar.f12763w = 1;
                objB = androidx.concurrent.futures.d.b(aVarF, aVar);
                if (objB == objF) {
                    return objF;
                }
                cVar = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) aVar.f12760t;
                cVar = (c) aVar.f12759s;
                y.b(objB);
            }
            Iterable iterable = (Iterable) objB;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z10 = false;
                        break;
                    }
                    if (z8.u.o(k6.t.a.RUNNING, k6.t.a.ENQUEUED).contains(((k6.t) it.next()).a())) {
                        z10 = true;
                        break;
                    }
                }
            } else {
                z10 = false;
            }
            g gVar = (g) cVar.f12757a.get(str);
            return e9.b.a((gVar != null ? gVar.d() : false) && z10);

        } catch (Throwable failure) {
            throw y8.y.nativeRethrow(failure);
        }
    }

        @Override // j5.l
        public Object d(String str, c9.e eVar) {
            g gVar = (g) this.f12757a.remove(str);
            if (gVar != null) {
                gVar.a();
            }
            return n0.f23721a;
        }
    }

    public j(Class cls) {
        this.f12748a = cls;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Context context) {
        u.e(context).d("sessionWorkerKeepEnabled", k6.d.KEEP, (k6.m) ((k6.m.a) ((k6.m.a) new k6.m.a(this.f12748a).f(3650L, TimeUnit.DAYS)).e(new k6.b.a().b(true).a())).b());
    }

    @Override // j5.i
    public /* synthetic */ String a() {
        return h.a(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // j5.i
    public Object b(l9.p callback, c9.e continuation) {
        b state;
        if (continuation instanceof b && ((((b) continuation).f12756x & IntCompanionObject.MIN_VALUE) != 0)) {
            state = (b) continuation; state.f12756x &= ~IntCompanionObject.MIN_VALUE;
        } else state = new b(this, continuation);
        Object result = state.f12754v, suspended = d9.b.f();
        xc.a lock;
        int label = state.f12756x;
        if (label == 0) {
            y.b(result); lock = this.f12749b;
            state.f12751s = this; state.f12752t = callback; state.f12753u = lock; state.f12756x = 1;
            if (lock.d(null, state) == suspended) return suspended;
        } else if (label == 1) { lock = (xc.a) state.f12753u; callback = (l9.p) state.f12752t; y.b(result); }
        else if (label == 2) {
            lock = (xc.a) state.f12751s;
            try { y.b(result); return result; } finally { lock.c(null); }
        } else throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        state.f12751s = lock; state.f12752t = null; state.f12753u = null; state.f12756x = 2;
        try { result = callback.u(this, state); } catch (Throwable failure) { lock.c(null); throw y.nativeRethrow(failure); }
        if (result == suspended) return suspended;
        lock.c(null); return result;
    }

}

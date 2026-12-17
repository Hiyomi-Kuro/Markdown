package k5;

import android.content.Context;
import c9.e;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.IntCompanionObject;
import l9.p;
import m9.t;
import p4.i;
import rc.f;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements k5.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f13236a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final xc.a f13237b = xc.c.b(false, 1, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map f13238c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f13239d = 8;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {
        final b owner;


        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f13240s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f13241t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f13242u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f13243v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f13244w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f13246y;

        a(b owner, e eVar) {
            super(eVar);
            this.owner = owner;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f13244w = obj;
            this.f13246y |= IntCompanionObject.MIN_VALUE;
            return this.owner.c(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: k5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0245b extends e9.d {
        final b owner;


        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f13247s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f13248t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f13249u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f13250v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f13251w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f13253y;

        C0245b(b owner, e eVar) {
            super(eVar);
            this.owner = owner;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f13251w = obj;
            this.f13253y |= IntCompanionObject.MIN_VALUE;
            return this.owner.d(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.d {
        final b owner;


        /* JADX INFO: renamed from: s, reason: collision with root package name */
        /* synthetic */ Object f13254s;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f13256u;

        c(b owner, e eVar) {
            super(eVar);
            this.owner = owner;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f13254s = obj;
            this.f13256u |= IntCompanionObject.MIN_VALUE;
            return this.owner.a(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.d {
        final b owner;


        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f13257s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f13258t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f13260v;

        d(b owner, e eVar) {
            super(eVar);
            this.owner = owner;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f13258t = obj;
            this.f13260v |= IntCompanionObject.MIN_VALUE;
            return this.owner.e(null, null, null, null, this);
        }
    }

    private b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(Context context, k5.c factory, String key, e continuation) {
        C0245b state;
        if (continuation instanceof C0245b && ((((C0245b) continuation).f13253y & IntCompanionObject.MIN_VALUE) != 0)) {
            state = (C0245b) continuation; state.f13253y &= ~IntCompanionObject.MIN_VALUE;
        } else state = new C0245b(this, continuation);
        Object result = state.f13251w, suspended = d9.b.f();
        xc.a lock;
        Map map;
        int label = state.f13253y;
        if (label == 0) {
            y.b(result); lock = f13237b;
            state.f13247s = context; state.f13248t = factory; state.f13249u = key; state.f13250v = lock; state.f13253y = 1;
            if (lock.d(null, state) == suspended) return suspended;
            label = 1;
        } else if (label == 1) {
            lock = (xc.a) state.f13250v; context = (Context) state.f13247s;
            factory = (k5.c) state.f13248t; key = (String) state.f13249u;
            y.b(result);
        } else if (label == 2) {
            lock = (xc.a) state.f13248t; key = (String) state.f13247s; map = (Map) state.f13249u;
            try { y.b(result); map.put(key, (i) result); t.c(result, "null cannot be cast to non-null type androidx.datastore.core.DataStore"); return (i) result; }
            finally { lock.c(null); }
        } else throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        try {
            map = f13238c; result = map.get(key);
            if (result == null) {
                state.f13247s = key; state.f13248t = lock; state.f13249u = map; state.f13250v = null; state.f13253y = 2;
                result = factory.b(context, key, state);
                if (result == suspended) return suspended;
                map.put(key, (i) result);
            }
            t.c(result, "null cannot be cast to non-null type androidx.datastore.core.DataStore");
            i store = (i) result;
            lock.c(null);
            return store;
        } catch (Throwable failure) { lock.c(null); throw y.nativeRethrow(failure); }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // k5.a
    public Object a(Context context, k5.c cVar, String str, e eVar) {
        c cVar2;
        if (eVar instanceof c) {
            cVar2 = (c) eVar;
            int i10 = cVar2.f13256u;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                cVar2.f13256u = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                cVar2 = new c(this, eVar);
            }
        } else {
            cVar2 = new c(this, eVar);
        }
        Object objD = cVar2.f13254s;
        Object objF = d9.b.f();
        int i11 = cVar2.f13256u;
        if (i11 == 0) {
            y.b(objD);
            cVar2.f13256u = 1;
            objD = d(context, cVar, str, cVar2);
            if (objD != objF) {
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y.b(objD);
            return objD;
        }
        y.b(objD);
        rc.d data = ((i) objD).getData();
        cVar2.f13256u = 2;
        Object objL = f.l(data, cVar2);
        return objL == objF ? objF : objL;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object c(Context context, k5.c cVar, String str, e eVar) {
        a aVar;
        xc.a aVar2;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int i10 = aVar.f13246y;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f13246y = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        Object obj = aVar.f13244w;
        Object objF = d9.b.f();
        int i11 = aVar.f13246y;
        if (i11 == 0) {
            y.b(obj);
            aVar2 = f13237b;
            aVar.f13240s = context;
            aVar.f13241t = cVar;
            aVar.f13242u = str;
            aVar.f13243v = aVar2;
            aVar.f13246y = 1;
            if (aVar2.d(null, aVar) == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xc.a aVar3 = (xc.a) aVar.f13243v;
            str = (String) aVar.f13242u;
            cVar = (k5.c) aVar.f13241t;
            Context context2 = (Context) aVar.f13240s;
            y.b(obj);
            aVar2 = aVar3;
            context = context2;
        }
        try {
            f13238c.remove(str);
            cVar.a(context, str).delete();
            return n0.f23721a;
        } finally {
            aVar2.c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object e(Context context, k5.c factory, String key, p value, e continuation) {
        d state;
        if (continuation instanceof d && ((((d) continuation).f13260v & IntCompanionObject.MIN_VALUE) != 0)) {
            state = (d) continuation; state.f13260v &= ~IntCompanionObject.MIN_VALUE;
        } else state = new d(this, continuation);
        Object result = state.f13258t, suspended = d9.b.f();
        int label = state.f13260v;
        if (label == 0) {
            y.b(result); state.f13257s = value; state.f13260v = 1;
            result = d(context, factory, key, state);
            if (result == suspended) return suspended;
            label = 1;
        } else if (label == 1) { value = (p) state.f13257s; y.b(result); }
        else if (label == 2) { y.b(result); return result; }
        else throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        state.f13257s = null; state.f13260v = 2;
        return ((i) result).a(value, state);
    }

}

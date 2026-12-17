package j5;

import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.IntCompanionObject;
import qc.t;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicBoolean f12737b = new AtomicBoolean(true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final qc.d f12738c = qc.g.b(IntCompanionObject.MAX_VALUE, null, null, 6, null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f12739s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f12740t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f12741u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f12742v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f12743w;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f12745y;

        final g f12744x;

        a(g gVar, c9.e eVar) {
            super(eVar);
            this.f12744x = gVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f12743w = obj;
            this.f12745y |= IntCompanionObject.MIN_VALUE;
            return this.f12744x.j(null, null, this);
        }
    }

    public g(String str) {
        this.f12736a = str;
    }

    public final void a() {
        t.a.a(this.f12738c, null, 1, null);
        this.f12737b.set(false);
        e();
    }

    public abstract y4.k b();

    public final String c() {
        return this.f12736a;
    }

    public final boolean d() {
        return this.f12737b.get();
    }

    public abstract void e();

    public abstract Object f(Context context, Throwable th, c9.e eVar) throws Throwable;

    public abstract Object g(Context context, y4.k kVar, c9.e eVar) throws Throwable;

    public abstract Object h(Context context, Object obj, c9.e eVar);

    public abstract l9.p i(Context context);

    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:25:0x0076  */
    /* JADX WARN: Code duplicated, block: B:28:0x0083 A[Catch: m -> 0x009b, TRY_LEAVE, TryCatch #0 {m -> 0x009b, blocks: (B:13:0x0038, B:22:0x0065, B:26:0x007b, B:28:0x0083, B:18:0x0057, B:21:0x005e), top: B:34:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0098, code lost:
    
        if (r5.h(r2, r10, r0) == r1) goto L30;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0098 -> B:14:0x003b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(Context context, l9.l lVar, c9.e eVar) {
        a aVar;
        if (eVar instanceof a) {
            aVar = (a) eVar;
            int label = aVar.f12745y;
            if ((label & IntCompanionObject.MIN_VALUE) != 0) {
                aVar.f12745y = label - IntCompanionObject.MIN_VALUE;
            } else {
                aVar = new a(this, eVar);
            }
        } else {
            aVar = new a(this, eVar);
        }
        Object result = aVar.f12743w;
        Object suspended = d9.b.f();
        int state = aVar.f12745y;
        if (state == 0) {
            y.b(result);
        }
        try {
            qc.f iterator;
            g owner;
            Context currentContext;
            l9.l callback;
            boolean checkIterator;
            boolean hasNext = false;
            if (state == 0) {
                iterator = this.f12738c.iterator();
                owner = this;
                currentContext = context;
                callback = lVar;
                checkIterator = true;
            } else if (state == 1) {
                iterator = (qc.f) aVar.f12742v;
                callback = (l9.l) aVar.f12741u;
                currentContext = (Context) aVar.f12740t;
                owner = (g) aVar.f12739s;
                y.b(result);
                hasNext = ((Boolean) result).booleanValue();
                checkIterator = false;
            } else if (state == 2) {
                iterator = (qc.f) aVar.f12742v;
                callback = (l9.l) aVar.f12741u;
                currentContext = (Context) aVar.f12740t;
                owner = (g) aVar.f12739s;
                y.b(result);
                checkIterator = true;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            while (true) {
                if (checkIterator) {
                    aVar.f12739s = owner;
                    aVar.f12740t = currentContext;
                    aVar.f12741u = callback;
                    aVar.f12742v = iterator;
                    aVar.f12745y = 1;
                    Object hasNextResult = iterator.b(aVar);
                    if (hasNextResult == suspended) {
                        return suspended;
                    }
                    hasNext = ((Boolean) hasNextResult).booleanValue();
                }
                if (!hasNext) {
                    return n0.f23721a;
                }
                Object item = iterator.next();
                callback.m(item);
                aVar.f12739s = owner;
                aVar.f12740t = currentContext;
                aVar.f12741u = callback;
                aVar.f12742v = iterator;
                aVar.f12745y = 2;
                if (owner.h(currentContext, item, aVar) == suspended) {
                    return suspended;
                }
                checkIterator = true;
            }
        } catch (qc.m ignored) {
            return n0.f23721a;
        }
    }

    protected final Object k(Object obj, c9.e eVar) {
        Object objE = this.f12738c.e(obj, eVar);
        return objE == d9.b.f() ? objE : n0.f23721a;
    }
}

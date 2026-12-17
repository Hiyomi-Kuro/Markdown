package androidx.work;

import android.content.Context;
import c9.e;
import e9.m;
import k6.j;
import kotlin.Metadata;
import l9.p;
import m9.t;
import oc.f0;
import oc.j0;
import oc.k;
import oc.k0;
import oc.q1;
import oc.v1;
import oc.x0;
import oc.y;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\tH¦@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000f\u001a\u00020\u000eH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\rJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\u0010\u0010\u000bJ\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0019\u001a\u00020\u00148\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR \u0010$\u001a\u00020\u001f8\u0016X\u0097\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010 \u0012\u0004\b#\u0010\u0013\u001a\u0004\b!\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006%"}, d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/ListenableWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lm8/a;", "Landroidx/work/ListenableWorker$a;", "p", "()Lm8/a;", "r", "(Lc9/e;)Ljava/lang/Object;", "Lk6/e;", "t", "d", "Ly8/n0;", "m", "()V", "Loc/y;", "u", "Loc/y;", "w", "()Loc/y;", "job", "Landroidx/work/impl/utils/futures/c;", "v", "Landroidx/work/impl/utils/futures/c;", "()Landroidx/work/impl/utils/futures/c;", "future", "Loc/f0;", "Loc/f0;", "s", "()Loc/f0;", "getCoroutineContext$annotations", "coroutineContext", "work-runtime-ktx_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public abstract class CoroutineWorker extends ListenableWorker {

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private final y job;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private final androidx.work.impl.utils.futures.c future;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private final f0 coroutineContext;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements Runnable {
        final /* synthetic */ CoroutineWorker p;

        a(CoroutineWorker coroutineWorker) {
            this.p = coroutineWorker;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.p.getFuture().isCancelled()) {
                q1.a.a(this.p.getJob(), null, 1, null);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f5775t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f5776u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ j f5777v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ CoroutineWorker f5778w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(j jVar, CoroutineWorker coroutineWorker, e eVar) {
            super(2, eVar);
            this.f5777v = jVar;
            this.f5778w = coroutineWorker;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j0 j0Var, e eVar) {
            return ((b) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j0) codexArg1, (e) codexArg2);
        }

        @Override // e9.a
        public final e a(Object obj, e eVar) {
            return new b(this.f5777v, this.f5778w, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            j jVar;
            Object objF = d9.b.f();
            int i10 = this.f5776u;
            if (i10 == 0) {
                y8.y.b(obj);
                j jVar2 = this.f5777v;
                CoroutineWorker coroutineWorker = this.f5778w;
                this.f5775t = jVar2;
                this.f5776u = 1;
                Object objT = coroutineWorker.t(this);
                if (objT == objF) {
                    return objF;
                }
                jVar = jVar2;
                obj = objT;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jVar = (j) this.f5775t;
                y8.y.b(obj);
            }
            jVar.c(obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends m implements p {

        /* JADX INFO: renamed from: u, reason: collision with package name */
        final /* synthetic */ CoroutineWorker u;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f5779t;

        c(CoroutineWorker coroutineWorker, e eVar) {
            super(2, eVar);
            this.u = coroutineWorker;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j0 j0Var, e eVar) {
            return ((c) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j0) codexArg1, (e) codexArg2);
        }

        @Override // e9.a
        public final e a(Object obj, e eVar) {
            return new c(this.u, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f5779t;
            try {
                if (i10 == 0) {
                    y8.y.b(obj);
                    CoroutineWorker coroutineWorker = this.u;
                    this.f5779t = 1;
                    obj = coroutineWorker.r(this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                this.u.getFuture().p((ListenableWorker.a) obj);
            } catch (Throwable th) {
                this.u.getFuture().q(th);
            }
            return n0.f23721a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        t.e(context, "appContext");
        t.e(workerParameters, "params");
        this.job = v1.b(null, 1, null);
        androidx.work.impl.utils.futures.c cVarT = androidx.work.impl.utils.futures.c.t();
        t.d(cVarT, "create()");
        this.future = cVarT;
        cVarT.a(new a(this), h().c());
        this.coroutineContext = x0.a();
    }

    static /* synthetic */ Object u(CoroutineWorker coroutineWorker, e eVar) {
        throw new IllegalStateException("Not implemented");
    }

    @Override // androidx.work.ListenableWorker
    public final m8.a d() {
        y yVarB = v1.b(null, 1, null);
        j0 j0VarA = k0.a(getCoroutineContext().y(yVarB));
        j jVar = new j(yVarB, null, 2, null);
        k.d(j0VarA, null, null, new b(jVar, this, null), 3, null);
        return jVar;
    }

    @Override // androidx.work.ListenableWorker
    public final void m() {
        super.m();
        this.future.cancel(false);
    }

    @Override // androidx.work.ListenableWorker
    public final m8.a p() {
        k.d(k0.a(getCoroutineContext().y(this.job)), null, null, new c(this, null), 3, null);
        return this.future;
    }

    public abstract Object r(e eVar);

    /* JADX INFO: renamed from: s, reason: from getter */
    public f0 getCoroutineContext() {
        return this.coroutineContext;
    }

    public Object t(e eVar) {
        return u(this, eVar);
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final androidx.work.impl.utils.futures.c getFuture() {
        return this.future;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final y getJob() {
        return this.job;
    }
}

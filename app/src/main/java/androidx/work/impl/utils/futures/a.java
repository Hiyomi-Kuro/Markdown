package androidx.work.impl.utils.futures;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a implements m8.a {
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException __r977Rethrow(Throwable failure) throws T {
        throw (T) failure;
    }

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final boolean f5938s = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Logger f5939t = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final b f5940u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Object f5941v;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    volatile Object f5942p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    volatile e f5943q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    volatile i f5944r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class b {
        private b() {
        }

        abstract boolean a(a aVar, e eVar, e eVar2);

        abstract boolean b(a aVar, Object obj, Object obj2);

        abstract boolean c(a aVar, i iVar, i iVar2);

        abstract void d(i iVar, i iVar2);

        abstract void e(i iVar, Thread thread);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f5945c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f5946d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f5947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f5948b;

        static {
            if (a.f5938s) {
                f5946d = null;
                f5945c = null;
            } else {
                f5946d = new c(false, null);
                f5945c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f5947a = z10;
            this.f5948b = th;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final d f5949b = new d(new C0095a("Failure occurred while trying to finish a future."));

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f5950a;

        /* JADX INFO: renamed from: androidx.work.impl.utils.futures.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static class C0095a extends Throwable {
            C0095a(String str) {
                super(str);
            }

            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        }

        d(Throwable th) {
            this.f5950a = (Throwable) a.e(th);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f5951d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f5952a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f5953b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f5954c;

        e(Runnable runnable, Executor executor) {
            this.f5952a = runnable;
            this.f5953b = executor;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5955a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5956b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5957c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5958d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f5959e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f5955a = atomicReferenceFieldUpdater;
            this.f5956b = atomicReferenceFieldUpdater2;
            this.f5957c = atomicReferenceFieldUpdater3;
            this.f5958d = atomicReferenceFieldUpdater4;
            this.f5959e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f5958d, aVar, eVar, eVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f5959e, aVar, obj, obj2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a aVar, i iVar, i iVar2) {
            return androidx.concurrent.futures.b.a(this.f5957c, aVar, iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            this.f5956b.lazySet(iVar, iVar2);
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            this.f5955a.lazySet(iVar, thread);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class g implements Runnable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final a f5960p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final m8.a f5961q;

        g(a aVar, m8.a aVar2) {
            this.f5960p = aVar;
            this.f5961q = aVar2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f5960p.f5942p != this) {
                return;
            }
            if (a.f5940u.b(this.f5960p, this, a.j(this.f5961q))) {
                a.g(this.f5960p);
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class h extends b {
        h() {
            super();
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f5943q != eVar) {
                        return false;
                    }
                    aVar.f5943q = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f5942p != obj) {
                        return false;
                    }
                    aVar.f5942p = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        boolean c(a aVar, i iVar, i iVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f5944r != iVar) {
                        return false;
                    }
                    aVar.f5944r = iVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void d(i iVar, i iVar2) {
            iVar.f5964b = iVar2;
        }

        @Override // androidx.work.impl.utils.futures.a.b
        void e(i iVar, Thread thread) {
            iVar.f5963a = thread;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class i {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final i f5962c = new i(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f5963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile i f5964b;

        i(boolean z10) {
        }

        void a(i iVar) {
            a.f5940u.d(this, iVar);
        }

        void b() {
            Thread thread = this.f5963a;
            if (thread != null) {
                this.f5963a = null;
                LockSupport.unpark(thread);
            }
        }

        i() {
            a.f5940u.e(this, Thread.currentThread());
        }
    }

    static {
        b hVar;
        Throwable failure = null;
        try {
            hVar = new f(AtomicReferenceFieldUpdater.newUpdater(i.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i.class, i.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, i.class, "r"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "q"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "p"));
        } catch (Throwable th) {
            failure = th;
            hVar = new h();
        }
        f5940u = hVar;
        if (failure != null) {
            f5939t.log(Level.SEVERE, "SafeAtomicHelper is broken!", failure);
        }
        f5941v = new Object();
    }

    protected a() {
    }

    private void b(StringBuilder sb2) {
        try {
            Object objK = k(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(s(objK));
            sb2.append("]");
        } catch (CancellationException unused) {
            sb2.append("CANCELLED");
        } catch (RuntimeException e10) {
            sb2.append("UNKNOWN, cause=[");
            sb2.append(e10.getClass());
            sb2.append(" thrown from get()]");
        } catch (ExecutionException e11) {
            sb2.append("FAILURE, cause=[");
            sb2.append(e11.getCause());
            sb2.append("]");
        }
    }

    private static CancellationException d(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static Object e(Object obj) {
        obj.getClass();
        return obj;
    }

    private e f(e eVar) {
        e eVar2;
        do {
            eVar2 = this.f5943q;
        } while (!f5940u.a(this, eVar2, e.f5951d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f5954c;
            eVar4.f5954c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    static void g(a aVar) {
        e eVar = null;
        while (true) {
            aVar.n();
            aVar.c();
            e eVarF = aVar.f(eVar);
            while (eVarF != null) {
                eVar = eVarF.f5954c;
                Runnable runnable = eVarF.f5952a;
                if (runnable instanceof g) {
                    g gVar = (g) runnable;
                    aVar = gVar.f5960p;
                    if (aVar.f5942p == gVar) {
                        if (f5940u.b(aVar, gVar, j(gVar.f5961q))) {
                        }
                    } else {
                        continue;
                    }
                } else {
                    h(runnable, eVarF.f5953b);
                }
                eVarF = eVar;
            }
            return;
        }
    }

    private static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f5939t.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    private Object i(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw d("Task was cancelled.", ((c) obj).f5948b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f5950a);
        }
        if (obj == f5941v) {
            return null;
        }
        return obj;
    }

    static Object j(m8.a aVar) {
        if (aVar instanceof a) {
            Object obj = ((a) aVar).f5942p;
            if (!(obj instanceof c)) {
                return obj;
            }
            c cVar = (c) obj;
            if (cVar.f5947a) {
                return cVar.f5948b != null ? new c(false, cVar.f5948b) : c.f5946d;
            }
            return obj;
        }
        boolean zIsCancelled = aVar.isCancelled();
        if ((!f5938s) && zIsCancelled) {
            return c.f5946d;
        }
        try {
            Object objK = k(aVar);
            return objK == null ? f5941v : objK;
        } catch (CancellationException e10) {
            if (zIsCancelled) {
                return new c(false, e10);
            }
            return new d(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + aVar, e10));
        } catch (ExecutionException e11) {
            return new d(e11.getCause());
        } catch (Throwable th) {
            return new d(th);
        }
    }

    private static Object k(Future future) throws ExecutionException {
        Object obj;
        boolean z10 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw __r977Rethrow(th);
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private void n() {
        i iVar;
        do {
            iVar = this.f5944r;
        } while (!f5940u.c(this, iVar, i.f5962c));
        while (iVar != null) {
            iVar.b();
            iVar = iVar.f5964b;
        }
    }

    private void o(i iVar) {
        iVar.f5963a = null;
        while (true) {
            i iVar2 = this.f5944r;
            if (iVar2 == i.f5962c) {
                return;
            }
            i iVar3 = null;
            while (iVar2 != null) {
                i iVar4 = iVar2.f5964b;
                if (iVar2.f5963a != null) {
                    iVar3 = iVar2;
                } else if (iVar3 != null) {
                    iVar3.f5964b = iVar4;
                    if (iVar3.f5963a == null) {
                    }
                } else if (!f5940u.c(this, iVar2, iVar4)) {
                }
                iVar2 = iVar4;
            }
            return;
        }
    }

    private String s(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // m8.a
    public final void a(Runnable runnable, Executor executor) {
        e(runnable);
        e(executor);
        e eVar = this.f5943q;
        if (eVar != e.f5951d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f5954c = eVar;
                if (f5940u.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f5943q;
                }
            } while (eVar != e.f5951d);
        }
        h(runnable, executor);
    }

    protected void c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f5942p;
        if (!(obj == null) && !(obj instanceof g)) {
            return false;
        }
        if (f5938s) {
            cVar = new c(z10, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z10 ? c.f5945c : c.f5946d;
        }
        boolean z11 = false;
        a aVar = this;
        while (true) {
            if (f5940u.b(aVar, obj, cVar)) {
                if (z10) {
                    aVar.l();
                }
                g(aVar);
                if (obj instanceof g) {
                    m8.a aVar2 = ((g) obj).f5961q;
                    if (aVar2 instanceof a) {
                        aVar = (a) aVar2;
                        obj = aVar.f5942p;
                        if ((obj == null) | (obj instanceof g)) {
                            z11 = true;
                        }
                    } else {
                        aVar2.cancel(z10);
                    }
                }
                return true;
            }
            obj = aVar.f5942p;
            if (!(obj instanceof g)) {
                return z11;
            }
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws InterruptedException, ExecutionException, TimeoutException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f5942p;
        if ((obj != null) && (!(obj instanceof g))) {
            return i(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i iVar = this.f5944r;
            if (iVar != i.f5962c) {
                i iVar2 = new i();
                while (true) {
                    iVar2.a(iVar);
                    if (f5940u.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                o(iVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f5942p;
                            if ((obj2 != null) && (!(obj2 instanceof g))) {
                                return i(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        o(iVar2);
                        break;
                    }
                    iVar = this.f5944r;
                    if (iVar == i.f5962c) {
                    }
                }
            }
            return i(this.f5942p);
        }
        while (nanos > 0) {
            Object obj3 = this.f5942p;
            if ((obj3 != null) && (!(obj3 instanceof g))) {
                return i(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String str = "Waited " + j10 + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j11 = -nanos;
            long jConvert = timeUnit.convert(j11, TimeUnit.NANOSECONDS);
            long nanos2 = j11 - timeUnit.toNanos(jConvert);
            boolean z10 = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z10) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z10) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f5942p instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        Object obj = this.f5942p;
        return (!(obj instanceof g)) & (obj != null);
    }

    protected void l() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String m() {
        Object obj = this.f5942p;
        if (obj instanceof g) {
            return "setFuture=[" + s(((g) obj).f5961q) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    protected boolean p(Object obj) {
        if (obj == null) {
            obj = f5941v;
        }
        if (!f5940u.b(this, null, obj)) {
            return false;
        }
        g(this);
        return true;
    }

    protected boolean q(Throwable th) {
        if (!f5940u.b(this, null, new d((Throwable) e(th)))) {
            return false;
        }
        g(this);
        return true;
    }

    protected boolean r(m8.a aVar) {
        d dVar;
        e(aVar);
        Object obj = this.f5942p;
        if (obj == null) {
            if (aVar.isDone()) {
                if (!f5940u.b(this, null, j(aVar))) {
                    return false;
                }
                g(this);
                return true;
            }
            g gVar = new g(this, aVar);
            if (f5940u.b(this, null, gVar)) {
                try {
                    aVar.a(gVar, androidx.work.impl.utils.futures.b.INSTANCE);
                } catch (Throwable th) {
                    try {
                        dVar = new d(th);
                    } catch (Throwable unused) {
                        dVar = d.f5949b;
                    }
                    f5940u.b(this, gVar, dVar);
                }
                return true;
            }
            obj = this.f5942p;
        }
        if (obj instanceof c) {
            aVar.cancel(((c) obj).f5947a);
        }
        return false;
    }

    public String toString() {
        String strM;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            b(sb2);
        } else {
            try {
                strM = m();
            } catch (RuntimeException e10) {
                strM = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strM != null && !strM.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strM);
                sb2.append("]");
            } else if (isDone()) {
                b(sb2);
            } else {
                sb2.append("PENDING");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() throws InterruptedException, ExecutionException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f5942p;
            if ((obj2 != null) & (!(obj2 instanceof g))) {
                return i(obj2);
            }
            i iVar = this.f5944r;
            if (iVar != i.f5962c) {
                i iVar2 = new i();
                do {
                    iVar2.a(iVar);
                    if (f5940u.c(this, iVar, iVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f5942p;
                            } else {
                                o(iVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof g))));
                        return i(obj);
                    }
                    iVar = this.f5944r;
                } while (iVar != i.f5962c);
            }
            return i(this.f5942p);
        }
        throw new InterruptedException();
    }
}

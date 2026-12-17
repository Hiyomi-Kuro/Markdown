package androidx.concurrent.futures;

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

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    static final boolean f3300s = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Logger f3301t = Logger.getLogger(a.class.getName());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    static final b f3302u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final Object f3303v;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    volatile Object f3304p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    volatile e f3305q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    volatile h f3306r;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class b {
        private b() {
        }

        abstract boolean a(a aVar, e eVar, e eVar2);

        abstract boolean b(a aVar, Object obj, Object obj2);

        abstract boolean c(a aVar, h hVar, h hVar2);

        abstract void d(h hVar, h hVar2);

        abstract void e(h hVar, Thread thread);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final c f3307c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final c f3308d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f3309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f3310b;

        static {
            if (a.f3300s) {
                f3308d = null;
                f3307c = null;
            } else {
                f3308d = new c(false, null);
                f3307c = new c(true, null);
            }
        }

        c(boolean z10, Throwable th) {
            this.f3309a = z10;
            this.f3310b = th;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static abstract class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f3311a = null;
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class e {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        static final e f3312d = new e(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Runnable f3313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Executor f3314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        e f3315c;

        e(Runnable runnable, Executor executor) {
            this.f3313a = runnable;
            this.f3314b = executor;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class f extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f3316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f3317b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f3318c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f3319d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final AtomicReferenceFieldUpdater f3320e;

        f(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
            super();
            this.f3316a = atomicReferenceFieldUpdater;
            this.f3317b = atomicReferenceFieldUpdater2;
            this.f3318c = atomicReferenceFieldUpdater3;
            this.f3319d = atomicReferenceFieldUpdater4;
            this.f3320e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            return androidx.concurrent.futures.b.a(this.f3319d, aVar, eVar, eVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            return androidx.concurrent.futures.b.a(this.f3320e, aVar, obj, obj2);
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a aVar, h hVar, h hVar2) {
            return androidx.concurrent.futures.b.a(this.f3318c, aVar, hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void d(h hVar, h hVar2) {
            this.f3317b.lazySet(hVar, hVar2);
        }

        @Override // androidx.concurrent.futures.a.b
        void e(h hVar, Thread thread) {
            this.f3316a.lazySet(hVar, thread);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class g extends b {
        g() {
            super();
        }

        @Override // androidx.concurrent.futures.a.b
        boolean a(a aVar, e eVar, e eVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f3305q != eVar) {
                        return false;
                    }
                    aVar.f3305q = eVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean b(a aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                try {
                    if (aVar.f3304p != obj) {
                        return false;
                    }
                    aVar.f3304p = obj2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        boolean c(a aVar, h hVar, h hVar2) {
            synchronized (aVar) {
                try {
                    if (aVar.f3306r != hVar) {
                        return false;
                    }
                    aVar.f3306r = hVar2;
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // androidx.concurrent.futures.a.b
        void d(h hVar, h hVar2) {
            hVar.f3323b = hVar2;
        }

        @Override // androidx.concurrent.futures.a.b
        void e(h hVar, Thread thread) {
            hVar.f3322a = thread;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class h {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final h f3321c = new h(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        volatile Thread f3322a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile h f3323b;

        h(boolean z10) {
        }

        void a(h hVar) {
            a.f3302u.d(this, hVar);
        }

        void b() {
            Thread thread = this.f3322a;
            if (thread != null) {
                this.f3322a = null;
                LockSupport.unpark(thread);
            }
        }

        h() {
            a.f3302u.e(this, Thread.currentThread());
        }
    }

    static {
        b gVar;
        Throwable failure = null;
        try {
            gVar = new f(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(a.class, h.class, "r"), AtomicReferenceFieldUpdater.newUpdater(a.class, e.class, "q"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "p"));
        } catch (Throwable th) {
            failure = th;
            gVar = new g();
        }
        f3302u = gVar;
        if (failure != null) {
            f3301t.log(Level.SEVERE, "SafeAtomicHelper is broken!", failure);
        }
        f3303v = new Object();
    }

    protected a() {
    }

    private void b(StringBuilder sb2) {
        try {
            Object objJ = j(this);
            sb2.append("SUCCESS, result=[");
            sb2.append(p(objJ));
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
            eVar2 = this.f3305q;
        } while (!f3302u.a(this, eVar2, e.f3312d));
        e eVar3 = eVar;
        e eVar4 = eVar2;
        while (eVar4 != null) {
            e eVar5 = eVar4.f3315c;
            eVar4.f3315c = eVar3;
            eVar3 = eVar4;
            eVar4 = eVar5;
        }
        return eVar3;
    }

    static void g(a aVar) {
        aVar.m();
        aVar.c();
        e eVarF = aVar.f(null);
        while (eVarF != null) {
            e eVar = eVarF.f3315c;
            h(eVarF.f3313a, eVarF.f3314b);
            eVarF = eVar;
        }
    }

    private static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            f3301t.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e10);
        }
    }

    private Object i(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw d("Task was cancelled.", ((c) obj).f3310b);
        }
        if (obj instanceof d) {
            throw new ExecutionException(((d) obj).f3311a);
        }
        if (obj == f3303v) {
            return null;
        }
        return obj;
    }

    static Object j(Future future) throws ExecutionException {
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
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private void m() {
        h hVar;
        do {
            hVar = this.f3306r;
        } while (!f3302u.c(this, hVar, h.f3321c));
        while (hVar != null) {
            hVar.b();
            hVar = hVar.f3323b;
        }
    }

    private void n(h hVar) {
        hVar.f3322a = null;
        while (true) {
            h hVar2 = this.f3306r;
            if (hVar2 == h.f3321c) {
                return;
            }
            h hVar3 = null;
            while (hVar2 != null) {
                h hVar4 = hVar2.f3323b;
                if (hVar2.f3322a != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f3323b = hVar4;
                    if (hVar3.f3322a == null) {
                    }
                } else if (!f3302u.c(this, hVar2, hVar4)) {
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    private String p(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    @Override // m8.a
    public final void a(Runnable runnable, Executor executor) {
        e(runnable);
        e(executor);
        e eVar = this.f3305q;
        if (eVar != e.f3312d) {
            e eVar2 = new e(runnable, executor);
            do {
                eVar2.f3315c = eVar;
                if (f3302u.a(this, eVar, eVar2)) {
                    return;
                } else {
                    eVar = this.f3305q;
                }
            } while (eVar != e.f3312d);
        }
        h(runnable, executor);
    }

    protected void c() {
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        c cVar;
        Object obj = this.f3304p;
        if (obj == null) {
            if (f3300s) {
                cVar = new c(z10, new CancellationException("Future.cancel() was called."));
            } else {
                cVar = z10 ? c.f3307c : c.f3308d;
            }
            if (f3302u.b(this, obj, cVar)) {
                if (z10) {
                    k();
                }
                g(this);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) throws InterruptedException, TimeoutException, ExecutionException {
        long nanos = timeUnit.toNanos(j10);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f3304p;
        if (obj != null) {
            return i(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            h hVar = this.f3306r;
            if (hVar != h.f3321c) {
                h hVar2 = new h();
                while (true) {
                    hVar2.a(hVar);
                    if (f3302u.c(this, hVar, hVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                n(hVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f3304p;
                            if (obj2 != null) {
                                return i(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        n(hVar2);
                        break;
                    }
                    hVar = this.f3306r;
                    if (hVar == h.f3321c) {
                    }
                }
            }
            return i(this.f3304p);
        }
        while (nanos > 0) {
            Object obj3 = this.f3304p;
            if (obj3 != null) {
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
        return this.f3304p instanceof c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f3304p != null;
    }

    protected void k() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String l() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    protected boolean o(Object obj) {
        if (obj == null) {
            obj = f3303v;
        }
        if (!f3302u.b(this, null, obj)) {
            return false;
        }
        g(this);
        return true;
    }

    public String toString() {
        String strL;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("[status=");
        if (isCancelled()) {
            sb2.append("CANCELLED");
        } else if (isDone()) {
            b(sb2);
        } else {
            try {
                strL = l();
            } catch (RuntimeException e10) {
                strL = "Exception thrown from implementation: " + e10.getClass();
            }
            if (strL != null && !strL.isEmpty()) {
                sb2.append("PENDING, info=[");
                sb2.append(strL);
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
            Object obj2 = this.f3304p;
            if (obj2 != null) {
                return i(obj2);
            }
            h hVar = this.f3306r;
            if (hVar != h.f3321c) {
                h hVar2 = new h();
                do {
                    hVar2.a(hVar);
                    if (f3302u.c(this, hVar, hVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f3304p;
                            } else {
                                n(hVar2);
                                throw new InterruptedException();
                            }
                        } while (!(obj != null));
                        return i(obj);
                    }
                    hVar = this.f3306r;
                } while (hVar != h.f3321c);
            }
            return i(this.f3304p);
        }
        throw new InterruptedException();
    }
}

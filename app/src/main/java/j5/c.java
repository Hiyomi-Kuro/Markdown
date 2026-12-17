package j5;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.IntCompanionObject;
import m9.v;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f12693s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f12694t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f12695u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f12696v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f12697w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f12698x;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f12697w = obj;
            this.f12698x |= IntCompanionObject.MIN_VALUE;
            return c.a(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f12699q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ qc.d f12700r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AtomicBoolean atomicBoolean, qc.d dVar) {
            super(1);
            this.f12699q = atomicBoolean;
            this.f12700r = dVar;
        }

        public final void a(Object obj) {
            if (this.f12699q.compareAndSet(false, true)) {
                this.f12700r.n(n0.f23721a);
            }
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a(obj);
            return n0.f23721a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x007b A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #2 {all -> 0x003b, blocks: (B:12:0x0037, B:23:0x0073, B:25:0x007b, B:20:0x0062, B:19:0x005d), top: B:38:0x0023, outer: #0 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0070 -> B:23:0x0073). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(c9.e r9) {
        /*
            boolean r0 = r9 instanceof j5.c.a
            if (r0 == 0) goto L13
            r0 = r9
            j5.c$a r0 = (j5.c.a) r0
            int r1 = r0.f12698x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12698x = r1
            goto L18
        L13:
            j5.c$a r0 = new j5.c$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f12697w
            java.lang.Object r1 = d9.b.f()
            int r2 = r0.f12698x
            r3 = 0
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L45
            if (r2 != r4) goto L3d
            java.lang.Object r2 = r0.f12696v
            qc.f r2 = (qc.f) r2
            java.lang.Object r6 = r0.f12695u
            qc.s r6 = (qc.s) r6
            java.lang.Object r7 = r0.f12694t
            h1.g r7 = (h1.g) r7
            java.lang.Object r8 = r0.f12693s
            java.util.concurrent.atomic.AtomicBoolean r8 = (java.util.concurrent.atomic.AtomicBoolean) r8
            y8.y.b(r9)     // Catch: java.lang.Throwable -> L3b
            goto L73
        L3b:
            r9 = move-exception
            goto L95
        L3d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L45:
            y8.y.b(r9)
            r9 = 6
            qc.d r6 = qc.g.b(r4, r5, r5, r9, r5)
            java.util.concurrent.atomic.AtomicBoolean r9 = new java.util.concurrent.atomic.AtomicBoolean
            r9.<init>(r3)
            h1.l$a r2 = h1.l.f11412e
            j5.c$b r7 = new j5.c$b
            r7.<init>(r9, r6)
            h1.g r7 = r2.j(r7)
            qc.f r2 = r6.iterator()     // Catch: java.lang.Throwable -> L3b
            r8 = r9
        L62:
            r0.f12693s = r8     // Catch: java.lang.Throwable -> L3b
            r0.f12694t = r7     // Catch: java.lang.Throwable -> L3b
            r0.f12695u = r6     // Catch: java.lang.Throwable -> L3b
            r0.f12696v = r2     // Catch: java.lang.Throwable -> L3b
            r0.f12698x = r4     // Catch: java.lang.Throwable -> L3b
            java.lang.Object r9 = r2.b(r0)     // Catch: java.lang.Throwable -> L3b
            if (r9 != r1) goto L73
            return r1
        L73:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L3b
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L3b
            if (r9 == 0) goto L8a
            java.lang.Object r9 = r2.next()     // Catch: java.lang.Throwable -> L3b
            y8.n0 r9 = (y8.n0) r9     // Catch: java.lang.Throwable -> L3b
            r8.set(r3)     // Catch: java.lang.Throwable -> L3b
            h1.l$a r9 = h1.l.f11412e     // Catch: java.lang.Throwable -> L3b
            r9.m()     // Catch: java.lang.Throwable -> L3b
            goto L62
        L8a:
            qc.k.a(r6, r5)     // Catch: java.lang.Throwable -> L93
            r7.a()
            y8.n0 r9 = y8.n0.f23721a
            return r9
        L93:
            r9 = move-exception
            goto L9b
        L95:
            throw r9     // Catch: java.lang.Throwable -> L96
        L96:
            r0 = move-exception
            qc.k.a(r6, r9)     // Catch: java.lang.Throwable -> L93
            throw r0     // Catch: java.lang.Throwable -> L93
        L9b:
            r7.a()
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: j5.c.a(c9.e):java.lang.Object");
    }
}

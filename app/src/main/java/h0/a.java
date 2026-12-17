package h0;

import c9.e;
import d2.c;
import d2.d0;
import d2.k0;
import e9.d;
import e9.k;
import kotlin.jvm.internal.IntCompanionObject;
import l9.l;
import l9.p;
import w.l1;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: h0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0193a extends d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f11338s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f11339t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f11340u;

        C0193a(e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f11339t = obj;
            this.f11340u |= IntCompanionObject.MIN_VALUE;
            return a.b(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends k implements p {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f11341r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private /* synthetic */ Object f11342s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ l f11343t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l lVar, e eVar) {
            super(2, eVar);
            this.f11343t = lVar;
        }

        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object u(c cVar, e eVar) {
            return ((b) a(cVar, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((c) codexArg1, (e) codexArg2);
        }

        @Override // e9.a
        public final e a(Object obj, e eVar) {
            b bVar = new b(this.f11343t, eVar);
            bVar.f11342s = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        
            if (r8 == r0) goto L15;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            int state = this.f11341r;
            if (state == 2) {
                y.b(obj);
                d0 result = (d0) obj;
                if (result != null) result.a();
                return n0.f23721a;
            }
            c target;
            if (state == 0) {
                y.b(obj);
                target = (c) this.f11342s;
                this.f11342s = target;
                this.f11341r = 1;
                obj = a.b(target, this);
                if (obj == suspended) return suspended;
            } else if (state == 1) {
                target = (c) this.f11342s;
                y.b(obj);
            } else throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            d0 result = (d0) obj;
            result.a();
            this.f11343t.m(q1.e.d(result.h()));
            this.f11342s = null;
            this.f11341r = 2;
            obj = l1.t(target, null, this, 1, null);
            if (obj == suspended) return suspended;
            result = (d0) obj;
            if (result != null) result.a();
            return n0.f23721a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069 A[LOOP:0: B:21:0x005a->B:25:0x0069, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0038 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0041 -> B:18:0x0044). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object b(d2.c r8, c9.e r9) {
        /*
            boolean r0 = r9 instanceof h0.a.C0193a
            if (r0 == 0) goto L13
            r0 = r9
            h0.a$a r0 = (h0.a.C0193a) r0
            int r1 = r0.f11340u
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11340u = r1
            goto L18
        L13:
            h0.a$a r0 = new h0.a$a
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f11339t
            java.lang.Object r1 = d9.b.f()
            int r2 = r0.f11340u
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r8 = r0.f11338s
            d2.c r8 = (d2.c) r8
            y8.y.b(r9)
            goto L44
        L2d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L35:
            y8.y.b(r9)
        L38:
            r0.f11338s = r8
            r0.f11340u = r3
            r9 = 0
            java.lang.Object r9 = d2.b.a(r8, r9, r0, r3, r9)
            if (r9 != r1) goto L44
            return r1
        L44:
            d2.r r9 = (d2.r) r9
            int r2 = r9.b()
            boolean r2 = d2.w.c(r2)
            if (r2 == 0) goto L38
            java.util.List r2 = r9.c()
            int r4 = r2.size()
            r5 = 0
            r6 = 0
        L5a:
            if (r6 >= r4) goto L6c
            java.lang.Object r7 = r2.get(r6)
            d2.d0 r7 = (d2.d0) r7
            boolean r7 = d2.s.a(r7)
            if (r7 != 0) goto L69
            goto L38
        L69:
            int r6 = r6 + 1
            goto L5a
        L6c:
            java.util.List r8 = r9.c()
            java.lang.Object r8 = r8.get(r5)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.a.b(d2.c, c9.e):java.lang.Object");
    }

    public static final Object c(k0 k0Var, l lVar, e eVar) {
        Object objD = w.d0.d(k0Var, new b(lVar, null), eVar);
        return objD == d9.b.f() ? objD : n0.f23721a;
    }
}

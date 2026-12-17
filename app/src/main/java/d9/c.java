package d9;

import c9.e;
import c9.i;
import e9.h;
import e9.j;
import l9.p;
import l9.q;
import m9.t;
import m9.v0;
import y8.y;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends j {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f9321q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ p f9322r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Object f9323s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e eVar, p pVar, Object obj) {
            super(eVar);
            this.f9322r = pVar;
            this.f9323s = obj;
            t.c(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // e9.a
        protected Object z(Object obj) {
            int i10 = this.f9321q;
            if (i10 == 0) {
                this.f9321q = 1;
                y.b(obj);
                t.c(this.f9322r, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((p) v0.d(this.f9322r, 2)).u(this.f9323s, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f9321q = 2;
            y.b(obj);
            return obj;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f9324s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ p f9325t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ Object f9326u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar, i iVar, p pVar, Object obj) {
            super(eVar, iVar);
            this.f9325t = pVar;
            this.f9326u = obj;
            t.c(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // e9.a
        protected Object z(Object obj) {
            int i10 = this.f9324s;
            if (i10 == 0) {
                this.f9324s = 1;
                y.b(obj);
                t.c(this.f9325t, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((p) v0.d(this.f9325t, 2)).u(this.f9326u, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f9324s = 2;
            y.b(obj);
            return obj;
        }
    }

    /* JADX INFO: renamed from: d9.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0152c extends j {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0152c(e eVar) {
            super(eVar);
            t.c(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // e9.a
        protected Object z(Object obj) {
            y.b(obj);
            return obj;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d extends e9.d {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(e eVar, i iVar) {
            super(eVar, iVar);
            t.c(eVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // e9.a
        protected Object z(Object obj) {
            y.b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e a(p pVar, Object obj, e eVar) {
        t.e(pVar, "<this>");
        t.e(eVar, "completion");
        e eVarA = h.a(eVar);
        if (pVar instanceof e9.a) {
            return ((e9.a) pVar).a(obj, eVarA);
        }
        i context = eVarA.getContext();
        return context == c9.j.f7120p ? new a(eVarA, pVar, obj) : new b(eVarA, context, pVar, obj);
    }

    private static final e b(e eVar) {
        i context = eVar.getContext();
        return context == c9.j.f7120p ? new C0152c(eVar) : new d(eVar, context);
    }

    public static e c(e eVar) {
        e eVarC;
        t.e(eVar, "<this>");
        e9.d dVar = eVar instanceof e9.d ? (e9.d) eVar : null;
        return (dVar == null || (eVarC = dVar.C()) == null) ? eVar : eVarC;
    }

    public static Object d(p pVar, Object obj, e eVar) {
        t.e(pVar, "<this>");
        t.e(eVar, "completion");
        return ((p) v0.d(pVar, 2)).u(obj, b(h.a(eVar)));
    }

    public static Object e(q qVar, Object obj, Object obj2, e eVar) {
        t.e(qVar, "<this>");
        t.e(eVar, "completion");
        return ((q) v0.d(qVar, 3)).l(obj, obj2, b(h.a(eVar)));
    }
}

package p4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import m9.o0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f15929a = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: p4.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0301a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f15930t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            /* synthetic */ Object f15931u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ List f15932v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0301a(List list, c9.e eVar) {
                super(2, eVar);
                this.f15932v = list;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(s sVar, c9.e eVar) {
                return ((C0301a) a(sVar, eVar)).z(n0.f23721a);
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj1, Object obj2) {
                return D((s) obj1, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                C0301a c0301a = new C0301a(this.f15932v, eVar);
                c0301a.f15931u = obj;
                return c0301a;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f15930t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    s sVar = (s) this.f15931u;
                    a aVar = h.f15929a;
                    List list = this.f15932v;
                    this.f15930t = 1;
                    if (aVar.c(list, sVar, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                return n0.f23721a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        final class b extends e9.d {

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f15933s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f15934t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            /* synthetic */ Object f15935u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            int f15937w;

            b(c9.e eVar) {
                super(eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                this.f15935u = obj;
                this.f15937w |= IntCompanionObject.MIN_VALUE;
                return a.this.c(null, null, this);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class c extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f15938t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            Object f15939u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            Object f15940v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            int f15941w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            /* synthetic */ Object f15942x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ List f15943y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            final /* synthetic */ List f15944z;

            /* JADX INFO: renamed from: p4.h$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0302a extends e9.m implements l9.l {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f15945t;

                C0302a(g gVar, c9.e eVar) {
                    super(1, eVar);
                }

                public final c9.e D(c9.e eVar) {
                    return new C0302a(null, eVar);
                }

                /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
                public final Object E(c9.e eVar) {
                    return ((C0302a) D(eVar)).z(n0.f23721a);
                }

                @Override // l9.l
                public /* bridge */ /* synthetic */ Object m(Object obj1) {
                    return E((c9.e) obj1);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    d9.b.f();
                    int i10 = this.f15945t;
                    if (i10 == 0) {
                        y8.y.b(obj);
                        this.f15945t = 1;
                        throw null;
                    }
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                    return n0.f23721a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(List list, List list2, c9.e eVar) {
                super(2, eVar);
                this.f15943y = list;
                this.f15944z = list2;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(Object obj, c9.e eVar) {
                return ((c) a(obj, eVar)).z(n0.f23721a);
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj1, Object obj2) {
                return D(obj1, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                c cVar = new c(this.f15943y, this.f15944z, eVar);
                cVar.f15942x = obj;
                return cVar;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                List list;
                Iterator it;
                d9.b.f();
                int i10 = this.f15941w;
                if (i10 == 0) {
                    y8.y.b(obj);
                    obj = this.f15942x;
                    List list2 = this.f15943y;
                    list = this.f15944z;
                    it = list2.iterator();
                } else if (i10 == 1) {
                    Object obj2 = this.f15940v;
                    androidx.appcompat.app.g0.a(this.f15939u);
                    Iterator it2 = (Iterator) this.f15938t;
                    List list3 = (List) this.f15942x;
                    y8.y.b(obj);
                    if (((Boolean) obj).booleanValue()) {
                        list3.add(new C0302a(null, null));
                        this.f15942x = list3;
                        this.f15938t = it2;
                        this.f15939u = null;
                        this.f15940v = null;
                        this.f15941w = 2;
                        throw null;
                    }
                    obj = obj2;
                    it = it2;
                    list = list3;
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) this.f15938t;
                    list = (List) this.f15942x;
                    y8.y.b(obj);
                }
                if (!it.hasNext()) {
                    return obj;
                }
                androidx.appcompat.app.g0.a(it.next());
                this.f15942x = list;
                this.f15938t = it;
                this.f15939u = null;
                this.f15940v = obj;
                this.f15941w = 1;
                throw null;
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x006f  */
        /* JADX WARN: Code duplicated, block: B:37:0x0098  */
        /* JADX WARN: Code duplicated, block: B:39:0x009b  */
        /* JADX WARN: Code duplicated, block: B:43:0x0081 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0069->B:45:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0086 -> B:25:0x0069). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0089 -> B:25:0x0069). Please report as a decompilation issue!!! */
        public final Object c(List list, s sVar, c9.e continuation) {
            b state;
            if (continuation instanceof b && ((((b) continuation).f15937w & IntCompanionObject.MIN_VALUE) != 0)) {
                state = (b) continuation; state.f15937w &= ~IntCompanionObject.MIN_VALUE;
            } else state = new b(continuation);
            Object result = state.f15935u, suspended = d9.b.f();
            Iterator iterator;
            o0 failures;
            if (state.f15937w == 0) {
                y8.y.b(result);
                java.util.ArrayList callbacks = new java.util.ArrayList();
                state.f15933s = callbacks; state.f15937w = 1;
                result = sVar.a(new c(list, callbacks, null), state);
                if (result == suspended) return suspended;
                list = callbacks;
                failures = new o0(); iterator = list.iterator();
            } else if (state.f15937w == 1) {
                list = (List) state.f15933s; y8.y.b(result);
                failures = new o0(); iterator = list.iterator();
            } else if (state.f15937w == 2) {
                failures = (o0) state.f15933s; iterator = (Iterator) state.f15934t;
                try { y8.y.b(result); }
                catch (Throwable failure) { recordFailure(failures, failure); }
            } else throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            while (iterator.hasNext()) {
                l9.l callback = (l9.l) iterator.next();
                state.f15933s = failures; state.f15934t = iterator; state.f15937w = 2;
                try { if (callback.m(state) == suspended) return suspended; }
                catch (Throwable failure) { recordFailure(failures, failure); }
            }
            Throwable failure = (Throwable) failures.f14422p;
            if (failure != null) throw y8.y.nativeRethrow(failure);
            return n0.f23721a;
        }

        private static void recordFailure(o0 failures, Throwable failure) {
            Throwable first = (Throwable) failures.f14422p;
            if (first == null) failures.f14422p = failure;
            else y8.g.a(first, failure);
        }

        public final l9.p b(List list) {
            m9.t.e(list, "migrations");
            return new C0301a(list, null);
        }

        private a() {
        }
    }
}

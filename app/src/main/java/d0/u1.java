package d0;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f8926t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f8927u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ d2.k0 f8928v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ e2 f8929w;

        /* JADX INFO: renamed from: d0.u1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0144a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f8930t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ d2.k0 f8931u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ e2 f8932v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0144a(d2.k0 k0Var, e2 e2Var, c9.e eVar) {
                super(2, eVar);
                this.f8931u = k0Var;
                this.f8932v = e2Var;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(oc.j0 j0Var, c9.e eVar) {
                return ((C0144a) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override
            public Object u(Object codexArg1, Object codexArg2) {
                return u((oc.j0) codexArg1, (c9.e) codexArg2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new C0144a(this.f8931u, this.f8932v, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f8930t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    d2.k0 k0Var = this.f8931u;
                    e2 e2Var = this.f8932v;
                    this.f8930t = 1;
                    if (u1.m(k0Var, e2Var, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                return y8.n0.f23721a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f8933t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ d2.k0 f8934u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ e2 f8935v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(d2.k0 k0Var, e2 e2Var, c9.e eVar) {
                super(2, eVar);
                this.f8934u = k0Var;
                this.f8935v = e2Var;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(oc.j0 j0Var, c9.e eVar) {
                return ((b) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override
            public Object u(Object codexArg1, Object codexArg2) {
                return u((oc.j0) codexArg1, (c9.e) codexArg2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new b(this.f8934u, this.f8935v, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f8933t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    d2.k0 k0Var = this.f8934u;
                    e2 e2Var = this.f8935v;
                    this.f8933t = 1;
                    if (u1.h(k0Var, e2Var, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                return y8.n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d2.k0 k0Var, e2 e2Var, c9.e eVar) {
            super(2, eVar);
            this.f8928v = k0Var;
            this.f8929w = e2Var;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((oc.j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.f8928v, this.f8929w, eVar);
            aVar.f8927u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f8926t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            oc.j0 j0Var = (oc.j0) this.f8927u;
            oc.l0 l0Var = oc.l0.UNDISPATCHED;
            oc.k.d(j0Var, null, l0Var, new C0144a(this.f8928v, this.f8929w, null), 1, null);
            return oc.k.d(j0Var, null, l0Var, new b(this.f8928v, this.f8929w, null), 1, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.k implements l9.p {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Object f8936r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f8937s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private /* synthetic */ Object f8938t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ e2 f8939u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(e2 e2Var, c9.e eVar) {
            super(2, eVar);
            this.f8939u = e2Var;
        }

        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object u(d2.c cVar, c9.e eVar) {
            return ((b) a(cVar, eVar)).z(y8.n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((d2.c) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = new b(this.f8939u, eVar);
            bVar.f8938t = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005d, code lost:
        
            if (r14 == r0) goto L17;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005d -> B:18:0x0060). Please report as a decompilation issue!!! */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            d2.c cursor;
            d2.d0 item;
            boolean request;
            switch (this.f8937s) {
                case 0:
                    y8.y.b(obj);
                    cursor = (d2.c) this.f8938t;
                    this.f8938t = cursor;
                    this.f8937s = 1;
                    obj = w.l1.f(cursor, false, null, this, 2, null);
                    if (obj == suspended) {
                        return suspended;
                    }
                    item = (d2.d0) obj;
                    this.f8939u.a(item.h());
                    request = true;
                    break;
                case 1:
                    cursor = (d2.c) this.f8938t;
                    y8.y.b(obj);
                    item = (d2.d0) obj;
                    this.f8939u.a(item.h());
                    request = true;
                    break;
                case 2:
                    item = (d2.d0) this.f8936r;
                    cursor = (d2.c) this.f8938t;
                    y8.y.b(obj);
                    request = false;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            while (true) {
                if (request) {
                    this.f8938t = cursor;
                    this.f8936r = item;
                    this.f8937s = 2;
                    obj = d2.b.a(cursor, null, this, 1, null);
                    if (obj == suspended) {
                        return suspended;
                    }
                }
                List entries = ((d2.r) obj).c();
                d2.d0 match = null;
                for (int i = 0; i < entries.size(); i++) {
                    d2.d0 candidate = (d2.d0) entries.get(i);
                    if (d2.c0.b(candidate.f(), item.f()) && candidate.i()) {
                        match = candidate;
                        break;
                    }
                }
                if (match == null) {
                    this.f8939u.d();
                    return y8.n0.f23721a;
                }
                item = match;
                request = true;
            }
        }
    }

    public static final Object g(d2.k0 k0Var, e2 e2Var, c9.e eVar) {
        Object objF = oc.k0.f(new a(k0Var, e2Var, null), eVar);
        return objF == d9.b.f() ? objF : y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h(d2.k0 k0Var, final e2 e2Var, c9.e eVar) {
        Object objG = w.__NativeAlias_s_aff024.g(k0Var, new l9.l() { // from class: d0.q1
            @Override // l9.l
            public final Object m(Object obj) {
                return u1.i(e2Var, (q1.e) obj);
            }
        }, new l9.a() { // from class: d0.r1
            @Override // l9.a
            public final Object b() {
                return u1.j(e2Var);
            }
        }, new l9.a() { // from class: d0.s1
            @Override // l9.a
            public final Object b() {
                return u1.k(e2Var);
            }
        }, new l9.p() { // from class: d0.t1
            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return u1.l(e2Var, (d2.d0) obj, (q1.e) obj2);
            }
        }, eVar);
        return objG == d9.b.f() ? objG : y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 i(e2 e2Var, q1.e eVar) {
        e2Var.b(eVar.t());
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 j(e2 e2Var) {
        e2Var.c();
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 k(e2 e2Var) {
        e2Var.onCancel();
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 l(e2 e2Var, d2.d0 d0Var, q1.e eVar) {
        e2Var.e(eVar.t());
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m(d2.k0 k0Var, e2 e2Var, c9.e eVar) {
        Object objD = w.d0.d(k0Var, new b(e2Var, null), eVar);
        return objD == d9.b.f() ? objD : y8.n0.f23721a;
    }
}

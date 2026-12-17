package j5;

import android.content.Context;
import m9.v;
import oc.j0;
import oc.k0;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f12705t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f12706u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Context f12707v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ l9.l f12708w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ l9.l f12709x;

        /* JADX INFO: renamed from: j5.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0233a extends v implements l9.a {

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ j0 f12710q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ l9.l f12711r;

            /* JADX INFO: renamed from: j5.e$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0234a extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f12712t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ l9.l f12713u;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0234a(l9.l lVar, c9.e eVar) {
                    super(2, eVar);
                    this.f12713u = lVar;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(j0 j0Var, c9.e eVar) {
                    return ((C0234a) a(j0Var, eVar)).z(n0.f23721a);
                }

                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return D((j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new C0234a(this.f12713u, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    Object objF = d9.b.f();
                    int i10 = this.f12712t;
                    if (i10 == 0) {
                        y.b(obj);
                        l9.l lVar = this.f12713u;
                        this.f12712t = 1;
                        if (lVar.m(this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        y.b(obj);
                    }
                    return n0.f23721a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0233a(j0 j0Var, l9.l lVar) {
                super(0);
                this.f12710q = j0Var;
                this.f12711r = lVar;
            }

            public final void a() {
                oc.k.d(this.f12710q, null, null, new C0234a(this.f12711r, null), 3, null);
            }

            @Override // l9.a
            public /* bridge */ /* synthetic */ Object b() {
                a();
                return n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Context context, l9.l lVar, l9.l lVar2, c9.e eVar) {
            super(2, eVar);
            this.f12707v = context;
            this.f12708w = lVar;
            this.f12709x = lVar2;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return D((j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.f12707v, this.f12708w, this.f12709x, eVar);
            aVar.f12706u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d dVar;
            Object objF = d9.b.f();
            int i10 = this.f12705t;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = (d) this.f12706u;
                try {
                    y.b(obj);
                    this.f12707v.unregisterReceiver(dVar);
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    this.f12707v.unregisterReceiver(dVar);
                    throw y8.y.nativeRethrow(th);
                }
            }
            y.b(obj);
            d dVar2 = new d(new C0233a((j0) this.f12706u, this.f12709x));
            this.f12707v.registerReceiver(dVar2, d.f12701b.a());
            try {
                dVar2.b(this.f12707v);
                l9.l lVar = this.f12708w;
                this.f12706u = dVar2;
                this.f12705t = 1;
                obj = lVar.m(this);
                if (obj == objF) {
                    return objF;
                }
                dVar = dVar2;
                this.f12707v.unregisterReceiver(dVar);
                return obj;
            } catch (Throwable th2) {
                dVar = dVar2;
                this.f12707v.unregisterReceiver(dVar);
                throw th2;
            }
        }
    }

    public static final Object a(Context context, l9.l lVar, l9.l lVar2, c9.e eVar) {
        return k0.f(new a(context, lVar2, lVar, null), eVar);
    }
}

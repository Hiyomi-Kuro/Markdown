package rc;

import kotlin.jvm.internal.IntCompanionObject;
import m9.k0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class c0 implements a0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f17421t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f17422u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ e0 f17423v;

        /* JADX INFO: renamed from: rc.c0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0327a implements e {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ k0 f17424p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ e f17425q;

            /* JADX INFO: renamed from: rc.c0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            final class C0328a extends e9.d {

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                /* synthetic */ Object f17426s;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                int f17428u;

                C0328a(c9.e eVar) {
                    super(eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    this.f17426s = obj;
                    this.f17428u |= IntCompanionObject.MIN_VALUE;
                    return C0327a.this.a(0, this);
                }
            }

            C0327a(k0 k0Var, e eVar) {
                this.f17424p = k0Var;
                this.f17425q = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object a(int i10, c9.e eVar) {
                C0328a c0328a;
                if (eVar instanceof C0328a) {
                    c0328a = (C0328a) eVar;
                    int i11 = c0328a.f17428u;
                    if ((i11 & IntCompanionObject.MIN_VALUE) != 0) {
                        c0328a.f17428u = i11 - IntCompanionObject.MIN_VALUE;
                    } else {
                        c0328a = new C0328a(eVar);
                    }
                } else {
                    c0328a = new C0328a(eVar);
                }
                Object obj = c0328a.f17426s;
                Object objF = d9.b.f();
                int i12 = c0328a.f17428u;
                if (i12 == 0) {
                    y8.y.b(obj);
                    if (i10 > 0) {
                        k0 k0Var = this.f17424p;
                        if (!k0Var.f14416p) {
                            k0Var.f14416p = true;
                            e eVar2 = this.f17425q;
                            y yVar = y.START;
                            c0328a.f17428u = 1;
                            if (eVar2.c(yVar, c0328a) == objF) {
                                return objF;
                            }
                        }
                    }
                    return n0.f23721a;
                }
                if (i12 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                return n0.f23721a;
            }

            @Override // rc.e
            public /* bridge */ /* synthetic */ Object c(Object obj, c9.e eVar) {
                return a(((Number) obj).intValue(), eVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(e0 e0Var, c9.e eVar) {
            super(2, eVar);
            this.f17423v = e0Var;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(e eVar, c9.e eVar2) {
            return ((a) a(eVar, eVar2)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((e) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.f17423v, eVar);
            aVar.f17422u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f17421t;
            if (i10 == 0) {
                y8.y.b(obj);
                e eVar = (e) this.f17422u;
                k0 k0Var = new k0();
                e0 e0Var = this.f17423v;
                C0327a c0327a = new C0327a(k0Var, eVar);
                this.f17421t = 1;
                if (e0Var.a(c0327a, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            throw new y8.k();
        }
    }

    @Override // rc.a0
    public d a(e0 e0Var) {
        return f.o(new a(e0Var, null));
    }

    public String toString() {
        return "SharingStarted.Lazily";
    }
}

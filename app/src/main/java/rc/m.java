package rc;

import kotlin.jvm.internal.IntCompanionObject;
import m9.k0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class m {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements rc.d {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ rc.d f17480p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.p f17481q;

        public a(rc.d dVar, l9.p pVar) {
            this.f17480p = dVar;
            this.f17481q = pVar;
        }

        @Override // rc.d
        public Object a(e eVar, c9.e eVar2) {
            Object objA = this.f17480p.a(new b(new k0(), eVar, this.f17481q), eVar2);
            return objA == d9.b.f() ? objA : n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b implements e {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ k0 f17482p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ e f17483q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ l9.p f17484r;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        final class a extends e9.d {

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f17485s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f17486t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            /* synthetic */ Object f17487u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            int f17489w;

            a(c9.e eVar) {
                super(eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                this.f17487u = obj;
                this.f17489w |= IntCompanionObject.MIN_VALUE;
                return b.this.c(null, this);
            }
        }

        b(k0 k0Var, e eVar, l9.p pVar) {
            this.f17482p = k0Var;
            this.f17483q = eVar;
            this.f17484r = pVar;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0074  */
        /* JADX WARN: Code duplicated, block: B:36:0x008b  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        
            if (r8.c(r7, r0) == r1) goto L33;
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0085, code lost:
        
            if (r8.c(r7, r0) == r1) goto L33;
         */
        @Override // rc.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object c(Object obj, c9.e eVar) {
            a aVar;
            b bVar;
            if (eVar instanceof a) {
                aVar = (a) eVar;
                int i10 = aVar.f17489w;
                if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                    aVar.f17489w = i10 - IntCompanionObject.MIN_VALUE;
                } else {
                    aVar = new a(eVar);
                }
            } else {
                aVar = new a(eVar);
            }
            Object objU = aVar.f17487u;
            Object objF = d9.b.f();
            int i11 = aVar.f17489w;
            if (i11 != 0) {
                if (i11 == 1) {
                    y8.y.b(objU);
                    return n0.f23721a;
                }
                if (i11 == 2) {
                    obj = aVar.f17486t;
                    bVar = (b) aVar.f17485s;
                    y8.y.b(objU);
                    if (!((Boolean) objU).booleanValue()) {
                        return n0.f23721a;
                    }
                    bVar.f17482p.f14416p = true;
                    e eVar2 = bVar.f17483q;
                    aVar.f17485s = null;
                    aVar.f17486t = null;
                    aVar.f17489w = 3;
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(objU);
                }
                return n0.f23721a;
            }
            y8.y.b(objU);
            if (this.f17482p.f14416p) {
                e eVar3 = this.f17483q;
                aVar.f17489w = 1;
            } else {
                l9.p pVar = this.f17484r;
                aVar.f17485s = this;
                aVar.f17486t = obj;
                aVar.f17489w = 2;
                objU = pVar.u(obj, aVar);
                if (objU != objF) {
                    bVar = this;
                    if (!((Boolean) objU).booleanValue()) {
                        return n0.f23721a;
                    }
                    bVar.f17482p.f14416p = true;
                    e eVar4 = bVar.f17483q;
                    aVar.f17485s = null;
                    aVar.f17486t = null;
                    aVar.f17489w = 3;
                }
            }
            return objF;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c implements rc.d {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ rc.d f17490p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ l9.p f17491q;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public final class a extends e9.d {

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            /* synthetic */ Object f17492s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f17493t;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            Object f17495v;

            public a(c9.e eVar) {
                super(eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                this.f17492s = obj;
                this.f17493t |= IntCompanionObject.MIN_VALUE;
                return c.this.a(null, this);
            }
        }

        public c(rc.d dVar, l9.p pVar) {
            this.f17490p = dVar;
            this.f17491q = pVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // rc.d
        public Object a(e eVar, c9.e eVar2) {
            a aVar;
            d dVar;
            if (eVar2 instanceof a) {
                aVar = (a) eVar2;
                int i10 = aVar.f17493t;
                if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                    aVar.f17493t = i10 - IntCompanionObject.MIN_VALUE;
                } else {
                    aVar = new a(eVar2);
                }
            } else {
                aVar = new a(eVar2);
            }
            Object obj = aVar.f17492s;
            Object objF = d9.b.f();
            int i11 = aVar.f17493t;
            if (i11 == 0) {
                y8.y.b(obj);
                rc.d dVar2 = this.f17490p;
                d dVar3 = new d(this.f17491q, eVar);
                try {
                    aVar.f17495v = dVar3;
                    aVar.f17493t = 1;
                    if (dVar2.a(dVar3, aVar) == objF) {
                        return objF;
                    }
                } catch (sc.a e10) {
                    dVar = dVar3;
                    sc.l.a(e10, dVar);
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = (d) aVar.f17495v;
                try {
                    y8.y.b(obj);
                } catch (sc.a e11) {
                    sc.l.a(e11, dVar);
                }
            }
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d implements e {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l9.p f17496p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ e f17497q;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public final class a extends e9.d {

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f17498s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            /* synthetic */ Object f17499t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f17500u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            Object f17502w;

            public a(c9.e eVar) {
                super(eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                this.f17499t = obj;
                this.f17500u |= IntCompanionObject.MIN_VALUE;
                return d.this.c(null, this);
            }
        }

        public d(l9.p pVar, e eVar) {
            this.f17496p = pVar;
            this.f17497q = eVar;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x007e  */
        /* JADX WARN: Code duplicated, block: B:29:0x0081  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
        
            if (r2.c(r9, r0) == r1) goto L24;
         */
        @Override // rc.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        /*
         * R929: reconstructed from smali_classes2/rc/m$d.smali:49-347.
         *
         * Registers p0=this, p1=obj, p2=continuation, v0=continuation, v1=coroutine
         * sentinel, v2=state/boolean, v3=2, v4=terminal flag, v5=null, v6=swap.
         * State 2 (:cond_* at 135-152) rejoins the shared tail at :goto_3 (325).
         * :goto_3 tests v4 (:cond_6, 326) and either returns y8.n0.a or executes
         * :cond_7 (337-347) which throws `new sc.a(p1)` carrying the rc.m$d owner.
         * The smali has no .catch entry, so there is no sc.a handler here: the
         * previous body's two `catch (sc.a)` blocks were a JADX copy of m$c's
         * cleanup shape and its tail after the first `throw` was unreachable.
         */
        public Object c(Object obj, c9.e eVar) {
            a aVar;
            Object obj2 = null;
            Object obj3 = null;
            d dVar;
            if (eVar instanceof a) {
                aVar = (a) eVar;
                int i10 = aVar.f17500u;
                if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                    aVar.f17500u = i10 - IntCompanionObject.MIN_VALUE;
                } else {
                    aVar = new a(eVar);
                }
            } else {
                aVar = new a(eVar);
            }
            Object obj4 = aVar.f17499t;
            Object objF = d9.b.f();
            int i11 = aVar.f17500u;
            boolean z10 = true;
            if (i11 == 0) {
                y8.y.b(obj4);
                l9.p pVar = this.f17496p;
                aVar.f17498s = this;
                aVar.f17502w = obj;
                aVar.f17500u = 1;
                m9.r.a(6);
                Object objU = pVar.u(obj, aVar);
                m9.r.a(7);
                if (objU == objF) {
                    return objF;
                }
                obj2 = objU;
                obj3 = obj;
                dVar = this;
            } else if (i11 == 1) {
                obj3 = aVar.f17502w;
                dVar = (d) aVar.f17498s;
                y8.y.b(obj4);
                obj2 = obj4;
            } else if (i11 == 2) {
                dVar = (d) aVar.f17498s;
                y8.y.b(obj4);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            if (i11 != 2) {
                if (((Boolean) obj2).booleanValue()) {
                    rc.e eVar2 = dVar.f17497q;
                    aVar.f17498s = dVar;
                    aVar.f17502w = null;
                    aVar.f17500u = 2;
                    if (eVar2.c(obj3, aVar) == objF) {
                        return objF;
                    }
                } else {
                    z10 = false;
                }
            }
            if (z10) {
                return n0.f23721a;
            }
            throw new sc.a(dVar);
        }
    }

    public static final rc.d a(rc.d dVar, l9.p pVar) {
        return new a(dVar, pVar);
    }

    public static final rc.d b(rc.d dVar, l9.p pVar) {
        return new c(dVar, pVar);
    }
}

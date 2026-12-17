package rc;

import java.util.NoSuchElementException;
import kotlin.jvm.internal.IntCompanionObject;
import m9.o0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class o {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements rc.e {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ o0 f17508p;

        public a(o0 o0Var) {
            this.f17508p = o0Var;
        }

        @Override // rc.e
        public Object c(Object obj, c9.e eVar) {
            this.f17508p.f14422p = obj;
            throw new sc.a(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements rc.e {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l9.p f17509p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ o0 f17510q;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public final class a extends e9.d {

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            Object f17511s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            /* synthetic */ Object f17512t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f17513u;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            Object f17515w;

            public a(c9.e eVar) {
                super(eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                this.f17512t = obj;
                this.f17513u |= IntCompanionObject.MIN_VALUE;
                return b.this.c(null, this);
            }
        }

        public b(l9.p pVar, o0 o0Var) {
            this.f17509p = pVar;
            this.f17510q = o0Var;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // rc.e
        public Object c(Object obj, c9.e eVar) {
            a aVar;
            b bVar;
            if (eVar instanceof a) {
                aVar = (a) eVar;
                int i10 = aVar.f17513u;
                if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                    aVar.f17513u = i10 - IntCompanionObject.MIN_VALUE;
                } else {
                    aVar = new a(eVar);
                }
            } else {
                aVar = new a(eVar);
            }
            Object objU = aVar.f17512t;
            Object objF = d9.b.f();
            int i11 = aVar.f17513u;
            if (i11 == 0) {
                y8.y.b(objU);
                l9.p pVar = this.f17509p;
                aVar.f17511s = this;
                aVar.f17515w = obj;
                aVar.f17513u = 1;
                m9.r.a(6);
                objU = pVar.u(obj, aVar);
                m9.r.a(7);
                if (objU == objF) {
                    return objF;
                }
                bVar = this;
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = aVar.f17515w;
                bVar = (b) aVar.f17511s;
                y8.y.b(objU);
            }
            if (!((Boolean) objU).booleanValue()) {
                return n0.f23721a;
            }
            bVar.f17510q.f14422p = obj;
            throw new sc.a(bVar);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f17516s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f17517t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f17518u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f17519v;

        c(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f17518u = obj;
            this.f17519v |= IntCompanionObject.MIN_VALUE;
            return rc.f.l(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f17520s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f17521t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f17522u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        /* synthetic */ Object f17523v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        int f17524w;

        d(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f17523v = obj;
            this.f17524w |= IntCompanionObject.MIN_VALUE;
            return rc.f.m(null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e implements rc.e {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ o0 f17525p;

        public e(o0 o0Var) {
            this.f17525p = o0Var;
        }

        @Override // rc.e
        public Object c(Object obj, c9.e eVar) {
            this.f17525p.f14422p = obj;
            throw new sc.a(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f17526s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f17527t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f17528u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f17529v;

        f(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f17528u = obj;
            this.f17529v |= IntCompanionObject.MIN_VALUE;
            return rc.f.n(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(rc.d dVar, c9.e eVar) {
        c cVar;
        o0 o0Var;
        sc.a e10;
        rc.e eVar2;
        if (eVar instanceof c) {
            cVar = (c) eVar;
            int i10 = cVar.f17519v;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                cVar.f17519v = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                cVar = new c(eVar);
            }
        } else {
            cVar = new c(eVar);
        }
        Object obj = cVar.f17518u;
        Object objF = d9.b.f();
        int i11 = cVar.f17519v;
        if (i11 == 0) {
            y8.y.b(obj);
            o0 o0Var2 = new o0();
            o0Var2.f14422p = sc.p.f18366a;
            rc.e aVar = new a(o0Var2);
            try {
                cVar.f17516s = o0Var2;
                cVar.f17517t = aVar;
                cVar.f17519v = 1;
                if (dVar.a(aVar, cVar) == objF) {
                    return objF;
                }
                o0Var = o0Var2;
            } catch (sc.a e11) {
                o0Var = o0Var2;
                e10 = e11;
                eVar2 = aVar;
                sc.l.a(e10, eVar2);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar2 = (a) cVar.f17517t;
            o0Var = (o0) cVar.f17516s;
            try {
                y8.y.b(obj);
            } catch (sc.a e12) {
                e10 = e12;
                sc.l.a(e10, eVar2);
            }
        }
        Object obj2 = o0Var.f14422p;
        if (obj2 != sc.p.f18366a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(rc.d dVar, l9.p pVar, c9.e eVar) {
        d dVar2;
        l9.p pVar2;
        o0 o0Var;
        sc.a e10;
        rc.e eVar2;
        if (eVar instanceof d) {
            dVar2 = (d) eVar;
            int i10 = dVar2.f17524w;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                dVar2.f17524w = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                dVar2 = new d(eVar);
            }
        } else {
            dVar2 = new d(eVar);
        }
        Object obj = dVar2.f17523v;
        Object objF = d9.b.f();
        int i11 = dVar2.f17524w;
        if (i11 == 0) {
            y8.y.b(obj);
            o0 o0Var2 = new o0();
            o0Var2.f14422p = sc.p.f18366a;
            rc.e bVar = new b(pVar, o0Var2);
            try {
                dVar2.f17520s = pVar;
                dVar2.f17521t = o0Var2;
                dVar2.f17522u = bVar;
                dVar2.f17524w = 1;
                if (dVar.a(bVar, dVar2) == objF) {
                    return objF;
                }
                pVar2 = pVar;
                o0Var = o0Var2;
            } catch (sc.a e11) {
                pVar2 = pVar;
                o0Var = o0Var2;
                e10 = e11;
                eVar2 = bVar;
                sc.l.a(e10, eVar2);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar2 = (b) dVar2.f17522u;
            o0Var = (o0) dVar2.f17521t;
            pVar2 = (l9.p) dVar2.f17520s;
            try {
                y8.y.b(obj);
            } catch (sc.a e12) {
                e10 = e12;
                sc.l.a(e10, eVar2);
            }
        }
        Object obj2 = o0Var.f14422p;
        if (obj2 != sc.p.f18366a) {
            return obj2;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate " + pVar2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object c(rc.d dVar, c9.e eVar) {
        f fVar;
        o0 o0Var;
        sc.a e10;
        rc.e eVar2;
        if (eVar instanceof f) {
            fVar = (f) eVar;
            int i10 = fVar.f17529v;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                fVar.f17529v = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                fVar = new f(eVar);
            }
        } else {
            fVar = new f(eVar);
        }
        Object obj = fVar.f17528u;
        Object objF = d9.b.f();
        int i11 = fVar.f17529v;
        if (i11 == 0) {
            y8.y.b(obj);
            o0 o0Var2 = new o0();
            rc.e eVar3 = new e(o0Var2);
            try {
                fVar.f17526s = o0Var2;
                fVar.f17527t = eVar3;
                fVar.f17529v = 1;
                if (dVar.a(eVar3, fVar) == objF) {
                    return objF;
                }
                o0Var = o0Var2;
            } catch (sc.a e11) {
                o0Var = o0Var2;
                e10 = e11;
                eVar2 = eVar3;
                sc.l.a(e10, eVar2);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eVar2 = (e) fVar.f17527t;
            o0Var = (o0) fVar.f17526s;
            try {
                y8.y.b(obj);
            } catch (sc.a e12) {
                e10 = e12;
                sc.l.a(e10, eVar2);
            }
        }
        return o0Var.f14422p;
    }
}

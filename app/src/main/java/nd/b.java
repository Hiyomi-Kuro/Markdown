package nd;

import e9.l;
import e9.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.IntCompanionObject;
import l9.p;
import m9.k;
import m9.t;
import s4.f;
import s4.i;
import y8.n0;
import y8.y;
import z8.u;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements nd.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f14759c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f14760d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final f.a f14761e = i.h("quick_action_configs");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p4.i f14762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final rc.d f14763b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: nd.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0286b extends m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f14764t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f14765u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ kd.a f14766v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0286b(kd.a aVar, c9.e eVar) {
            super(2, eVar);
            this.f14766v = aVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(f fVar, c9.e eVar) {
            return ((C0286b) a(fVar, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return D((f) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            C0286b c0286b = new C0286b(this.f14766v, eVar);
            c0286b.f14765u = obj;
            return c0286b;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            f fVar = (f) this.f14765u;
            d9.b.f();
            if (this.f14764t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y.b(obj);
            s4.c cVarC = fVar.c();
            kd.a aVar = this.f14766v;
            Set setD = (Set) cVarC.b(b.f14761e);
            if (setD == null) {
                setD = x0.d();
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Object obj2 : setD) {
                dd.b.a aVar2 = dd.b.f9474d;
                aVar2.d();
                if (!t.a(((kd.f) aVar2.a(kd.f.Companion.serializer(), (String) obj2)).getSurfaceKey(), aVar)) {
                    linkedHashSet.add(obj2);
                }
            }
            cVarC.i(b.f14761e, linkedHashSet);
            return cVarC;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class c extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f14767s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f14768t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        int f14770v;

        c(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f14768t = obj;
            this.f14770v |= IntCompanionObject.MIN_VALUE;
            return b.this.b(null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d implements rc.d {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ rc.d f14771p;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a implements rc.e {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ rc.e f14772p;

            /* JADX INFO: renamed from: nd.b$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            public final class C0287a extends e9.d {

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                /* synthetic */ Object f14773s;

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f14774t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                Object f14775u;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                Object f14777w;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                Object f14778x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                Object f14779y;

                /* JADX INFO: renamed from: z, reason: collision with root package name */
                int f14780z;

                public C0287a(c9.e eVar) {
                    super(eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    this.f14773s = obj;
                    this.f14774t |= IntCompanionObject.MIN_VALUE;
                    return a.this.c(null, this);
                }
            }

            public a(rc.e eVar) {
                this.f14772p = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // rc.e
            public final Object c(Object obj, c9.e eVar) {
                C0287a c0287a;
                if (eVar instanceof C0287a) {
                    c0287a = (C0287a) eVar;
                    int i10 = c0287a.f14774t;
                    if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                        c0287a.f14774t = i10 - IntCompanionObject.MIN_VALUE;
                    } else {
                        c0287a = new C0287a(eVar);
                    }
                } else {
                    c0287a = new C0287a(eVar);
                }
                Object obj2 = c0287a.f14773s;
                Object objF = d9.b.f();
                int i11 = c0287a.f14774t;
                if (i11 == 0) {
                    y.b(obj2);
                    rc.e eVar2 = this.f14772p;
                    Set setD = (Set) ((f) obj).b(b.f14761e);
                    if (setD == null) {
                        setD = x0.d();
                    }
                    c0287a.f14775u = l.a(obj);
                    c0287a.f14777w = l.a(c0287a);
                    c0287a.f14778x = l.a(obj);
                    c0287a.f14779y = l.a(eVar2);
                    c0287a.f14780z = 0;
                    c0287a.f14774t = 1;
                    if (eVar2.c(setD, c0287a) == objF) {
                        return objF;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y.b(obj2);
                }
                return n0.f23721a;
            }
        }

        public d(rc.d dVar) {
            this.f14771p = dVar;
        }

        @Override // rc.d
        public Object a(rc.e eVar, c9.e eVar2) {
            Object objA = this.f14771p.a(new a(eVar), eVar2);
            return objA == d9.b.f() ? objA : n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends m implements p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f14781t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f14782u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ kd.f f14783v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(kd.f fVar, c9.e eVar) {
            super(2, eVar);
            this.f14783v = fVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(f fVar, c9.e eVar) {
            return ((e) a(fVar, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return D((f) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            e eVar2 = new e(this.f14783v, eVar);
            eVar2.f14782u = obj;
            return eVar2;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object next;
            f fVar = (f) this.f14782u;
            d9.b.f();
            if (this.f14781t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y.b(obj);
            s4.c cVarC = fVar.c();
            kd.f fVar2 = this.f14783v;
            f.a aVar = b.f14761e;
            Set<String> setD = (Set) cVarC.b(b.f14761e);
            if (setD == null) {
                setD = x0.d();
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (String str : setD) {
                dd.b.a aVar2 = dd.b.f9474d;
                aVar2.d();
                linkedHashSet.add((kd.f) aVar2.a(kd.f.Companion.serializer(), str));
            }
            Iterator it = linkedHashSet.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!t.a(((kd.f) next).getSurfaceKey(), fVar2.getSurfaceKey()));
            Set<kd.f> setK = x0.k(x0.i(linkedHashSet, next), fVar2);
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            for (kd.f fVar3 : setK) {
                dd.b.a aVar3 = dd.b.f9474d;
                aVar3.d();
                linkedHashSet2.add(aVar3.b(zc.a.p(kd.f.Companion.serializer()), fVar3));
            }
            cVarC.i(aVar, linkedHashSet2);
            return cVarC;
        }
    }

    public b(p4.i iVar) {
        t.e(iVar, "dataStore");
        this.f14762a = iVar;
        this.f14763b = new d(iVar.getData());
    }

    @Override // nd.a
    public Object a(kd.a aVar, c9.e eVar) {
        Object objA = this.f14762a.a(new C0286b(aVar, null), eVar);
        return objA == d9.b.f() ? objA : n0.f23721a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // nd.a
    public Object b(kd.a aVar, c9.e eVar) {
        c cVar;
        if (eVar instanceof c) {
            cVar = (c) eVar;
            int i10 = cVar.f14770v;
            if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                cVar.f14770v = i10 - IntCompanionObject.MIN_VALUE;
            } else {
                cVar = new c(eVar);
            }
        } else {
            cVar = new c(eVar);
        }
        Object objN = cVar.f14768t;
        Object objF = d9.b.f();
        int i11 = cVar.f14770v;
        if (i11 == 0) {
            y.b(objN);
            rc.d dVarQ = rc.f.q(this.f14763b, oc.x0.b());
            cVar.f14767s = aVar;
            cVar.f14770v = 1;
            objN = rc.f.n(dVarQ, cVar);
            if (objN == objF) {
                return objF;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (kd.a) cVar.f14767s;
            y.b(objN);
        }
        Set set = (Set) objN;
        Object obj = null;
        if (set == null) {
            return null;
        }
        Set<String> set2 = set;
        ArrayList arrayList = new ArrayList(u.w(set2, 10));
        for (String str : set2) {
            dd.b.a aVar2 = dd.b.f9474d;
            aVar2.d();
            arrayList.add((kd.f) aVar2.a(kd.f.Companion.serializer(), str));
        }
        for (Object obj2 : arrayList) {
            if (t.a(((kd.f) obj2).getSurfaceKey(), aVar)) {
                obj = obj2;
                break;
            }
        }
        return (kd.f) obj;
    }

    @Override // nd.a
    public Object c(kd.f fVar, c9.e eVar) {
        Object objA = this.f14762a.a(new e(fVar, null), eVar);
        return objA == d9.b.f() ? objA : n0.f23721a;
    }
}

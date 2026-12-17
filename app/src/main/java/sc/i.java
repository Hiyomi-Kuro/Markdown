package sc;

import kotlin.jvm.internal.IntCompanionObject;
import m9.o0;
import oc.j0;
import oc.k0;
import oc.l0;
import oc.q1;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends g {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final l9.q f18342t;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f18343t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f18344u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ rc.e f18346w;

        /* JADX INFO: renamed from: sc.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0341a implements rc.e {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ o0 f18347p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ j0 f18348q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ i f18349r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ rc.e f18350s;

            /* JADX INFO: renamed from: sc.i$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0342a extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f18351t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ i f18352u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ rc.e f18353v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                final /* synthetic */ Object f18354w;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0342a(i iVar, rc.e eVar, Object obj, c9.e eVar2) {
                    super(2, eVar2);
                    this.f18352u = iVar;
                    this.f18353v = eVar;
                    this.f18354w = obj;
                }

                /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                public final Object D(j0 j0Var, c9.e eVar) {
                    return ((C0342a) a(j0Var, eVar)).z(n0.f23721a);
                }

                @Override // l9.p
                public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                    return D((j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new C0342a(this.f18352u, this.f18353v, this.f18354w, eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    Object objF = d9.b.f();
                    int i10 = this.f18351t;
                    if (i10 == 0) {
                        y.b(obj);
                        l9.q qVar = this.f18352u.f18342t;
                        rc.e eVar = this.f18353v;
                        Object obj2 = this.f18354w;
                        this.f18351t = 1;
                        if (qVar.l(eVar, obj2, this) == objF) {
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

            /* JADX INFO: renamed from: sc.i$a$a$b */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            final class b extends e9.d {

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                Object f18355s;

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                Object f18356t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                Object f18357u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                /* synthetic */ Object f18358v;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                int f18360x;

                b(c9.e eVar) {
                    super(eVar);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    this.f18358v = obj;
                    this.f18360x |= IntCompanionObject.MIN_VALUE;
                    return C0341a.this.c(null, this);
                }
            }

            C0341a(o0 o0Var, j0 j0Var, i iVar, rc.e eVar) {
                this.f18347p = o0Var;
                this.f18348q = j0Var;
                this.f18349r = iVar;
                this.f18350s = eVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // rc.e
            public final Object c(Object obj, c9.e eVar) {
                b bVar;
                C0341a c0341a;
                if (eVar instanceof b) {
                    bVar = (b) eVar;
                    int i10 = bVar.f18360x;
                    if ((i10 & IntCompanionObject.MIN_VALUE) != 0) {
                        bVar.f18360x = i10 - IntCompanionObject.MIN_VALUE;
                    } else {
                        bVar = new b(eVar);
                    }
                } else {
                    bVar = new b(eVar);
                }
                Object obj2 = bVar.f18358v;
                Object objF = d9.b.f();
                int i11 = bVar.f18360x;
                if (i11 == 0) {
                    y.b(obj2);
                    q1 q1Var = (q1) this.f18347p.f14422p;
                    if (q1Var != null) {
                        q1Var.d(new j());
                        bVar.f18355s = this;
                        bVar.f18356t = obj;
                        bVar.f18357u = q1Var;
                        bVar.f18360x = 1;
                        if (q1Var.X(bVar) == objF) {
                            return objF;
                        }
                    }
                    c0341a = this;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = bVar.f18356t;
                    c0341a = (C0341a) bVar.f18355s;
                    y.b(obj2);
                }
                c0341a.f18347p.f14422p = oc.k.d(c0341a.f18348q, null, l0.UNDISPATCHED, new C0342a(c0341a.f18349r, c0341a.f18350s, obj, null), 1, null);
                return n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(rc.e eVar, c9.e eVar2) {
            super(2, eVar2);
            this.f18346w = eVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = i.this.new a(this.f18346w, eVar);
            aVar.f18344u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f18343t;
            if (i10 == 0) {
                y.b(obj);
                j0 j0Var = (j0) this.f18344u;
                o0 o0Var = new o0();
                i iVar = i.this;
                rc.d dVar = iVar.f18338s;
                C0341a c0341a = new C0341a(o0Var, j0Var, iVar, this.f18346w);
                this.f18343t = 1;
                if (dVar.a(c0341a, this) == objF) {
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

    public /* synthetic */ i(l9.q qVar, rc.d dVar, c9.i iVar, int i10, qc.a aVar, int i11, m9.k kVar) {
        this(qVar, dVar, (i11 & 4) != 0 ? c9.j.f7120p : iVar, (i11 & 8) != 0 ? -2 : i10, (i11 & 16) != 0 ? qc.a.SUSPEND : aVar);
    }

    @Override // sc.e
    protected e g(c9.i iVar, int i10, qc.a aVar) {
        return new i(this.f18342t, this.f18338s, iVar, i10, aVar);
    }

    @Override // sc.g
    protected Object s(rc.e eVar, c9.e eVar2) {
        Object objF = k0.f(new a(eVar, null), eVar2);
        return objF == d9.b.f() ? objF : n0.f23721a;
    }

    public i(l9.q qVar, rc.d dVar, c9.i iVar, int i10, qc.a aVar) {
        super(dVar, iVar, i10, aVar);
        this.f18342t = qVar;
    }
}

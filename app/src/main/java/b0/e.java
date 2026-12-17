package b0;

import e9.m;
import h2.q;
import j2.f0;
import j2.g0;
import j2.l;
import k1.n;
import l9.p;
import m9.t;
import oc.j0;
import oc.k;
import oc.k0;
import q1.g;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends n.c implements n2.a, g0 {
    private c D;
    private final boolean E;
    private boolean F;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends m implements p {

        final e v;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f5981t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f5982u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ q f5984w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ l9.a f5985x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ l9.a f5986y;

        /* JADX INFO: renamed from: b0.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0099a extends m implements p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f5987t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ e f5988u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ q f5989v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ l9.a f5990w;

            /* JADX INFO: renamed from: b0.e$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            /* synthetic */ class C0100a extends m9.q implements l9.a {
                final /* synthetic */ l9.a A;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                final /* synthetic */ e f5991y;

                /* JADX INFO: renamed from: z, reason: collision with root package name */
                final /* synthetic */ q f5992z;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0100a(e eVar, q qVar, l9.a aVar) {
                    super(0, t.a.class, "localRect", "bringIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
                    this.f5991y = eVar;
                    this.f5992z = qVar;
                    this.A = aVar;
                }

                @Override // l9.a
                /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
                public final g b() {
                    return e.h2(this.f5991y, this.f5992z, this.A);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0099a(e eVar, q qVar, l9.a aVar, c9.e eVar2) {
                super(2, eVar2);
                this.f5988u = eVar;
                this.f5989v = qVar;
                this.f5990w = aVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(j0 j0Var, c9.e eVar) {
                return ((C0099a) a(j0Var, eVar)).z(n0.f23721a);
            }

            @Override
            public Object u(Object codexArg1, Object codexArg2) {
                return u((j0) codexArg1, (c9.e) codexArg2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new C0099a(this.f5988u, this.f5989v, this.f5990w, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f5987t;
                if (i10 == 0) {
                    y.b(obj);
                    c cVarI2 = this.f5988u.i2();
                    C0100a c0100a = new C0100a(this.f5988u, this.f5989v, this.f5990w);
                    this.f5987t = 1;
                    if (cVarI2.f1(c0100a, this) == objF) {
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

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends m implements p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f5993t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ e f5994u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ l9.a f5995v;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(e eVar, l9.a aVar, c9.e eVar2) {
                super(2, eVar2);
                this.f5994u = eVar;
                this.f5995v = aVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(j0 j0Var, c9.e eVar) {
                return ((b) a(j0Var, eVar)).z(n0.f23721a);
            }

            @Override
            public Object u(Object codexArg1, Object codexArg2) {
                return u((j0) codexArg1, (c9.e) codexArg2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new b(this.f5994u, this.f5995v, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f5993t;
                if (i10 == 0) {
                    y.b(obj);
                    e eVar = this.f5994u;
                    l9.a aVar = this.f5995v;
                    this.f5993t = 1;
                    if (n2.b.a(eVar, aVar, this) == objF) {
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
        a(e e0, q qVar, l9.a aVar, l9.a aVar2, c9.e eVar) {
            super(2, eVar);
            this.v = e0;
            this.f5984w = qVar;
            this.f5985x = aVar;
            this.f5986y = aVar2;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(n0.f23721a);
        }

        @Override
        public Object u(Object codexArg1, Object codexArg2) {
            return u((j0) codexArg1, (c9.e) codexArg2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.v, this.f5984w, this.f5985x, this.f5986y, eVar);
            aVar.f5982u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f5981t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y.b(obj);
            j0 j0Var = (j0) this.f5982u;
            k.d(j0Var, null, null, new C0099a(this.v, this.f5984w, this.f5985x, null), 3, null);
            return k.d(j0Var, null, null, new b(this.v, this.f5986y, null), 3, null);
        }
    }

    public e(c cVar) {
        this.D = cVar;
        this.E = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g g2(e eVar, q qVar, l9.a aVar) {
        g gVarH2 = h2(eVar, qVar, aVar);
        if (gVarH2 != null) {
            return eVar.D.E0(gVarH2);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g h2(e eVar, q qVar, l9.a aVar) {
        g gVar;
        if (!eVar.I1() || !eVar.F) {
            return null;
        }
        q qVarN = l.n(eVar);
        if (!qVar.f()) {
            qVar = null;
        }
        if (qVar == null || (gVar = (g) aVar.b()) == null) {
            return null;
        }
        return b.b(qVarN, qVar, gVar);
    }

    @Override // k1.n.c
    public boolean G1() {
        return this.E;
    }

    @Override // j2.g0
    public void P(q qVar) {
        this.F = true;
    }

    @Override // n2.a
    public Object R(final q qVar, final l9.a aVar, c9.e eVar) {
        Object objF = k0.f(new a(this, qVar, aVar, new l9.a() { // from class: b0.d
            @Override // l9.a
            public final Object b() {
                return e.g2(e.this, qVar, aVar);
            }
        }, null), eVar);
        return objF == d9.b.f() ? objF : n0.f23721a;
    }

    @Override // j2.g0
    public /* synthetic */ void X(long j10) {
        f0.b(this, j10);
    }

    public final c i2() {
        return this.D;
    }
}

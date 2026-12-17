package u;

import android.view.KeyEvent;
import j2.__NativeAlias_n2_bf2635;
import p.i0;
import static p.u.a;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends j2.n implements j2.a2, b2.e, j2.f2, __NativeAlias_n2_bf2635, j2.h, j2.m1 {
    public static final a Z = new a(null);

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int f19665a0 = 8;
    private x.l F;
    private t0 G;
    private boolean H;
    private String I;
    private q2.f J;
    private boolean K;
    private l9.a L;
    private final boolean M = false;
    private final k0 N;
    private t0 O;
    private d2.s0 P;
    private j2.k Q;
    private x.n.b R;
    private x.g S;
    private final i0 T;
    private long U;
    private x.l V;
    private boolean W;
    private oc.q1 X;
    private final Object Y;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f19666t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ x.l f19667u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ x.g f19668v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(x.l lVar, x.g gVar, c9.e eVar) {
            super(2, eVar);
            this.f19667u = lVar;
            this.f19668v = gVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((b) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new b(this.f19667u, this.f19668v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f19666t;
            if (i10 == 0) {
                y8.y.b(obj);
                x.l lVar = this.f19667u;
                x.g gVar = this.f19668v;
                this.f19666t = 1;
                if (lVar.b(gVar, this) == objF) {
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

    /* JADX INFO: renamed from: u.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class C0355c extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f19669t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ x.l f19670u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ x.h f19671v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0355c(x.l lVar, x.h hVar, c9.e eVar) {
            super(2, eVar);
            this.f19670u = lVar;
            this.f19671v = hVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((C0355c) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new C0355c(this.f19670u, this.f19671v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f19669t;
            if (i10 == 0) {
                y8.y.b(obj);
                x.l lVar = this.f19670u;
                x.h hVar = this.f19671v;
                this.f19669t = 1;
                if (lVar.b(hVar, this) == objF) {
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
    /* synthetic */ class d extends m9.q implements l9.l {
        d(Object obj) {
            super(1, obj, c.class, "onFocusChange", "onFocusChange(Z)V", 0);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            y(((Boolean) obj).booleanValue());
            return y8.n0.f23721a;
        }

        public final void y(boolean z10) {
            ((c) this.f14404q).L2(z10);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class e extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        boolean f19672t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f19673u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f19674v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ w.p0 f19675w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ long f19676x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ x.l f19677y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ c f19678z;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            Object f19679t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            int f19680u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ c f19681v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ long f19682w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ x.l f19683x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(c cVar, long j10, x.l lVar, c9.e eVar) {
                super(2, eVar);
                this.f19681v = cVar;
                this.f19682w = j10;
                this.f19683x = lVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(oc.j0 j0Var, c9.e eVar) {
                return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                return D((oc.j0) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new a(this.f19681v, this.f19682w, this.f19683x, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                x.n.b bVar;
                Object objF = d9.b.f();
                int label = this.f19680u;
                if (label == 0) {
                    y8.y.b(obj);
                    if (this.f19681v.x2()) {
                        long jA = a0.a();
                        this.f19680u = 1;
                        if (oc.t0.b(jA, this) == objF) {
                            return objF;
                        }
                    }
                } else if (label == 1) {
                    y8.y.b(obj);
                } else if (label == 2) {
                    bVar = (x.n.b) this.f19679t;
                    y8.y.b(obj);
                    this.f19681v.R = bVar;
                    return y8.n0.f23721a;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                x.n.b bVar2 = new x.n.b(this.f19682w, null);
                x.l lVar = this.f19683x;
                this.f19679t = bVar2;
                this.f19680u = 2;
                if (lVar.b(bVar2, this) == objF) {
                    return objF;
                }
                this.f19681v.R = bVar2;
                return y8.n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(w.p0 p0Var, long j10, x.l lVar, c cVar, c9.e eVar) {
            super(2, eVar);
            this.f19675w = p0Var;
            this.f19676x = j10;
            this.f19677y = lVar;
            this.f19678z = cVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((e) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            e eVar2 = new e(this.f19675w, this.f19676x, this.f19677y, this.f19678z, eVar);
            eVar2.f19674v = obj;
            return eVar2;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0087  */
        /* JADX WARN: Code duplicated, block: B:29:0x00a0  */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x00ab, code lost:
        
            if (r3.b(r2, r16) == r1) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00cd, code lost:
        
            if (r4.b(r5, r16) == r1) goto L41;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            oc.q1 q1VarD;
            Object objA1;
            boolean z10;
            x.n.b bVar;
            x.n.c cVar;
            Object objF = d9.b.f();
            int label = this.f19673u;
            if (label == 0) {
                y8.y.b(obj);
                q1VarD = oc.k.d((oc.j0) this.f19674v, null, null, new a(this.f19678z, this.f19676x, this.f19677y, null), 3, null);
                w.p0 p0Var = this.f19675w;
                this.f19674v = q1VarD;
                this.f19673u = 1;
                objA1 = p0Var.a1(this);
                if (objA1 == objF) {
                    return objF;
                }
            } else if (label == 1) {
                q1VarD = (oc.q1) this.f19674v;
                y8.y.b(obj);
                objA1 = obj;
            } else if (label == 2) {
                z10 = this.f19672t;
                y8.y.b(obj);
                if (z10) {
                    bVar = new x.n.b(this.f19676x, null);
                    cVar = new x.n.c(bVar);
                    x.l lVar = this.f19677y;
                    this.f19674v = cVar;
                    this.f19673u = 3;
                    if (lVar.b(bVar, this) == objF) {
                        return objF;
                    }
                    this.f19674v = null;
                    this.f19673u = 4;
                    x.l lVar2 = this.f19677y;
                    if (lVar2.b(cVar, this) == objF) {
                        return objF;
                    }
                }
                this.f19678z.R = null;
                return y8.n0.f23721a;
            } else if (label == 3) {
                cVar = (x.n.c) this.f19674v;
                y8.y.b(obj);
                this.f19674v = null;
                this.f19673u = 4;
                if (this.f19677y.b(cVar, this) == objF) {
                    return objF;
                }
                this.f19678z.R = null;
                return y8.n0.f23721a;
            } else if (label == 4 || label == 5) {
                y8.y.b(obj);
                this.f19678z.R = null;
                return y8.n0.f23721a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            boolean zBooleanValue = ((Boolean) objA1).booleanValue();
            if (!q1VarD.b()) {
                x.n.b bVar2 = this.f19678z.R;
                if (bVar2 != null) {
                    x.l lVar3 = this.f19677y;
                    x.i iVar = zBooleanValue ? new x.n.c(bVar2) : new x.n.a(bVar2);
                    this.f19674v = null;
                    this.f19673u = 5;
                    if (lVar3.b(iVar, this) == objF) {
                        return objF;
                    }
                }
                this.f19678z.R = null;
                return y8.n0.f23721a;
            }
            this.f19674v = null;
            this.f19672t = zBooleanValue;
            this.f19673u = 2;
            if (oc.u1.g(q1VarD, this) == objF) {
                return objF;
            }
            if (zBooleanValue) {
                bVar = new x.n.b(this.f19676x, null);
                cVar = new x.n.c(bVar);
                x.l lVar4 = this.f19677y;
                this.f19674v = cVar;
                this.f19673u = 3;
                if (lVar4.b(bVar, this) == objF) {
                    return objF;
                }
                this.f19674v = null;
                this.f19673u = 4;
                x.l lVar5 = this.f19677y;
                if (lVar5.b(cVar, this) == objF) {
                    return objF;
                }
            }
            this.f19678z.R = null;
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f19684t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ x.n.b f19685u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ x.l f19686v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(x.n.b bVar, x.l lVar, c9.e eVar) {
            super(2, eVar);
            this.f19685u = bVar;
            this.f19686v = lVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((f) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new f(this.f19685u, this.f19686v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f19684t;
            if (i10 == 0) {
                y8.y.b(obj);
                x.n.a aVar = new x.n.a(this.f19685u);
                x.l lVar = this.f19686v;
                this.f19684t = 1;
                if (lVar.b(aVar, this) == objF) {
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
    final class g extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f19687t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f19688u;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ long f19690w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ x.l f19691x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(long j10, x.l lVar, c9.e eVar) {
            super(2, eVar);
            this.f19690w = j10;
            this.f19691x = lVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((g) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return c.this.new g(this.f19690w, this.f19691x, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
        
            if (r8.b(r1, r7) == r0) goto L22;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            x.n.c cVar;
            Object objF = d9.b.f();
            int label = this.f19688u;
            if (label == 2) {
                cVar = (x.n.c) this.f19687t;
                y8.y.b(obj);
            } else {
                if (label == 0) {
                    y8.y.b(obj);
                    oc.q1 q1Var = c.this.X;
                    if (q1Var != null) {
                        this.f19688u = 1;
                        if (oc.u1.g(q1Var, this) == objF) {
                            return objF;
                        }
                    }
                } else if (label == 1) {
                    y8.y.b(obj);
                } else if (label == 3) {
                    y8.y.b(obj);
                    return y8.n0.f23721a;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                x.n.b bVar = new x.n.b(this.f19690w, null);
                cVar = new x.n.c(bVar);
                x.l lVar = this.f19691x;
                this.f19687t = cVar;
                this.f19688u = 2;
                if (lVar.b(bVar, this) == objF) {
                    return objF;
                }
            }
            x.l lVar2 = this.f19691x;
            this.f19687t = null;
            this.f19688u = 3;
            if (lVar2.b(cVar, this) == objF) {
                return objF;
            }
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class h extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f19692t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ x.n.b f19693u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ x.l f19694v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(x.n.b bVar, x.l lVar, c9.e eVar) {
            super(2, eVar);
            this.f19693u = bVar;
            this.f19694v = lVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((h) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new h(this.f19693u, this.f19694v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f19692t;
            if (i10 == 0) {
                y8.y.b(obj);
                x.n.c cVar = new x.n.c(this.f19693u);
                x.l lVar = this.f19694v;
                this.f19692t = 1;
                if (lVar.b(cVar, this) == objF) {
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
    static final class i extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f19695t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ x.l f19696u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ x.n.b f19697v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ c f19698w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i(x.l lVar, x.n.b bVar, c cVar, c9.e eVar) {
            super(2, eVar);
            this.f19696u = lVar;
            this.f19697v = bVar;
            this.f19698w = cVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((i) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new i(this.f19696u, this.f19697v, this.f19698w, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0038, code lost:
        
            if (r7.b(r1, r6) == r0) goto L15;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int label = this.f19695t;
            if (label == 0) {
                y8.y.b(obj);
                long jA = a0.a();
                this.f19695t = 1;
                if (oc.t0.b(jA, this) == objF) {
                    return objF;
                }
            } else if (label == 1) {
                y8.y.b(obj);
            } else if (label == 2) {
                y8.y.b(obj);
                this.f19698w.R = this.f19697v;
                return y8.n0.f23721a;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x.l lVar = this.f19696u;
            x.n.b bVar = this.f19697v;
            this.f19695t = 2;
            if (lVar.b(bVar, this) == objF) {
                return objF;
            }
            this.f19698w.R = this.f19697v;
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class j extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f19699t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ x.l f19700u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ x.n.b f19701v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j(x.l lVar, x.n.b bVar, c9.e eVar) {
            super(2, eVar);
            this.f19700u = lVar;
            this.f19701v = bVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((j) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new j(this.f19700u, this.f19701v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f19699t;
            if (i10 == 0) {
                y8.y.b(obj);
                x.l lVar = this.f19700u;
                x.n.b bVar = this.f19701v;
                this.f19699t = 1;
                if (lVar.b(bVar, this) == objF) {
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
    final class k extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f19702t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ x.n.b f19704v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        k(x.n.b bVar, c9.e eVar) {
            super(2, eVar);
            this.f19704v = bVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((k) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return c.this.new k(this.f19704v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f19702t;
            if (i10 == 0) {
                y8.y.b(obj);
                x.l lVar = c.this.F;
                if (lVar != null) {
                    x.n.a aVar = new x.n.a(this.f19704v);
                    this.f19702t = 1;
                    if (lVar.b(aVar, this) == objF) {
                        return objF;
                    }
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
    final class l extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f19705t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ x.n.b f19707v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        l(x.n.b bVar, c9.e eVar) {
            super(2, eVar);
            this.f19707v = bVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((l) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return c.this.new l(this.f19707v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f19705t;
            if (i10 == 0) {
                y8.y.b(obj);
                x.l lVar = c.this.F;
                if (lVar != null) {
                    x.n.b bVar = this.f19707v;
                    this.f19705t = 1;
                    if (lVar.b(bVar, this) == objF) {
                        return objF;
                    }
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
    final class m extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f19708t;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ x.n.b f19710v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(x.n.b bVar, c9.e eVar) {
            super(2, eVar);
            this.f19710v = bVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((m) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return c.this.new m(this.f19710v, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f19708t;
            if (i10 == 0) {
                y8.y.b(obj);
                x.l lVar = c.this.F;
                if (lVar != null) {
                    x.n.c cVar = new x.n.c(this.f19710v);
                    this.f19708t = 1;
                    if (lVar.b(cVar, this) == objF) {
                        return objF;
                    }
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
    final class n extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f19711t;

        n(c9.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((n) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return c.this.new n(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f19711t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            c.this.z2();
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class o extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f19713t;

        o(c9.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(oc.j0 j0Var, c9.e eVar) {
            return ((o) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((oc.j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return c.this.new o(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f19713t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y8.y.b(obj);
            c.this.A2();
            return y8.n0.f23721a;
        }
    }

    public /* synthetic */ c(x.l lVar, t0 t0Var, boolean z10, boolean z11, String str, q2.f fVar, l9.a aVar, m9.k kVar) {
        this(lVar, t0Var, z10, z11, str, fVar, aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A2() {
        x.g gVar = this.S;
        if (gVar != null) {
            x.h hVar = new x.h(gVar);
            x.l lVar = this.F;
            if (lVar != null) {
                oc.k.d(B1(), null, null, new C0355c(lVar, hVar, null), 3, null);
            }
            this.S = null;
        }
    }

    private final void H2() {
        if (this.Q != null) {
            return;
        }
        t0 t0Var = this.H ? this.O : this.G;
        if (t0Var != null) {
            if (this.F == null) {
                this.F = x.k.a();
            }
            this.N.x2(this.F);
            x.l lVar = this.F;
            m9.t.b(lVar);
            j2.k kVarA = t0Var.a(lVar);
            e2(kVarA);
            this.Q = kVarA;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:20:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005f A[LOOP:0: B:11:0x0019->B:21:0x005f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[EDGE_INSN: B:25:0x0062->B:22:0x0062 BREAK  A[LOOP:0: B:11:0x0019->B:21:0x005f], SYNTHETIC] */
    public final void L2(boolean z10) {
        if (z10) {
            H2();
            return;
        }
        if (this.F != null) {
            i0 i0Var = this.T;
            Object[] objArr = i0Var.f15385c;
            long[] jArr = i0Var.f15383a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                oc.k.d(B1(), null, null, new k((x.n.b) objArr[(i10 << 3) + i12], null), 3, null);
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        }
        this.T.g();
        I2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 M2(c cVar) {
        q0 q0Var = (q0) j2.i.a(cVar, androidx.compose.foundation.g.c());
        if (!(q0Var instanceof t0)) {
            y.e.a(androidx.compose.foundation.d.n(q0Var));
        }
        t0 t0Var = cVar.O;
        t0 t0Var2 = (t0) q0Var;
        cVar.O = t0Var2;
        if (t0Var != null && !m9.t.a(t0Var2, t0Var)) {
            cVar.N2();
        }
        return y8.n0.f23721a;
    }

    private final void N2() {
        j2.k kVar = this.Q;
        if (kVar == null && this.W) {
            return;
        }
        if (kVar != null) {
            h2(kVar);
        }
        this.Q = null;
        H2();
    }

    private final boolean O2() {
        return this.V == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean v2(c cVar) {
        cVar.L.b();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean x2() {
        return androidx.compose.foundation.d.i(this) || a0.b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void z2() {
        if (this.S == null) {
            x.g gVar = new x.g();
            x.l lVar = this.F;
            if (lVar != null) {
                oc.k.d(B1(), null, null, new b(lVar, gVar, null), 3, null);
            }
            this.S = gVar;
        }
    }

    protected final boolean B2() {
        return this.K;
    }

    protected final l9.a C2() {
        return this.L;
    }

    protected final Object D2(w.p0 p0Var, long j10, c9.e eVar) {
        Object objF;
        x.l lVar = this.F;
        return (lVar == null || (objF = oc.k0.f(new e(p0Var, j10, lVar, this, null), eVar)) != d9.b.f()) ? y8.n0.f23721a : objF;
    }

    protected final void E2() {
        x.l lVar = this.F;
        if (lVar != null) {
            oc.q1 q1Var = this.X;
            if (q1Var == null || !q1Var.b()) {
                x.n.b bVar = this.R;
                if (bVar != null) {
                    oc.k.d(B1(), null, null, new f(bVar, lVar, null), 3, null);
                }
            } else {
                oc.q1 q1Var2 = this.X;
                if (q1Var2 != null) {
                    oc.q1.a.a(q1Var2, null, 1, null);
                }
            }
            this.R = null;
        }
    }

    protected final void F2(long j10) {
        c cVar;
        x.l lVar = this.F;
        if (lVar != null) {
            oc.q1 q1Var = this.X;
            if (q1Var == null || !q1Var.b()) {
                cVar = this;
                x.n.b bVar = cVar.R;
                if (bVar != null) {
                    oc.k.d(B1(), null, null, new h(bVar, lVar, null), 3, null);
                }
            } else {
                cVar = this;
                oc.k.d(B1(), null, null, new g(j10, lVar, null), 3, null);
            }
            cVar.R = null;
        }
    }

    @Override // k1.n.c
    public final boolean G1() {
        return this.M;
    }

    protected final void G2(long j10) {
        x.l lVar = this.F;
        if (lVar != null) {
            x.n.b bVar = new x.n.b(j10, null);
            if (x2()) {
                this.X = oc.k.d(B1(), null, null, new i(lVar, bVar, this, null), 3, null);
            } else {
                this.R = bVar;
                oc.k.d(B1(), null, null, new j(lVar, bVar, null), 3, null);
            }
        }
    }

    protected void I2() {
    }

    protected abstract boolean J2(KeyEvent keyEvent);

    protected abstract boolean K2(KeyEvent keyEvent);

    @Override // j2.f2
    public /* synthetic */ boolean L() {
        return j2.e2.c(this);
    }

    @Override // k1.n.c
    public final void L1() {
        Y0();
        if (!this.W) {
            H2();
        }
        if (this.K) {
            e2(this.N);
        }
    }

    @Override // k1.n.c
    public /* synthetic */ void M1() {
        j2.__NativeAlias_z1_bf2635.c(this);
    }

    @Override // b2.e
    public final boolean N(KeyEvent keyEvent) {
        return false;
    }

    @Override // k1.n.c
    public final void N1() {
        y2();
        if (this.V == null) {
            this.F = null;
        }
        j2.k kVar = this.Q;
        if (kVar != null) {
            h2(kVar);
        }
        this.Q = null;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    protected final void P2(x.l lVar, t0 t0Var, boolean z10, boolean z11, String str, q2.f fVar, l9.a aVar) {
        boolean z12;
        boolean z13 = true;
        if (m9.t.a(this.V, lVar)) {
            z12 = false;
        } else {
            y2();
            this.V = lVar;
            this.F = lVar;
            z12 = true;
        }
        if (!m9.t.a(this.G, t0Var)) {
            this.G = t0Var;
            z12 = true;
        }
        if (this.H != z10) {
            this.H = z10;
            if (z10) {
                Y0();
            }
            z12 = true;
        }
        if (this.K != z11) {
            if (z11) {
                e2(this.N);
            } else {
                h2(this.N);
                y2();
            }
            j2.g2.b(this);
            this.K = z11;
        }
        if (!m9.t.a(this.I, str)) {
            this.I = str;
            j2.g2.b(this);
        }
        if (!m9.t.a(this.J, fVar)) {
            this.J = fVar;
            j2.g2.b(this);
        }
        this.L = aVar;
        if (this.W != O2()) {
            boolean zO2 = O2();
            this.W = zO2;
            z13 = (zO2 || this.Q != null) ? z12 : true;
        }
        if (z13) {
            N2();
        }
        this.N.x2(this.F);
    }

    @Override // j2.n2
    public Object T() {
        return this.Y;
    }

    @Override // j2.a2
    public /* synthetic */ long W() {
        return j2.__NativeAlias_z1_bf2635.a(this);
    }

    @Override // j2.m1
    public void Y0() {
        if (this.H) {
            j2.__NativeAlias_n1_bf2635.a(this, new l9.a() { // from class: u.a
                @Override // l9.a
                public final Object b() {
                    return c.M2(c.this);
                }
            });
        }
    }

    @Override // j2.f2
    public final void f0(q2.b0 b0Var) {
        q2.f fVar = this.J;
        if (fVar != null) {
            m9.t.b(fVar);
            q2.z.M(b0Var, fVar.p());
        }
        q2.z.o(b0Var, this.I, new l9.a() { // from class: u.b
            @Override // l9.a
            public final Object b() {
                return Boolean.valueOf(c.v2(c.this));
            }
        });
        if (this.K) {
            this.N.f0(b0Var);
        } else {
            q2.z.g(b0Var);
        }
        u2(b0Var);
    }

    @Override // j2.a2
    public /* synthetic */ boolean i1() {
        return j2.__NativeAlias_z1_bf2635.e(this);
    }

    @Override // j2.a2
    public void l0(d2.r rVar, d2.t tVar, long j10) {
        d2.s0 s0VarW2;
        long jA = f3.u.a(j10);
        this.U = q1.e.e((((long) Float.floatToRawIntBits(f3.p.g(jA))) << 32) | (((long) Float.floatToRawIntBits(f3.p.h(jA))) & 4294967295L));
        H2();
        if (this.K && tVar == d2.t.Main) {
            int iF = rVar.f();
            d2.v.a aVar = d2.v.f9169a;
            if (d2.v.i(iF, aVar.a())) {
                oc.k.d(B1(), null, null, new n(null), 3, null);
            } else if (d2.v.i(iF, aVar.b())) {
                oc.k.d(B1(), null, null, new o(null), 3, null);
            }
        }
        if (this.P == null && (s0VarW2 = w2()) != null) {
            this.P = (d2.s0) e2(s0VarW2);
        }
        d2.s0 s0Var = this.P;
        if (s0Var != null) {
            s0Var.l0(rVar, tVar, j10);
        }
    }

    @Override // b2.e
    public final boolean m0(KeyEvent keyEvent) {
        boolean z10;
        H2();
        long jA = b2.d.a(keyEvent);
        if (this.K && androidx.compose.foundation.d.m(keyEvent)) {
            if (this.T.a(jA)) {
                z10 = false;
            } else {
                x.n.b bVar = new x.n.b(this.U, null);
                this.T.q(jA, bVar);
                if (this.F != null) {
                    oc.k.d(B1(), null, null, new l(bVar, null), 3, null);
                }
                z10 = true;
            }
            return J2(keyEvent) || z10;
        }
        if (this.K && androidx.compose.foundation.d.k(keyEvent)) {
            x.n.b bVar2 = (x.n.b) this.T.n(jA);
            if (bVar2 != null) {
                if (this.F != null) {
                    oc.k.d(B1(), null, null, new m(bVar2, null), 3, null);
                }
                K2(keyEvent);
            }
            if (bVar2 != null) {
                return true;
            }
        }
        return false;
    }

    @Override // j2.a2
    public /* synthetic */ void m1() {
        j2.__NativeAlias_z1_bf2635.d(this);
    }

    @Override // j2.a2
    public void s0() {
        x.g gVar;
        x.l lVar = this.F;
        if (lVar != null && (gVar = this.S) != null) {
            lVar.a(new x.h(gVar));
        }
        this.S = null;
        d2.s0 s0Var = this.P;
        if (s0Var != null) {
            s0Var.s0();
        }
    }

    @Override // j2.f2
    public final boolean s1() {
        return true;
    }

    @Override // j2.f2
    public /* synthetic */ boolean t0() {
        return j2.e2.a(this);
    }

    public void u2(q2.b0 b0Var) {
    }

    public abstract d2.s0 w2();

    /* JADX WARN: Code duplicated, block: B:22:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x0067 A[LOOP:0: B:13:0x002b->B:23:0x0067, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x006a A[EDGE_INSN: B:27:0x006a->B:24:0x006a BREAK  A[LOOP:0: B:13:0x002b->B:23:0x0067], SYNTHETIC] */
    protected final void y2() {
        x.l lVar = this.F;
        if (lVar != null) {
            x.n.b bVar = this.R;
            if (bVar != null) {
                lVar.a(new x.n.a(bVar));
            }
            x.g gVar = this.S;
            if (gVar != null) {
                lVar.a(new x.h(gVar));
            }
            i0 i0Var = this.T;
            Object[] objArr = i0Var.f15385c;
            long[] jArr = i0Var.f15383a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i10 = 0;
                while (true) {
                    long j10 = jArr[i10];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i10 != length) {
                            break;
                        }
                        i10++;
                    } else {
                        int i11 = 8 - ((~(i10 - length)) >>> 31);
                        for (int i12 = 0; i12 < i11; i12++) {
                            if ((255 & j10) < 128) {
                                lVar.a(new x.n.a((x.n.b) objArr[(i10 << 3) + i12]));
                            }
                            j10 >>= 8;
                        }
                        if (i11 != 8) {
                            break;
                        } else if (i10 != length) {
                            break;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        }
        this.R = null;
        this.S = null;
        this.T.g();
    }

    @Override // j2.a2
    public /* synthetic */ boolean z0() {
        return j2.__NativeAlias_z1_bf2635.b(this);
    }

    private c(x.l lVar, t0 t0Var, boolean z10, boolean z11, String str, q2.f fVar, l9.a aVar) {
        this.F = lVar;
        this.G = t0Var;
        this.H = z10;
        this.I = str;
        this.J = fVar;
        this.K = z11;
        this.L = aVar;
        this.N = new k0(this.F, androidx.compose.ui.focus.t.f2386a.c(), new d(this), null);
        this.T = a();
        this.U = q1.e.f16606b.c();
        this.V = this.F;
        this.W = O2();
        this.Y = Z;
    }
}

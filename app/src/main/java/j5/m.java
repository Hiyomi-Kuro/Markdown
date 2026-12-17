package j5;

import android.content.Context;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.IntCompanionObject;
import m9.t;
import m9.v;
import oc.g0;
import oc.j0;
import oc.k0;
import oc.q1;
import rc.e0;
import x0.t3;
import x0.z;
import y8.n0;
import y8.y;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends c9.a implements g0 {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ r f12770q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ j5.g f12771r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ Context f12772s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(g0.b bVar, r rVar, j5.g gVar, Context context) {
            super(bVar);
            this.f12770q = rVar;
            this.f12771r = gVar;
            this.f12772s = context;
        }

        @Override // oc.g0
        public void P(c9.i iVar, Throwable th) {
            r rVar = this.f12770q;
            oc.k.d(rVar, null, null, new h(this.f12771r, this.f12772s, th, rVar, null), 3, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.d {
        /* synthetic */ Object A;
        int B;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f12773s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f12774t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f12775u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f12776v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f12777w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f12778x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        Object f12779y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        Object f12780z;

        b(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.A = obj;
            this.B |= IntCompanionObject.MIN_VALUE;
            return m.b(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class c extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f12781t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f12782u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ z f12783v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ j5.g f12784w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Context f12785x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ t3 f12786y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ r f12787z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(z zVar, j5.g gVar, Context context, t3 t3Var, r rVar, c9.e eVar) {
            super(2, eVar);
            this.f12783v = zVar;
            this.f12784w = gVar;
            this.f12785x = context;
            this.f12786y = t3Var;
            this.f12787z = rVar;
        }

        // Original Smali entrypoint is D; erased Function2 bridge follows.
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j0 j0Var, c9.e eVar) {
            return ((c) a(j0Var, eVar)).z(n0.f23721a);
        }
        @Override
        public Object u(Object obj, Object obj2) {
            return D((j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new c(this.f12783v, this.f12784w, this.f12785x, this.f12786y, this.f12787z, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x003c, code lost:
        
            if (r6.N0(r5) == r0) goto L19;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Throwable th;
            Object objF = d9.b.f();
            int i10 = this.f12782u;
            try {
                if (i10 == 0) {
                    y.b(obj);
                    this.f12783v.s(this.f12784w.i(this.f12785x));
                    t3 t3Var = this.f12786y;
                    this.f12782u = 1;
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) this.f12781t;
                        y.b(obj);
                        k0.c(this.f12787z, "Error in recomposition coroutine", th);
                        return n0.f23721a;
                    }
                    y.b(obj);
                }
            } catch (CancellationException unused) {
            } catch (Throwable th2) {
                j5.g gVar = this.f12784w;
                Context context = this.f12785x;
                this.f12781t = th2;
                this.f12782u = 2;
                if (invokeF(gVar, context, th2, this) != objF) {
                    th = th2;
                }
                return objF;
            }
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class d extends e9.m implements l9.p {
        final /* synthetic */ r A;
        final /* synthetic */ q B;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f12788t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f12789u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ t3 f12790v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ j5.g f12791w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ rc.r f12792x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ Context f12793y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ y4.k f12794z;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.m implements l9.p {
            final /* synthetic */ y4.k A;
            final /* synthetic */ r B;
            final /* synthetic */ q C;
            final /* synthetic */ j0 D;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f12795t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            /* synthetic */ Object f12796u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ j5.g f12797v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ t3 f12798w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ m9.n0 f12799x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ rc.r f12800y;

            /* JADX INFO: renamed from: z, reason: collision with root package name */
            final /* synthetic */ Context f12801z;

            /* JADX INFO: renamed from: j5.m$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            public /* synthetic */ class C0235a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f12802a;

                static {
                    int[] iArr = new int[t3.d.values().length];
                    try {
                        iArr[t3.d.Idle.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[t3.d.ShutDown.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f12802a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(j5.g gVar, t3 t3Var, m9.n0 n0Var, rc.r rVar, Context context, y4.k kVar, r rVar2, q qVar, j0 j0Var, c9.e eVar) {
                super(2, eVar);
                this.f12797v = gVar;
                this.f12798w = t3Var;
                this.f12799x = n0Var;
                this.f12800y = rVar;
                this.f12801z = context;
                this.A = kVar;
                this.B = rVar2;
                this.C = qVar;
                this.D = j0Var;
            }

            // Original Smali entrypoint is D; erased Function2 bridge follows.
            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(t3.d dVar, c9.e eVar) {
                return ((a) a(dVar, eVar)).z(n0.f23721a);
            }
            @Override
            public Object u(Object obj, Object obj2) {
                return D((t3.d) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                a aVar = new a(this.f12797v, this.f12798w, this.f12799x, this.f12800y, this.f12801z, this.A, this.B, this.C, this.D, eVar);
                aVar.f12796u = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:26:0x0093, code lost:
            
                if (r9.c(r1, r8) == r0) goto L27;
             */
            @Override // e9.a
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object z(Object obj) {
                Object suspended = d9.b.f();
                int label = this.f12795t;
                if (label == 0) {
                    y.b(obj);
                    int event = C0235a.f12802a[((t3.d) this.f12796u).ordinal()];
                    if (event == 2) { k0.e(this.D, null, 1, null); return n0.f23721a; }
                    if (event != 1) return n0.f23721a;
                    if (this.f12798w.m0() <= this.f12799x.f14421p && ((Boolean) this.f12800y.getValue()).booleanValue()) {
                        this.f12799x.f14421p = this.f12798w.m0(); return n0.f23721a;
                    }
                    y4.i child = this.A.b();
                    t.c(child, "null cannot be cast to non-null type androidx.glance.EmittableWithChildren");
                    this.f12795t = 1;
                    obj = invokeG(this.f12797v, this.f12801z, (y4.k) child, this);
                    if (obj == suspended) return suspended;
                    label = 1;
                } else if (label == 1 || label == 2) y.b(obj);
                else throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                if (label == 1) {
                    boolean changed = ((Boolean) obj).booleanValue();
                    if (!((Boolean) this.f12800y.getValue()).booleanValue() && changed) {
                        this.f12795t = 2;
                        if (this.f12800y.c(e9.b.a(true), this) == suspended) return suspended;
                        label = 2;
                    }
                }
                if (label == 2) this.B.E(this.C.c());
                this.f12799x.f14421p = this.f12798w.m0();
                return n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(t3 t3Var, j5.g gVar, rc.r rVar, Context context, y4.k kVar, r rVar2, q qVar, c9.e eVar) {
            super(2, eVar);
            this.f12790v = t3Var;
            this.f12791w = gVar;
            this.f12792x = rVar;
            this.f12793y = context;
            this.f12794z = kVar;
            this.A = rVar2;
            this.B = qVar;
        }

        // Original Smali entrypoint is D; erased Function2 bridge follows.
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j0 j0Var, c9.e eVar) {
            return ((d) a(j0Var, eVar)).z(n0.f23721a);
        }
        @Override
        public Object u(Object obj, Object obj2) {
            return D((j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            d dVar = new d(this.f12790v, this.f12791w, this.f12792x, this.f12793y, this.f12794z, this.A, this.B, eVar);
            dVar.f12789u = obj;
            return dVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f12788t;
            if (i10 == 0) {
                y.b(obj);
                j0 j0Var = (j0) this.f12789u;
                m9.n0 n0Var = new m9.n0();
                n0Var.f14421p = this.f12790v.m0();
                e0 e0VarN0 = this.f12790v.n0();
                a aVar = new a(this.f12791w, this.f12790v, n0Var, this.f12792x, this.f12793y, this.f12794z, this.A, this.B, j0Var, null);
                this.f12788t = 1;
                if (rc.f.e(e0VarN0, aVar, this) == objF) {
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
    static final class e extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f12803t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        /* synthetic */ boolean f12804u;

        e(c9.e eVar) {
            super(2, eVar);
        }

        public final Object D(boolean z10, c9.e eVar) {
            return ((e) a(Boolean.valueOf(z10), eVar)).z(n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            e eVar2 = new e(eVar);
            eVar2.f12804u = ((Boolean) obj).booleanValue();
            return eVar2;
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D(((Boolean) obj).booleanValue(), (c9.e) obj2);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            d9.b.f();
            if (this.f12803t != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            y.b(obj);
            return e9.b.a(this.f12804u);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class f extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ r f12805q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ q f12806r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ j5.g f12807s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ j5.f f12808t;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f12809t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ j5.f f12810u;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(j5.f fVar, c9.e eVar) {
                super(2, eVar);
                this.f12810u = fVar;
            }

            // Original Smali entrypoint is D; erased Function2 bridge follows.
            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(j0 j0Var, c9.e eVar) {
                return ((a) a(j0Var, eVar)).z(n0.f23721a);
            }
            @Override
            public Object u(Object obj, Object obj2) {
                return D((j0) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new a(this.f12810u, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f12809t;
                if (i10 == 0) {
                    y.b(obj);
                    j5.f fVar = this.f12810u;
                    this.f12809t = 1;
                    if (fVar.u(this) == objF) {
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
        f(r rVar, q qVar, j5.g gVar, j5.f fVar) {
            super(1);
            this.f12805q = rVar;
            this.f12806r = qVar;
            this.f12807s = gVar;
            this.f12808t = fVar;
        }

        public final void a(Object obj) {
            if (mc.a.m(this.f12805q.u(), this.f12806r.a()) < 0) {
                this.f12805q.l(this.f12806r.a());
            }
            oc.k.d(this.f12805q, null, null, new a(this.f12808t, null), 3, null);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a(obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class g extends v implements l9.l {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ q1 f12811q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(q1 q1Var) {
            super(1);
            this.f12811q = q1Var;
        }

        public final void a(Throwable th) {
            q1.a.a(this.f12811q, null, 1, null);
        }

        @Override // l9.l
        public /* bridge */ /* synthetic */ Object m(Object obj) {
            a((Throwable) obj);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class h extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f12812t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ j5.g f12813u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ Context f12814v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ Throwable f12815w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ r f12816x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h(j5.g gVar, Context context, Throwable th, r rVar, c9.e eVar) {
            super(2, eVar);
            this.f12813u = gVar;
            this.f12814v = context;
            this.f12815w = th;
            this.f12816x = rVar;
        }

        // Original Smali entrypoint is D; erased Function2 bridge follows.
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j0 j0Var, c9.e eVar) {
            return ((h) a(j0Var, eVar)).z(n0.f23721a);
        }
        @Override
        public Object u(Object obj, Object obj2) {
            return D((j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new h(this.f12813u, this.f12814v, this.f12815w, this.f12816x, eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f12812t;
            if (i10 == 0) {
                y.b(obj);
                j5.g gVar = this.f12813u;
                Context context = this.f12814v;
                Throwable th = this.f12815w;
                this.f12812t = 1;
                if (invokeF(gVar, context, th, this) == objF) {
                    return objF;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y.b(obj);
            }
            k0.c(this.f12816x, "Error in composition effect coroutine", this.f12815w);
            return n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class i extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f12817t;

        i(c9.e eVar) {
            super(2, eVar);
        }

        // Original Smali entrypoint is D; erased Function2 bridge follows.
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(j0 j0Var, c9.e eVar) {
            return ((i) a(j0Var, eVar)).z(n0.f23721a);
        }
        @Override
        public Object u(Object obj, Object obj2) {
            return D((j0) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            return new i(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f12817t;
            if (i10 == 0) {
                y.b(obj);
                this.f12817t = 1;
                if (j5.c.a(this) == objF) {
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0165, code lost:
    
        if (r8.j(r7, r6, r12) == r13) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [x0.z] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v30 */
    /* JADX WARN: Type inference failed for: r1v33 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v9, types: [x0.z] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v6, types: [x0.t3] */
    /* JADX WARN: Type inference failed for: r3v7, types: [x0.t3] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v6, types: [oc.q1] */
    /* JADX WARN: Type inference failed for: r4v7, types: [oc.q1] */
    /* JADX WARN: Type inference failed for: r4v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, oc.q1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(r rVar, Context context, j5.g gVar, q qVar, l9.a aVar, c9.e eVar) {
        b stateMachine;
        if (eVar instanceof b) {
            stateMachine = (b) eVar;
            int previousState = stateMachine.B;
            if ((previousState & IntCompanionObject.MIN_VALUE) != 0) {
                stateMachine.B = previousState - IntCompanionObject.MIN_VALUE;
            } else {
                stateMachine = new b(eVar);
            }
        } else {
            stateMachine = new b(eVar);
        }

        Object result = stateMachine.A;
        Object suspended = d9.b.f();
        int state = stateMachine.B;

        r activeOwner;
        Context activeContext;
        j5.g activeHandler;
        q activeRequest;
        j5.f activeProgress;
        q1 cleanupJob;
        t3 activeScope;
        z activeChild;

        if (state == 0) {
            y.b(result);
            activeOwner = rVar;
            activeContext = context;
            activeHandler = gVar;
            activeRequest = qVar;
            activeProgress = new j5.f(rVar, 0, 0, 0L, null, 30, null);
            cleanupJob = oc.k.d(rVar, null, null, new i(null), 3, null);

            y4.k cache = gVar.b();
            rc.r pending = rc.g0.a(e9.b.a(false));
            a cancellationHandler = new a(g0.f14978j, rVar, gVar, context);
            q1 localJob = (q1) aVar.b();
            q1 parentJob = (q1) rVar.getCoroutineContext().c(q1.f15017k);
            if (parentJob != null) {
                parentJob.V(new g(localJob));
            }

            activeScope = new t3(rVar.getCoroutineContext().y(localJob).y(cancellationHandler));
            activeChild = x0.e0.a(new y4.b(cache), activeScope);
            try {
                oc.k.d(rVar, activeProgress, null,
                        new c(activeChild, gVar, context, activeScope, rVar, null), 2, null);
                d background = new d(activeScope, gVar, pending, context, cache, rVar, qVar, null);
                oc.k.d(rVar, null, null, background, 3, null);

                e waiter = new e(null);
                stateMachine.f12773s = rVar;
                stateMachine.f12774t = context;
                stateMachine.f12775u = gVar;
                stateMachine.f12776v = qVar;
                stateMachine.f12777w = activeProgress;
                stateMachine.f12778x = cleanupJob;
                stateMachine.f12779y = activeScope;
                stateMachine.f12780z = activeChild;
                stateMachine.B = 1;
                if (rc.f.m(pending, waiter, stateMachine) == suspended) {
                    return suspended;
                }
            } catch (Throwable failure) {
                activeChild.a();
                activeProgress.w();
                q1.a.a(cleanupJob, null, 1, null);
                activeScope.g0();
                throw y.nativeRethrow(failure);
            }
        } else if (state == 1) {
            activeChild = (z) stateMachine.f12780z;
            activeScope = (t3) stateMachine.f12779y;
            cleanupJob = (q1) stateMachine.f12778x;
            activeProgress = (j5.f) stateMachine.f12777w;
            activeRequest = (q) stateMachine.f12776v;
            activeHandler = (j5.g) stateMachine.f12775u;
            activeContext = (Context) stateMachine.f12774t;
            activeOwner = (r) stateMachine.f12773s;
            try {
                y.b(result);
            } catch (Throwable failure) {
                activeChild.a();
                activeProgress.w();
                q1.a.a(cleanupJob, null, 1, null);
                activeScope.g0();
                throw y.nativeRethrow(failure);
            }
        } else if (state == 2) {
            activeChild = (z) stateMachine.f12776v;
            activeScope = (t3) stateMachine.f12775u;
            cleanupJob = (q1) stateMachine.f12774t;
            activeProgress = (j5.f) stateMachine.f12773s;
            try {
                y.b(result);
            } catch (Throwable failure) {
                activeChild.a();
                activeProgress.w();
                q1.a.a(cleanupJob, null, 1, null);
                activeScope.g0();
                throw y.nativeRethrow(failure);
            }
            activeChild.a();
            activeProgress.w();
            q1.a.a(cleanupJob, null, 1, null);
            activeScope.g0();
            return n0.f23721a;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        try {
            f completion = new f(activeOwner, activeRequest, activeHandler, activeProgress);
            stateMachine.f12773s = activeProgress;
            stateMachine.f12774t = cleanupJob;
            stateMachine.f12775u = activeScope;
            stateMachine.f12776v = activeChild;
            stateMachine.f12777w = null;
            stateMachine.f12778x = null;
            stateMachine.f12779y = null;
            stateMachine.f12780z = null;
            stateMachine.B = 2;
            if (activeHandler.j(activeContext, completion, stateMachine) == suspended) {
                return suspended;
            }
        } catch (Throwable failure) {
            activeChild.a();
            activeProgress.w();
            q1.a.a(cleanupJob, null, 1, null);
            activeScope.g0();
            throw y.nativeRethrow(failure);
        }

        activeChild.a();
        activeProgress.w();
        q1.a.a(cleanupJob, null, 1, null);
        activeScope.g0();
        return n0.f23721a;
    }
    private static Object invokeF(j5.g handler, Context context, Throwable failure, c9.e continuation) {
        try { return handler.f(context, failure, continuation); }
        catch (Throwable thrown) { throw y.nativeRethrow(thrown); }
    }
    private static Object invokeG(j5.g handler, Context context, y4.k child, c9.e continuation) {
        try { return handler.g(context, child, continuation); }
        catch (Throwable thrown) { throw y.nativeRethrow(thrown); }
    }

}

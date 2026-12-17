package s;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.d {

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        Object f17936s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f17937t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f17938u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f17939v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        /* synthetic */ Object f17940w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f17941x;

        a(c9.e eVar) {
            super(eVar);
        }

        @Override // e9.a
        public final Object z(Object obj) {
            this.f17940w = obj;
            this.f17941x |= IntCompanionObject.MIN_VALUE;
            return y1.j(null, null, 0L, null, this);
        }
    }

    private static final void A(k kVar, long j10, float f10, g gVar, n nVar, l9.l lVar) {
        z(kVar, j10, f10 == 0.0f ? gVar.b() : (long) ((j10 - kVar.d()) / f10), gVar, nVar, lVar);
    }

    public static final float B(c9.i iVar) {
        k1.r rVar = (k1.r) iVar.c(k1.r.f13153h);
        float fA = rVar != null ? rVar.A() : 1.0f;
        if (!(fA >= 0.0f)) {
            g1.b("negative scale factor");
        }
        return fA;
    }

    public static final void C(k kVar, n nVar) {
        nVar.v(kVar.e());
        u.f(nVar.p(), kVar.g());
        nVar.s(kVar.b());
        nVar.t(kVar.c());
        nVar.u(kVar.h());
    }

    public static final Object i(float f10, float f11, float f12, l lVar, l9.p pVar, c9.e eVar) {
        Object objK = k(k3.P(m9.m.f14419a), e9.b.b(f10), e9.b.b(f11), e9.b.b(f12), lVar, pVar, eVar);
        return objK == d9.b.f() ? objK : y8.n0.f23721a;
    }

    private static void __r977Cancel(m9.o0 state, n owner) {
        k animation = (k) state.f14422p;
        if (animation != null) {
            animation.k(false);
        }
        animation = (k) state.f14422p;
        if (animation != null && animation.c() == owner.j()) {
            owner.u(false);
        }
    }

    public static final Object j(final n nVar, g gVar, long time, final l9.l lVar, c9.e continuation) {
        a state;
        if (continuation instanceof a && ((((a) continuation).f17941x & Integer.MIN_VALUE) != 0)) {
            state = (a) continuation;
            state.f17941x -= Integer.MIN_VALUE;
        } else {
            state = new a(continuation);
        }
        Object value = state.f17940w;
        Object suspended = d9.b.f();
        int label = state.f17941x;
        m9.o0 box;
        n owner;
        g scope;
        l9.l action;
        if (label == 0) {
            y8.y.b(value);
            Object initial = gVar.f(0L);
            __NativeAlias_t_a0f149 target = gVar.d(0L);
            box = new m9.o0();
            owner = nVar;
            scope = gVar;
            action = lVar;
            try {
                if (time == Long.MIN_VALUE) {
                    float scale = B(state.getContext());
                    l9.l start = new t1(box, initial, scope, target, owner, scale, action);
                    state.f17936s = owner;
                    state.f17937t = scope;
                    state.f17938u = action;
                    state.f17939v = box;
                    state.f17941x = 1;
                    if (x(scope, start, state) == suspended) {
                        return suspended;
                    }
                } else {
                    k animation = new k(initial, scope.c(), target, time, scope.g(), time, true, new l9.a() {
                        @Override public Object b() { return y1.s(nVar); }
                    });
                    A(animation, time, B(state.getContext()), scope, owner, action);
                    box.f14422p = animation;
                }
            } catch (CancellationException failure) {
                __r977Cancel(box, owner);
                throw failure;
            }
        } else if (label == 1 || label == 2) {
            box = (m9.o0) state.f17939v;
            action = (l9.l) state.f17938u;
            scope = (g) state.f17937t;
            owner = (n) state.f17936s;
            try {
                y8.y.b(value);
            } catch (CancellationException failure) {
                __r977Cancel(box, owner);
                throw failure;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (true) {
            try {
                Object animation = box.f14422p;
                m9.t.b(animation);
                if (!((k) animation).h()) {
                    return y8.n0.f23721a;
                }
                final float scale = B(state.getContext());
                l9.l step = new v1(box, scale, scope, owner, action);
                state.f17936s = owner;
                state.f17937t = scope;
                state.f17938u = action;
                state.f17939v = box;
                state.f17941x = 2;
                if (x(scope, step, state) == suspended) {
                    return suspended;
                }
            } catch (CancellationException failure) {
                __r977Cancel(box, owner);
                throw failure;
            }
        }
    }

    public static final Object k(final q2 q2Var, Object obj, Object obj2, Object obj3, l lVar, final l9.p pVar, c9.e eVar) {
        __NativeAlias_t_a0f149 tVarG;
        if (obj3 == null || (tVarG = (__NativeAlias_t_a0f149) q2Var.a().m(obj3)) == null) {
            tVarG = u.g((__NativeAlias_t_a0f149) q2Var.a().m(obj));
        }
        __NativeAlias_t_a0f149 tVar = tVarG;
        Object objM = m(new n(q2Var, obj, tVar, 0L, 0L, false, 56, null), new z1(lVar, q2Var, obj, obj2, tVar), 0L, new l9.l() { // from class: s.x1
            @Override // l9.l
            public final Object m(Object obj4) {
                return y1.o(pVar, q2Var, (k) obj4);
            }
        }, eVar, 2, null);
        return objM == d9.b.f() ? objM : y8.n0.f23721a;
    }

    public static /* synthetic */ Object l(float f10, float f11, float f12, l lVar, l9.p pVar, c9.e eVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f12 = 0.0f;
        }
        if ((i10 & 8) != 0) {
            lVar = m.h(0.0f, 0.0f, null, 7, null);
        }
        return i(f10, f11, f12, lVar, pVar, eVar);
    }

    public static /* synthetic */ Object m(n nVar, g gVar, long j10, l9.l lVar, c9.e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = Long.MIN_VALUE;
        }
        long j11 = j10;
        if ((i10 & 4) != 0) {
            lVar = new l9.l() { // from class: s.s1
                @Override // l9.l
                public final Object m(Object obj2) {
                    return y1.p((k) obj2);
                }
            };
        }
        return j(nVar, gVar, j11, lVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 n(m9.o0 o0Var, float f10, g gVar, n nVar, l9.l lVar, long j10) {
        Object obj = o0Var.f14422p;
        m9.t.b(obj);
        A((k) obj, j10, f10, gVar, nVar, lVar);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 o(l9.p pVar, q2 q2Var, k kVar) {
        pVar.u(kVar.e(), q2Var.b().m(kVar.g()));
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 p(k kVar) {
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 q(m9.o0 o0Var, Object obj, g gVar, __NativeAlias_t_a0f149 tVar, final n nVar, float f10, l9.l lVar, long j10) {
        k kVar = new k(obj, gVar.c(), tVar, j10, gVar.g(), j10, true, new l9.a() { // from class: s.r1
            @Override // l9.a
            public final Object b() {
                return y1.r(nVar);
            }
        });
        A(kVar, j10, f10, gVar, nVar, lVar);
        o0Var.f14422p = kVar;
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 r(n nVar) {
        nVar.u(false);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 s(n nVar) {
        nVar.u(false);
        return y8.n0.f23721a;
    }

    public static final Object t(n nVar, b0 b0Var, boolean z10, l9.l lVar, c9.e eVar) {
        Object objJ = j(nVar, new a0(b0Var, nVar.l(), nVar.getValue(), nVar.p()), z10 ? nVar.j() : Long.MIN_VALUE, lVar, eVar);
        return objJ == d9.b.f() ? objJ : y8.n0.f23721a;
    }

    public static /* synthetic */ Object u(n nVar, b0 b0Var, boolean z10, l9.l lVar, c9.e eVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            lVar = new l9.l() { // from class: s.w1
                @Override // l9.l
                public final Object m(Object obj2) {
                    return y1.v((k) obj2);
                }
            };
        }
        return t(nVar, b0Var, z10, lVar, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 v(k kVar) {
        return y8.n0.f23721a;
    }

    public static final Object w(n nVar, Object obj, l lVar, boolean z10, l9.l lVar2, c9.e eVar) {
        Object objJ = j(nVar, new z1(lVar, nVar.l(), nVar.getValue(), obj, nVar.p()), z10 ? nVar.j() : Long.MIN_VALUE, lVar2, eVar);
        return objJ == d9.b.f() ? objJ : y8.n0.f23721a;
    }

    private static final Object x(g gVar, final l9.l lVar, c9.e eVar) {
        return gVar.a() ? o0.a(lVar, eVar) : x0.w1.c(new l9.l() { // from class: s.q1
            @Override // l9.l
            public final Object m(Object obj) {
                return y1.y(lVar, ((Long) obj).longValue());
            }
        }, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object y(l9.l lVar, long j10) {
        return lVar.m(Long.valueOf(j10));
    }

    private static final void z(k kVar, long j10, long j11, g gVar, n nVar, l9.l lVar) {
        kVar.j(j10);
        kVar.l(gVar.f(j11));
        kVar.m(gVar.d(j11));
        if (gVar.e(j11)) {
            kVar.i(kVar.c());
            kVar.k(false);
        }
        C(kVar, nVar);
        lVar.m(kVar);
    }
}

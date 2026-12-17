package n0;

import androidx.compose.ui.platform.m3;
import r1.c3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c extends __NativeAlias_h2_d8273e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private oc.q1 f14569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m2 f14570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private rc.q f14571d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f14572t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f14573u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ l9.l f14574v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ c f14575w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ __NativeAlias_h2_d8273e.a f14576x;

        /* JADX INFO: renamed from: n0.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0275a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f14577t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            private /* synthetic */ Object f14578u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ m3 f14579v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ l9.l f14580w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ c f14581x;

            /* JADX INFO: renamed from: y, reason: collision with root package name */
            final /* synthetic */ __NativeAlias_h2_d8273e.a f14582y;

            /* JADX INFO: renamed from: n0.c$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0276a extends e9.m implements l9.p {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f14583t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ c f14584u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                final /* synthetic */ b2 f14585v;

                /* JADX INFO: renamed from: n0.c$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
                static final class C0277a implements rc.e {

                    /* JADX INFO: renamed from: p, reason: collision with root package name */
                    final /* synthetic */ b2 f14586p;

                    C0277a(b2 b2Var) {
                        this.f14586p = b2Var;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object a(y8.n0 n0Var, c9.e eVar) {
                        this.f14586p.g();
                        return y8.n0.f23721a;
                    }

                    @Override // rc.e
                    public final Object c(Object obj, c9.e eVar) {
                        return a((y8.n0) obj, eVar);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0276a(c cVar, b2 b2Var, c9.e eVar) {
                    super(2, eVar);
                    this.f14584u = cVar;
                    this.f14585v = b2Var;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final y8.n0 F(long j10) {
                    return y8.n0.f23721a;
                }

                /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
                public final Object E(oc.j0 j0Var, c9.e eVar) {
                    return ((C0276a) a(j0Var, eVar)).z(y8.n0.f23721a);
                }

                @Override // l9.p
                public final Object u(Object obj, Object obj2) {
                    return E((oc.j0) obj, (c9.e) obj2);
                }

                @Override // e9.a
                public final c9.e a(Object obj, c9.e eVar) {
                    return new C0276a(this.f14584u, this.f14585v, eVar);
                }

                /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
                
                    if (r5.a(r1, r4) == r0) goto L17;
                 */
                @Override // e9.a
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object z(Object obj) {
                    Object suspended = d9.b.f();
                    int label = this.f14583t;
                    if (label == 0) {
                        y8.y.b(obj);
                        l9.l frame = new l9.l() { public Object m(Object value) { return F(((Long) value).longValue()); } };
                        this.f14583t = 1;
                        if (x0.w1.b(frame, this) == suspended) return suspended;
                    } else if (label == 1 || label == 2) y8.y.b(obj);
                    else throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    if (label == 2) throw new y8.k();
                    rc.q queue = this.f14584u.q();
                    if (queue == null) return y8.n0.f23721a;
                    this.f14583t = 2;
                    if (queue.a(new C0277a(this.f14585v), this) == suspended) return suspended;
                    throw new y8.k();
                }
            }

            /* JADX INFO: renamed from: n0.c$a$a$b */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            /* synthetic */ class b extends m9.q implements l9.l {

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                final /* synthetic */ __NativeAlias_h2_d8273e.a f14587y;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(__NativeAlias_h2_d8273e.a aVar) {
                    super(1, m9.t.a.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
                    this.f14587y = aVar;
                }

                @Override // l9.l
                public /* bridge */ /* synthetic */ Object m(Object obj) {
                    y(((c3) obj).p());
                    return y8.n0.f23721a;
                }

                public final void y(float[] fArr) {
                    c.t(this.f14587y, fArr);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0275a(m3 m3Var, l9.l lVar, c cVar, __NativeAlias_h2_d8273e.a aVar, c9.e eVar) {
                super(2, eVar);
                this.f14579v = m3Var;
                this.f14580w = lVar;
                this.f14581x = cVar;
                this.f14582y = aVar;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(oc.j0 j0Var, c9.e eVar) {
                return ((C0275a) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override // l9.p
            public final Object u(Object obj, Object obj2) {
                return D((oc.j0) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                C0275a c0275a = new C0275a(this.f14579v, this.f14580w, this.f14581x, this.f14582y, eVar);
                c0275a.f14578u = obj;
                return c0275a;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f14577t;
                try {
                    if (i10 == 0) {
                        y8.y.b(obj);
                        oc.j0 j0Var = (oc.j0) this.f14578u;
                        b2 b2Var = (b2) i2.c().m(this.f14579v.getView());
                        m2 m2Var = new m2(this.f14579v.getView(), new b(this.f14582y), b2Var);
                        if (__NativeAliasL0.a()) {
                            oc.k.d(j0Var, null, null, new C0276a(this.f14581x, b2Var, null), 3, null);
                        }
                        l9.l lVar = this.f14580w;
                        if (lVar != null) {
                            lVar.m(m2Var);
                        }
                        this.f14581x.f14570c = m2Var;
                        m3 m3Var = this.f14579v;
                        this.f14577t = 1;
                        if (m3Var.a(m2Var, this) == objF) {
                            return objF;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        y8.y.b(obj);
                    }
                    throw new y8.k();
                } catch (Throwable th) {
                    this.f14581x.f14570c = null;
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l9.l lVar, c cVar, __NativeAlias_h2_d8273e.a aVar, c9.e eVar) {
            super(2, eVar);
            this.f14574v = lVar;
            this.f14575w = cVar;
            this.f14576x = aVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(m3 m3Var, c9.e eVar) {
            return ((a) a(m3Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return D((m3) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.f14574v, this.f14575w, this.f14576x, eVar);
            aVar.f14573u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f14572t;
            if (i10 == 0) {
                y8.y.b(obj);
                C0275a c0275a = new C0275a((m3) this.f14573u, this.f14574v, this.f14575w, this.f14576x, null);
                this.f14572t = 1;
                if (oc.k0.f(c0275a, this) == objF) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public final rc.q q() {
        rc.q qVar = this.f14571d;
        if (qVar != null) {
            return qVar;
        }
        if (!__NativeAliasL0.a()) {
            return null;
        }
        rc.q qVarB = rc.w.b(1, 0, qc.a.DROP_LATEST, 2, null);
        this.f14571d = qVarB;
        return qVarB;
    }

    private final void r(l9.l lVar) {
        __NativeAlias_h2_d8273e.a aVarI = i();
        if (aVarI == null) {
            return;
        }
        this.f14569b = aVarI.Q(new a(lVar, this, aVarI, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 s(y2.w0 w0Var, c cVar, y2.t tVar, l9.l lVar, l9.l lVar2, m2 m2Var) {
        m2Var.q(w0Var, cVar.i(), tVar, lVar, lVar2);
        return y8.n0.f23721a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(__NativeAlias_h2_d8273e.a aVar, float[] fArr) {
        h2.q qVarW0 = aVar.W0();
        if (qVarW0 != null) {
            if (!qVarW0.f()) {
                qVarW0 = null;
            }
            if (qVarW0 == null) {
                return;
            }
            qVarW0.P(fArr);
        }
    }

    @Override // y2.p0
    public void a() {
        r(null);
    }

    @Override // y2.p0
    public void b(q1.g gVar) {
        m2 m2Var = this.f14570c;
        if (m2Var != null) {
            m2Var.m(gVar);
        }
    }

    @Override // y2.p0
    public void d() {
        oc.q1 q1Var = this.f14569b;
        if (q1Var != null) {
            oc.q1.a.a(q1Var, null, 1, null);
        }
        this.f14569b = null;
        rc.q qVarQ = q();
        if (qVarQ != null) {
            qVarQ.n();
        }
    }

    @Override // y2.p0
    public void e(y2.w0 w0Var, y2.m0 m0Var, t2.s2 s2Var, l9.l lVar, q1.g gVar, q1.g gVar2) {
        m2 m2Var = this.f14570c;
        if (m2Var != null) {
            m2Var.s(w0Var, m0Var, s2Var, gVar, gVar2);
        }
    }

    @Override // y2.p0
    public void f(final y2.w0 w0Var, final y2.t tVar, final l9.l lVar, final l9.l lVar2) {
        r(new l9.l() { // from class: n0.a
            @Override // l9.l
            public final Object m(Object obj) {
                return c.s(w0Var, c.this, tVar, lVar, lVar2, (m2) obj);
            }
        });
    }

    @Override // y2.p0
    public void h(y2.w0 w0Var, y2.w0 w0Var2) {
        m2 m2Var = this.f14570c;
        if (m2Var != null) {
            m2Var.r(w0Var, w0Var2);
        }
    }

    @Override // n0.h2
    public void k() {
        rc.q qVarQ = q();
        if (qVarQ != null) {
            qVarQ.p(y8.n0.f23721a);
        }
    }
}

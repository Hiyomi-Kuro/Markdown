package d0;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import x0.a5;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class d3 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a implements l9.q {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ l9.l f8609p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ x.l f8610q;

        /* JADX INFO: renamed from: d0.d3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0135a implements PointerInputEventHandler {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ oc.j0 f8611a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x0.g2 f8612b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x.l f8613c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ n5 f8614d;

            /* JADX INFO: renamed from: d0.d3$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0136a extends e9.m implements l9.q {

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                int f8615t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                private /* synthetic */ Object f8616u;

                /* JADX INFO: renamed from: v, reason: collision with root package name */
                /* synthetic */ long f8617v;

                /* JADX INFO: renamed from: w, reason: collision with root package name */
                final /* synthetic */ oc.j0 f8618w;

                /* JADX INFO: renamed from: x, reason: collision with root package name */
                final /* synthetic */ x0.g2 f8619x;

                /* JADX INFO: renamed from: y, reason: collision with root package name */
                final /* synthetic */ x.l f8620y;

                /* JADX INFO: renamed from: d0.d3$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
                static final class C0137a extends e9.m implements l9.p {

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    Object f8621t;

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    int f8622u;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    final /* synthetic */ x0.g2 f8623v;

                    /* JADX INFO: renamed from: w, reason: collision with root package name */
                    final /* synthetic */ long f8624w;

                    /* JADX INFO: renamed from: x, reason: collision with root package name */
                    final /* synthetic */ x.l f8625x;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0137a(x0.g2 g2Var, long j10, x.l lVar, c9.e eVar) {
                        super(2, eVar);
                        this.f8623v = g2Var;
                        this.f8624w = j10;
                        this.f8625x = lVar;
                    }

                    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                    public final Object u(oc.j0 j0Var, c9.e eVar) {
                        return ((C0137a) a(j0Var, eVar)).z(y8.n0.f23721a);
                    }

                    @Override
                    public Object u(Object codexArg1, Object codexArg2) {
                        return u((oc.j0) codexArg1, (c9.e) codexArg2);
                    }

                    @Override // e9.a
                    public final c9.e a(Object obj, c9.e eVar) {
                        return new C0137a(this.f8623v, this.f8624w, this.f8625x, eVar);
                    }

                    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
                    @Override // e9.a
                    public final Object z(Object obj) {
                        Object suspended = d9.b.f();
                        int state = this.f8622u;
                        if (state == 2) {
                            x.n.b value = (x.n.b) this.f8621t;
                            y8.y.b(obj);
                            this.f8623v.setValue(value);
                            return y8.n0.f23721a;
                        }
                        if (state == 1) {
                            x0.g2 saved = (x0.g2) this.f8621t;
                            y8.y.b(obj);
                            saved.setValue(null);
                        } else if (state == 0) {
                            y8.y.b(obj);
                            x.n.b old = (x.n.b) this.f8623v.getValue();
                            if (old != null) {
                                if (this.f8625x != null) {
                                    this.f8621t = this.f8623v;
                                    this.f8622u = 1;
                                    if (this.f8625x.b(new x.n.a(old), this) == suspended) {
                                        return suspended;
                                    }
                                }
                                this.f8623v.setValue(null);
                            }
                        } else {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        x.n.b value = new x.n.b(this.f8624w, null);
                        if (this.f8625x != null) {
                            this.f8621t = value;
                            this.f8622u = 2;
                            if (this.f8625x.b(value, this) == suspended) {
                                return suspended;
                            }
                        }
                        this.f8623v.setValue(value);
                        return y8.n0.f23721a;
                    }
                }

                /* JADX INFO: renamed from: d0.d3$a$a$a$b */
                /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
                static final class b extends e9.m implements l9.p {

                    /* JADX INFO: renamed from: t, reason: collision with root package name */
                    Object f8626t;

                    /* JADX INFO: renamed from: u, reason: collision with root package name */
                    int f8627u;

                    /* JADX INFO: renamed from: v, reason: collision with root package name */
                    final /* synthetic */ x0.g2 f8628v;

                    /* JADX INFO: renamed from: w, reason: collision with root package name */
                    final /* synthetic */ boolean f8629w;

                    /* JADX INFO: renamed from: x, reason: collision with root package name */
                    final /* synthetic */ x.l f8630x;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    b(x0.g2 g2Var, boolean z10, x.l lVar, c9.e eVar) {
                        super(2, eVar);
                        this.f8628v = g2Var;
                        this.f8629w = z10;
                        this.f8630x = lVar;
                    }

                    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
                    public final Object u(oc.j0 j0Var, c9.e eVar) {
                        return ((b) a(j0Var, eVar)).z(y8.n0.f23721a);
                    }

                    @Override
                    public Object u(Object codexArg1, Object codexArg2) {
                        return u((oc.j0) codexArg1, (c9.e) codexArg2);
                    }

                    @Override // e9.a
                    public final c9.e a(Object obj, c9.e eVar) {
                        return new b(this.f8628v, this.f8629w, this.f8630x, eVar);
                    }

                    @Override // e9.a
                    public final Object z(Object obj) {
                        x0.g2 g2Var;
                        x0.g2 g2Var2;
                        Object objF = d9.b.f();
                        int i10 = this.f8627u;
                        if (i10 == 0) {
                            y8.y.b(obj);
                            x.n.b bVar = (x.n.b) this.f8628v.getValue();
                            if (bVar != null) {
                                boolean z10 = this.f8629w;
                                x.l lVar = this.f8630x;
                                g2Var = this.f8628v;
                                x.i cVar = z10 ? new x.n.c(bVar) : new x.n.a(bVar);
                                if (lVar != null) {
                                    this.f8626t = g2Var;
                                    this.f8627u = 1;
                                    if (lVar.b(cVar, this) == objF) {
                                        return objF;
                                    }
                                    g2Var2 = g2Var;
                                }
                                g2Var.setValue(null);
                            }
                            return y8.n0.f23721a;
                        }
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        g2Var2 = (x0.g2) this.f8626t;
                        y8.y.b(obj);
                        g2Var = g2Var2;
                        g2Var.setValue(null);
                        return y8.n0.f23721a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0136a(oc.j0 j0Var, x0.g2 g2Var, x.l lVar, c9.e eVar) {
                    super(3, eVar);
                    this.f8618w = j0Var;
                    this.f8619x = g2Var;
                    this.f8620y = lVar;
                }

                public final Object D(w.p0 p0Var, long j10, c9.e eVar) {
                    C0136a c0136a = new C0136a(this.f8618w, this.f8619x, this.f8620y, eVar);
                    c0136a.f8616u = p0Var;
                    c0136a.f8617v = j10;
                    return c0136a.z(y8.n0.f23721a);
                }

                @Override // l9.q
                public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
                    return D((w.p0) obj, ((q1.e) obj2).t(), (c9.e) obj3);
                }

                @Override // e9.a
                public final Object z(Object obj) {
                    Object objF = d9.b.f();
                    int i10 = this.f8615t;
                    if (i10 == 0) {
                        y8.y.b(obj);
                        w.p0 p0Var = (w.p0) this.f8616u;
                        oc.k.d(this.f8618w, null, null, new C0137a(this.f8619x, this.f8617v, this.f8620y, null), 3, null);
                        this.f8615t = 1;
                        obj = p0Var.a1(this);
                        if (obj == objF) {
                            return objF;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        y8.y.b(obj);
                    }
                    oc.k.d(this.f8618w, null, null, new b(this.f8619x, ((Boolean) obj).booleanValue(), this.f8620y, null), 3, null);
                    return y8.n0.f23721a;
                }
            }

            C0135a(oc.j0 j0Var, x0.g2 g2Var, x.l lVar, n5 n5Var) {
                this.f8611a = j0Var;
                this.f8612b = g2Var;
                this.f8613c = lVar;
                this.f8614d = n5Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final y8.n0 b(n5 n5Var, q1.e eVar) {
                ((l9.l) n5Var.getValue()).m(eVar);
                return y8.n0.f23721a;
            }

            @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
            public final Object invoke(d2.k0 k0Var, c9.e eVar) {
                C0136a c0136a = new C0136a(this.f8611a, this.f8612b, this.f8613c, null);
                final n5 n5Var = this.f8614d;
                Object objI = w.l1.i(k0Var, c0136a, new l9.l() { // from class: d0.c3
                    @Override // l9.l
                    public final Object m(Object obj) {
                        return d3.a.C0135a.b(n5Var, (q1.e) obj);
                    }
                }, eVar);
                return objI == d9.b.f() ? objI : y8.n0.f23721a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class b implements x0.__NativeAlias_x0_2c7c1a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ x0.g2 f8631a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ x.l f8632b;

            public b(x0.g2 g2Var, x.l lVar) {
                this.f8631a = g2Var;
                this.f8632b = lVar;
            }


            public void a() {
                x.n.b bVar = (x.n.b) this.f8631a.getValue();
                if (bVar != null) {
                    x.n.a aVar = new x.n.a(bVar);
                    x.l lVar = this.f8632b;
                    if (lVar != null) {
                        lVar.a(aVar);
                    }
                    this.f8631a.setValue(null);
                }
            }
        }

        a(l9.l lVar, x.l lVar2) {
            this.f8609p = lVar;
            this.f8610q = lVar2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final x0.__NativeAlias_x0_2c7c1a f(x0.g2 g2Var, x.l lVar, x0.__NativeAlias_y0_2c7c1a y0Var) {
            return new b(g2Var, lVar);
        }

        public final k1.n c(k1.n nVar, x0.o oVar, int i10) {
            oVar.V(-102778667);
            if (x0.y.L()) {
                x0.y.U(-102778667, i10, -1, "androidx.compose.foundation.text.tapPressTextFieldModifier.<anonymous> (TextFieldPressGestureFilter.kt:40)");
            }
            Object objG = oVar.g();
            x0.o.a aVar = x0.o.f22761a;
            if (objG == aVar.a()) {
                objG = x0.b1.g(c9.j.f7120p, oVar);
                oVar.L(objG);
            }
            oc.j0 j0Var = (oc.j0) objG;
            Object objG2 = oVar.g();
            if (objG2 == aVar.a()) {
                objG2 = x0.a5.f(null, x0.a5.n());
                oVar.L(objG2);
            }
            final x0.g2 g2Var = (x0.g2) objG2;
            n5 n5VarL = a5.l(this.f8609p, oVar, 0);
            Object obj = this.f8610q;
            boolean zU = oVar.U(obj);
            final x.l lVar = this.f8610q;
            Object objG3 = oVar.g();
            if (zU || objG3 == aVar.a()) {
                objG3 = new l9.l() { // from class: d0.b3
                    @Override // l9.l
                    public final Object m(Object obj2) {
                        return d3.a.f(g2Var, lVar, (x0.__NativeAlias_y0_2c7c1a) obj2);
                    }
                };
                oVar.L(objG3);
            }
            x0.b1.b(obj, (l9.l) objG3, oVar, 0);
            k1.n.a aVar2 = k1.n.f13140a;
            x.l lVar2 = this.f8610q;
            boolean zL = oVar.l(j0Var) | oVar.U(this.f8610q) | oVar.U(n5VarL);
            x.l lVar3 = this.f8610q;
            Object objG4 = oVar.g();
            if (zL || objG4 == aVar.a()) {
                objG4 = new C0135a(j0Var, g2Var, lVar3, n5VarL);
                oVar.L(objG4);
            }
            k1.n nVarC = d2.q0.c(aVar2, lVar2, (PointerInputEventHandler) objG4);
            if (x0.y.L()) {
                x0.y.T();
            }
            oVar.K();
            return nVarC;
        }

        @Override // l9.q
        public /* bridge */ /* synthetic */ Object l(Object obj, Object obj2, Object obj3) {
            return c((k1.n) obj, (x0.o) obj2, ((Number) obj3).intValue());
        }
    }

    public static final k1.n a(k1.n nVar, x.l lVar, boolean z10, l9.l lVar2) {
        return z10 ? k1.k.c(nVar, null, new a(lVar2, lVar), 1, null) : nVar;
    }
}

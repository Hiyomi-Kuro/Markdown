package rc;

import oc.j0;
import oc.l0;
import oc.q1;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract /* synthetic */ class p {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f17530t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ a0 f17531u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ d f17532v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ q f17533w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ Object f17534x;

        /* JADX INFO: renamed from: rc.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0329a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f17535t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            /* synthetic */ int f17536u;

            C0329a(c9.e eVar) {
                super(2, eVar);
            }

            public final Object D(int i10, c9.e eVar) {
                return ((C0329a) a(Integer.valueOf(i10), eVar)).z(n0.f23721a);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                C0329a c0329a = new C0329a(eVar);
                c0329a.f17536u = ((Number) obj).intValue();
                return c0329a;
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                return D(((Number) obj).intValue(), (c9.e) obj2);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                d9.b.f();
                if (this.f17535t != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                return e9.b.a(this.f17536u > 0);
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f17537t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            /* synthetic */ Object f17538u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ d f17539v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ q f17540w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ Object f17541x;

            /* JADX INFO: renamed from: rc.p$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            public /* synthetic */ class C0330a {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static final /* synthetic */ int[] f17542a;

                static {
                    int[] iArr = new int[y.values().length];
                    try {
                        iArr[y.START.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[y.STOP.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[y.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f17542a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(d dVar, q qVar, Object obj, c9.e eVar) {
                super(2, eVar);
                this.f17539v = dVar;
                this.f17540w = qVar;
                this.f17541x = obj;
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object D(y yVar, c9.e eVar) {
                return ((b) a(yVar, eVar)).z(n0.f23721a);
            }

            @Override // l9.p
            public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
                return D((y) obj, (c9.e) obj2);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                b bVar = new b(this.f17539v, this.f17540w, this.f17541x, eVar);
                bVar.f17538u = obj;
                return bVar;
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f17537t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    int i11 = C0330a.f17542a[((y) this.f17538u).ordinal()];
                    if (i11 == 1) {
                        d dVar = this.f17539v;
                        q qVar = this.f17540w;
                        this.f17537t = 1;
                        if (dVar.a(qVar, this) == objF) {
                            return objF;
                        }
                    } else if (i11 == 3) {
                        Object obj2 = this.f17541x;
                        if (obj2 == w.f17565a) {
                            this.f17540w.n();
                        } else {
                            this.f17540w.p(obj2);
                        }
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    y8.y.b(obj);
                }
                return n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(a0 a0Var, d dVar, q qVar, Object obj, c9.e eVar) {
            super(2, eVar);
            this.f17531u = a0Var;
            this.f17532v = dVar;
            this.f17533w = qVar;
            this.f17534x = obj;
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
            return new a(this.f17531u, this.f17532v, this.f17533w, this.f17534x, eVar);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x003c, code lost:
        
            if (r8.a(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0066, code lost:
        
            if (r8.a(r1, r7) == r0) goto L28;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
        
            if (rc.f.e(r8, r1, r7) == r0) goto L28;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object suspended = d9.b.f();
            Object result = obj;
            int state = this.f17530t;

            if (state != 0) {
                if (state == 2) {
                    y8.y.b(result);
                    this.f17530t = 3;
                    result = this.f17532v.a(this.f17533w, this);
                    if (result == suspended) {
                        return suspended;
                    }
                    return n0.f23721a;
                }
                if (state == 1 || state == 3 || state == 4) {
                    y8.y.b(result);
                    return n0.f23721a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            y8.y.b(result);
            a0.a mode = a0.f17407a;
            if (this.f17531u == mode.c()) {
                this.f17530t = 1;
                result = this.f17532v.a(this.f17533w, this);
                if (result == suspended) {
                    return suspended;
                }
            } else if (this.f17531u == mode.d()) {
                this.f17530t = 2;
                result = f.m(this.f17533w.r(), new C0329a(null), this);
                if (result == suspended) {
                    return suspended;
                }

                this.f17530t = 3;
                result = this.f17532v.a(this.f17533w, this);
                if (result == suspended) {
                    return suspended;
                }
            } else {
                d delegated = f.g(this.f17531u.a(this.f17533w.r()));
                b operation = new b(this.f17532v, this.f17533w, this.f17534x, null);
                this.f17530t = 4;
                result = f.e(delegated, operation, this);
                if (result == suspended) {
                    return suspended;
                }
            }
            return n0.f23721a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    private static final z a(d dVar, int i10) {
        sc.e eVar;
        d dVarH;
        int iE = s9.g.e(i10, qc.d.f17087l.a()) - i10;
        if (!(dVar instanceof sc.e) || (dVarH = (eVar = (sc.e) dVar).h()) == null) {
            return new z(dVar, iE, qc.a.SUSPEND, c9.j.f7120p);
        }
        int i11 = eVar.f18329q;
        if (i11 != -3 && i11 != -2 && i11 != 0) {
            iE = i11;
        } else if (eVar.f18330r == qc.a.SUSPEND) {
            if (i11 == 0) {
                iE = 0;
            }
        } else if (i10 == 0) {
            iE = 1;
        } else {
            iE = 0;
        }
        return new z(dVarH, iE, eVar.f18330r, eVar.f18328p);
    }

    private static final q1 b(j0 j0Var, c9.i iVar, d dVar, q qVar, a0 a0Var, Object obj) {
        return oc.i.c(j0Var, iVar, m9.t.a(a0Var, a0.f17407a.c()) ? l0.DEFAULT : l0.UNDISPATCHED, new a(a0Var, dVar, qVar, obj, null));
    }

    public static final e0 c(d dVar, j0 j0Var, a0 a0Var, Object obj) {
        z zVarA = a(dVar, 1);
        r rVarA = g0.a(obj);
        return new s(rVarA, b(j0Var, zVarA.f17576d, zVarA.f17573a, rVarA, a0Var, obj));
    }
}

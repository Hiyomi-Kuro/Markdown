package s;

import x0.a5;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final l1 f17653a = m.h(0.0f, 0.0f, null, 7, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final l1 f17654b = m.h(0.0f, 0.0f, f3.i.i(a4.a(f3.i.f9992q)), 3, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final l1 f17655c = m.h(0.0f, 0.0f, q1.k.c(a4.f(q1.k.f16627b)), 3, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final l1 f17656d = m.h(0.0f, 0.0f, q1.e.d(a4.e(q1.e.f16606b)), 3, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final l1 f17657e = m.h(0.0f, 0.0f, a4.g(q1.g.f16611e), 3, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final l1 f17658f = m.h(0.0f, 0.0f, Integer.valueOf(a4.b(m9.s.f14427a)), 3, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final l1 f17659g = m.h(0.0f, 0.0f, f3.p.c(a4.c(f3.p.f10005b)), 3, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final l1 f17660h = m.h(0.0f, 0.0f, f3.t.b(a4.d(f3.t.f10015b)), 3, null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f17661t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f17662u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f17663v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ qc.d f17664w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        final /* synthetic */ b f17665x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        final /* synthetic */ n5 f17666y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        final /* synthetic */ n5 f17667z;

        /* JADX INFO: renamed from: s.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0332a extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f17668t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ Object f17669u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ b f17670v;

            /* JADX INFO: renamed from: w, reason: collision with root package name */
            final /* synthetic */ n5 f17671w;

            /* JADX INFO: renamed from: x, reason: collision with root package name */
            final /* synthetic */ n5 f17672x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0332a(Object obj, b bVar, n5 n5Var, n5 n5Var2, c9.e eVar) {
                super(2, eVar);
                this.f17669u = obj;
                this.f17670v = bVar;
                this.f17671w = n5Var;
                this.f17672x = n5Var2;
            }

            @Override
            public Object u(Object argument, Object continuation) {
                return u((oc.j0) argument, (c9.e) continuation);
            }

            /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
            public final Object u(oc.j0 j0Var, c9.e eVar) {
                return ((C0332a) a(j0Var, eVar)).z(y8.n0.f23721a);
            }

            @Override // e9.a
            public final c9.e a(Object obj, c9.e eVar) {
                return new C0332a(this.f17669u, this.f17670v, this.f17671w, this.f17672x, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                C0332a c0332a;
                Object objF = d9.b.f();
                int i10 = this.f17668t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    if (!m9.t.a(this.f17669u, this.f17670v.k())) {
                        b bVar = this.f17670v;
                        Object obj2 = this.f17669u;
                        l lVarG = e.g(this.f17671w);
                        this.f17668t = 1;
                        c0332a = this;
                        if (b.f(bVar, obj2, lVarG, null, null, c0332a, 12, null) == objF) {
                            return objF;
                        }
                    }
                    return y8.n0.f23721a;
                }
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
                c0332a = this;
                l9.l lVarF = e.f(c0332a.f17672x);
                if (lVarF != null) {
                    lVarF.m(c0332a.f17670v.m());
                }
                return y8.n0.f23721a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(qc.d dVar, b bVar, n5 n5Var, n5 n5Var2, c9.e eVar) {
            super(2, eVar);
            this.f17664w = dVar;
            this.f17665x = bVar;
            this.f17666y = n5Var;
            this.f17667z = n5Var2;
        }

        @Override
        public Object u(Object argument, Object continuation) {
            return u((oc.j0) argument, (c9.e) continuation);
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object u(oc.j0 j0Var, c9.e eVar) {
            return ((a) a(j0Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.f17664w, this.f17665x, this.f17666y, this.f17667z, eVar);
            aVar.f17663v = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0039 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0042  */
        /* JADX WARN: Code duplicated, block: B:16:0x0052  */
        /* JADX WARN: Code duplicated, block: B:17:0x0054  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0037 -> B:12:0x003a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0039
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final java.lang.Object z(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = d9.b.f()
                int r1 = r11.f17662u
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r11.f17661t
                qc.f r1 = (qc.f) r1
                java.lang.Object r3 = r11.f17663v
                oc.j0 r3 = (oc.j0) r3
                y8.y.b(r12)
                goto L3a
            L17:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r0)
                throw r12
            L1f:
                y8.y.b(r12)
                java.lang.Object r12 = r11.f17663v
                oc.j0 r12 = (oc.j0) r12
                qc.d r1 = r11.f17664w
                qc.f r1 = r1.iterator()
                r3 = r12
            L2d:
                r11.f17663v = r3
                r11.f17661t = r1
                r11.f17662u = r2
                java.lang.Object r12 = r1.b(r11)
                if (r12 != r0) goto L3a
                return r0
            L3a:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 == 0) goto L6a
                java.lang.Object r12 = r1.next()
                qc.d r4 = r11.f17664w
                java.lang.Object r4 = r4.j()
                java.lang.Object r4 = qc.h.f(r4)
                if (r4 != 0) goto L54
                r6 = r12
                goto L55
            L54:
                r6 = r4
            L55:
                s.e$a$a r5 = new s.e$a$a
                s.b r7 = r11.f17665x
                x0.n5 r8 = r11.f17666y
                x0.n5 r9 = r11.f17667z
                r10 = 0
                r5.<init>(r6, r7, r8, r9, r10)
                r7 = 3
                r8 = 0
                r4 = 0
                r6 = r5
                r5 = 0
                oc.i.d(r3, r4, r5, r6, r7, r8)
                goto L2d
            L6a:
                y8.n0 r12 = y8.n0.f23721a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: s.e.a.z(java.lang.Object):java.lang.Object");
        }
    }

    public static final n5 d(float f10, l lVar, String str, l9.l lVar2, x0.o oVar, int i10, int i11) {
        if ((i11 & 2) != 0) {
            lVar = f17654b;
        }
        l lVar3 = lVar;
        if ((i11 & 4) != 0) {
            str = "DpAnimation";
        }
        String str2 = str;
        if ((i11 & 8) != 0) {
            lVar2 = null;
        }
        l9.l lVar4 = lVar2;
        if (x0.y.L()) {
            x0.y.U(-1407150062, i10, -1, "androidx.compose.animation.core.animateDpAsState (AnimateAsState.kt:111)");
        }
        int i12 = i10 << 6;
        n5 n5VarE = e(f3.i.i(f10), k3.L(f3.i.f9992q), lVar3, null, str2, lVar4, oVar, (i10 & 14) | ((i10 << 3) & 896) | (57344 & i12) | (i12 & 458752), 8);
        if (x0.y.L()) {
            x0.y.T();
        }
        return n5VarE;
    }

    public static final n5 e(final Object obj, q2 q2Var, l lVar, Object obj2, String str, l9.l lVar2, x0.o oVar, int i10, int i11) {
        l lVarG;
        qc.d dVar;
        if ((i11 & 4) != 0) {
            Object objG = oVar.g();
            if (objG == x0.o.f22761a.a()) {
                objG = m.h(0.0f, 0.0f, null, 7, null);
                oVar.L(objG);
            }
            lVarG = (l1) objG;
        } else {
            lVarG = lVar;
        }
        Object obj3 = (i11 & 8) != 0 ? null : obj2;
        String str2 = (i11 & 16) != 0 ? "ValueAnimation" : str;
        l9.l lVar3 = (i11 & 32) != 0 ? null : lVar2;
        if (x0.y.L()) {
            x0.y.U(-1994373980, i10, -1, "androidx.compose.animation.core.animateValueAsState (AnimateAsState.kt:395)");
        }
        Object objG2 = oVar.g();
        x0.o.a aVar = x0.o.f22761a;
        if (objG2 == aVar.a()) {
            objG2 = x0.a5.f(null, x0.a5.n());
            oVar.L(objG2);
        }
        x0.g2 g2Var = (x0.g2) objG2;
        Object objG3 = oVar.g();
        if (objG3 == aVar.a()) {
            objG3 = new b(obj, q2Var, obj3, str2);
            oVar.L(objG3);
        }
        b bVar = (b) objG3;
        n5 n5VarL = a5.l(lVar3, oVar, (i10 >> 15) & 14);
        if (obj3 != null && (lVarG instanceof l1)) {
            l1 l1Var = (l1) lVarG;
            if (!m9.t.a(l1Var.h(), obj3)) {
                lVarG = m.g(l1Var.f(), l1Var.g(), obj3);
            }
        }
        n5 n5VarL2 = a5.l(lVarG, oVar, 0);
        Object objG4 = oVar.g();
        if (objG4 == aVar.a()) {
            objG4 = qc.g.b(-1, null, null, 6, null);
            oVar.L(objG4);
        }
        final qc.d dVar2 = (qc.d) objG4;
        boolean zL = ((((i10 & 14) ^ 6) > 4 && oVar.l(obj)) || (i10 & 6) == 4) | oVar.l(dVar2);
        Object objG5 = oVar.g();
        if (zL || objG5 == aVar.a()) {
            objG5 = new l9.a() { // from class: s.d
                @Override // l9.a
                public final Object b() {
                    return e.h(dVar2, obj);
                }
            };
            oVar.L(objG5);
        }
        x0.b1.e((l9.a) objG5, oVar, 0);
        boolean zL2 = oVar.l(dVar2) | oVar.l(bVar) | oVar.U(n5VarL2) | oVar.U(n5VarL);
        Object objG6 = oVar.g();
        if (zL2 || objG6 == aVar.a()) {
            dVar = dVar2;
            Object aVar2 = new a(dVar, bVar, n5VarL2, n5VarL, null);
            oVar.L(aVar2);
            objG6 = aVar2;
        } else {
            dVar = dVar2;
        }
        x0.b1.d(dVar, (l9.p) objG6, oVar, 0);
        n5 n5VarG = (n5) g2Var.getValue();
        if (n5VarG == null) {
            n5VarG = bVar.g();
        }
        if (x0.y.L()) {
            x0.y.T();
        }
        return n5VarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l9.l f(n5 n5Var) {
        return (l9.l) n5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final l g(n5 n5Var) {
        return (l) n5Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final y8.n0 h(qc.d dVar, Object obj) {
        dVar.n(obj);
        return y8.n0.f23721a;
    }
}

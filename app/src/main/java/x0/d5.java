package x0;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class d5 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f22566t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f22567u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ c9.i f22568v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ rc.d f22569w;

        /* JADX INFO: renamed from: x0.d5$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class C0387a implements rc.e {

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ e3 f22570p;

            C0387a(e3 e3Var) {
                this.f22570p = e3Var;
            }

            @Override // rc.e
            public final Object c(Object obj, c9.e eVar) {
                this.f22570p.setValue(obj);
                return y8.n0.f23721a;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        static final class b extends e9.m implements l9.p {

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            int f22571t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ rc.d f22572u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ e3 f22573v;

            /* JADX INFO: renamed from: x0.d5$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            static final class C0388a implements rc.e {

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ e3 f22574p;

                C0388a(e3 e3Var) {
                    this.f22574p = e3Var;
                }

                @Override // rc.e
                public final Object c(Object obj, c9.e eVar) {
                    this.f22574p.setValue(obj);
                    return y8.n0.f23721a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(rc.d dVar, e3 e3Var, c9.e eVar) {
                super(2, eVar);
                this.f22572u = dVar;
                this.f22573v = e3Var;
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
                return new b(this.f22572u, this.f22573v, eVar);
            }

            @Override // e9.a
            public final Object z(Object obj) {
                Object objF = d9.b.f();
                int i10 = this.f22571t;
                if (i10 == 0) {
                    y8.y.b(obj);
                    rc.d dVar = this.f22572u;
                    C0388a c0388a = new C0388a(this.f22573v);
                    this.f22571t = 1;
                    if (dVar.a(c0388a, this) == objF) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c9.i iVar, rc.d dVar, c9.e eVar) {
            super(2, eVar);
            this.f22568v = iVar;
            this.f22569w = dVar;
        }

        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public final Object D(e3 e3Var, c9.e eVar) {
            return ((a) a(e3Var, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return D((e3) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = new a(this.f22568v, this.f22569w, eVar);
            aVar.f22567u = obj;
            return aVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
        
            if (r1.a(r2, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
        
            if (oc.i.g(r1, r3, r6) == r0) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
        
            return r0;
         */
        @Override // e9.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f22566t;
            if (i10 == 0) {
                y8.y.b(obj);
                e3 e3Var = (e3) this.f22567u;
                if (m9.t.a(this.f22568v, c9.j.f7120p)) {
                    rc.d dVar = this.f22569w;
                    C0387a c0387a = new C0387a(e3Var);
                    this.f22566t = 1;
                } else {
                    c9.i iVar = this.f22568v;
                    b bVar = new b(this.f22569w, e3Var, null);
                    this.f22566t = 2;
                }
            } else {
                if (i10 != 1 && i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                y8.y.b(obj);
            }
            return y8.n0.f23721a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class b extends e9.m implements l9.p {
        private /* synthetic */ Object A;
        final /* synthetic */ l9.a B;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Object f22575t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        Object f22576u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        Object f22577v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        Object f22578w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        Object f22579x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f22580y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f22581z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l9.a aVar, c9.e eVar) {
            super(2, eVar);
            this.B = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final y8.n0 G(p.p0 p0Var, Object obj) {
            if (obj instanceof h1.n0) {
                ((h1.n0) obj).s(h1.h.a(4));
            }
            p0Var.h(obj);
            return y8.n0.f23721a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:20:0x005a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:21:0x005c A[LOOP:0: B:7:0x0019->B:21:0x005c, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:40:0x0091 A[SYNTHETIC] */
        public static final y8.n0 I(qc.d dVar, Set set, h1.l lVar) {
            if (set instanceof z0.e) {
                p.a1 a1VarE = ((z0.e) set).e();
                Object[] objArr = a1VarE.f15256b;
                long[] jArr = a1VarE.f15255a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    loop0: while (true) {
                        long j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8 - ((~(i10 - length)) >>> 31);
                            for (int i12 = 0; i12 < i11; i12++) {
                                if ((255 & j10) < 128) {
                                    Object obj = objArr[(i10 << 3) + i12];
                                    if (!(obj instanceof h1.n0) || ((h1.n0) obj).l(h1.h.a(4))) {
                                        break loop0;
                                    }
                                }
                                j10 >>= 8;
                            }
                            if (i11 == 8) {
                                if (i10 != length) {
                                    i10++;
                                }
                            }
                        } else if (i10 != length) {
                            i10++;
                        }
                    }
                    dVar.n(set);
                }
            } else {
                Set set2 = set;
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    for (Object obj2 : set2) {
                        if (!(obj2 instanceof h1.n0) || ((h1.n0) obj2).l(h1.h.a(4))) {
                            dVar.n(set);
                        }
                    }
                }
            }
            return y8.n0.f23721a;
        }

        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public final Object F(rc.e eVar, c9.e eVar2) {
            return ((b) a(eVar, eVar2)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return F((rc.e) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            b bVar = new b(this.B, eVar);
            bVar.A = obj;
            return bVar;
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00c0  */
        /* JADX WARN: Code duplicated, block: B:33:0x00cb A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:15:0x0050, B:31:0x00c7, B:33:0x00cb, B:38:0x00d5, B:41:0x00e3, B:45:0x00f9, B:47:0x0102, B:55:0x011e, B:56:0x0121, B:42:0x00ee, B:44:0x00f6, B:53:0x011a, B:54:0x011d), top: B:68:0x0050, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:37:0x00d4  */
        /* JADX WARN: Code duplicated, block: B:41:0x00e3 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #0 {all -> 0x0055, blocks: (B:15:0x0050, B:31:0x00c7, B:33:0x00cb, B:38:0x00d5, B:41:0x00e3, B:45:0x00f9, B:47:0x0102, B:55:0x011e, B:56:0x0121, B:42:0x00ee, B:44:0x00f6, B:53:0x011a, B:54:0x011d), top: B:68:0x0050, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:47:0x0102 A[Catch: all -> 0x0055, TRY_LEAVE, TryCatch #0 {all -> 0x0055, blocks: (B:15:0x0050, B:31:0x00c7, B:33:0x00cb, B:38:0x00d5, B:41:0x00e3, B:45:0x00f9, B:47:0x0102, B:55:0x011e, B:56:0x0121, B:42:0x00ee, B:44:0x00f6, B:53:0x011a, B:54:0x011d), top: B:68:0x0050, inners: #1 }] */
        /* JADX WARN: Code duplicated, block: B:58:0x0123  */
        /* JADX WARN: Path cross not found for [B:41:0x00e3, B:57:0x0122], limit reached: 74 */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // e9.a
        public final java.lang.Object z(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 312
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: x0.d5.b.z(java.lang.Object):java.lang.Object");
        }
    }

    public static final n5 b(rc.d dVar, Object obj, c9.i iVar, o oVar, int i10, int i11) {
        if ((i11 & 2) != 0) {
            iVar = c9.j.f7120p;
        }
        c9.i iVar2 = iVar;
        if (y.L()) {
            y.U(-606625098, i10, -1, "androidx.compose.runtime.collectAsState (SnapshotFlow.kt:65)");
        }
        boolean zL = oVar.l(iVar2) | oVar.l(dVar);
        Object objG = oVar.g();
        if (zL || objG == o.f22761a.a()) {
            objG = new a(iVar2, dVar, null);
            oVar.L(objG);
        }
        n5 n5VarI = a5.i(obj, dVar, iVar2, (l9.p) objG, oVar, ((i10 >> 3) & 14) | ((i10 << 3) & 112) | (i10 & 896));
        if (y.L()) {
            y.T();
        }
        return n5VarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0043 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0045 A[LOOP:0: B:5:0x000b->B:18:0x0045, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[SYNTHETIC] */
    public static final boolean c(p.p0 p0Var, Set set) {
        Object[] objArr = p0Var.f15256b;
        long[] jArr = p0Var.f15255a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128 && set.contains(objArr[(i10 << 3) + i12])) {
                            return true;
                        }
                        j10 >>= 8;
                    }
                    if (i11 == 8) {
                        if (i10 != length) {
                            i10++;
                        }
                    }
                } else if (i10 != length) {
                    i10++;
                }
            }
        }
        return false;
    }

    public static final rc.d d(l9.a aVar) {
        return rc.f.o(new b(aVar, null));
    }
}

package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract /* synthetic */ class c5 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static final class a extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f22547t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f22548u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ l9.p f22549v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ g2 f22550w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(l9.p pVar, g2 g2Var, c9.e eVar) {
            super(2, eVar);
            this.f22549v = pVar;
            this.f22550w = g2Var;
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
            a aVar = new a(this.f22549v, this.f22550w, eVar);
            aVar.f22548u = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f22547t;
            if (i10 == 0) {
                y8.y.b(obj);
                oc.j0 j0Var = (oc.j0) this.f22548u;
                l9.p pVar = this.f22549v;
                f3 f3Var = new f3(this.f22550w, j0Var.getCoroutineContext());
                this.f22547t = 1;
                if (pVar.u(f3Var, this) == objF) {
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
    static final class b extends e9.m implements l9.p {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f22551t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private /* synthetic */ Object f22552u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ l9.p f22553v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ g2 f22554w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l9.p pVar, g2 g2Var, c9.e eVar) {
            super(2, eVar);
            this.f22553v = pVar;
            this.f22554w = g2Var;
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
            b bVar = new b(this.f22553v, this.f22554w, eVar);
            bVar.f22552u = obj;
            return bVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            Object objF = d9.b.f();
            int i10 = this.f22551t;
            if (i10 == 0) {
                y8.y.b(obj);
                oc.j0 j0Var = (oc.j0) this.f22552u;
                l9.p pVar = this.f22553v;
                f3 f3Var = new f3(this.f22554w, j0Var.getCoroutineContext());
                this.f22551t = 1;
                if (pVar.u(f3Var, this) == objF) {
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

    public static final n5 a(Object obj, Object obj2, Object obj3, l9.p pVar, o oVar, int i10) {
        if (y.L()) {
            y.U(-1703169085, i10, -1, "androidx.compose.runtime.produceState (ProduceState.kt:138)");
        }
        Object objG = oVar.g();
        o.a aVar = o.f22761a;
        if (objG == aVar.a()) {
            objG = h5.c(obj, null, 2, null);
            oVar.L(objG);
        }
        g2 g2Var = (g2) objG;
        boolean zL = oVar.l(pVar);
        Object objG2 = oVar.g();
        if (zL || objG2 == aVar.a()) {
            objG2 = new b(pVar, g2Var, null);
            oVar.L(objG2);
        }
        b1.c(obj2, obj3, (l9.p) objG2, oVar, (i10 >> 3) & 126);
        if (y.L()) {
            y.T();
        }
        return g2Var;
    }

    public static final n5 b(Object obj, l9.p pVar, o oVar, int i10) {
        if (y.L()) {
            y.U(10454275, i10, -1, "androidx.compose.runtime.produceState (ProduceState.kt:77)");
        }
        Object objG = oVar.g();
        o.a aVar = o.f22761a;
        if (objG == aVar.a()) {
            objG = h5.c(obj, null, 2, null);
            oVar.L(objG);
        }
        g2 g2Var = (g2) objG;
        y8.n0 n0Var = y8.n0.f23721a;
        boolean zL = oVar.l(pVar);
        Object objG2 = oVar.g();
        if (zL || objG2 == aVar.a()) {
            objG2 = new a(pVar, g2Var, null);
            oVar.L(objG2);
        }
        b1.d(n0Var, (l9.p) objG2, oVar, 6);
        if (y.L()) {
            y.T();
        }
        return g2Var;
    }
}

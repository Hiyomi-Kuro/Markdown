package x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class k extends Exception {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p.t0 f22674p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p.t0 f22675q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p.k f22676r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f22677s;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    final class a extends e9.k implements l9.p {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f22678r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f22679s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        int f22680t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        int f22681u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private /* synthetic */ Object f22682v;

        a(c9.e eVar) {
            super(2, eVar);
        }

        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public final Object C(kc.j jVar, c9.e eVar) {
            return ((a) a(jVar, eVar)).z(y8.n0.f23721a);
        }

        @Override // l9.p
        public /* bridge */ /* synthetic */ Object u(Object obj, Object obj2) {
            return C((kc.j) obj, (c9.e) obj2);
        }

        @Override // e9.a
        public final c9.e a(Object obj, c9.e eVar) {
            a aVar = k.this.new a(eVar);
            aVar.f22682v = obj;
            return aVar;
        }

        @Override // e9.a
        public final Object z(Object obj) {
            int i10;
            kc.j jVar;
            int i11;
            int i12;
            String str;
            int i13;
            int i14;
            Object objF = d9.b.f();
            int i15 = this.f22681u;
            if (i15 == 0) {
                y8.y.b(obj);
                i10 = 0;
                jVar = (kc.j) this.f22682v;
                i11 = 0;
                i12 = 0;
            } else {
                if (i15 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i16 = this.f22680t;
                int i17 = this.f22679s;
                int i18 = this.f22678r;
                jVar = (kc.j) this.f22682v;
                y8.y.b(obj);
                i11 = i17;
                i12 = i16;
                i10 = i18;
            }
            while (i10 < Math.min(k.this.f22677s, k.this.f22676r.f15315b)) {
                int i19 = i10 + 1;
                int iD = k.this.f22676r.d(i10);
                switch (iD) {
                    case 0:
                        str = "up";
                        break;
                    case 1:
                        int i20 = i11 + 1;
                        str = "down " + k.this.f22674p.d(i11);
                        i11 = i20;
                        break;
                    case 2:
                        str = "remove " + k.this.f22676r.d(i19) + ' ' + k.this.f22676r.d(i10 + 2);
                        i19 = i10 + 3;
                        break;
                    case 3:
                        str = "move " + k.this.f22676r.d(i19) + ' ' + k.this.f22676r.d(i10 + 2) + ' ' + k.this.f22676r.d(i10 + 3);
                        i19 = i10 + 4;
                        break;
                    case 4:
                        str = "clear";
                        break;
                    case 5:
                        i13 = i10 + 2;
                        i14 = i11 + 1;
                        str = "insertBottomUp " + k.this.f22676r.d(i19) + ' ' + k.this.f22674p.d(i11);
                        i19 = i13;
                        i11 = i14;
                        break;
                    case 6:
                        i13 = i10 + 2;
                        i14 = i11 + 1;
                        str = "insertTopDown " + k.this.f22676r.d(i19) + ' ' + k.this.f22674p.d(i11);
                        i19 = i13;
                        i11 = i14;
                        break;
                    case 7:
                        int i21 = i11 + 1;
                        Object objD = k.this.f22674p.d(i11);
                        m9.t.c(objD, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                        i11 += 2;
                        str = "apply " + ((l9.p) m9.v0.d(objD, 2)) + ' ' + k.this.f22674p.d(i21);
                        break;
                    case 8:
                        str = "reuse " + k.this.f22675q.d(i12);
                        i12++;
                        break;
                    default:
                        str = "unknown op: " + iD;
                        break;
                }
                String str2 = i10 + ": " + str;
                this.f22682v = jVar;
                this.f22678r = i19;
                this.f22679s = i11;
                this.f22680t = i12;
                this.f22681u = 1;
                if (jVar.c(str2, this) == objF) {
                    return objF;
                }
                i10 = i19;
            }
            return y8.n0.f23721a;
        }
    }

    public k(p.t0 t0Var, p.t0 t0Var2, p.k kVar, int i10, Throwable th) {
        super(th);
        this.f22674p = t0Var;
        this.f22675q = t0Var2;
        this.f22676r = kVar;
        this.f22677s = i10;
    }

    private final kc.h e() {
        return kc.k.b(new a(null));
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return lc.p.o("\n            |Exception while applying pausable composition. Last 10 operations:\n            |" + z8.u.k0(z8.u.E0(kc.k.O(e()), 10), "\n", null, null, 0, null, null, 62, null) + "\n            ", null, 1, null);
    }
}

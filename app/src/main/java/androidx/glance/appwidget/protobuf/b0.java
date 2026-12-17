package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class b0 implements z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final i0 f4676b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i0 f4677a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements i0 {
        a() {
        }

        @Override // androidx.glance.appwidget.protobuf.i0
        public h0 a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.glance.appwidget.protobuf.i0
        public boolean b(Class cls) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4678a;

        static {
            int[] iArr = new int[t0.values().length];
            f4678a = iArr;
            try {
                iArr[t0.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class c implements i0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private i0[] f4679a;

        c(i0... i0VarArr) {
            this.f4679a = i0VarArr;
        }

        @Override // androidx.glance.appwidget.protobuf.i0
        public h0 a(Class cls) {
            for (i0 i0Var : this.f4679a) {
                if (i0Var.b(cls)) {
                    return i0Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // androidx.glance.appwidget.protobuf.i0
        public boolean b(Class cls) {
            for (i0 i0Var : this.f4679a) {
                if (i0Var.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public b0() {
        this(c());
    }

    private static boolean b(h0 h0Var) {
        return b.f4678a[h0Var.c().ordinal()] != 1;
    }

    private static i0 c() {
        return new c(s.c(), d());
    }

    private static i0 d() {
        if (u0.f4897d) {
            return f4676b;
        }
        try {
            return (i0) Class.forName("androidx.glance.appwidget.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f4676b;
        }
    }

    private static y0 e(Class cls, h0 h0Var) {
        if (f(cls)) {
            return m0.N(cls, h0Var, q0.b(), a0.b(), a1.K(), b(h0Var) ? p.b() : null, g0.b());
        }
        o0 o0VarA = q0.a();
        n nVarA = null;
        y yVarA = a0.a();
        e1 e1VarJ = a1.J();
        if (b(h0Var)) {
            nVarA = p.a();
        }
        return m0.N(cls, h0Var, o0VarA, yVarA, e1VarJ, nVarA, g0.a());
    }

    private static boolean f(Class cls) {
        return u0.f4897d || t.class.isAssignableFrom(cls);
    }

    @Override // androidx.glance.appwidget.protobuf.z0
    public y0 a(Class cls) {
        a1.G(cls);
        h0 h0VarA = this.f4677a.a(cls);
        if (h0VarA.a()) {
            return f(cls) ? n0.l(a1.K(), p.b(), h0VarA.b()) : n0.l(a1.J(), p.a(), h0VarA.b());
        }
        return e(cls, h0VarA);
    }

    private b0(i0 i0Var) {
        this.f4677a = (i0) u.b(i0Var, "messageInfoFactory");
    }
}

package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class c0 implements a1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final j0 f3929b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j0 f3930a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements j0 {
        a() {
        }

        @Override // androidx.datastore.preferences.protobuf.j0
        public i0 a(Class cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // androidx.datastore.preferences.protobuf.j0
        public boolean b(Class cls) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3931a;

        static {
            int[] iArr = new int[u0.values().length];
            f3931a = iArr;
            try {
                iArr[u0.PROTO3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class c implements j0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private j0[] f3932a;

        c(j0... j0VarArr) {
            this.f3932a = j0VarArr;
        }

        @Override // androidx.datastore.preferences.protobuf.j0
        public i0 a(Class cls) {
            for (j0 j0Var : this.f3932a) {
                if (j0Var.b(cls)) {
                    return j0Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // androidx.datastore.preferences.protobuf.j0
        public boolean b(Class cls) {
            for (j0 j0Var : this.f3932a) {
                if (j0Var.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public c0() {
        this(c());
    }

    private static boolean b(i0 i0Var) {
        return b.f3931a[i0Var.c().ordinal()] != 1;
    }

    private static j0 c() {
        return new c(s.c(), d());
    }

    private static j0 d() {
        if (v0.f4183d) {
            return f3929b;
        }
        try {
            return (j0) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            return f3929b;
        }
    }

    private static z0 e(Class cls, i0 i0Var) {
        if (f(cls)) {
            return n0.N(cls, i0Var, r0.b(), b0.b(), b1.K(), b(i0Var) ? p.b() : null, h0.b());
        }
        p0 p0VarA = r0.a();
        n nVarA = null;
        z zVarA = b0.a();
        g1 g1VarJ = b1.J();
        if (b(i0Var)) {
            nVarA = p.a();
        }
        return n0.N(cls, i0Var, p0VarA, zVarA, g1VarJ, nVarA, h0.a());
    }

    private static boolean f(Class cls) {
        return v0.f4183d || t.class.isAssignableFrom(cls);
    }

    @Override // androidx.datastore.preferences.protobuf.a1
    public z0 a(Class cls) {
        b1.G(cls);
        i0 i0VarA = this.f3930a.a(cls);
        if (i0VarA.a()) {
            return f(cls) ? o0.l(b1.K(), p.b(), i0VarA.b()) : o0.l(b1.J(), p.a(), i0VarA.b());
        }
        return e(cls, i0VarA);
    }

    private c0(j0 j0Var) {
        this.f3930a = (j0) u.b(j0Var, "messageInfoFactory");
    }
}

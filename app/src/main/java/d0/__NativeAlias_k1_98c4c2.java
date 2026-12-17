package d0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class __NativeAlias_k1_98c4c2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f8719g = new a(null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final __NativeAlias_k1_98c4c2 f8720h = new __NativeAlias_k1_98c4c2(0, null, 0, 0, null, null, null, 127, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final __NativeAlias_k1_98c4c2 f8721i = new __NativeAlias_k1_98c4c2(0, Boolean.FALSE, y2.z.f23553b.f(), 0, null, null, null, 121, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f8722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Boolean f8723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f8724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Boolean f8726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a3.i f8727f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final __NativeAlias_k1_98c4c2 a() {
            return __NativeAlias_k1_98c4c2.f8720h;
        }

        private a() {
        }
    }

    public /* synthetic */ __NativeAlias_k1_98c4c2(int i10, Boolean bool, int i11, int i12, y2.o0 o0Var, Boolean bool2, a3.i iVar, m9.k kVar) {
        this(i10, bool, i11, i12, o0Var, bool2, iVar);
    }

    private final boolean b() {
        Boolean bool = this.f8723b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    private final int c() {
        y2.y yVarF = y2.y.f(this.f8722a);
        int iL = yVarF.l();
        y2.y.a aVar = y2.y.f23544b;
        if (y2.y.i(iL, aVar.d())) {
            yVarF = null;
        }
        return yVarF != null ? yVarF.l() : aVar.b();
    }

    private final a3.i d() {
        a3.i iVar = this.f8727f;
        return iVar == null ? a3.i.f23r.b() : iVar;
    }

    private final int f() {
        y2.z zVarK = y2.z.k(this.f8724c);
        int iQ = zVarK.q();
        y2.z.a aVar = y2.z.f23553b;
        if (y2.z.n(iQ, aVar.i())) {
            zVarK = null;
        }
        return zVarK != null ? zVarK.q() : aVar.h();
    }

    public final int e() {
        y2.s sVarJ = y2.s.j(this.f8725d);
        int iP = sVarJ.p();
        y2.s.a aVar = y2.s.f23512b;
        if (y2.s.m(iP, aVar.i())) {
            sVarJ = null;
        }
        return sVarJ != null ? sVarJ.p() : aVar.a();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof __NativeAlias_k1_98c4c2)) {
            return false;
        }
        __NativeAlias_k1_98c4c2 k1Var = (__NativeAlias_k1_98c4c2) obj;
        return y2.y.i(this.f8722a, k1Var.f8722a) && m9.t.a(this.f8723b, k1Var.f8723b) && y2.z.n(this.f8724c, k1Var.f8724c) && y2.s.m(this.f8725d, k1Var.f8725d) && m9.t.a(null, null) && m9.t.a(this.f8726e, k1Var.f8726e) && m9.t.a(this.f8727f, k1Var.f8727f);
    }

    public final y2.t g(boolean z10) {
        return new y2.t(z10, c(), b(), f(), e(), null, d(), null);
    }

    public int hashCode() {
        int iJ = y2.y.j(this.f8722a) * 31;
        Boolean bool = this.f8723b;
        int iHashCode = (((((iJ + (bool != null ? bool.hashCode() : 0)) * 31) + y2.z.o(this.f8724c)) * 31) + y2.s.n(this.f8725d)) * 961;
        Boolean bool2 = this.f8726e;
        int iHashCode2 = (iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        a3.i iVar = this.f8727f;
        return iHashCode2 + (iVar != null ? iVar.hashCode() : 0);
    }

    public String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) y2.y.k(this.f8722a)) + ", autoCorrectEnabled=" + this.f8723b + ", keyboardType=" + ((Object) y2.z.p(this.f8724c)) + ", imeAction=" + ((Object) y2.s.o(this.f8725d)) + ", platformImeOptions=" + ((Object) null) + "showKeyboardOnFocus=" + this.f8726e + ", hintLocales=" + this.f8727f + ')';
    }

    private __NativeAlias_k1_98c4c2(int i10, Boolean bool, int i11, int i12, y2.o0 o0Var, Boolean bool2, a3.i iVar) {
        this.f8722a = i10;
        this.f8723b = bool;
        this.f8724c = i11;
        this.f8725d = i12;
        this.f8726e = bool2;
        this.f8727f = iVar;
    }

    public /* synthetic */ __NativeAlias_k1_98c4c2(int i10, Boolean bool, int i11, int i12, y2.o0 o0Var, Boolean bool2, a3.i iVar, int i13, m9.k kVar) {
        this(
                (i13 & 1) != 0 ? y2.y.f23544b.d() : i10,
                (i13 & 2) != 0 ? null : bool,
                (i13 & 4) != 0 ? y2.z.f23553b.i() : i11,
                (i13 & 8) != 0 ? y2.s.f23512b.i() : i12,
                (i13 & 16) != 0 ? null : o0Var,
                (i13 & 32) != 0 ? null : bool2,
                (i13 & 64) == 0 ? iVar : null,
                null);
    }
}

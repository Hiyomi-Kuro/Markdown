package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class l0 extends bd.a implements dd.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final dd.b f9855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t0 f9856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ed.a f9857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final fd.b f9858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a f9860g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final dd.f f9861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final w f9862i;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f9863a;

        public a(String str) {
            this.f9863a = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9864a;

        static {
            int[] iArr = new int[t0.values().length];
            try {
                iArr[t0.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[t0.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[t0.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[t0.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f9864a = iArr;
        }
    }

    public l0(dd.b bVar, t0 t0Var, ed.a aVar, ad.f fVar, a aVar2) {
        m9.t.e(bVar, "json");
        m9.t.e(t0Var, "mode");
        m9.t.e(aVar, "lexer");
        m9.t.e(fVar, "descriptor");
        this.f9855b = bVar;
        this.f9856c = t0Var;
        this.f9857d = aVar;
        this.f9858e = bVar.d();
        this.f9859f = -1;
        this.f9860g = aVar2;
        dd.f fVarC = bVar.c();
        this.f9861h = fVarC;
        this.f9862i = fVarC.j() ? null : new w(fVar);
    }

    private final void J() {
        if (this.f9857d.F() != 4) {
            return;
        }
        ed.a.z(this.f9857d, "Unexpected leading comma", 0, null, 6, null);
        throw new y8.k();
    }

    private final boolean K(ad.f fVar, int i10) {
        String strG;
        dd.b bVar = this.f9855b;
        boolean zU = fVar.u(i10);
        ad.f fVarT = fVar.t(i10);
        if (zU && !fVarT.o() && this.f9857d.N(true)) {
            return true;
        }
        if (!m9.t.a(fVarT.k(), ad.l.b.f1024a) || ((fVarT.o() && this.f9857d.N(false)) || (strG = this.f9857d.G(this.f9861h.q())) == null)) {
            return false;
        }
        int i11 = b0.i(fVarT, bVar, strG);
        boolean z10 = !bVar.c().j() && fVarT.o();
        if (i11 == -3 && (zU || z10)) {
            this.f9857d.q();
            return true;
        }
        return false;
    }

    private final int L() {
        boolean zM = this.f9857d.M();
        if (!this.f9857d.f()) {
            if (!zM || this.f9855b.c().d()) {
                return -1;
            }
            z.f(this.f9857d, "array");
            throw new y8.k();
        }
        int i10 = this.f9859f;
        if (i10 != -1 && !zM) {
            ed.a.z(this.f9857d, "Expected end of the array or comma", 0, null, 6, null);
            throw new y8.k();
        }
        int i11 = i10 + 1;
        this.f9859f = i11;
        return i11;
    }

    private final int M() {
        int i10 = this.f9859f;
        boolean zM = false;
        boolean z10 = i10 % 2 != 0;
        if (!z10) {
            this.f9857d.m(':');
        } else if (i10 != -1) {
            zM = this.f9857d.M();
        }
        if (!this.f9857d.f()) {
            if (!zM || this.f9855b.c().d()) {
                return -1;
            }
            z.g(this.f9857d, null, 1, null);
            throw new y8.k();
        }
        if (z10) {
            if (this.f9859f == -1) {
                ed.a aVar = this.f9857d;
                int i11 = aVar.f9800a;
                if (zM) {
                    ed.a.z(aVar, "Unexpected leading comma", i11, null, 4, null);
                    throw new y8.k();
                }
            } else {
                ed.a aVar2 = this.f9857d;
                boolean z11 = zM;
                int i12 = aVar2.f9800a;
                if (!z11) {
                    ed.a.z(aVar2, "Expected comma after the key-value pair", i12, null, 4, null);
                    throw new y8.k();
                }
            }
        }
        int i13 = this.f9859f + 1;
        this.f9859f = i13;
        return i13;
    }

    private final int N(ad.f fVar) {
        boolean zM;
        boolean zM2 = this.f9857d.M();
        while (true) {
            boolean z10 = true;
            if (!this.f9857d.f()) {
                if (zM2 && !this.f9855b.c().d()) {
                    z.g(this.f9857d, null, 1, null);
                    throw new y8.k();
                }
                w wVar = this.f9862i;
                if (wVar != null) {
                    return wVar.d();
                }
                return -1;
            }
            String strO = O();
            this.f9857d.m(':');
            int i10 = b0.i(fVar, this.f9855b, strO);
            if (i10 == -3) {
                zM = false;
            } else {
                if (!this.f9861h.g() || !K(fVar, i10)) {
                    w wVar2 = this.f9862i;
                    if (wVar2 != null) {
                        wVar2.c(i10);
                    }
                    return i10;
                }
                zM = this.f9857d.M();
                z10 = false;
            }
            zM2 = z10 ? P(fVar, strO) : zM;
        }
    }

    private final String O() {
        return this.f9861h.q() ? this.f9857d.t() : this.f9857d.j();
    }

    private final boolean P(ad.f fVar, String str) {
        if (b0.k(fVar, this.f9855b) || R(this.f9860g, str)) {
            this.f9857d.I(this.f9861h.q());
        } else {
            this.f9857d.f9801b.b();
            this.f9857d.A(str);
        }
        return this.f9857d.M();
    }

    private final void Q(ad.f fVar) {
        while (r(fVar) != -1) {
        }
    }

    private final boolean R(a aVar, String str) {
        if (aVar == null || !m9.t.a(aVar.f9863a, str)) {
            return false;
        }
        aVar.f9863a = null;
        return true;
    }

    @Override // bd.a, bd.h
    public byte B() {
        long jN = this.f9857d.n();
        byte b10 = (byte) jN;
        if (jN == b10) {
            return b10;
        }
        ed.a.z(this.f9857d, "Failed to parse byte for input '" + jN + '\'', 0, null, 6, null);
        throw new y8.k();
    }

    @Override // bd.a, bd.h
    public short D() {
        long jN = this.f9857d.n();
        short s10 = (short) jN;
        if (jN == s10) {
            return s10;
        }
        ed.a.z(this.f9857d, "Failed to parse short for input '" + jN + '\'', 0, null, 6, null);
        throw new y8.k();
    }

    @Override // bd.a, bd.h
    public float E() {
        ed.a aVar = this.f9857d;
        String strS = aVar.s();
        try {
            float f10 = Float.parseFloat(strS);
            if (this.f9855b.c().b() || Math.abs(f10) <= Float.MAX_VALUE) {
                return f10;
            }
            z.j(this.f9857d, Float.valueOf(f10));
            throw new y8.k();
        } catch (IllegalArgumentException unused) {
            ed.a.z(aVar, "Failed to parse type 'float' for input '" + strS + '\'', 0, null, 6, null);
            throw new y8.k();
        }
    }

    @Override // bd.a, bd.h
    public double G() {
        ed.a aVar = this.f9857d;
        String strS = aVar.s();
        try {
            double d10 = Double.parseDouble(strS);
            if (this.f9855b.c().b() || Math.abs(d10) <= Double.MAX_VALUE) {
                return d10;
            }
            z.j(this.f9857d, Double.valueOf(d10));
            throw new y8.k();
        } catch (IllegalArgumentException unused) {
            ed.a.z(aVar, "Failed to parse type 'double' for input '" + strS + '\'', 0, null, 6, null);
            throw new y8.k();
        }
    }

    @Override // bd.a, bd.d
    public void a(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        if (fVar.q() == 0 && b0.k(fVar, this.f9855b)) {
            Q(fVar);
        }
        if (this.f9857d.M() && !this.f9855b.c().d()) {
            z.f(this.f9857d, "");
            throw new y8.k();
        }
        this.f9857d.m(this.f9856c.f9890q);
        this.f9857d.f9801b.b();
    }

    @Override // bd.d
    public fd.b b() {
        return this.f9858e;
    }

    @Override // bd.a, bd.h
    public bd.d c(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        t0 t0VarB = u0.b(this.f9855b, fVar);
        this.f9857d.f9801b.c(fVar);
        this.f9857d.m(t0VarB.f9889p);
        J();
        int i10 = b.f9864a[t0VarB.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return new l0(this.f9855b, t0VarB, this.f9857d, fVar, this.f9860g);
        }
        return (this.f9856c == t0VarB && this.f9855b.c().j()) ? this : new l0(this.f9855b, t0VarB, this.f9857d, fVar, this.f9860g);
    }

    @Override // dd.g
    public final dd.b d() {
        return this.f9855b;
    }

    @Override // bd.a, bd.h
    public boolean e() {
        return this.f9857d.h();
    }

    @Override // bd.a, bd.h
    public char g() {
        String strS = this.f9857d.s();
        if (strS.length() == 1) {
            return strS.charAt(0);
        }
        ed.a.z(this.f9857d, "Expected single char, but got '" + strS + '\'', 0, null, 6, null);
        throw new y8.k();
    }

    @Override // dd.g
    public dd.h h() {
        return new j0(this.f9855b.c(), this.f9857d).e();
    }

    @Override // bd.a, bd.h
    public int j() {
        long jN = this.f9857d.n();
        int i10 = (int) jN;
        if (jN == i10) {
            return i10;
        }
        ed.a.z(this.f9857d, "Failed to parse int for input '" + jN + '\'', 0, null, 6, null);
        throw new y8.k();
    }

    @Override // bd.a, bd.d
    public Object k(ad.f fVar, int i10, yc.a aVar, Object obj) {
        m9.t.e(fVar, "descriptor");
        m9.t.e(aVar, "deserializer");
        boolean z10 = this.f9856c == t0.MAP && (i10 & 1) == 0;
        if (z10) {
            this.f9857d.f9801b.d();
        }
        Object objK = super.k(fVar, i10, aVar, obj);
        if (z10) {
            this.f9857d.f9801b.f(objK);
        }
        return objK;
    }

    @Override // bd.a, bd.h
    public Void m() {
        return null;
    }

    @Override // bd.a, bd.h
    public String n() {
        return this.f9861h.q() ? this.f9857d.t() : this.f9857d.q();
    }

    @Override // bd.a, bd.h
    public bd.h o(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        return n0.b(fVar) ? new u(this.f9857d, this.f9855b) : super.o(fVar);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0156  */
    /* JADX WARN: Code duplicated, block: B:44:0x0157  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x0157, please report this as an issue */
    @Override // bd.a, bd.h
    public Object q(yc.a aVar) {
        String message;
        dd.c0 c0VarG;
        m9.t.e(aVar, "deserializer");
        try {
            if ((aVar instanceof cd.b) && !this.f9855b.c().p()) {
                String strC = k0.c(((cd.b) aVar).a(), this.f9855b);
                String strE = this.f9857d.E(strC, this.f9861h.q());
                if (strE != null) {
                    try {
                        yc.a aVarA = yc.d.a((cd.b) aVar, this, strE);
                        m9.t.c(aVarA, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.StreamingJsonDecoder.decodeSerializableValue>");
                        this.f9860g = new a(strC);
                        return aVarA.e(this);
                    } catch (yc.i e10) {
                        String message2 = e10.getMessage();
                        m9.t.b(message2);
                        String strS0 = lc.p.s0(lc.p.I0(message2, '\n', null, 2, null), ".");
                        String message3 = e10.getMessage();
                        m9.t.b(message3);
                        ed.a.z(this.f9857d, strS0, 0, lc.p.y0(message3, '\n', ""), 2, null);
                        throw new y8.k();
                    }
                }
                if (d().c().p()) {
                    return aVar.e(this);
                }
                String strC2 = k0.c(((cd.b) aVar).a(), d());
                dd.h hVarH = h();
                String strN = ((cd.b) aVar).a().n();
                if (hVarH instanceof dd.a0) {
                    dd.a0 a0Var = (dd.a0) hVarH;
                    dd.h hVar = (dd.h) a0Var.get(strC2);
                    try {
                        yc.a aVarA2 = yc.d.a((cd.b) aVar, this, (hVar == null || (c0VarG = dd.i.g(hVar)) == null) ? null : dd.i.d(c0VarG));
                        m9.t.c(aVarA2, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                        return s0.a(d(), strC2, a0Var, aVarA2);
                    } catch (yc.i e11) {
                        String message4 = e11.getMessage();
                        m9.t.b(message4);
                        throw z.e(-1, message4, a0Var.toString());
                    }
                }
                throw z.e(-1, "Expected " + m9.p0.b(dd.a0.class).c() + ", but had " + m9.p0.b(hVarH.getClass()).c() + " as the serialized body of " + strN + " at element: " + this.f9857d.f9801b.a(), hVarH.toString());
            }
            return aVar.e(this);
        } catch (yc.c e12) {
            message = e12.getMessage();
            m9.t.b(message);
            if (lc.p.S(message, "at path", false, 2, null)) {
                throw e12;
            }
            throw new yc.c(e12.a(), e12.getMessage() + " at path: " + this.f9857d.f9801b.a(), e12);
        }
    }

    @Override // bd.d
    public int r(ad.f fVar) {
        int iM;
        m9.t.e(fVar, "descriptor");
        int i10 = b.f9864a[this.f9856c.ordinal()];
        if (i10 != 2) {
            iM = i10 != 4 ? L() : N(fVar);
        } else {
            iM = M();
        }
        if (this.f9856c != t0.MAP) {
            this.f9857d.f9801b.g(iM);
        }
        return iM;
    }

    @Override // bd.a, bd.h
    public long s() {
        return this.f9857d.n();
    }

    @Override // bd.a, bd.h
    public boolean u() {
        w wVar = this.f9862i;
        return ((wVar != null ? wVar.b() : false) || ed.a.O(this.f9857d, false, 1, null)) ? false : true;
    }
}

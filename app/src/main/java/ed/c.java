package ed;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract class c extends cd.p0 implements dd.g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final dd.b f9808d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final dd.h f9809e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f9810f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final dd.f f9811g;

    public /* synthetic */ c(dd.b bVar, dd.h hVar, String str, m9.k kVar) {
        this(bVar, hVar, str);
    }

    private final Void y0(dd.c0 c0Var, String str, String str2) {
        StringBuilder sb2;
        String str3;
        if (lc.p.O(str, "i", false, 2, null)) {
            sb2 = new StringBuilder();
            str3 = "an ";
        } else {
            sb2 = new StringBuilder();
            str3 = "a ";
        }
        sb2.append(str3);
        sb2.append(str);
        throw z.e(-1, "Failed to parse literal '" + c0Var + "' as " + sb2.toString() + " value at element: " + x0(str2), k0().toString());
    }

    @Override // bd.d
    public void a(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
    }

    @Override // bd.d
    public fd.b b() {
        return d().d();
    }

    @Override // bd.h
    public bd.d c(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        dd.h hVarK0 = k0();
        ad.l lVarK = fVar.k();
        if (m9.t.a(lVarK, ad.m.b.f1026a) || (lVarK instanceof ad.c)) {
            dd.b bVarD = d();
            String strN = fVar.n();
            if (hVarK0 instanceof dd.c) {
                return new h0(bVarD, (dd.c) hVarK0);
            }
            throw z.e(-1, "Expected " + m9.p0.b(dd.c.class).c() + ", but had " + m9.p0.b(hVarK0.getClass()).c() + " as the serialized body of " + strN + " at element: " + g0(), hVarK0.toString());
        }
        if (!m9.t.a(lVarK, ad.m.c.f1027a)) {
            dd.b bVarD2 = d();
            String strN2 = fVar.n();
            if (hVarK0 instanceof dd.a0) {
                return new g0(bVarD2, (dd.a0) hVarK0, this.f9810f, null, 8, null);
            }
            throw z.e(-1, "Expected " + m9.p0.b(dd.a0.class).c() + ", but had " + m9.p0.b(hVarK0.getClass()).c() + " as the serialized body of " + strN2 + " at element: " + g0(), hVarK0.toString());
        }
        dd.b bVarD3 = d();
        ad.f fVarA = u0.a(fVar.t(0), bVarD3.d());
        ad.l lVarK2 = fVarA.k();
        if ((lVarK2 instanceof ad.d) || m9.t.a(lVarK2, ad.l.b.f1024a)) {
            dd.b bVarD4 = d();
            String strN3 = fVar.n();
            if (hVarK0 instanceof dd.a0) {
                return new i0(bVarD4, (dd.a0) hVarK0);
            }
            throw z.e(-1, "Expected " + m9.p0.b(dd.a0.class).c() + ", but had " + m9.p0.b(hVarK0.getClass()).c() + " as the serialized body of " + strN3 + " at element: " + g0(), hVarK0.toString());
        }
        if (!bVarD3.c().c()) {
            throw z.c(fVarA);
        }
        dd.b bVarD5 = d();
        String strN4 = fVar.n();
        if (hVarK0 instanceof dd.c) {
            return new h0(bVarD5, (dd.c) hVarK0);
        }
        throw z.e(-1, "Expected " + m9.p0.b(dd.c.class).c() + ", but had " + m9.p0.b(hVarK0.getClass()).c() + " as the serialized body of " + strN4 + " at element: " + g0(), hVarK0.toString());
    }

    @Override // cd.p0
    protected String c0(String str, String str2) {
        m9.t.e(str, "parentName");
        m9.t.e(str2, "childName");
        return str2;
    }

    @Override // dd.g
    public dd.b d() {
        return this.f9808d;
    }

    @Override // dd.g
    public dd.h h() {
        return k0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract dd.h j0(String str);

    protected final dd.h k0() {
        dd.h hVarJ0;
        String str = (String) W();
        return (str == null || (hVarJ0 = j0(str)) == null) ? w0() : hVarJ0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    protected boolean l0(String str) {
        m9.t.e(str, "tag");
        dd.h hVarJ0 = j0(str);
        if (hVarJ0 instanceof dd.c0) {
            dd.c0 c0Var = (dd.c0) hVarJ0;
            try {
                Boolean boolC = dd.i.c(c0Var);
                if (boolC != null) {
                    return boolC.booleanValue();
                }
                y0(c0Var, "boolean", str);
                throw new y8.k();
            } catch (IllegalArgumentException unused) {
                y0(c0Var, "boolean", str);
                throw new y8.k();
            }
        }
        throw z.e(-1, "Expected " + m9.p0.b(dd.c0.class).c() + ", but had " + m9.p0.b(hVarJ0.getClass()).c() + " as the serialized body of boolean at element: " + x0(str), hVarJ0.toString());
    }

    @Override // cd.u1
    public /* bridge */ /* synthetic */ boolean M(Object obj) {
        return l0((String) obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    protected byte m0(String str) {
        m9.t.e(str, "tag");
        dd.h hVarJ0 = j0(str);
        if (hVarJ0 instanceof dd.c0) {
            dd.c0 c0Var = (dd.c0) hVarJ0;
            try {
                long jI = dd.i.i(c0Var);
                Byte bValueOf = (-128 > jI || jI > 127) ? null : Byte.valueOf((byte) jI);
                if (bValueOf != null) {
                    return bValueOf.byteValue();
                }
                y0(c0Var, "byte", str);
                throw new y8.k();
            } catch (IllegalArgumentException unused) {
                y0(c0Var, "byte", str);
                throw new y8.k();
            }
        }
        throw z.e(-1, "Expected " + m9.p0.b(dd.c0.class).c() + ", but had " + m9.p0.b(hVarJ0.getClass()).c() + " as the serialized body of byte at element: " + x0(str), hVarJ0.toString());
    }

    @Override // cd.u1
    public /* bridge */ /* synthetic */ byte N(Object obj) {
        return m0((String) obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    protected char n0(String str) {
        m9.t.e(str, "tag");
        dd.h hVarJ0 = j0(str);
        if (hVarJ0 instanceof dd.c0) {
            dd.c0 c0Var = (dd.c0) hVarJ0;
            try {
                return lc.p.P0(c0Var.e());
            } catch (IllegalArgumentException unused) {
                y0(c0Var, "char", str);
                throw new y8.k();
            }
        }
        throw z.e(-1, "Expected " + m9.p0.b(dd.c0.class).c() + ", but had " + m9.p0.b(hVarJ0.getClass()).c() + " as the serialized body of char at element: " + x0(str), hVarJ0.toString());
    }

    @Override // cd.u1
    public /* bridge */ /* synthetic */ char O(Object obj) {
        return n0((String) obj);
    }

    @Override // cd.u1, bd.h
    public bd.h o(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        return W() != null ? super.o(fVar) : new d0(d(), w0(), this.f9810f).o(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    protected double o0(String str) {
        m9.t.e(str, "tag");
        dd.h hVarJ0 = j0(str);
        if (hVarJ0 instanceof dd.c0) {
            dd.c0 c0Var = (dd.c0) hVarJ0;
            try {
                double dE = dd.i.e(c0Var);
                if (d().c().b() || Math.abs(dE) <= Double.MAX_VALUE) {
                    return dE;
                }
                throw z.a(Double.valueOf(dE), str, k0().toString());
            } catch (IllegalArgumentException unused) {
                y0(c0Var, "double", str);
                throw new y8.k();
            }
        }
        throw z.e(-1, "Expected " + m9.p0.b(dd.c0.class).c() + ", but had " + m9.p0.b(hVarJ0.getClass()).c() + " as the serialized body of double at element: " + x0(str), hVarJ0.toString());
    }

    @Override // cd.u1
    public /* bridge */ /* synthetic */ double P(Object obj) {
        return o0((String) obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    protected float p0(String str) {
        m9.t.e(str, "tag");
        dd.h hVarJ0 = j0(str);
        if (hVarJ0 instanceof dd.c0) {
            dd.c0 c0Var = (dd.c0) hVarJ0;
            try {
                float f10 = dd.i.f(c0Var);
                if (d().c().b() || Math.abs(f10) <= Float.MAX_VALUE) {
                    return f10;
                }
                throw z.a(Float.valueOf(f10), str, k0().toString());
            } catch (IllegalArgumentException unused) {
                y0(c0Var, "float", str);
                throw new y8.k();
            }
        }
        throw z.e(-1, "Expected " + m9.p0.b(dd.c0.class).c() + ", but had " + m9.p0.b(hVarJ0.getClass()).c() + " as the serialized body of float at element: " + x0(str), hVarJ0.toString());
    }

    @Override // cd.u1
    public /* bridge */ /* synthetic */ float Q(Object obj) {
        return p0((String) obj);
    }

    @Override // cd.u1, bd.h
    public Object q(yc.a aVar) {
        dd.c0 c0VarG;
        m9.t.e(aVar, "deserializer");
        if (!(aVar instanceof cd.b) || d().c().p()) {
            return aVar.e(this);
        }
        cd.b bVar = (cd.b) aVar;
        String strC = k0.c(bVar.a(), d());
        dd.h hVarH = h();
        String strN = bVar.a().n();
        if (hVarH instanceof dd.a0) {
            dd.a0 a0Var = (dd.a0) hVarH;
            dd.h hVar = (dd.h) a0Var.get(strC);
            try {
                yc.a aVarA = yc.d.a((cd.b) aVar, this, (hVar == null || (c0VarG = dd.i.g(hVar)) == null) ? null : dd.i.d(c0VarG));
                m9.t.c(aVarA, "null cannot be cast to non-null type kotlinx.serialization.DeserializationStrategy<T of kotlinx.serialization.json.internal.PolymorphicKt.decodeSerializableValuePolymorphic>");
                return s0.a(d(), strC, a0Var, aVarA);
            } catch (yc.i e10) {
                String message = e10.getMessage();
                m9.t.b(message);
                throw z.e(-1, message, a0Var.toString());
            }
        }
        throw z.e(-1, "Expected " + m9.p0.b(dd.a0.class).c() + ", but had " + m9.p0.b(hVarH.getClass()).c() + " as the serialized body of " + strN + " at element: " + g0(), hVarH.toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: q0, reason: merged with bridge method [inline-methods] */
    protected bd.h q0(String str, ad.f fVar) {
        m9.t.e(str, "tag");
        m9.t.e(fVar, "inlineDescriptor");
        if (!n0.b(fVar)) {
            return super.R(str, fVar);
        }
        dd.b bVarD = d();
        dd.h hVarJ0 = j0(str);
        String strN = fVar.n();
        if (hVarJ0 instanceof dd.c0) {
            return new u(p0.a(bVarD, ((dd.c0) hVarJ0).e()), d());
        }
        throw z.e(-1, "Expected " + m9.p0.b(dd.c0.class).c() + ", but had " + m9.p0.b(hVarJ0.getClass()).c() + " as the serialized body of " + strN + " at element: " + x0(str), hVarJ0.toString());
    }

    @Override // cd.u1
    public /* bridge */ /* synthetic */ bd.h R(Object obj, ad.f fVar) {
        return q0((String) obj, fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    protected int r0(String str) {
        m9.t.e(str, "tag");
        dd.h hVarJ0 = j0(str);
        if (hVarJ0 instanceof dd.c0) {
            dd.c0 c0Var = (dd.c0) hVarJ0;
            try {
                long jI = dd.i.i(c0Var);
                Integer numValueOf = (-2147483648L > jI || jI > 2147483647L) ? null : Integer.valueOf((int) jI);
                if (numValueOf != null) {
                    return numValueOf.intValue();
                }
                y0(c0Var, "int", str);
                throw new y8.k();
            } catch (IllegalArgumentException unused) {
                y0(c0Var, "int", str);
                throw new y8.k();
            }
        }
        throw z.e(-1, "Expected " + m9.p0.b(dd.c0.class).c() + ", but had " + m9.p0.b(hVarJ0.getClass()).c() + " as the serialized body of int at element: " + x0(str), hVarJ0.toString());
    }

    @Override // cd.u1
    public /* bridge */ /* synthetic */ int S(Object obj) {
        return r0((String) obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    protected long s0(String str) {
        m9.t.e(str, "tag");
        dd.h hVarJ0 = j0(str);
        if (hVarJ0 instanceof dd.c0) {
            dd.c0 c0Var = (dd.c0) hVarJ0;
            try {
                return dd.i.i(c0Var);
            } catch (IllegalArgumentException unused) {
                y0(c0Var, "long", str);
                throw new y8.k();
            }
        }
        throw z.e(-1, "Expected " + m9.p0.b(dd.c0.class).c() + ", but had " + m9.p0.b(hVarJ0.getClass()).c() + " as the serialized body of long at element: " + x0(str), hVarJ0.toString());
    }

    @Override // cd.u1
    public /* bridge */ /* synthetic */ long T(Object obj) {
        return s0((String) obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    protected short t0(String str) {
        m9.t.e(str, "tag");
        dd.h hVarJ0 = j0(str);
        if (hVarJ0 instanceof dd.c0) {
            dd.c0 c0Var = (dd.c0) hVarJ0;
            try {
                long jI = dd.i.i(c0Var);
                Short shValueOf = (-32768 > jI || jI > 32767) ? null : Short.valueOf((short) jI);
                if (shValueOf != null) {
                    return shValueOf.shortValue();
                }
                y0(c0Var, "short", str);
                throw new y8.k();
            } catch (IllegalArgumentException unused) {
                y0(c0Var, "short", str);
                throw new y8.k();
            }
        }
        throw z.e(-1, "Expected " + m9.p0.b(dd.c0.class).c() + ", but had " + m9.p0.b(hVarJ0.getClass()).c() + " as the serialized body of short at element: " + x0(str), hVarJ0.toString());
    }

    @Override // cd.u1
    public /* bridge */ /* synthetic */ short U(Object obj) {
        return t0((String) obj);
    }

    @Override // bd.h
    public boolean u() {
        return !(k0() instanceof dd.x);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    protected String u0(String str) {
        m9.t.e(str, "tag");
        dd.h hVarJ0 = j0(str);
        if (!(hVarJ0 instanceof dd.c0)) {
            throw z.e(-1, "Expected " + m9.p0.b(dd.c0.class).c() + ", but had " + m9.p0.b(hVarJ0.getClass()).c() + " as the serialized body of string at element: " + x0(str), hVarJ0.toString());
        }
        dd.c0 c0Var = (dd.c0) hVarJ0;
        if (!(c0Var instanceof dd.t)) {
            throw z.e(-1, "Expected string value for a non-null key '" + str + "', got null literal instead at element: " + x0(str), k0().toString());
        }
        dd.t tVar = (dd.t) c0Var;
        if (tVar.j() || d().c().q()) {
            return tVar.e();
        }
        throw z.e(-1, "String literal for key '" + str + "' should be quoted at element: " + x0(str) + ".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.", k0().toString());
    }

    @Override // cd.u1
    public /* bridge */ /* synthetic */ String V(Object obj) {
        return u0((String) obj);
    }

    protected final String v0() {
        return this.f9810f;
    }

    public abstract dd.h w0();

    public final String x0(String str) {
        m9.t.e(str, "currentTag");
        return g0() + '.' + str;
    }

    public /* synthetic */ c(dd.b bVar, dd.h hVar, String str, int i10, m9.k kVar) {
        this(bVar, hVar, (i10 & 4) != 0 ? null : str, null);
    }

    private c(dd.b bVar, dd.h hVar, String str) {
        this.f9808d = bVar;
        this.f9809e = hVar;
        this.f9810f = str;
        this.f9811g = d().c();
    }
}

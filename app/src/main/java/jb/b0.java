package jb;

import ca.s1;
import java.lang.reflect.Field;
import java.util.Set;
import m9.p0;
import yb.r0;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 implements y {
    static final /* synthetic */ t9.k[] Z = {p0.e(new m9.a0(b0.class, "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;", 0)), p0.e(new m9.a0(b0.class, "withDefinedIn", "getWithDefinedIn()Z", 0)), p0.e(new m9.a0(b0.class, "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z", 0)), p0.e(new m9.a0(b0.class, "modifiers", "getModifiers()Ljava/util/Set;", 0)), p0.e(new m9.a0(b0.class, "startFromName", "getStartFromName()Z", 0)), p0.e(new m9.a0(b0.class, "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z", 0)), p0.e(new m9.a0(b0.class, "debugMode", "getDebugMode()Z", 0)), p0.e(new m9.a0(b0.class, "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z", 0)), p0.e(new m9.a0(b0.class, "verbose", "getVerbose()Z", 0)), p0.e(new m9.a0(b0.class, "unitReturnType", "getUnitReturnType()Z", 0)), p0.e(new m9.a0(b0.class, "withoutReturnType", "getWithoutReturnType()Z", 0)), p0.e(new m9.a0(b0.class, "enhancedTypes", "getEnhancedTypes()Z", 0)), p0.e(new m9.a0(b0.class, "normalizedVisibilities", "getNormalizedVisibilities()Z", 0)), p0.e(new m9.a0(b0.class, "renderDefaultVisibility", "getRenderDefaultVisibility()Z", 0)), p0.e(new m9.a0(b0.class, "renderDefaultModality", "getRenderDefaultModality()Z", 0)), p0.e(new m9.a0(b0.class, "renderConstructorDelegation", "getRenderConstructorDelegation()Z", 0)), p0.e(new m9.a0(b0.class, "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z", 0)), p0.e(new m9.a0(b0.class, "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z", 0)), p0.e(new m9.a0(b0.class, "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z", 0)), p0.e(new m9.a0(b0.class, "includePropertyConstant", "getIncludePropertyConstant()Z", 0)), p0.e(new m9.a0(b0.class, "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;", 0)), p0.e(new m9.a0(b0.class, "withoutTypeParameters", "getWithoutTypeParameters()Z", 0)), p0.e(new m9.a0(b0.class, "withoutSuperTypes", "getWithoutSuperTypes()Z", 0)), p0.e(new m9.a0(b0.class, "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;", 0)), p0.e(new m9.a0(b0.class, "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;", 0)), p0.e(new m9.a0(b0.class, "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z", 0)), p0.e(new m9.a0(b0.class, "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;", 0)), p0.e(new m9.a0(b0.class, "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;", 0)), p0.e(new m9.a0(b0.class, "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;", 0)), p0.e(new m9.a0(b0.class, "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;", 0)), p0.e(new m9.a0(b0.class, "receiverAfterName", "getReceiverAfterName()Z", 0)), p0.e(new m9.a0(b0.class, "renderCompanionObjectName", "getRenderCompanionObjectName()Z", 0)), p0.e(new m9.a0(b0.class, "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;", 0)), p0.e(new m9.a0(b0.class, "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z", 0)), p0.e(new m9.a0(b0.class, "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z", 0)), p0.e(new m9.a0(b0.class, "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;", 0)), p0.e(new m9.a0(b0.class, "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;", 0)), p0.e(new m9.a0(b0.class, "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;", 0)), p0.e(new m9.a0(b0.class, "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;", 0)), p0.e(new m9.a0(b0.class, "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z", 0)), p0.e(new m9.a0(b0.class, "renderConstructorKeyword", "getRenderConstructorKeyword()Z", 0)), p0.e(new m9.a0(b0.class, "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z", 0)), p0.e(new m9.a0(b0.class, "renderTypeExpansions", "getRenderTypeExpansions()Z", 0)), p0.e(new m9.a0(b0.class, "renderAbbreviatedTypeComments", "getRenderAbbreviatedTypeComments()Z", 0)), p0.e(new m9.a0(b0.class, "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z", 0)), p0.e(new m9.a0(b0.class, "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z", 0)), p0.e(new m9.a0(b0.class, "renderFunctionContracts", "getRenderFunctionContracts()Z", 0)), p0.e(new m9.a0(b0.class, "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z", 0)), p0.e(new m9.a0(b0.class, "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z", 0)), p0.e(new m9.a0(b0.class, "informativeErrorType", "getInformativeErrorType()Z", 0))};
    private final p9.d A;
    private final p9.d B;
    private final p9.d C;
    private final p9.d D;
    private final p9.d E;
    private final p9.d F;
    private final p9.d G;
    private final p9.d H;
    private final p9.d I;
    private final p9.d J;
    private final p9.d K;
    private final p9.d L;
    private final p9.d M;
    private final p9.d N;
    private final p9.d O;
    private final p9.d P;
    private final p9.d Q;
    private final p9.d R;
    private final p9.d S;
    private final p9.d T;
    private final p9.d U;
    private final p9.d V;
    private final p9.d W;
    private final p9.d X;
    private final p9.d Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f12926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p9.d f12927b = r0(b.c.f12925a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p9.d f12928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p9.d f12929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p9.d f12930e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p9.d f12931f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p9.d f12932g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final p9.d f12933h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final p9.d f12934i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final p9.d f12935j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final p9.d f12936k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final p9.d f12937l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final p9.d f12938m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final p9.d f12939n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final p9.d f12940o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final p9.d f12941p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final p9.d f12942q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final p9.d f12943r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final p9.d f12944s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final p9.d f12945t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final p9.d f12946u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final p9.d f12947v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final p9.d f12948w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final p9.d f12949x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final p9.d f12950y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final p9.d f12951z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends p9.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b0 f12952b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, b0 b0Var) {
            super(obj);
            this.f12952b = b0Var;
        }

        @Override // p9.b
        protected boolean d(t9.k kVar, Object obj, Object obj2) {
            m9.t.e(kVar, "property");
            if (this.f12952b.p0()) {
                throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
            }
            return true;
        }
    }

    public b0() {
        Boolean bool = Boolean.TRUE;
        this.f12928c = r0(bool);
        this.f12929d = r0(bool);
        this.f12930e = r0(x.f13018r);
        Boolean bool2 = Boolean.FALSE;
        this.f12931f = r0(bool2);
        this.f12932g = r0(bool2);
        this.f12933h = r0(bool2);
        this.f12934i = r0(bool2);
        this.f12935j = r0(bool2);
        this.f12936k = r0(bool);
        this.f12937l = r0(bool2);
        this.f12938m = r0(bool2);
        this.f12939n = r0(bool2);
        this.f12940o = r0(bool);
        this.f12941p = r0(bool);
        this.f12942q = r0(bool2);
        this.f12943r = r0(bool2);
        this.f12944s = r0(bool2);
        this.f12945t = r0(bool2);
        this.f12946u = r0(bool2);
        this.f12947v = r0(null);
        this.f12948w = r0(bool2);
        this.f12949x = r0(bool2);
        this.f12950y = r0(z.f13028p);
        this.f12951z = r0(a0.f12922p);
        this.A = r0(bool);
        this.B = r0(e0.RENDER_OPEN);
        this.C = r0(n.b.a.f13000a);
        this.D = r0(h0.PLAIN);
        this.E = r0(f0.ALL);
        this.F = r0(bool2);
        this.G = r0(bool2);
        this.H = r0(g0.DEBUG);
        this.I = r0(bool2);
        this.J = r0(bool2);
        this.K = r0(x0.d());
        this.L = r0(c0.f12954a.a());
        this.M = r0(null);
        this.N = r0(jb.a.NO_ARGUMENTS);
        this.O = r0(bool2);
        this.P = r0(bool);
        this.Q = r0(bool);
        this.R = r0(bool2);
        this.S = r0(bool2);
        this.T = r0(bool);
        this.U = r0(bool);
        this.V = r0(bool2);
        this.W = r0(bool2);
        this.X = r0(bool2);
        this.Y = r0(bool);
    }

    private final p9.d r0(Object obj) {
        p9.a aVar = p9.a.f16521a;
        return new a(obj, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final r0 s0(r0 r0Var) {
        m9.t.e(r0Var, "it");
        return r0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String t(s1 s1Var) {
        m9.t.e(s1Var, "it");
        return "...";
    }

    public l9.l A() {
        return (l9.l) this.f12951z.a(this, Z[24]);
    }

    public boolean B() {
        return ((Boolean) this.J.a(this, Z[34])).booleanValue();
    }

    public Set C() {
        return (Set) this.K.a(this, Z[35]);
    }

    public boolean D() {
        return ((Boolean) this.T.a(this, Z[44])).booleanValue();
    }

    public /* bridge */ boolean E() {
        return y.a.a(this);
    }

    public /* bridge */ boolean F() {
        return y.a.b(this);
    }

    public boolean G() {
        return ((Boolean) this.f12946u.a(this, Z[19])).booleanValue();
    }

    public boolean H() {
        return ((Boolean) this.Y.a(this, Z[49])).booleanValue();
    }

    public Set I() {
        return (Set) this.f12930e.a(this, Z[3]);
    }

    public boolean J() {
        return ((Boolean) this.f12939n.a(this, Z[12])).booleanValue();
    }

    public e0 K() {
        return (e0) this.B.a(this, Z[26]);
    }

    public f0 L() {
        return (f0) this.E.a(this, Z[29]);
    }

    public boolean M() {
        return ((Boolean) this.U.a(this, Z[45])).booleanValue();
    }

    public boolean N() {
        return ((Boolean) this.W.a(this, Z[47])).booleanValue();
    }

    public g0 O() {
        return (g0) this.H.a(this, Z[32]);
    }

    public l9.l P() {
        return (l9.l) this.f12947v.a(this, Z[20]);
    }

    public boolean Q() {
        return ((Boolean) this.F.a(this, Z[30])).booleanValue();
    }

    public boolean R() {
        return ((Boolean) this.S.a(this, Z[43])).booleanValue();
    }

    public boolean S() {
        return ((Boolean) this.G.a(this, Z[31])).booleanValue();
    }

    public boolean T() {
        return ((Boolean) this.f12942q.a(this, Z[15])).booleanValue();
    }

    public boolean U() {
        return ((Boolean) this.P.a(this, Z[40])).booleanValue();
    }

    public boolean V() {
        return ((Boolean) this.I.a(this, Z[33])).booleanValue();
    }

    public boolean W() {
        return ((Boolean) this.f12941p.a(this, Z[14])).booleanValue();
    }

    public boolean X() {
        return ((Boolean) this.f12940o.a(this, Z[13])).booleanValue();
    }

    public boolean Y() {
        return ((Boolean) this.f12943r.a(this, Z[16])).booleanValue();
    }

    public boolean Z() {
        return ((Boolean) this.R.a(this, Z[42])).booleanValue();
    }

    @Override // jb.y
    public void a(h0 h0Var) {
        m9.t.e(h0Var, "<set-?>");
        this.D.b(this, Z[28], h0Var);
    }

    public boolean a0() {
        return ((Boolean) this.Q.a(this, Z[41])).booleanValue();
    }

    @Override // jb.y
    public void b(Set set) {
        m9.t.e(set, "<set-?>");
        this.L.b(this, Z[36], set);
    }

    public boolean b0() {
        return ((Boolean) this.A.a(this, Z[25])).booleanValue();
    }

    @Override // jb.y
    public void c(boolean z10) {
        this.f12931f.b(this, Z[4], Boolean.valueOf(z10));
    }

    public boolean c0() {
        return ((Boolean) this.f12932g.a(this, Z[5])).booleanValue();
    }

    @Override // jb.y
    public void d(Set set) {
        m9.t.e(set, "<set-?>");
        this.f12930e.b(this, Z[3], set);
    }

    public boolean d0() {
        return ((Boolean) this.f12931f.a(this, Z[4])).booleanValue();
    }

    @Override // jb.y
    public void e(boolean z10) {
        this.f12928c.b(this, Z[1], Boolean.valueOf(z10));
    }

    public h0 e0() {
        return (h0) this.D.a(this, Z[28]);
    }

    @Override // jb.y
    public boolean f() {
        return ((Boolean) this.f12938m.a(this, Z[11])).booleanValue();
    }

    public l9.l f0() {
        return (l9.l) this.f12950y.a(this, Z[23]);
    }

    @Override // jb.y
    public void g(b bVar) {
        m9.t.e(bVar, "<set-?>");
        this.f12927b.b(this, Z[0], bVar);
    }

    public boolean g0() {
        return ((Boolean) this.f12945t.a(this, Z[18])).booleanValue();
    }

    @Override // jb.y
    public void h(boolean z10) {
        this.f12949x.b(this, Z[22], Boolean.valueOf(z10));
    }

    public boolean h0() {
        return ((Boolean) this.f12936k.a(this, Z[9])).booleanValue();
    }

    @Override // jb.y
    public void i(boolean z10) {
        this.f12933h.b(this, Z[6], Boolean.valueOf(z10));
    }

    public n.b i0() {
        return (n.b) this.C.a(this, Z[27]);
    }

    @Override // jb.y
    public void j(boolean z10) {
        this.G.b(this, Z[31], Boolean.valueOf(z10));
    }

    public boolean j0() {
        return ((Boolean) this.f12935j.a(this, Z[8])).booleanValue();
    }

    @Override // jb.y
    public void k(boolean z10) {
        this.F.b(this, Z[30], Boolean.valueOf(z10));
    }

    public boolean k0() {
        return ((Boolean) this.f12928c.a(this, Z[1])).booleanValue();
    }

    @Override // jb.y
    public void l(f0 f0Var) {
        m9.t.e(f0Var, "<set-?>");
        this.E.b(this, Z[29], f0Var);
    }

    public boolean l0() {
        return ((Boolean) this.f12929d.a(this, Z[2])).booleanValue();
    }

    @Override // jb.y
    public Set m() {
        return (Set) this.L.a(this, Z[36]);
    }

    public boolean m0() {
        return ((Boolean) this.f12937l.a(this, Z[10])).booleanValue();
    }

    @Override // jb.y
    public boolean n() {
        return ((Boolean) this.f12933h.a(this, Z[6])).booleanValue();
    }

    public boolean n0() {
        return ((Boolean) this.f12949x.a(this, Z[22])).booleanValue();
    }

    @Override // jb.y
    public jb.a o() {
        return (jb.a) this.N.a(this, Z[38]);
    }

    public boolean o0() {
        return ((Boolean) this.f12948w.a(this, Z[21])).booleanValue();
    }

    @Override // jb.y
    public void p(boolean z10) {
        this.f12948w.b(this, Z[21], Boolean.valueOf(z10));
    }

    public final boolean p0() {
        return this.f12926a;
    }

    public final void q0() {
        this.f12926a = true;
    }

    public final b0 s() {
        b0 b0Var = new b0();
        Field[] declaredFields = b0.class.getDeclaredFields();
        m9.t.d(declaredFields, "getDeclaredFields(...)");
        for (Field field : declaredFields) {
            if ((field.getModifiers() & 8) == 0) {
                field.setAccessible(true);
                Object obj;
                try {
                    obj = field.get(this);
                } catch (IllegalAccessException failure) {
                    throw b0.<RuntimeException>nativeRethrow(failure);
                }
                p9.b bVar = obj instanceof p9.b ? (p9.b) obj : null;
                if (bVar != null) {
                    String name = field.getName();
                    m9.t.d(name, "getName(...)");
                    lc.p.O(name, "is", false, 2, null);
                    t9.c cVarB = p0.b(b0.class);
                    String name2 = field.getName();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("get");
                    String name3 = field.getName();
                    m9.t.d(name3, "getName(...)");
                    if (name3.length() > 0) {
                        char upperCase = Character.toUpperCase(name3.charAt(0));
                        String strSubstring = name3.substring(1);
                        m9.t.d(strSubstring, "substring(...)");
                        name3 = upperCase + strSubstring;
                    }
                    sb2.append(name3);
                    p9.d copiedValue = b0Var.r0(bVar.a(this, new m9.g0(cVarB, name2, sb2.toString())));
                    try {
                        field.set(b0Var, copiedValue);
                    } catch (IllegalAccessException failure) {
                        throw b0.<RuntimeException>nativeRethrow(failure);
                    }
                }
            }
        }
        return b0Var;
    }

    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException nativeRethrow(Throwable failure) throws E {
        throw (E) failure;
    }

    public boolean u() {
        return ((Boolean) this.f12944s.a(this, Z[17])).booleanValue();
    }

    public boolean v() {
        return ((Boolean) this.O.a(this, Z[39])).booleanValue();
    }

    public l9.l w() {
        return (l9.l) this.M.a(this, Z[37]);
    }

    public boolean x() {
        return ((Boolean) this.X.a(this, Z[48])).booleanValue();
    }

    public boolean y() {
        return ((Boolean) this.f12934i.a(this, Z[7])).booleanValue();
    }

    public b z() {
        return (b) this.f12927b.a(this, Z[0]);
    }
}

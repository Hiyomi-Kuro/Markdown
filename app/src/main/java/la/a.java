package la;

import java.util.ArrayList;
import java.util.Iterator;
import m9.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {
    private static final ma.a A;
    private static final ma.a B;
    private static final ma.a C;
    private static final ma.a D;
    private static final ma.a E;
    private static final ma.a F;
    private static final ma.b G;
    private static final ma.b H;
    private static final ma.b I;
    private static final ma.a J;
    private static final ma.a K;
    private static final ma.a L;
    private static final ma.a M;
    private static final ma.a N;
    private static final ma.a O;
    private static final ma.a P;
    private static final ma.b Q;
    private static final ma.b R;
    private static final ma.a S;
    private static final ma.a T;
    private static final ma.a U;
    private static final ma.a V;
    private static final ma.a W;
    private static final ma.a X;
    private static final ma.a Y;
    private static final ma.b Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f13896a = {p0.e(new m9.a0(a.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmClass;)Z", 1)), p0.e(new m9.a0(a.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmConstructor;)Z", 1)), p0.e(new m9.a0(a.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmFunction;)Z", 1)), p0.e(new m9.a0(a.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmProperty;)Z", 1)), p0.e(new m9.a0(a.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1)), p0.e(new m9.a0(a.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmValueParameter;)Z", 1)), p0.e(new m9.a0(a.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmTypeAlias;)Z", 1)), p0.e(new m9.a0(a.class, "modality", "getModality(Lkotlin/metadata/KmClass;)Lkotlin/metadata/Modality;", 1)), p0.e(new m9.a0(a.class, "visibility", "getVisibility(Lkotlin/metadata/KmClass;)Lkotlin/metadata/Visibility;", 1)), p0.e(new m9.a0(a.class, "kind", "getKind(Lkotlin/metadata/KmClass;)Lkotlin/metadata/ClassKind;", 1)), p0.e(new m9.a0(a.class, "isInner", "isInner(Lkotlin/metadata/KmClass;)Z", 1)), p0.e(new m9.a0(a.class, "isData", "isData(Lkotlin/metadata/KmClass;)Z", 1)), p0.e(new m9.a0(a.class, "isExternal", "isExternal(Lkotlin/metadata/KmClass;)Z", 1)), p0.e(new m9.a0(a.class, "isExpect", "isExpect(Lkotlin/metadata/KmClass;)Z", 1)), p0.e(new m9.a0(a.class, "isValue", "isValue(Lkotlin/metadata/KmClass;)Z", 1)), p0.e(new m9.a0(a.class, "isFunInterface", "isFunInterface(Lkotlin/metadata/KmClass;)Z", 1)), p0.e(new m9.a0(a.class, "hasEnumEntries", "getHasEnumEntries(Lkotlin/metadata/KmClass;)Z", 1)), p0.e(new m9.a0(a.class, "visibility", "getVisibility(Lkotlin/metadata/KmConstructor;)Lkotlin/metadata/Visibility;", 1)), p0.e(new m9.a0(a.class, "isSecondary", "isSecondary(Lkotlin/metadata/KmConstructor;)Z", 1)), p0.e(new m9.a0(a.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmConstructor;)Z", 1)), p0.e(new m9.a0(a.class, "kind", "getKind(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/MemberKind;", 1)), p0.e(new m9.a0(a.class, "visibility", "getVisibility(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/Visibility;", 1)), p0.e(new m9.a0(a.class, "modality", "getModality(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/Modality;", 1)), p0.e(new m9.a0(a.class, "isOperator", "isOperator(Lkotlin/metadata/KmFunction;)Z", 1)), p0.e(new m9.a0(a.class, "isInfix", "isInfix(Lkotlin/metadata/KmFunction;)Z", 1)), p0.e(new m9.a0(a.class, "isInline", "isInline(Lkotlin/metadata/KmFunction;)Z", 1)), p0.e(new m9.a0(a.class, "isTailrec", "isTailrec(Lkotlin/metadata/KmFunction;)Z", 1)), p0.e(new m9.a0(a.class, "isExternal", "isExternal(Lkotlin/metadata/KmFunction;)Z", 1)), p0.e(new m9.a0(a.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmFunction;)Z", 1)), p0.e(new m9.a0(a.class, "isExpect", "isExpect(Lkotlin/metadata/KmFunction;)Z", 1)), p0.e(new m9.a0(a.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmFunction;)Z", 1)), p0.e(new m9.a0(a.class, "visibility", "getVisibility(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/Visibility;", 1)), p0.e(new m9.a0(a.class, "modality", "getModality(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/Modality;", 1)), p0.e(new m9.a0(a.class, "kind", "getKind(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/MemberKind;", 1)), p0.e(new m9.a0(a.class, "isVar", "isVar(Lkotlin/metadata/KmProperty;)Z", 1)), p0.e(new m9.a0(a.class, "isConst", "isConst(Lkotlin/metadata/KmProperty;)Z", 1)), p0.e(new m9.a0(a.class, "isLateinit", "isLateinit(Lkotlin/metadata/KmProperty;)Z", 1)), p0.e(new m9.a0(a.class, "hasConstant", "getHasConstant(Lkotlin/metadata/KmProperty;)Z", 1)), p0.e(new m9.a0(a.class, "isExternal", "isExternal(Lkotlin/metadata/KmProperty;)Z", 1)), p0.e(new m9.a0(a.class, "isDelegated", "isDelegated(Lkotlin/metadata/KmProperty;)Z", 1)), p0.e(new m9.a0(a.class, "isExpect", "isExpect(Lkotlin/metadata/KmProperty;)Z", 1)), p0.e(new m9.a0(a.class, "visibility", "getVisibility(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/metadata/Visibility;", 1)), p0.e(new m9.a0(a.class, "modality", "getModality(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/metadata/Modality;", 1)), p0.e(new m9.a0(a.class, "isNotDefault", "isNotDefault(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1)), p0.e(new m9.a0(a.class, "isExternal", "isExternal(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1)), p0.e(new m9.a0(a.class, "isInline", "isInline(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1)), p0.e(new m9.a0(a.class, "isNullable", "isNullable(Lkotlin/metadata/KmType;)Z", 1)), p0.e(new m9.a0(a.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmType;)Z", 1)), p0.e(new m9.a0(a.class, "isDefinitelyNonNull", "isDefinitelyNonNull(Lkotlin/metadata/KmType;)Z", 1)), p0.e(new m9.a0(a.class, "isReified", "isReified(Lkotlin/metadata/KmTypeParameter;)Z", 1)), p0.e(new m9.a0(a.class, "visibility", "getVisibility(Lkotlin/metadata/KmTypeAlias;)Lkotlin/metadata/Visibility;", 1)), p0.e(new m9.a0(a.class, "declaresDefaultValue", "getDeclaresDefaultValue(Lkotlin/metadata/KmValueParameter;)Z", 1)), p0.e(new m9.a0(a.class, "isCrossinline", "isCrossinline(Lkotlin/metadata/KmValueParameter;)Z", 1)), p0.e(new m9.a0(a.class, "isNoinline", "isNoinline(Lkotlin/metadata/KmValueParameter;)Z", 1)), p0.e(new m9.a0(a.class, "isNegated", "isNegated(Lkotlin/metadata/KmEffectExpression;)Z", 1)), p0.e(new m9.a0(a.class, "isNullCheckPredicate", "isNullCheckPredicate(Lkotlin/metadata/KmEffectExpression;)Z", 1))};

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static final ma.a f13897a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ma.a f13898b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private static final ma.a f13899b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ma.a f13900c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private static final ma.a f13901c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ma.a f13902d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private static final ma.a f13903d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final ma.a f13904e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final ma.a f13905e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ma.a f13906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final ma.a f13907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final ma.a f13908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final ma.b f13909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ma.b f13910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final ma.b f13911k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final ma.a f13912l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final ma.a f13913m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ma.a f13914n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final ma.a f13915o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final ma.a f13916p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final ma.a f13917q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final ma.a f13918r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final ma.b f13919s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final ma.a f13920t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final ma.a f13921u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final ma.b f13922v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final ma.b f13923w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final ma.b f13924x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final ma.a f13925y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final ma.a f13926z;

    static {
        db.b.C0155b c0155b = db.b.f9414c;
        m9.t.d(c0155b, "HAS_ANNOTATIONS");
        f13898b = ma.c.a(new ma.d(c0155b));
        m9.t.d(c0155b, "HAS_ANNOTATIONS");
        f13900c = ma.c.b(new ma.d(c0155b));
        m9.t.d(c0155b, "HAS_ANNOTATIONS");
        f13902d = ma.c.c(new ma.d(c0155b));
        m9.t.d(c0155b, "HAS_ANNOTATIONS");
        f13904e = ma.c.g(new ma.d(c0155b));
        m9.t.d(c0155b, "HAS_ANNOTATIONS");
        f13906f = ma.c.f(new ma.d(c0155b));
        m9.t.d(c0155b, "HAS_ANNOTATIONS");
        f13907g = ma.c.j(new ma.d(c0155b));
        m9.t.d(c0155b, "HAS_ANNOTATIONS");
        f13908h = ma.c.h(new ma.d(c0155b));
        f13909i = ma.c.e(new m9.a0(la.g.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.i
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((la.g) obj).i());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((la.g) obj).s(((Number) obj2).intValue());
            }
        });
        f13910j = ma.c.k(new m9.a0(la.g.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.o
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((la.g) obj).i());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((la.g) obj).s(((Number) obj2).intValue());
            }
        });
        m9.a0 eVar = new m9.a0(la.g.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.e
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((la.g) obj).i());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((la.g) obj).s(((Number) obj2).intValue());
            }
        };
        db.b.d dVar = db.b.f9417f;
        m9.t.d(dVar, "CLASS_KIND");
        f9.a aVarF = la.b.f();
        f9.a aVarF2 = la.b.f();
        ArrayList arrayList = new ArrayList(z8.u.w(aVarF2, 10));
        Iterator<la.b> it = aVarF2.iterator();
        while (it.hasNext()) {
            arrayList.add(((la.b) it.next()).g());
        }
        f13911k = new ma.b(eVar, dVar, aVarF, arrayList);
        db.b.C0155b c0155b2 = db.b.f9418g;
        m9.t.d(c0155b2, "IS_INNER");
        f13912l = ma.c.a(new ma.d(c0155b2));
        db.b.C0155b c0155b3 = db.b.f9419h;
        m9.t.d(c0155b3, "IS_DATA");
        f13913m = ma.c.a(new ma.d(c0155b3));
        db.b.C0155b c0155b4 = db.b.f9420i;
        m9.t.d(c0155b4, "IS_EXTERNAL_CLASS");
        f13914n = ma.c.a(new ma.d(c0155b4));
        db.b.C0155b c0155b5 = db.b.f9421j;
        m9.t.d(c0155b5, "IS_EXPECT_CLASS");
        f13915o = ma.c.a(new ma.d(c0155b5));
        db.b.C0155b c0155b6 = db.b.f9422k;
        m9.t.d(c0155b6, "IS_VALUE_CLASS");
        f13916p = ma.c.a(new ma.d(c0155b6));
        db.b.C0155b c0155b7 = db.b.f9423l;
        m9.t.d(c0155b7, "IS_FUN_INTERFACE");
        f13917q = ma.c.a(new ma.d(c0155b7));
        db.b.C0155b c0155b8 = db.b.f9424m;
        m9.t.d(c0155b8, "HAS_ENUM_ENTRIES");
        f13918r = ma.c.a(new ma.d(c0155b8));
        f13919s = ma.c.k(new m9.a0(la.j.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.p
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((la.j) obj).c());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((la.j) obj).f(((Number) obj2).intValue());
            }
        });
        db.b.C0155b c0155b9 = db.b.f9425n;
        m9.t.d(c0155b9, "IS_SECONDARY");
        f13920t = ma.c.b(new ma.d(c0155b9));
        db.b.C0155b c0155b10 = db.b.f9426o;
        m9.t.d(c0155b10, "IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES");
        f13921u = ma.c.b(new ma.d(c0155b10));
        f13922v = ma.c.d(new m9.a0(la.s.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.f
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((s) obj).e());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((s) obj).j(((Number) obj2).intValue());
            }
        });
        f13923w = ma.c.k(new m9.a0(la.s.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.k
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((s) obj).e());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((s) obj).j(((Number) obj2).intValue());
            }
        });
        f13924x = ma.c.e(new m9.a0(la.s.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.j
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((s) obj).e());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((s) obj).j(((Number) obj2).intValue());
            }
        });
        db.b.C0155b c0155b11 = db.b.f9429r;
        m9.t.d(c0155b11, "IS_OPERATOR");
        f13925y = ma.c.c(new ma.d(c0155b11));
        db.b.C0155b c0155b12 = db.b.f9430s;
        m9.t.d(c0155b12, "IS_INFIX");
        f13926z = ma.c.c(new ma.d(c0155b12));
        db.b.C0155b c0155b13 = db.b.f9431t;
        m9.t.d(c0155b13, "IS_INLINE");
        A = ma.c.c(new ma.d(c0155b13));
        db.b.C0155b c0155b14 = db.b.f9432u;
        m9.t.d(c0155b14, "IS_TAILREC");
        B = ma.c.c(new ma.d(c0155b14));
        db.b.C0155b c0155b15 = db.b.f9433v;
        m9.t.d(c0155b15, "IS_EXTERNAL_FUNCTION");
        C = ma.c.c(new ma.d(c0155b15));
        db.b.C0155b c0155b16 = db.b.f9434w;
        m9.t.d(c0155b16, "IS_SUSPEND");
        D = ma.c.c(new ma.d(c0155b16));
        db.b.C0155b c0155b17 = db.b.f9435x;
        m9.t.d(c0155b17, "IS_EXPECT_FUNCTION");
        E = ma.c.c(new ma.d(c0155b17));
        db.b.C0155b c0155b18 = db.b.f9436y;
        m9.t.d(c0155b18, "IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES");
        F = ma.c.c(new ma.d(c0155b18));
        G = ma.c.k(new m9.a0(la.t.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.l
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((t) obj).g());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((t) obj).m(((Number) obj2).intValue());
            }
        });
        H = ma.c.e(new m9.a0(la.t.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.g
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((t) obj).g());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((t) obj).m(((Number) obj2).intValue());
            }
        });
        I = ma.c.d(new m9.a0(la.t.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.d
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((t) obj).g());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((t) obj).m(((Number) obj2).intValue());
            }
        });
        db.b.C0155b c0155b19 = db.b.A;
        m9.t.d(c0155b19, "IS_VAR");
        J = ma.c.g(new ma.d(c0155b19));
        db.b.C0155b c0155b20 = db.b.D;
        m9.t.d(c0155b20, "IS_CONST");
        K = ma.c.g(new ma.d(c0155b20));
        db.b.C0155b c0155b21 = db.b.E;
        m9.t.d(c0155b21, "IS_LATEINIT");
        L = ma.c.g(new ma.d(c0155b21));
        db.b.C0155b c0155b22 = db.b.F;
        m9.t.d(c0155b22, "HAS_CONSTANT");
        M = ma.c.g(new ma.d(c0155b22));
        db.b.C0155b c0155b23 = db.b.G;
        m9.t.d(c0155b23, "IS_EXTERNAL_PROPERTY");
        N = ma.c.g(new ma.d(c0155b23));
        db.b.C0155b c0155b24 = db.b.H;
        m9.t.d(c0155b24, "IS_DELEGATED");
        O = ma.c.g(new ma.d(c0155b24));
        db.b.C0155b c0155b25 = db.b.I;
        m9.t.d(c0155b25, "IS_EXPECT_PROPERTY");
        P = ma.c.g(new ma.d(c0155b25));
        Q = ma.c.k(new m9.a0(la.u.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.m
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((u) obj).b());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((u) obj).c(((Number) obj2).intValue());
            }
        });
        R = ma.c.e(new m9.a0(la.u.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.h
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((u) obj).b());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((u) obj).c(((Number) obj2).intValue());
            }
        });
        db.b.C0155b c0155b26 = db.b.N;
        m9.t.d(c0155b26, "IS_NOT_DEFAULT");
        S = ma.c.f(new ma.d(c0155b26));
        db.b.C0155b c0155b27 = db.b.O;
        m9.t.d(c0155b27, "IS_EXTERNAL_ACCESSOR");
        T = ma.c.f(new ma.d(c0155b27));
        db.b.C0155b c0155b28 = db.b.P;
        m9.t.d(c0155b28, "IS_INLINE_ACCESSOR");
        U = ma.c.f(new ma.d(c0155b28));
        V = ma.c.i(new ma.d(0, 1, 1));
        db.b.C0155b c0155b29 = db.b.f9412a;
        W = ma.c.i(new ma.d(c0155b29.f9439a + 1, c0155b29.f9440b, 1));
        db.b.C0155b c0155b30 = db.b.f9413b;
        X = ma.c.i(new ma.d(c0155b30.f9439a + 1, c0155b30.f9440b, 1));
        Y = new ma.a(new m9.a0(la.x.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.c
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((x) obj).b());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((x) obj).d(((Number) obj2).intValue());
            }
        }, new ma.d(0, 1, 1));
        Z = ma.c.k(new m9.a0(la.w.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.n
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((w) obj).b());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((w) obj).f(((Number) obj2).intValue());
            }
        });
        db.b.C0155b c0155b31 = db.b.K;
        m9.t.d(c0155b31, "DECLARES_DEFAULT_VALUE");
        f13897a0 = ma.c.j(new ma.d(c0155b31));
        db.b.C0155b c0155b32 = db.b.L;
        m9.t.d(c0155b32, "IS_CROSSINLINE");
        f13899b0 = ma.c.j(new ma.d(c0155b32));
        db.b.C0155b c0155b33 = db.b.M;
        m9.t.d(c0155b33, "IS_NOINLINE");
        f13901c0 = ma.c.j(new ma.d(c0155b33));
        m9.a0 c0260a = new m9.a0(la.n.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.a
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((la.n) obj).b());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((la.n) obj).e(((Number) obj2).intValue());
            }
        };
        db.b.C0155b c0155b34 = db.b.Q;
        m9.t.d(c0155b34, "IS_NEGATED");
        f13903d0 = new ma.a(c0260a, new ma.d(c0155b34));
        m9.a0 bVar = new m9.a0(la.n.class, "flags", "getFlags$kotlin_metadata()I", 0) { // from class: la.a.b
            @Override // m9.a0, t9.m
            public Object get(Object obj) {
                return Integer.valueOf(((la.n) obj).b());
            }

            @Override // m9.a0, t9.i
            public void t(Object obj, Object obj2) {
                ((la.n) obj).e(((Number) obj2).intValue());
            }
        };
        db.b.C0155b c0155b35 = db.b.R;
        m9.t.d(c0155b35, "IS_NULL_CHECK_PREDICATE");
        f13905e0 = new ma.a(bVar, new ma.d(c0155b35));
    }

    public static final la.b a(la.g gVar) {
        m9.t.e(gVar, "<this>");
        return (la.b) f13911k.a(gVar, f13896a[9]);
    }

    public static final boolean b(la.g gVar) {
        m9.t.e(gVar, "<this>");
        return f13916p.a(gVar, f13896a[14]);
    }
}

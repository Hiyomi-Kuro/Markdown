package yb;



import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class f2 implements cc.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f2 f23896b = h(d2.f23883b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d2 f23897a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements l9.l {
        a() {
        }

        private static /* synthetic */ void a(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "name", "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor$1", "invoke"));
        }

        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Boolean m(gb.c cVar) {
            if (cVar == null) {
                a(0);
            }
            return Boolean.valueOf(!cVar.equals(z9.o.a.Q));
        }

        @Override
        public Object m(Object codexArg1) {
            return m((gb.c) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f23898a;

        static {
            int[] iArr = new int[d.values().length];
            f23898a = iArr;
            try {
                iArr[d.OUT_IN_IN_POSITION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f23898a[d.IN_IN_OUT_POSITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f23898a[d.NO_CONFLICT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class c extends Exception {
        public c(String str) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private enum d {
        NO_CONFLICT,
        IN_IN_OUT_POSITION,
        OUT_IN_IN_POSITION
    }

    protected f2(d2 d2Var) {
        if (d2Var == null) {
            a(7);
        }
        this.f23897a = d2Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0021 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:24:0x003b A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:56:0x00b8  */
    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 29:
                                case 30 /* 30 */:
                                case 31:
                                case 32:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                case 12:
                case 13:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            i11 = 3;
                                            break;
                                    }
                                case 29:
                                case 30 /* 30 */:
                                case 31:
                                case 32:
                                    i11 = 2;
                                    break;
                            }
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            i11 = 2;
                            break;
                    }
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                case 12:
                case 13:
                    i11 = 2;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 8:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30 /* 30 */:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                break;
            case 3:
                objArr[0] = "first";
                break;
            case 4:
                objArr[0] = "second";
                break;
            case 5:
                objArr[0] = "substitutionContext";
                break;
            case 6:
                objArr[0] = "context";
                break;
            case 7:
            default:
                objArr[0] = "substitution";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case 14:
                objArr[0] = "type";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case 15:
                objArr[0] = "howThisTypeIsUsed";
                break;
            case 16:
            case 17:
            case 36:
                objArr[0] = "typeProjection";
                break;
            case 18:
            case 28:
                objArr[0] = "originalProjection";
                break;
            case 26:
                objArr[0] = "originalType";
                break;
            case 27:
                objArr[0] = "substituted";
                break;
            case 33:
                objArr[0] = "annotations";
                break;
            case 35:
            case 38:
                objArr[0] = "typeParameterVariance";
                break;
            case 39:
                objArr[0] = "projectionKind";
                break;
        }
        if (i10 == 1) {
            objArr[1] = "replaceWithNonApproximatingSubstitution";
        } else if (i10 == 2) {
            objArr[1] = "replaceWithContravariantApproximatingSubstitution";
        } else if (i10 == 8) {
            objArr[1] = "getSubstitution";
        } else if (i10 == 34) {
            objArr[1] = "filterOutUnsafeVariance";
        } else if (i10 != 37) {
            switch (i10) {
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                case 12:
                case 13:
                    objArr[1] = "safeSubstitute";
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            objArr[1] = "unsafeSubstitute";
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30 /* 30 */:
                                case 31:
                                case 32:
                                    objArr[1] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                                    break;
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            objArr[1] = "combine";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/types/TypeSubstitutor";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "combine";
        }
        switch (i10) {
            case 1:
            case 2:
            case 8:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 12:
            case 13:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 29:
            case 30 /* 30 */:
            case 31:
            case 32:
            case 34:
            case 37:
            case 40:
            case 41:
            case 42:
                break;
            case 3:
            case 4:
                objArr[2] = "createChainedSubstitutor";
                break;
            case 5:
            case 6:
            default:
                objArr[2] = "create";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[2] = "safeSubstitute";
                break;
            case 14:
            case 15:
            case 16:
                objArr[2] = "substitute";
                break;
            case 17:
                objArr[2] = "substituteWithoutApproximation";
                break;
            case 18:
                objArr[2] = "unsafeSubstitute";
                break;
            case 26:
            case 27:
            case 28:
                objArr[2] = "projectedTypeForConflictedTypeWithUnsafeVariance";
                break;
            case 33:
                objArr[2] = "filterOutUnsafeVariance";
                break;
            case 35:
            case 36:
            case 38:
            case 39:
                objArr[2] = "combine";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2 && i10 != 8 && i10 != 34 && i10 != 37) {
            switch (i10) {
                case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
                case 12:
                case 13:
                    break;
                default:
                    switch (i10) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                            break;
                        default:
                            switch (i10) {
                                case 29:
                                case 30 /* 30 */:
                                case 31:
                                case 32:
                                    break;
                                default:
                                    switch (i10) {
                                        case 40:
                                        case 41:
                                        case 42:
                                            break;
                                        default:
                                            throw new IllegalArgumentException(str2);
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        throw new IllegalStateException(str2);
    }

    private static void b(int i10, a2 a2Var, d2 d2Var) {
        if (i10 <= 100) {
            return;
        }
        throw new IllegalStateException("Recursion too deep. Most likely infinite loop while substituting " + p(a2Var) + "; substitution: " + p(d2Var));
    }

    public static m2 c(m2 m2Var, a2 a2Var) {
        if (m2Var == null) {
            a(35);
        }
        if (a2Var == null) {
            a(36);
        }
        if (!a2Var.c()) {
            return d(m2Var, a2Var.a());
        }
        m2 m2Var2 = m2.OUT_VARIANCE;
        if (m2Var2 == null) {
            a(37);
        }
        return m2Var2;
    }

    public static m2 d(m2 m2Var, m2 m2Var2) {
        if (m2Var == null) {
            a(38);
        }
        if (m2Var2 == null) {
            a(39);
        }
        m2 m2Var3 = m2.INVARIANT;
        if (m2Var == m2Var3) {
            if (m2Var2 == null) {
                a(40);
            }
            return m2Var2;
        }
        if (m2Var2 == m2Var3) {
            if (m2Var == null) {
                a(41);
            }
            return m2Var;
        }
        if (m2Var == m2Var2) {
            if (m2Var2 == null) {
                a(42);
            }
            return m2Var2;
        }
        throw new AssertionError("Variance conflict: type parameter variance '" + m2Var + "' and projection kind '" + m2Var2 + "' cannot be combined");
    }

    private static d e(m2 m2Var, m2 m2Var2) {
        m2 m2Var3 = m2.IN_VARIANCE;
        if (m2Var == m2Var3 && m2Var2 == m2.OUT_VARIANCE) {
            return d.OUT_IN_IN_POSITION;
        }
        return (m2Var == m2.OUT_VARIANCE && m2Var2 == m2Var3) ? d.IN_IN_OUT_POSITION : d.NO_CONFLICT;
    }

    public static f2 f(Map map) {
        if (map == null) {
            a(5);
        }
        return h(v1.j(map));
    }

    public static f2 g(r0 r0Var) {
        if (r0Var == null) {
            a(6);
        }
        return h(v1.i(r0Var.T0(), r0Var.R0()));
    }

    public static f2 h(d2 d2Var) {
        if (d2Var == null) {
            a(0);
        }
        return new f2(d2Var);
    }

    public static f2 i(d2 d2Var, d2 d2Var2) {
        if (d2Var == null) {
            a(3);
        }
        if (d2Var2 == null) {
            a(4);
        }
        return h(d0.i(d2Var, d2Var2));
    }

    private static da.h j(da.h hVar) {
        if (hVar == null) {
            a(33);
        }
        return !hVar.i(z9.o.a.Q) ? hVar : new da.p(hVar, new a());
    }

    private static a2 m(r0 r0Var, a2 a2Var, ca.l1 l1Var, a2 a2Var2) {
        if (r0Var == null) {
            a(26);
        }
        if (a2Var == null) {
            a(27);
        }
        if (a2Var2 == null) {
            a(28);
        }
        if (!r0Var.getAnnotations().i(z9.o.a.Q)) {
            if (a2Var == null) {
                a(29);
            }
            return a2Var;
        }
        u1 u1VarT0 = a2Var.getType().T0();
        if (!(u1VarT0 instanceof zb.n)) {
            return a2Var;
        }
        a2 a2VarF = ((zb.n) u1VarT0).f();
        m2 m2VarA = a2VarF.a();
        d dVarE = e(a2Var2.a(), m2VarA);
        d dVar = d.OUT_IN_IN_POSITION;
        if (dVarE == dVar) {
            return new c2(a2VarF.getType());
        }
        return (l1Var != null && e(l1Var.t(), m2VarA) == dVar) ? new c2(a2VarF.getType()) : a2Var;
    }

    private static String p(Object obj) {
        try {
            return obj.toString();
        } catch (Throwable th) {
            if (ic.c.a(th)) {
                throw th;
            }
            return "[Exception while computing toString(): " + th + "]";
        }
    }

    @SuppressWarnings("unchecked")
    private <E extends Throwable> a2 s(a2 a2Var, int i10) throws E {
        r0 type = a2Var.getType();
        m2 m2VarA = a2Var.a();
        if (type.T0().d() instanceof ca.l1) {
            return a2Var;
        }
        c1 c1VarB = g1.b(type);
        r0 r0VarQ = c1VarB != null ? n().q(c1VarB, m2.INVARIANT) : null;
        r0 r0VarB;
        try {
            r0VarB = e2.b(type, t(type.T0().a(), type.R0(), i10), this.f23897a.d(type.getAnnotations()));
        } catch (c failure) {
            throw (E) failure;
        }
        if ((r0VarB instanceof c1) && (r0VarQ instanceof c1)) {
            r0VarB = g1.j((c1) r0VarB, (c1) r0VarQ);
        }
        return new c2(m2VarA, r0VarB);
    }

    private List t(List list, List list2, int i10) throws c {
        ArrayList arrayList = new ArrayList(list.size());
        boolean z10 = false;
        for (int i11 = 0; i11 < list.size(); i11++) {
            ca.l1 l1Var = (ca.l1) list.get(i11);
            a2 a2Var = (a2) list2.get(i11);
            a2 a2VarV = v(a2Var, l1Var, i10 + 1);
            int i12 = b.f23898a[e(l1Var.t(), a2VarV.a()).ordinal()];
            if (i12 == 1 || i12 == 2) {
                a2VarV = i2.s(l1Var);
            } else if (i12 == 3) {
                m2 m2VarT = l1Var.t();
                m2 m2Var = m2.INVARIANT;
                if (m2VarT != m2Var && !a2VarV.c()) {
                    a2VarV = new c2(m2Var, a2VarV.getType());
                }
            }
            if (a2VarV != a2Var) {
                z10 = true;
            }
            arrayList.add(a2VarV);
        }
        return !z10 ? list2 : arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private a2 v(a2 a2Var, ca.l1 l1Var, int i10) throws c {
        if (a2Var == null) {
            a(18);
        }
        b(i10, a2Var, this.f23897a);
        if (!a2Var.c()) {
            r0 type = a2Var.getType();
            if (type instanceof j2) {
                j2 j2Var = (j2) type;
                l2 l2VarL0 = j2Var.L0();
                r0 r0VarM = j2Var.M();
                a2 a2VarV = v(new c2(a2Var.a(), l2VarL0), l1Var, i10 + 1);
                return a2VarV.c() ? a2VarV : new c2(a2VarV.a(), k2.d(a2VarV.getType().W0(), q(r0VarM, a2Var.a())));
            }
            if (!e0.a(type) && !(type.W0() instanceof b1)) {
                a2 a2VarE = this.f23897a.e(type);
                a2 a2VarM = a2VarE != null ? m(type, a2VarE, l1Var, a2Var) : null;
                m2 m2VarA = a2Var.a();
                if (a2VarM == null && l0.b(type) && !s1.b(type)) {
                    i0 i0VarA = l0.a(type);
                    int i11 = i10 + 1;
                    a2 a2VarV2 = v(new c2(m2VarA, i0VarA.b1()), l1Var, i11);
                    a2 a2VarV3 = v(new c2(m2VarA, i0VarA.c1()), l1Var, i11);
                    m2 m2VarA2 = a2VarV2.a();
                    if (a2VarV2.getType() != i0VarA.b1() || a2VarV3.getType() != i0VarA.c1()) {
                        return new c2(m2VarA2, u0.e(e2.a(a2VarV2.getType()), e2.a(a2VarV3.getType())));
                    }
                } else if (!z9.i.o0(type) && !v0.a(type)) {
                    if (a2VarM != null) {
                        d dVarE = e(m2VarA, a2VarM.a());
                        if (!lb.e.f(type)) {
                            int i12 = b.f23898a[dVarE.ordinal()];
                            if (i12 == 1) {
                                throw new c("Out-projection in in-position");
                            }
                            if (i12 == 2) {
                                return new c2(m2.OUT_VARIANCE, type.T0().i().J());
                            }
                        }
                        w wVarA = s1.a(type);
                        if (a2VarM.c()) {
                            return a2VarM;
                        }
                        r0 r0VarH0 = wVarA != null ? wVarA.h0(a2VarM.getType()) : i2.q(a2VarM.getType(), type.U0());
                        if (!type.getAnnotations().isEmpty()) {
                            r0VarH0 = dc.d.C(r0VarH0, new da.o(r0VarH0.getAnnotations(), j(this.f23897a.d(type.getAnnotations()))));
                        }
                        if (dVarE == d.NO_CONFLICT) {
                            m2VarA = d(m2VarA, a2VarM.a());
                        }
                        return new c2(m2VarA, r0VarH0);
                    }
                    a2Var = s(a2Var, i10);
                    if (a2Var == null) {
                        a(25);
                    }
                }
            }
        }
        return a2Var;
    }

    public d2 k() {
        d2 d2Var = this.f23897a;
        if (d2Var == null) {
            a(8);
        }
        return d2Var;
    }

    public boolean l() {
        return this.f23897a.f();
    }

    public f2 n() {
        d2 d2Var = this.f23897a;
        return ((d2Var instanceof m0) && d2Var.b()) ? new f2(new m0(((m0) this.f23897a).j(), ((m0) this.f23897a).i(), false)) : this;
    }

    public r0 o(r0 r0Var, m2 m2Var) {
        if (r0Var == null) {
            a(9);
        }
        if (m2Var == null) {
            a(10);
        }
        if (l()) {
            if (r0Var == null) {
                a(11);
            }
            return r0Var;
        }
        try {
            r0 type = v(new c2(m2Var, r0Var), null, 0).getType();
            if (type == null) {
                a(12);
            }
            return type;
        } catch (c e10) {
            ac.i iVarD = ac.l.d(ac.k.S, e10.getMessage());
            if (iVarD == null) {
                a(13);
            }
            return iVarD;
        }
    }

    public r0 q(r0 r0Var, m2 m2Var) {
        if (r0Var == null) {
            a(14);
        }
        if (m2Var == null) {
            a(15);
        }
        a2 a2VarR = r(new c2(m2Var, k().g(r0Var, m2Var)));
        if (a2VarR == null) {
            return null;
        }
        return a2VarR.getType();
    }

    public a2 r(a2 a2Var) {
        if (a2Var == null) {
            a(16);
        }
        a2 a2VarU = u(a2Var);
        return (this.f23897a.a() || this.f23897a.b()) ? ec.c.d(a2VarU, this.f23897a.b()) : a2VarU;
    }

    public a2 u(a2 a2Var) {
        if (a2Var == null) {
            a(17);
        }
        if (l()) {
            return a2Var;
        }
        try {
            return v(a2Var, null, 0);
        } catch (c unused) {
            return null;
        }
    }
}

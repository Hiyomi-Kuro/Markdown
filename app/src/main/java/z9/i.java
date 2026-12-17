package z9;

import ca.a1;
import ca.h0;
import ca.n0;
import ca.y;
import ca.y0;
import ca.z0;
import fa.f0;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.uuid.Uuid;
import yb.a2;
import yb.c1;
import yb.c2;
import yb.i2;
import yb.m2;
import yb.r0;
import yb.r1;
import yb.u0;
import yb.u1;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.uuid.Uuid;
import yb.a2;
import yb.c1;
import yb.c2;
import yb.i2;
import yb.m2;
import yb.r0;
import yb.r1;
import yb.u0;
import yb.u1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final gb.f f24366g = gb.f.o("<built-ins module>");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f0 f24367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private xb.i f24368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final xb.i f24369c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final xb.i f24370d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final xb.g f24371e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final xb.n f24372f;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a implements l9.a {
        a() {
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection b() {
            return Arrays.asList(i.this.s().z0(o.B), i.this.s().z0(o.D), i.this.s().z0(o.E), i.this.s().z0(o.C));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements l9.a {
        b() {
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public e b() {
            EnumMap enumMap = new EnumMap(l.class);
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            for (l lVar : l.values()) {
                c1 c1VarR = i.this.r(lVar.n().f());
                c1 c1VarR2 = i.this.r(lVar.l().f());
                enumMap.put(lVar, c1VarR2);
                map.put(c1VarR, c1VarR2);
                map2.put(c1VarR2, c1VarR);
            }
            return new e(enumMap, map, map2, null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class c implements l9.l {
        c() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ca.e m(gb.f fVar) {
            ca.h hVarE = i.this.t().e(fVar, ka.d.FROM_BUILTINS);
            if (hVarE == null) {
                throw new AssertionError("Built-in class " + o.B.b(fVar) + " is not found");
            }
            if (hVarE instanceof ca.e) {
                return (ca.e) hVarE;
            }
            throw new AssertionError("Must be a class descriptor " + fVar + ", but was " + hVarE);
        }

        @Override
        public Object m(Object codexArg1) {
            return m((gb.f) codexArg1);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class d implements l9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ f0 f24376p;

        d(f0 f0Var) {
            this.f24376p = f0Var;
        }

        @Override // l9.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void b() {
            if (i.this.f24367a == null) {
                i.this.f24367a = this.f24376p;
                return null;
            }
            throw new AssertionError("Built-ins module is already set: " + i.this.f24367a + " (attempting to reset to " + this.f24376p + ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map f24378a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Map f24379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map f24380c;

        /* synthetic */ e(Map map, Map map2, Map map3, a aVar) {
            this(map, map2, map3);
        }

        private static /* synthetic */ void a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "primitiveKotlinTypeToKotlinArrayType";
            } else if (i10 != 2) {
                objArr[0] = "primitiveTypeToArrayKotlinType";
            } else {
                objArr[0] = "kotlinArrayTypeToPrimitiveKotlinType";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns$Primitives";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        private e(Map map, Map map2, Map map3) {
            if (map == null) {
                a(0);
            }
            if (map2 == null) {
                a(1);
            }
            if (map3 == null) {
                a(2);
            }
            this.f24378a = map;
            this.f24379b = map2;
            this.f24380c = map3;
        }
    }

    protected i(xb.n nVar) {
        if (nVar == null) {
            a(0);
        }
        this.f24372f = nVar;
        this.f24370d = nVar.f(new a());
        this.f24369c = nVar.f(new b());
        this.f24371e = nVar.e(new c());
    }

    public static boolean A0(r0 r0Var) {
        if (r0Var == null) {
            a(131);
        }
        return j0(r0Var, o.a.K0.i());
    }

    private static r0 B(r0 r0Var, h0 h0Var) {
        gb.b bVarN;
        gb.b bVarA;
        ca.e eVarB;
        if (r0Var == null) {
            a(71);
        }
        if (h0Var == null) {
            a(72);
        }
        ca.h hVarD = r0Var.T0().d();
        if (hVarD == null) {
            return null;
        }
        s sVar = s.f24504a;
        if (!sVar.b(hVarD.getName()) || (bVarN = ob.e.n(hVarD)) == null || (bVarA = sVar.a(bVarN)) == null || (eVarB = y.b(h0Var, bVarA)) == null) {
            return null;
        }
        return eVarB.w();
    }

    public static boolean B0(r0 r0Var) {
        if (r0Var == null) {
            a(129);
        }
        return j0(r0Var, o.a.I0.i());
    }

    public static boolean C0(ca.m mVar) {
        if (mVar == null) {
            a(10);
        }
        while (mVar != null) {
            if (mVar instanceof n0) {
                return ((n0) mVar).e().h(o.A);
            }
            mVar = mVar.b();
        }
        return false;
    }

    public static boolean D0(r0 r0Var) {
        if (r0Var == null) {
            a(142);
        }
        return n0(r0Var, o.a.f24444f);
    }

    public static boolean E0(r0 r0Var) {
        if (r0Var == null) {
            a(132);
        }
        return y0(r0Var) || B0(r0Var) || z0(r0Var) || A0(r0Var);
    }

    public static l O(r0 r0Var) {
        if (r0Var == null) {
            a(92);
        }
        ca.h hVarD = r0Var.T0().d();
        if (hVarD == null) {
            return null;
        }
        return Q(hVarD);
    }

    public static l Q(ca.m mVar) {
        if (mVar == null) {
            a(77);
        }
        if (o.a.T0.contains(mVar.getName())) {
            return (l) o.a.V0.get(kb.i.m(mVar));
        }
        return null;
    }

    private ca.e R(l lVar) {
        if (lVar == null) {
            a(16);
        }
        return q(lVar.n().f());
    }

    public static l T(ca.m mVar) {
        if (mVar == null) {
            a(76);
        }
        if (o.a.S0.contains(mVar.getName())) {
            return (l) o.a.U0.get(kb.i.m(mVar));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:33:0x0058 A[FALL_THROUGH] */
    private static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        if (i10 != 11 && i10 != 13 && i10 != 15 && i10 != 69 && i10 != 74 && i10 != 81 && i10 != 84 && i10 != 86 && i10 != 87) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                            break;
                                        default:
                                            str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                                            break;
                                    }
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    str = "@NotNull method %s.%s must not return null";
                                    break;
                            }
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30 /* 30 */:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            str = "@NotNull method %s.%s must not return null";
                            break;
                    }
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    str = "@NotNull method %s.%s must not return null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 11 && i10 != 13 && i10 != 15 && i10 != 69 && i10 != 74 && i10 != 81 && i10 != 84 && i10 != 86 && i10 != 87) {
            switch (i10) {
                default:
                    switch (i10) {
                        default:
                            switch (i10) {
                                default:
                                    switch (i10) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
                                            break;
                                        default:
                                            i11 = 3;
                                            break;
                                    }
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    i11 = 2;
                                    break;
                            }
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30 /* 30 */:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            i11 = 2;
                            break;
                    }
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    i11 = 2;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 72:
                objArr[0] = "module";
                break;
            case 2:
                objArr[0] = "computation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30 /* 30 */:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
            case 76:
            case 77:
            case 89:
            case 96:
            case 103:
            case 107:
            case 108:
            case 143:
            case 146:
            case 147:
            case 149:
            case 157:
            case 158:
            case 159:
                objArr[0] = "descriptor";
                break;
            case 12:
            case 98:
            case 100:
            case 102:
            case 104:
            case 106:
            case 135:
                objArr[0] = "fqName";
                break;
            case 14:
                objArr[0] = "simpleName";
                break;
            case 16:
            case 17:
            case 54:
            case 88:
            case 90:
            case 91:
            case 92:
            case 93:
            case 94:
            case 95:
            case 97:
            case 99:
            case 105:
            case 109:
            case 110:
            case 111:
            case 113:
            case 114:
            case 115:
            case 116:
            case 117:
            case 118:
            case 119:
            case 120:
            case 121:
            case 122:
            case 123:
            case 124:
            case 125:
            case 126:
            case 127:
            case Uuid.SIZE_BITS /* 128 */:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 136:
            case 137:
            case 138:
            case 139:
            case 140:
            case 141:
            case 142:
            case 144:
            case 145:
            case 148:
            case 150:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
            case 156:
            case 161:
                objArr[0] = "type";
                break;
            case 47:
                objArr[0] = "classSimpleName";
                break;
            case 68:
            case 70:
                objArr[0] = "arrayType";
                break;
            case 71:
                objArr[0] = "notNullArrayType";
                break;
            case 73:
                objArr[0] = "primitiveType";
                break;
            case 75:
                objArr[0] = "kotlinType";
                break;
            case 78:
            case 82:
                objArr[0] = "projectionType";
                break;
            case 79:
            case 83:
            case 85:
                objArr[0] = "argument";
                break;
            case 80:
                objArr[0] = "annotations";
                break;
            case 101:
                objArr[0] = "typeConstructor";
                break;
            case 112:
                objArr[0] = "classDescriptor";
                break;
            case 160:
                objArr[0] = "declarationDescriptor";
                break;
            default:
                objArr[0] = "storageManager";
                break;
        }
        if (i10 == 11) {
            objArr[1] = "getBuiltInsPackageScope";
        } else if (i10 == 13) {
            objArr[1] = "getBuiltInClassByFqName";
        } else if (i10 == 15) {
            objArr[1] = "getBuiltInClassByName";
        } else if (i10 == 69) {
            objArr[1] = "getArrayElementType";
        } else if (i10 == 74) {
            objArr[1] = "getPrimitiveArrayKotlinType";
        } else if (i10 == 81 || i10 == 84) {
            objArr[1] = "getArrayType";
        } else if (i10 == 86) {
            objArr[1] = "getEnumType";
        } else if (i10 != 87) {
            switch (i10) {
                case 3:
                    objArr[1] = "getAdditionalClassPartsProvider";
                    break;
                case 4:
                    objArr[1] = "getPlatformDependentDeclarationFilter";
                    break;
                case 5:
                    objArr[1] = "getClassDescriptorFactories";
                    break;
                case 6:
                    objArr[1] = "getStorageManager";
                    break;
                case 7:
                    objArr[1] = "getBuiltInsModule";
                    break;
                case 8:
                    objArr[1] = "getBuiltInPackagesImportedByDefault";
                    break;
                default:
                    switch (i10) {
                        case 18:
                            objArr[1] = "getSuspendFunction";
                            break;
                        case 19:
                            objArr[1] = "getKFunction";
                            break;
                        case 20:
                            objArr[1] = "getKSuspendFunction";
                            break;
                        case 21:
                            objArr[1] = "getKClass";
                            break;
                        case 22:
                            objArr[1] = "getKType";
                            break;
                        case 23:
                            objArr[1] = "getKCallable";
                            break;
                        case 24:
                            objArr[1] = "getKProperty";
                            break;
                        case 25:
                            objArr[1] = "getKProperty0";
                            break;
                        case 26:
                            objArr[1] = "getKProperty1";
                            break;
                        case 27:
                            objArr[1] = "getKProperty2";
                            break;
                        case 28:
                            objArr[1] = "getKMutableProperty0";
                            break;
                        case 29:
                            objArr[1] = "getKMutableProperty1";
                            break;
                        case 30 /* 30 */:
                            objArr[1] = "getKMutableProperty2";
                            break;
                        case 31:
                            objArr[1] = "getIterator";
                            break;
                        case 32:
                            objArr[1] = "getIterable";
                            break;
                        case 33:
                            objArr[1] = "getMutableIterable";
                            break;
                        case 34:
                            objArr[1] = "getMutableIterator";
                            break;
                        case 35:
                            objArr[1] = "getCollection";
                            break;
                        case 36:
                            objArr[1] = "getMutableCollection";
                            break;
                        case 37:
                            objArr[1] = "getList";
                            break;
                        case 38:
                            objArr[1] = "getMutableList";
                            break;
                        case 39:
                            objArr[1] = "getSet";
                            break;
                        case 40:
                            objArr[1] = "getMutableSet";
                            break;
                        case 41:
                            objArr[1] = "getMap";
                            break;
                        case 42:
                            objArr[1] = "getMutableMap";
                            break;
                        case 43:
                            objArr[1] = "getMapEntry";
                            break;
                        case 44:
                            objArr[1] = "getMutableMapEntry";
                            break;
                        case 45:
                            objArr[1] = "getListIterator";
                            break;
                        case 46:
                            objArr[1] = "getMutableListIterator";
                            break;
                        default:
                            switch (i10) {
                                case 48:
                                    objArr[1] = "getBuiltInTypeByClassName";
                                    break;
                                case 49:
                                    objArr[1] = "getNothingType";
                                    break;
                                case 50:
                                    objArr[1] = "getNullableNothingType";
                                    break;
                                case 51:
                                    objArr[1] = "getAnyType";
                                    break;
                                case 52:
                                    objArr[1] = "getNullableAnyType";
                                    break;
                                case 53:
                                    objArr[1] = "getDefaultBound";
                                    break;
                                default:
                                    switch (i10) {
                                        case 55:
                                            objArr[1] = "getPrimitiveKotlinType";
                                            break;
                                        case 56:
                                            objArr[1] = "getNumberType";
                                            break;
                                        case 57:
                                            objArr[1] = "getByteType";
                                            break;
                                        case 58:
                                            objArr[1] = "getShortType";
                                            break;
                                        case 59:
                                            objArr[1] = "getIntType";
                                            break;
                                        case 60:
                                            objArr[1] = "getLongType";
                                            break;
                                        case 61:
                                            objArr[1] = "getFloatType";
                                            break;
                                        case 62:
                                            objArr[1] = "getDoubleType";
                                            break;
                                        case 63:
                                            objArr[1] = "getCharType";
                                            break;
                                        case 64:
                                            objArr[1] = "getBooleanType";
                                            break;
                                        case 65:
                                            objArr[1] = "getUnitType";
                                            break;
                                        case 66:
                                            objArr[1] = "getStringType";
                                            break;
                                        case 67:
                                            objArr[1] = "getIterableType";
                                            break;
                                        default:
                                            objArr[1] = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    break;
            }
        } else {
            objArr[1] = "getAnnotationType";
        }
        switch (i10) {
            case 1:
                objArr[2] = "setBuiltInsModule";
                break;
            case 2:
                objArr[2] = "setPostponedBuiltinsModuleComputation";
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case d5.g.HAS_IMAGE_COLOR_FILTER_FIELD_NUMBER /* 11 */:
            case 13:
            case 15:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30 /* 30 */:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
            case 60:
            case 61:
            case 62:
            case 63:
            case 64:
            case 65:
            case 66:
            case 67:
            case 69:
            case 74:
            case 81:
            case 84:
            case 86:
            case 87:
                break;
            case d5.g.HASACTION_FIELD_NUMBER /* 9 */:
                objArr[2] = "isBuiltIn";
                break;
            case d5.g.HAS_IMAGE_DESCRIPTION_FIELD_NUMBER /* 10 */:
                objArr[2] = "isUnderKotlinPackage";
                break;
            case 12:
                objArr[2] = "getBuiltInClassByFqName";
                break;
            case 14:
                objArr[2] = "getBuiltInClassByName";
                break;
            case 16:
                objArr[2] = "getPrimitiveClassDescriptor";
                break;
            case 17:
                objArr[2] = "getPrimitiveArrayClassDescriptor";
                break;
            case 47:
                objArr[2] = "getBuiltInTypeByClassName";
                break;
            case 54:
                objArr[2] = "getPrimitiveKotlinType";
                break;
            case 68:
                objArr[2] = "getArrayElementType";
                break;
            case 70:
                objArr[2] = "getArrayElementTypeOrNull";
                break;
            case 71:
            case 72:
                objArr[2] = "getElementTypeForUnsignedArray";
                break;
            case 73:
                objArr[2] = "getPrimitiveArrayKotlinType";
                break;
            case 75:
                objArr[2] = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                break;
            case 76:
            case 93:
                objArr[2] = "getPrimitiveType";
                break;
            case 77:
                objArr[2] = "getPrimitiveArrayType";
                break;
            case 78:
            case 79:
            case 80:
            case 82:
            case 83:
                objArr[2] = "getArrayType";
                break;
            case 85:
                objArr[2] = "getEnumType";
                break;
            case 88:
                objArr[2] = "isArray";
                break;
            case 89:
            case 90:
                objArr[2] = "isArrayOrPrimitiveArray";
                break;
            case 91:
                objArr[2] = "isPrimitiveArray";
                break;
            case 92:
                objArr[2] = "getPrimitiveArrayElementType";
                break;
            case 94:
                objArr[2] = "isPrimitiveType";
                break;
            case 95:
                objArr[2] = "isPrimitiveTypeOrNullablePrimitiveType";
                break;
            case 96:
                objArr[2] = "isPrimitiveClass";
                break;
            case 97:
            case 98:
            case 99:
            case 100:
                objArr[2] = "isConstructedFromGivenClass";
                break;
            case 101:
            case 102:
                objArr[2] = "isTypeConstructorForGivenClass";
                break;
            case 103:
            case 104:
                objArr[2] = "classFqNameEquals";
                break;
            case 105:
            case 106:
                objArr[2] = "isNotNullConstructedFromGivenClass";
                break;
            case 107:
                objArr[2] = "isSpecialClassWithNoSupertypes";
                break;
            case 108:
            case 109:
                objArr[2] = "isAny";
                break;
            case 110:
            case 112:
                objArr[2] = "isBoolean";
                break;
            case 111:
                objArr[2] = "isBooleanOrNullableBoolean";
                break;
            case 113:
                objArr[2] = "isNumber";
                break;
            case 114:
                objArr[2] = "isChar";
                break;
            case 115:
                objArr[2] = "isCharOrNullableChar";
                break;
            case 116:
                objArr[2] = "isInt";
                break;
            case 117:
                objArr[2] = "isByte";
                break;
            case 118:
                objArr[2] = "isLong";
                break;
            case 119:
                objArr[2] = "isLongOrNullableLong";
                break;
            case 120:
                objArr[2] = "isShort";
                break;
            case 121:
                objArr[2] = "isFloat";
                break;
            case 122:
                objArr[2] = "isFloatOrNullableFloat";
                break;
            case 123:
                objArr[2] = "isDouble";
                break;
            case 124:
                objArr[2] = "isUByte";
                break;
            case 125:
                objArr[2] = "isUShort";
                break;
            case 126:
                objArr[2] = "isUInt";
                break;
            case 127:
                objArr[2] = "isULong";
                break;
            case Uuid.SIZE_BITS /* 128 */:
                objArr[2] = "isUByteArray";
                break;
            case 129:
                objArr[2] = "isUShortArray";
                break;
            case 130:
                objArr[2] = "isUIntArray";
                break;
            case 131:
                objArr[2] = "isULongArray";
                break;
            case 132:
                objArr[2] = "isUnsignedArrayType";
                break;
            case 133:
                objArr[2] = "isDoubleOrNullableDouble";
                break;
            case 134:
            case 135:
                objArr[2] = "isConstructedFromGivenClassAndNotNullable";
                break;
            case 136:
                objArr[2] = "isNothing";
                break;
            case 137:
                objArr[2] = "isNullableNothing";
                break;
            case 138:
                objArr[2] = "isNothingOrNullableNothing";
                break;
            case 139:
                objArr[2] = "isAnyOrNullableAny";
                break;
            case 140:
                objArr[2] = "isNullableAny";
                break;
            case 141:
                objArr[2] = "isDefaultBound";
                break;
            case 142:
                objArr[2] = "isUnit";
                break;
            case 143:
                objArr[2] = "mayReturnNonUnitValue";
                break;
            case 144:
                objArr[2] = "isUnitOrNullableUnit";
                break;
            case 145:
                objArr[2] = "isBooleanOrSubtype";
                break;
            case 146:
                objArr[2] = "isMemberOfAny";
                break;
            case 147:
            case 148:
                objArr[2] = "isEnum";
                break;
            case 149:
            case 150:
                objArr[2] = "isComparable";
                break;
            case 151:
                objArr[2] = "isCollectionOrNullableCollection";
                break;
            case 152:
                objArr[2] = "isListOrNullableList";
                break;
            case 153:
                objArr[2] = "isSetOrNullableSet";
                break;
            case 154:
                objArr[2] = "isMapOrNullableMap";
                break;
            case 155:
                objArr[2] = "isIterableOrNullableIterable";
                break;
            case 156:
                objArr[2] = "isThrowableOrNullableThrowable";
                break;
            case 157:
                objArr[2] = "isThrowable";
                break;
            case 158:
                objArr[2] = "isKClass";
                break;
            case 159:
                objArr[2] = "isNonPrimitiveArray";
                break;
            case 160:
                objArr[2] = "isDeprecated";
                break;
            case 161:
                objArr[2] = "isNotNullOrNullableFunctionSupertype";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 11 && i10 != 13 && i10 != 15 && i10 != 69 && i10 != 74 && i10 != 81 && i10 != 84 && i10 != 86 && i10 != 87) {
            switch (i10) {
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    switch (i10) {
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case 28:
                        case 29:
                        case 30 /* 30 */:
                        case 31:
                        case 32:
                        case 33:
                        case 34:
                        case 35:
                        case 36:
                        case 37:
                        case 38:
                        case 39:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                            break;
                        default:
                            switch (i10) {
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                    break;
                                default:
                                    switch (i10) {
                                        case 55:
                                        case 56:
                                        case 57:
                                        case 58:
                                        case 59:
                                        case 60:
                                        case 61:
                                        case 62:
                                        case 63:
                                        case 64:
                                        case 65:
                                        case 66:
                                        case 67:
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

    public static boolean b0(ca.e eVar) {
        if (eVar == null) {
            a(108);
        }
        return e(eVar, o.a.f24436b);
    }

    public static boolean c0(r0 r0Var) {
        if (r0Var == null) {
            a(139);
        }
        return i0(r0Var, o.a.f24436b);
    }

    public static boolean d0(r0 r0Var) {
        if (r0Var == null) {
            a(88);
        }
        return i0(r0Var, o.a.f24450i);
    }

    private static boolean e(ca.h hVar, gb.d dVar) {
        if (hVar == null) {
            a(103);
        }
        if (dVar == null) {
            a(104);
        }
        return hVar.getName().equals(dVar.j()) && dVar.equals(kb.i.m(hVar));
    }

    public static boolean e0(ca.e eVar) {
        if (eVar == null) {
            a(89);
        }
        return e(eVar, o.a.f24450i) || Q(eVar) != null;
    }

    public static boolean f0(r0 r0Var) {
        if (r0Var == null) {
            a(90);
        }
        return d0(r0Var) || r0(r0Var);
    }

    public static boolean g0(r0 r0Var) {
        if (r0Var == null) {
            a(110);
        }
        return j0(r0Var, o.a.f24452j);
    }

    public static boolean h0(ca.m mVar) {
        if (mVar == null) {
            a(9);
        }
        return kb.i.r(mVar, z9.c.class, false) != null;
    }

    private static boolean i0(r0 r0Var, gb.d dVar) {
        if (r0Var == null) {
            a(97);
        }
        if (dVar == null) {
            a(98);
        }
        return x0(r0Var.T0(), dVar);
    }

    private static boolean j0(r0 r0Var, gb.d dVar) {
        if (r0Var == null) {
            a(134);
        }
        if (dVar == null) {
            a(135);
        }
        return i0(r0Var, dVar) && !r0Var.U0();
    }

    public static boolean k0(r0 r0Var) {
        if (r0Var == null) {
            a(141);
        }
        return q0(r0Var);
    }

    public static boolean l0(ca.m mVar) {
        if (mVar == null) {
            a(160);
        }
        if (mVar.a().getAnnotations().i(o.a.f24482y)) {
            return true;
        }
        if (mVar instanceof y0) {
            y0 y0Var = (y0) mVar;
            boolean zL0 = y0Var.l0();
            z0 z0VarD = y0Var.d();
            a1 a1VarJ = y0Var.j();
            if (z0VarD != null && l0(z0VarD) && (!zL0 || (a1VarJ != null && l0(a1VarJ)))) {
                return true;
            }
        }
        return false;
    }

    public static boolean m0(ca.e eVar) {
        if (eVar == null) {
            a(158);
        }
        return e(eVar, o.a.f24457l0);
    }

    private static boolean n0(r0 r0Var, gb.d dVar) {
        if (r0Var == null) {
            a(105);
        }
        if (dVar == null) {
            a(106);
        }
        return !r0Var.U0() && i0(r0Var, dVar);
    }

    public static boolean o0(r0 r0Var) {
        if (r0Var == null) {
            a(136);
        }
        return p0(r0Var) && !i2.l(r0Var);
    }

    public static boolean p0(r0 r0Var) {
        if (r0Var == null) {
            a(138);
        }
        return i0(r0Var, o.a.f24438c);
    }

    private ca.e q(String str) {
        if (str == null) {
            a(14);
        }
        ca.e eVar = (ca.e) this.f24371e.m(gb.f.l(str));
        if (eVar == null) {
            a(15);
        }
        return eVar;
    }

    public static boolean q0(r0 r0Var) {
        if (r0Var == null) {
            a(140);
        }
        return c0(r0Var) && r0Var.U0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c1 r(String str) {
        if (str == null) {
            a(47);
        }
        c1 c1VarW = q(str).w();
        if (c1VarW == null) {
            a(48);
        }
        return c1VarW;
    }

    public static boolean r0(r0 r0Var) {
        if (r0Var == null) {
            a(91);
        }
        ca.h hVarD = r0Var.T0().d();
        return (hVarD == null || Q(hVarD) == null) ? false : true;
    }

    public static boolean s0(ca.e eVar) {
        if (eVar == null) {
            a(96);
        }
        return T(eVar) != null;
    }

    public static boolean t0(r0 r0Var) {
        if (r0Var == null) {
            a(94);
        }
        return !r0Var.U0() && u0(r0Var);
    }

    public static boolean u0(r0 r0Var) {
        if (r0Var == null) {
            a(95);
        }
        ca.h hVarD = r0Var.T0().d();
        return (hVarD instanceof ca.e) && s0((ca.e) hVarD);
    }

    public static boolean v0(ca.e eVar) {
        if (eVar == null) {
            a(107);
        }
        return e(eVar, o.a.f24436b) || e(eVar, o.a.f24438c);
    }

    public static boolean w0(r0 r0Var) {
        return r0Var != null && n0(r0Var, o.a.f24448h);
    }

    public static boolean x0(u1 u1Var, gb.d dVar) {
        if (u1Var == null) {
            a(101);
        }
        if (dVar == null) {
            a(102);
        }
        ca.h hVarD = u1Var.d();
        return (hVarD instanceof ca.e) && e(hVarD, dVar);
    }

    public static boolean y0(r0 r0Var) {
        if (r0Var == null) {
            a(Uuid.SIZE_BITS);
        }
        return j0(r0Var, o.a.H0.i());
    }

    public static boolean z0(r0 r0Var) {
        if (r0Var == null) {
            a(130);
        }
        return j0(r0Var, o.a.J0.i());
    }

    public c1 A() {
        c1 c1VarS = S(l.DOUBLE);
        if (c1VarS == null) {
            a(62);
        }
        return c1VarS;
    }

    public c1 C() {
        c1 c1VarS = S(l.FLOAT);
        if (c1VarS == null) {
            a(61);
        }
        return c1VarS;
    }

    public ca.e D(int i10) {
        return q(o.b(i10));
    }

    public c1 E() {
        c1 c1VarS = S(l.INT);
        if (c1VarS == null) {
            a(59);
        }
        return c1VarS;
    }

    public ca.e F() {
        ca.e eVarP = p(o.a.f24457l0.m());
        if (eVarP == null) {
            a(21);
        }
        return eVarP;
    }

    public void F0(f0 f0Var) {
        if (f0Var == null) {
            a(1);
        }
        this.f24372f.i(new d(f0Var));
    }

    public c1 G() {
        c1 c1VarS = S(l.LONG);
        if (c1VarS == null) {
            a(60);
        }
        return c1VarS;
    }

    public ca.e H() {
        return q("Nothing");
    }

    public c1 I() {
        c1 c1VarW = H().w();
        if (c1VarW == null) {
            a(49);
        }
        return c1VarW;
    }

    public c1 J() {
        c1 c1VarA1 = i().a1(true);
        if (c1VarA1 == null) {
            a(52);
        }
        return c1VarA1;
    }

    public c1 K() {
        c1 c1VarA1 = I().a1(true);
        if (c1VarA1 == null) {
            a(50);
        }
        return c1VarA1;
    }

    public ca.e L() {
        return q("Number");
    }

    public c1 M() {
        c1 c1VarW = L().w();
        if (c1VarW == null) {
            a(56);
        }
        return c1VarW;
    }

    protected ea.c N() {
        ea.c.b bVar = ea.c.b.f9705a;
        if (bVar == null) {
            a(4);
        }
        return bVar;
    }

    public c1 P(l lVar) {
        if (lVar == null) {
            a(73);
        }
        c1 c1Var = (c1) ((e) this.f24369c.b()).f24378a.get(lVar);
        if (c1Var == null) {
            a(74);
        }
        return c1Var;
    }

    public c1 S(l lVar) {
        if (lVar == null) {
            a(54);
        }
        c1 c1VarW = R(lVar).w();
        if (c1VarW == null) {
            a(55);
        }
        return c1VarW;
    }

    public c1 U() {
        c1 c1VarS = S(l.SHORT);
        if (c1VarS == null) {
            a(58);
        }
        return c1VarS;
    }

    protected xb.n V() {
        xb.n nVar = this.f24372f;
        if (nVar == null) {
            a(6);
        }
        return nVar;
    }

    public ca.e W() {
        return q("String");
    }

    public c1 X() {
        c1 c1VarW = W().w();
        if (c1VarW == null) {
            a(66);
        }
        return c1VarW;
    }

    public ca.e Y(int i10) {
        ca.e eVarP = p(o.f24426s.b(gb.f.l(o.d(i10))));
        if (eVarP == null) {
            a(18);
        }
        return eVarP;
    }

    public ca.e Z() {
        return q("Unit");
    }

    public c1 a0() {
        c1 c1VarW = Z().w();
        if (c1VarW == null) {
            a(65);
        }
        return c1VarW;
    }

    protected void f(boolean z10) {
        f0 f0Var = new f0(f24366g, this.f24372f, this, null);
        this.f24367a = f0Var;
        f0Var.U0(z9.b.f24358a.c().a(this.f24372f, this.f24367a, w(), N(), g(), z10));
        f0 f0Var2 = this.f24367a;
        f0Var2.c1(f0Var2);
    }

    protected ea.a g() {
        ea.a.C0159a c0159a = ea.a.C0159a.f9703a;
        if (c0159a == null) {
            a(3);
        }
        return c0159a;
    }

    public ca.e h() {
        return q("Any");
    }

    public c1 i() {
        c1 c1VarW = h().w();
        if (c1VarW == null) {
            a(51);
        }
        return c1VarW;
    }

    public ca.e j() {
        return q("Array");
    }

    public r0 k(r0 r0Var) {
        if (r0Var == null) {
            a(68);
        }
        r0 r0VarL = l(r0Var);
        if (r0VarL != null) {
            return r0VarL;
        }
        throw new IllegalStateException("not array: " + r0Var);
    }

    public r0 l(r0 r0Var) {
        r0 r0VarB;
        if (r0Var == null) {
            a(70);
        }
        if (d0(r0Var)) {
            if (r0Var.R0().size() != 1) {
                return null;
            }
            return ((a2) r0Var.R0().get(0)).getType();
        }
        r0 r0VarN = i2.n(r0Var);
        r0 r0Var2 = (r0) ((e) this.f24369c.b()).f24380c.get(r0VarN);
        if (r0Var2 != null) {
            return r0Var2;
        }
        h0 h0VarI = kb.i.i(r0VarN);
        if (h0VarI == null || (r0VarB = B(r0VarN, h0VarI)) == null) {
            return null;
        }
        return r0VarB;
    }

    public c1 m(m2 m2Var, r0 r0Var) {
        if (m2Var == null) {
            a(82);
        }
        if (r0Var == null) {
            a(83);
        }
        c1 c1VarN = n(m2Var, r0Var, da.h.f9348e.b());
        if (c1VarN == null) {
            a(84);
        }
        return c1VarN;
    }

    public c1 n(m2 m2Var, r0 r0Var, da.h hVar) {
        if (m2Var == null) {
            a(78);
        }
        if (r0Var == null) {
            a(79);
        }
        if (hVar == null) {
            a(80);
        }
        c1 c1VarH = u0.h(r1.b(hVar), j(), Collections.singletonList(new c2(m2Var, r0Var)));
        if (c1VarH == null) {
            a(81);
        }
        return c1VarH;
    }

    public c1 o() {
        c1 c1VarS = S(l.BOOLEAN);
        if (c1VarS == null) {
            a(64);
        }
        return c1VarS;
    }

    public ca.e p(gb.c cVar) {
        if (cVar == null) {
            a(12);
        }
        ca.e eVarD = ca.s.d(s(), cVar, ka.d.FROM_BUILTINS);
        if (eVarD == null) {
            a(13);
        }
        return eVarD;
    }

    public f0 s() {
        if (this.f24367a == null) {
            this.f24367a = (f0) this.f24368b.b();
        }
        f0 f0Var = this.f24367a;
        if (f0Var == null) {
            a(7);
        }
        return f0Var;
    }

    public rb.k t() {
        rb.k kVarU = s().z0(o.B).u();
        if (kVarU == null) {
            a(11);
        }
        return kVarU;
    }

    public c1 u() {
        c1 c1VarS = S(l.BYTE);
        if (c1VarS == null) {
            a(57);
        }
        return c1VarS;
    }

    public c1 v() {
        c1 c1VarS = S(l.CHAR);
        if (c1VarS == null) {
            a(63);
        }
        return c1VarS;
    }

    protected Iterable w() {
        List listSingletonList = Collections.singletonList(new aa.a(this.f24372f, s()));
        if (listSingletonList == null) {
            a(5);
        }
        return listSingletonList;
    }

    public ca.e x() {
        ca.e eVarP = p(o.a.X);
        if (eVarP == null) {
            a(35);
        }
        return eVarP;
    }

    public ca.e y() {
        return q("Comparable");
    }

    public c1 z() {
        c1 c1VarJ = J();
        if (c1VarJ == null) {
            a(53);
        }
        return c1VarJ;
    }
}

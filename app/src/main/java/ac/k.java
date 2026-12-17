package ac;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'IMPLICIT_RETURN_TYPE_FOR_PROPERTY_ACCESSOR' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum k {
    /* JADX INFO: renamed from: r, reason: collision with root package name */
    UNRESOLVED_TYPE("Unresolved type for %s", true),
    /* JADX INFO: renamed from: s, reason: collision with root package name */
    UNRESOLVED_TYPE_PARAMETER_TYPE("Unresolved type parameter type", true),
    /* JADX INFO: renamed from: t, reason: collision with root package name */
    UNRESOLVED_CLASS_TYPE("Unresolved class %s", true),
    /* JADX INFO: renamed from: u, reason: collision with root package name */
    UNRESOLVED_JAVA_CLASS("Unresolved java class %s", true),
    /* JADX INFO: renamed from: v, reason: collision with root package name */
    UNRESOLVED_DECLARATION("Unresolved declaration %s", true),
    /* JADX INFO: renamed from: w, reason: collision with root package name */
    UNRESOLVED_KCLASS_CONSTANT_VALUE("Unresolved type for %s (arrayDimensions=%s)", true),
    /* JADX INFO: renamed from: x, reason: collision with root package name */
    UNRESOLVED_TYPE_ALIAS("Unresolved type alias %s", false, 2, null),
    /* JADX INFO: renamed from: y, reason: collision with root package name */
    RETURN_TYPE("Return type for %s cannot be resolved", false, 2, null),
    /* JADX INFO: renamed from: z, reason: collision with root package name */
    RETURN_TYPE_FOR_FUNCTION("Return type for function cannot be resolved", false, 2, null),
    RETURN_TYPE_FOR_PROPERTY("Return type for property %s cannot be resolved", false, 2, null),
    RETURN_TYPE_FOR_CONSTRUCTOR("Return type for constructor %s cannot be resolved", false, 2, null),
    IMPLICIT_RETURN_TYPE_FOR_FUNCTION("Implicit return type for function %s cannot be resolved", false, 2, null),
    IMPLICIT_RETURN_TYPE_FOR_PROPERTY("Implicit return type for property %s cannot be resolved", false, 2, null),
    IMPLICIT_RETURN_TYPE_FOR_PROPERTY_ACCESSOR("Implicit return type for property accessor %s cannot be resolved", false, 2, null),
    ERROR_TYPE_FOR_DESTRUCTURING_COMPONENT("%s() return type", false, 2, null),
    RECURSIVE_TYPE("Recursive type", false, 2, null),
    RECURSIVE_TYPE_ALIAS("Recursive type alias %s", false, 2, null),
    RECURSIVE_ANNOTATION_TYPE("Recursive annotation's type", false, 2, null),
    CYCLIC_UPPER_BOUNDS("Cyclic upper bounds", false, 2, null),
    CYCLIC_SUPERTYPES("Cyclic supertypes", false, 2, null),
    UNINFERRED_LAMBDA_CONTEXT_RECEIVER_TYPE("Cannot infer a lambda context receiver type", false, 2, null),
    UNINFERRED_LAMBDA_PARAMETER_TYPE("Cannot infer a lambda parameter type", false, 2, null),
    UNINFERRED_TYPE_VARIABLE("Cannot infer a type variable %s", false, 2, null),
    RESOLUTION_ERROR_TYPE("Resolution error type (%s)", false, 2, null),
    ERROR_EXPECTED_TYPE("Error expected type", false, 2, null),
    ERROR_DATA_FLOW_TYPE("Error type for data flow", false, 2, null),
    ERROR_WHILE_RECONSTRUCTING_BARE_TYPE("Failed to reconstruct type %s", false, 2, null),
    UNABLE_TO_SUBSTITUTE_TYPE("Unable to substitute type (%s)", false, 2, null),
    DONT_CARE("Special DONT_CARE type", false, 2, null),
    STUB_TYPE("Stub type %s", false, 2, null),
    FUNCTION_PLACEHOLDER_TYPE("Function placeholder type (arguments: %s)", false, 2, null),
    TYPE_FOR_COMPILER_EXCEPTION("Error type for a compiler exception while analyzing %s", false, 2, null),
    ERROR_FLEXIBLE_TYPE("Error java flexible type with id %s. (%s..%s)", false, 2, null),
    ERROR_RAW_TYPE("Error raw type %s", false, 2, null),
    TYPE_WITH_MISMATCHED_TYPE_ARGUMENTS_AND_PARAMETERS("Inconsistent type %s (parameters.size = %s, arguments.size = %s)", false, 2, null),
    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    ILLEGAL_TYPE_RANGE_FOR_DYNAMIC("Illegal type range for dynamic type %s..%s", false, 2, null),
    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER("Unknown type parameter %s. Please try recompiling module containing \"%s\"", false, 2, null),
    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME("Couldn't deserialize type parameter %s in %s", false, 2, null),
    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    INCONSISTENT_SUSPEND_FUNCTION("Inconsistent suspend function type in metadata with constructor %s", false, 2, null),
    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    UNEXPECTED_FLEXIBLE_TYPE_ID("Unexpected id of a flexible type %s. (%s..%s)", false, 2, null),
    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    UNKNOWN_TYPE("Unknown type", false, 2, null),
    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    NO_TYPE_SPECIFIED("No type specified for %s", false, 2, null),
    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    NO_TYPE_FOR_LOOP_RANGE("Loop range has no type", false, 2, null),
    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    NO_TYPE_FOR_LOOP_PARAMETER("Loop parameter has no type", false, 2, null),
    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    MISSED_TYPE_FOR_PARAMETER("Missed a type for a value parameter %s", false, 2, null),
    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER("Missed a type argument for a type parameter %s", false, 2, null),
    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    PARSE_ERROR_ARGUMENT("Error type for parse error argument %s", false, 2, null),
    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    STAR_PROJECTION_IN_CALL("Error type for star projection directly passing as a call type argument", false, 2, null),
    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    PROHIBITED_DYNAMIC_TYPE("Dynamic type in a not allowed context", false, 2, null),
    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    NOT_ANNOTATION_TYPE_IN_ANNOTATION_CONTEXT("Not an annotation type %s in the annotation context", false, 2, null),
    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    UNIT_RETURN_TYPE_FOR_INC_DEC("Unit type returned by inc or dec", false, 2, null),
    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    RETURN_NOT_ALLOWED("Return not allowed", false, 2, null),
    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    UNRESOLVED_PARCEL_TYPE("Unresolved 'Parcel' type", true),
    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    KAPT_ERROR_TYPE("Kapt error type", false, 2, null),
    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    SYNTHETIC_ELEMENT_ERROR_TYPE("Error type for synthetic element", false, 2, null),
    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    AD_HOC_ERROR_TYPE_FOR_LIGHTER_CLASSES_RESOLVE("Error type in ad hoc resolve for lighter classes", false, 2, null),
    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    ERROR_EXPRESSION_TYPE("Error expression type", false, 2, null),
    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    ERROR_RECEIVER_TYPE("Error receiver type for %s", false, 2, null),
    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    ERROR_CONSTANT_VALUE("Error constant value %s", false, 2, null),
    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    EMPTY_CALLABLE_REFERENCE("Empty callable reference", false, 2, null),
    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    UNSUPPORTED_CALLABLE_REFERENCE_TYPE("Unsupported callable reference type %s", false, 2, null),
    TYPE_FOR_DELEGATION("Error delegation type for %s", false, 2, null),
    UNAVAILABLE_TYPE_FOR_DECLARATION("Type is unavailable for declaration %s", false, 2, null),
    ERROR_TYPE_PARAMETER("Error type parameter", false, 2, null),
    ERROR_TYPE_PROJECTION("Error type projection", false, 2, null),
    ERROR_SUPER_TYPE("Error super type", false, 2, null),
    SUPER_TYPE_FOR_ERROR_TYPE("Supertype of error type %s", false, 2, null),
    ERROR_PROPERTY_TYPE("Error property type", false, 2, null),
    ERROR_CLASS("Error class", false, 2, null),
    TYPE_FOR_ERROR_TYPE_CONSTRUCTOR("Type for error type constructor (%s)", false, 2, null),
    INTERSECTION_OF_ERROR_TYPES("Intersection of error types %s", false, 2, null),
    CANNOT_COMPUTE_ERASED_BOUND("Cannot compute erased upper bound of a type parameter %s", false, 2, null),
    NOT_FOUND_UNSIGNED_TYPE("Unsigned type %s not found", false, 2, null),
    ERROR_ENUM_TYPE("Not found the corresponding enum class for given enum entry %s.%s", false, 2, null),
    NO_RECORDED_TYPE("Not found recorded type for %s", false, 2, null),
    NOT_FOUND_DESCRIPTOR_FOR_FUNCTION("Descriptor not found for function %s", false, 2, null),
    NOT_FOUND_DESCRIPTOR_FOR_CLASS("Cannot build class type, descriptor not found for builder %s", false, 2, null),
    NOT_FOUND_DESCRIPTOR_FOR_TYPE_PARAMETER("Cannot build type parameter type, descriptor not found for builder %s", false, 2, null),
    UNMAPPED_ANNOTATION_TARGET_TYPE("Type for unmapped Java annotation target to Kotlin one", false, 2, null),
    UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT("Unknown type for an array element of a java annotation argument", false, 2, null),
    NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION("No fqName for annotation %s", false, 2, null),
    NOT_FOUND_FQNAME("No fqName for %s", false, 2, null),
    TYPE_FOR_GENERATED_ERROR_EXPRESSION("Type for generated error expression", false, 2, null);

    public static final k f963r = UNRESOLVED_TYPE;
    public static final k f965s = UNRESOLVED_TYPE_PARAMETER_TYPE;
    public static final k f967t = UNRESOLVED_CLASS_TYPE;
    public static final k f969u = UNRESOLVED_JAVA_CLASS;
    public static final k f971v = UNRESOLVED_DECLARATION;
    public static final k f973w = UNRESOLVED_KCLASS_CONSTANT_VALUE;
    public static final k f975x = UNRESOLVED_TYPE_ALIAS;
    public static final k f977y = RETURN_TYPE;
    public static final k f979z = RETURN_TYPE_FOR_FUNCTION;
    public static final k A = RETURN_TYPE_FOR_PROPERTY;
    public static final k B = RETURN_TYPE_FOR_CONSTRUCTOR;
    public static final k C = IMPLICIT_RETURN_TYPE_FOR_FUNCTION;
    public static final k D = IMPLICIT_RETURN_TYPE_FOR_PROPERTY;
    public static final k E = IMPLICIT_RETURN_TYPE_FOR_PROPERTY_ACCESSOR;
    public static final k F = ERROR_TYPE_FOR_DESTRUCTURING_COMPONENT;
    public static final k G = RECURSIVE_TYPE;
    public static final k H = RECURSIVE_TYPE_ALIAS;
    public static final k I = RECURSIVE_ANNOTATION_TYPE;
    public static final k J = CYCLIC_UPPER_BOUNDS;
    public static final k K = CYCLIC_SUPERTYPES;
    public static final k L = UNINFERRED_LAMBDA_CONTEXT_RECEIVER_TYPE;
    public static final k M = UNINFERRED_LAMBDA_PARAMETER_TYPE;
    public static final k N = UNINFERRED_TYPE_VARIABLE;
    public static final k O = RESOLUTION_ERROR_TYPE;
    public static final k P = ERROR_EXPECTED_TYPE;
    public static final k Q = ERROR_DATA_FLOW_TYPE;
    public static final k R = ERROR_WHILE_RECONSTRUCTING_BARE_TYPE;
    public static final k S = UNABLE_TO_SUBSTITUTE_TYPE;
    public static final k T = DONT_CARE;
    public static final k U = STUB_TYPE;
    public static final k V = FUNCTION_PLACEHOLDER_TYPE;
    public static final k W = TYPE_FOR_COMPILER_EXCEPTION;
    public static final k X = ERROR_FLEXIBLE_TYPE;
    public static final k Y = ERROR_RAW_TYPE;
    public static final k Z = TYPE_WITH_MISMATCHED_TYPE_ARGUMENTS_AND_PARAMETERS;
    public static final k f946a0 = ILLEGAL_TYPE_RANGE_FOR_DYNAMIC;
    public static final k f947b0 = CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER;
    public static final k f948c0 = CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME;
    public static final k f949d0 = INCONSISTENT_SUSPEND_FUNCTION;
    public static final k f950e0 = UNEXPECTED_FLEXIBLE_TYPE_ID;
    public static final k f951f0 = UNKNOWN_TYPE;
    public static final k f952g0 = NO_TYPE_SPECIFIED;
    public static final k f953h0 = NO_TYPE_FOR_LOOP_RANGE;
    public static final k f954i0 = NO_TYPE_FOR_LOOP_PARAMETER;
    public static final k f955j0 = MISSED_TYPE_FOR_PARAMETER;
    public static final k f956k0 = MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER;
    public static final k f957l0 = PARSE_ERROR_ARGUMENT;
    public static final k f958m0 = STAR_PROJECTION_IN_CALL;
    public static final k f959n0 = PROHIBITED_DYNAMIC_TYPE;
    public static final k f960o0 = NOT_ANNOTATION_TYPE_IN_ANNOTATION_CONTEXT;
    public static final k f961p0 = UNIT_RETURN_TYPE_FOR_INC_DEC;
    public static final k f962q0 = RETURN_NOT_ALLOWED;
    public static final k f964r0 = UNRESOLVED_PARCEL_TYPE;
    public static final k f966s0 = KAPT_ERROR_TYPE;
    public static final k f968t0 = SYNTHETIC_ELEMENT_ERROR_TYPE;
    public static final k f970u0 = AD_HOC_ERROR_TYPE_FOR_LIGHTER_CLASSES_RESOLVE;
    public static final k f972v0 = ERROR_EXPRESSION_TYPE;
    public static final k f974w0 = ERROR_RECEIVER_TYPE;
    public static final k f976x0 = ERROR_CONSTANT_VALUE;
    public static final k f978y0 = EMPTY_CALLABLE_REFERENCE;
    public static final k f980z0 = UNSUPPORTED_CALLABLE_REFERENCE_TYPE;
    public static final k A0 = TYPE_FOR_DELEGATION;
    public static final k B0 = UNAVAILABLE_TYPE_FOR_DECLARATION;
    public static final k C0 = ERROR_TYPE_PARAMETER;
    public static final k D0 = ERROR_TYPE_PROJECTION;
    public static final k E0 = ERROR_SUPER_TYPE;
    public static final k F0 = SUPER_TYPE_FOR_ERROR_TYPE;
    public static final k G0 = ERROR_PROPERTY_TYPE;
    public static final k H0 = ERROR_CLASS;
    public static final k I0 = TYPE_FOR_ERROR_TYPE_CONSTRUCTOR;
    public static final k J0 = INTERSECTION_OF_ERROR_TYPES;
    public static final k K0 = CANNOT_COMPUTE_ERASED_BOUND;
    public static final k L0 = NOT_FOUND_UNSIGNED_TYPE;
    public static final k M0 = ERROR_ENUM_TYPE;
    public static final k N0 = NO_RECORDED_TYPE;
    public static final k O0 = NOT_FOUND_DESCRIPTOR_FOR_FUNCTION;
    public static final k P0 = NOT_FOUND_DESCRIPTOR_FOR_CLASS;
    public static final k Q0 = NOT_FOUND_DESCRIPTOR_FOR_TYPE_PARAMETER;
    public static final k R0 = UNMAPPED_ANNOTATION_TARGET_TYPE;
    public static final k S0 = UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT;
    public static final k T0 = NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION;
    public static final k U0 = NOT_FOUND_FQNAME;
    public static final k V0 = TYPE_FOR_GENERATED_ERROR_EXPRESSION;

    private static final /* synthetic */ k[] W0;
    private static final /* synthetic */ f9.a X0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f981p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f982q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */

    /* JADX INFO: renamed from: s, reason: collision with root package name */

    /* JADX INFO: renamed from: t, reason: collision with root package name */

    /* JADX INFO: renamed from: u, reason: collision with root package name */

    /* JADX INFO: renamed from: v, reason: collision with root package name */

    /* JADX INFO: renamed from: w, reason: collision with root package name */

    /* JADX INFO: renamed from: x, reason: collision with root package name */

    /* JADX INFO: renamed from: y, reason: collision with root package name */

    /* JADX INFO: renamed from: z, reason: collision with root package name */

    /* JADX INFO: renamed from: a0, reason: collision with root package name */

    /* JADX INFO: renamed from: b0, reason: collision with root package name */

    /* JADX INFO: renamed from: d0, reason: collision with root package name */

    /* JADX INFO: renamed from: e0, reason: collision with root package name */

    /* JADX INFO: renamed from: f0, reason: collision with root package name */

    /* JADX INFO: renamed from: g0, reason: collision with root package name */

    /* JADX INFO: renamed from: h0, reason: collision with root package name */

    /* JADX INFO: renamed from: i0, reason: collision with root package name */

    /* JADX INFO: renamed from: j0, reason: collision with root package name */

    /* JADX INFO: renamed from: l0, reason: collision with root package name */

    /* JADX INFO: renamed from: m0, reason: collision with root package name */

    /* JADX INFO: renamed from: n0, reason: collision with root package name */

    /* JADX INFO: renamed from: o0, reason: collision with root package name */

    /* JADX INFO: renamed from: p0, reason: collision with root package name */

    /* JADX INFO: renamed from: q0, reason: collision with root package name */

    /* JADX INFO: renamed from: r0, reason: collision with root package name */

    /* JADX INFO: renamed from: s0, reason: collision with root package name */

    /* JADX INFO: renamed from: t0, reason: collision with root package name */

    /* JADX INFO: renamed from: v0, reason: collision with root package name */

    /* JADX INFO: renamed from: w0, reason: collision with root package name */

    /* JADX INFO: renamed from: x0, reason: collision with root package name */

    /* JADX INFO: renamed from: y0, reason: collision with root package name */

    /* JADX INFO: renamed from: z0, reason: collision with root package name */

    static {
        k[] kVarArrA = a();
        W0 = kVarArrA;
        X0 = f9.b.a(kVarArrA);
    }

    private k(String str2, boolean z10) {
        this.f981p = str2;
        this.f982q = z10;
    }

    private static final /* synthetic */ k[] a() {
        return new k[]{UNRESOLVED_TYPE, UNRESOLVED_TYPE_PARAMETER_TYPE, UNRESOLVED_CLASS_TYPE, UNRESOLVED_JAVA_CLASS, UNRESOLVED_DECLARATION, UNRESOLVED_KCLASS_CONSTANT_VALUE, UNRESOLVED_TYPE_ALIAS, RETURN_TYPE, RETURN_TYPE_FOR_FUNCTION, RETURN_TYPE_FOR_PROPERTY, RETURN_TYPE_FOR_CONSTRUCTOR, IMPLICIT_RETURN_TYPE_FOR_FUNCTION, IMPLICIT_RETURN_TYPE_FOR_PROPERTY, IMPLICIT_RETURN_TYPE_FOR_PROPERTY_ACCESSOR, ERROR_TYPE_FOR_DESTRUCTURING_COMPONENT, RECURSIVE_TYPE, RECURSIVE_TYPE_ALIAS, RECURSIVE_ANNOTATION_TYPE, CYCLIC_UPPER_BOUNDS, CYCLIC_SUPERTYPES, UNINFERRED_LAMBDA_CONTEXT_RECEIVER_TYPE, UNINFERRED_LAMBDA_PARAMETER_TYPE, UNINFERRED_TYPE_VARIABLE, RESOLUTION_ERROR_TYPE, ERROR_EXPECTED_TYPE, ERROR_DATA_FLOW_TYPE, ERROR_WHILE_RECONSTRUCTING_BARE_TYPE, UNABLE_TO_SUBSTITUTE_TYPE, DONT_CARE, STUB_TYPE, FUNCTION_PLACEHOLDER_TYPE, TYPE_FOR_COMPILER_EXCEPTION, ERROR_FLEXIBLE_TYPE, ERROR_RAW_TYPE, TYPE_WITH_MISMATCHED_TYPE_ARGUMENTS_AND_PARAMETERS, ILLEGAL_TYPE_RANGE_FOR_DYNAMIC, CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER, CANNOT_LOAD_DESERIALIZE_TYPE_PARAMETER_BY_NAME, INCONSISTENT_SUSPEND_FUNCTION, UNEXPECTED_FLEXIBLE_TYPE_ID, UNKNOWN_TYPE, NO_TYPE_SPECIFIED, NO_TYPE_FOR_LOOP_RANGE, NO_TYPE_FOR_LOOP_PARAMETER, MISSED_TYPE_FOR_PARAMETER, MISSED_TYPE_ARGUMENT_FOR_TYPE_PARAMETER, PARSE_ERROR_ARGUMENT, STAR_PROJECTION_IN_CALL, PROHIBITED_DYNAMIC_TYPE, NOT_ANNOTATION_TYPE_IN_ANNOTATION_CONTEXT, UNIT_RETURN_TYPE_FOR_INC_DEC, RETURN_NOT_ALLOWED, UNRESOLVED_PARCEL_TYPE, KAPT_ERROR_TYPE, SYNTHETIC_ELEMENT_ERROR_TYPE, AD_HOC_ERROR_TYPE_FOR_LIGHTER_CLASSES_RESOLVE, ERROR_EXPRESSION_TYPE, ERROR_RECEIVER_TYPE, ERROR_CONSTANT_VALUE, EMPTY_CALLABLE_REFERENCE, UNSUPPORTED_CALLABLE_REFERENCE_TYPE, TYPE_FOR_DELEGATION, UNAVAILABLE_TYPE_FOR_DECLARATION, ERROR_TYPE_PARAMETER, ERROR_TYPE_PROJECTION, ERROR_SUPER_TYPE, SUPER_TYPE_FOR_ERROR_TYPE, ERROR_PROPERTY_TYPE, ERROR_CLASS, TYPE_FOR_ERROR_TYPE_CONSTRUCTOR, INTERSECTION_OF_ERROR_TYPES, CANNOT_COMPUTE_ERASED_BOUND, NOT_FOUND_UNSIGNED_TYPE, ERROR_ENUM_TYPE, NO_RECORDED_TYPE, NOT_FOUND_DESCRIPTOR_FOR_FUNCTION, NOT_FOUND_DESCRIPTOR_FOR_CLASS, NOT_FOUND_DESCRIPTOR_FOR_TYPE_PARAMETER, UNMAPPED_ANNOTATION_TARGET_TYPE, UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, NOT_FOUND_FQNAME_FOR_JAVA_ANNOTATION, NOT_FOUND_FQNAME, TYPE_FOR_GENERATED_ERROR_EXPRESSION};
    }
    public final String f() {
        return this.f981p;
    }

    public final boolean g() {
        return this.f982q;
    }

    /* synthetic */ k(String str2, boolean z10, int i11, m9.k kVar) {
        this(str2, (i11 & 2) != 0 ? false : z10);
    }
}

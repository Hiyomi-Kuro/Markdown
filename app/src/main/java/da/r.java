package da;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import y8.c0;
import z8.p0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public enum r {
    CLASS("class", false, 2, null),
    ANNOTATION_CLASS("annotation class", false, 2, null),
    TYPE_PARAMETER("type parameter", false),
    PROPERTY("property", false, 2, null),
    FIELD("field", false, 2, null),
    LOCAL_VARIABLE("local variable", false, 2, null),
    VALUE_PARAMETER("value parameter", false, 2, null),
    CONSTRUCTOR("constructor", false, 2, null),
    FUNCTION("function", false, 2, null),
    PROPERTY_GETTER("getter", false, 2, null),
    PROPERTY_SETTER("setter", false, 2, null),
    TYPE("type usage", false),
    EXPRESSION("expression", false),
    FILE("file", false),
    TYPEALIAS("typealias", false),
    TYPE_PROJECTION("type projection", false),
    STAR_PROJECTION("star projection", false),
    PROPERTY_PARAMETER("property constructor parameter", false),
    CLASS_ONLY("class", false),
    OBJECT("object", false),
    STANDALONE_OBJECT("standalone object", false),
    COMPANION_OBJECT("companion object", false),
    INTERFACE("interface", false),
    ENUM_CLASS("enum class", false),
    ENUM_ENTRY("enum entry", false),
    LOCAL_CLASS("local class", false),
    LOCAL_FUNCTION("local function", false),
    MEMBER_FUNCTION("member function", false),
    TOP_LEVEL_FUNCTION("top level function", false),
    MEMBER_PROPERTY("member property", false),
    MEMBER_PROPERTY_WITH_BACKING_FIELD("member property with backing field", false),
    MEMBER_PROPERTY_WITH_DELEGATE("member property with delegate", false),
    MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE("member property without backing field or delegate", false),
    TOP_LEVEL_PROPERTY("top level property", false),
    TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD("top level property with backing field", false),
    TOP_LEVEL_PROPERTY_WITH_DELEGATE("top level property with delegate", false),
    TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE("top level property without backing field or delegate", false),
    BACKING_FIELD("backing field", false, 2, null),
    INITIALIZER("initializer", false),
    DESTRUCTURING_DECLARATION("destructuring declaration", false),
    LAMBDA_EXPRESSION("lambda expression", false),
    ANONYMOUS_FUNCTION("anonymous function", false),
    OBJECT_LITERAL("object literal", false);

    private static final List A;
    private static final List B;
    private static final List C;
    private static final List D;
    private static final List E;
    private static final List F;
    private static final List G;
    private static final Map H;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Set f9390t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final Set f9392u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final List f9394v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final List f9396w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final List f9398x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final List f9400y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final List f9402z;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final String f9404p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f9405q;
    private static final /* synthetic */ f9.a A0 = f9.b.a(a());

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f9386r = new a(null);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final HashMap f9388s = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    static {
        for (r rVar : (java.lang.Iterable<r>) f()) {
            f9388s.put(rVar.name(), rVar);
        }
        f9.a aVarF = f();
        ArrayList arrayList = new ArrayList();
        for (Object obj : aVarF) {
            if (((r) obj).f9405q) {
                arrayList.add(obj);
            }
        }
        f9390t = u.N0(arrayList);
        f9392u = u.N0(f());
        r rVar2 = CLASS;
        f9394v = u.o(ANNOTATION_CLASS, rVar2);
        f9396w = u.o(LOCAL_CLASS, rVar2);
        f9398x = u.o(CLASS_ONLY, rVar2);
        r rVar3 = OBJECT;
        f9400y = u.o(COMPANION_OBJECT, rVar3, rVar2);
        f9402z = u.o(STANDALONE_OBJECT, rVar3, rVar2);
        A = u.o(INTERFACE, rVar2);
        B = u.o(ENUM_CLASS, rVar2);
        r rVar4 = PROPERTY;
        r rVar5 = FIELD;
        C = u.o(ENUM_ENTRY, rVar4, rVar5);
        r rVar6 = PROPERTY_SETTER;
        D = u.e(rVar6);
        r rVar7 = PROPERTY_GETTER;
        E = u.e(rVar7);
        F = u.e(FUNCTION);
        r rVar8 = FILE;
        G = u.e(rVar8);
        e eVar = e.CONSTRUCTOR_PARAMETER;
        r rVar9 = VALUE_PARAMETER;
        H = p0.l(c0.a(eVar, rVar9), c0.a(e.FIELD, rVar5), c0.a(e.PROPERTY, rVar4), c0.a(e.FILE, rVar8), c0.a(e.PROPERTY_GETTER, rVar7), c0.a(e.PROPERTY_SETTER, rVar6), c0.a(e.RECEIVER, rVar9), c0.a(e.SETTER_PARAMETER, rVar9), c0.a(e.PROPERTY_DELEGATE_FIELD, rVar5));
    }

    r(String str, boolean z10) {
        this.f9404p = str;
        this.f9405q = z10;
    }

    public static f9.a f() {
        return A0;
    }

    /* synthetic */ r(String str, boolean z10, int i10, m9.k kVar) {
        this(str, (i10 & 2) != 0 ? true : z10);
    }

    /* JADX INFO: restored Kotlin $values() accessor (R938); DEX: private static final synthetic a()[Lda/r; */
    private static final /* synthetic */ r[] a() {
        return new r[]{CLASS, ANNOTATION_CLASS, TYPE_PARAMETER, PROPERTY, FIELD, LOCAL_VARIABLE, VALUE_PARAMETER, CONSTRUCTOR, FUNCTION, PROPERTY_GETTER, PROPERTY_SETTER, TYPE, EXPRESSION, FILE, TYPEALIAS, TYPE_PROJECTION, STAR_PROJECTION, PROPERTY_PARAMETER, CLASS_ONLY, OBJECT, STANDALONE_OBJECT, COMPANION_OBJECT, INTERFACE, ENUM_CLASS, ENUM_ENTRY, LOCAL_CLASS, LOCAL_FUNCTION, MEMBER_FUNCTION, TOP_LEVEL_FUNCTION, MEMBER_PROPERTY, MEMBER_PROPERTY_WITH_BACKING_FIELD, MEMBER_PROPERTY_WITH_DELEGATE, MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE, TOP_LEVEL_PROPERTY, TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD, TOP_LEVEL_PROPERTY_WITH_DELEGATE, TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE, BACKING_FIELD, INITIALIZER, DESTRUCTURING_DECLARATION, LAMBDA_EXPRESSION, ANONYMOUS_FUNCTION, OBJECT_LITERAL};
    }
}

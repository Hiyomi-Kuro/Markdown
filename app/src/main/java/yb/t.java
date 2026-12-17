package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f23985a = {m9.p0.g(new m9.g0(t.class, "annotationsAttribute", "getAnnotationsAttribute(Lorg/jetbrains/kotlin/types/TypeAttributes;)Lorg/jetbrains/kotlin/types/AnnotationsTypeAttribute;", 1))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final p9.c f23986b;

    static {
        fc.n nVarD = q1.f23977q.d(m9.p0.b(s.class));
        m9.t.c(nVarD, "null cannot be cast to non-null type kotlin.properties.ReadOnlyProperty<org.jetbrains.kotlin.types.TypeAttributes, T of org.jetbrains.kotlin.types.TypeAttributes.Companion.attributeAccessor?>");
        f23986b = nVarD;
    }

    public static final da.h a(q1 q1Var) {
        da.h hVarE;
        m9.t.e(q1Var, "<this>");
        s sVarB = b(q1Var);
        return (sVarB == null || (hVarE = sVarB.e()) == null) ? da.h.f9348e.b() : hVarE;
    }

    public static final s b(q1 q1Var) {
        m9.t.e(q1Var, "<this>");
        return (s) f23986b.a(q1Var, f23985a[0]);
    }
}

package vb;

import ib.g;
import ib.i;
import lc.p;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends tb.a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a f20895r = new a();

    private static g createGenerator() {
        g gVar = g.d();
        cb.b.a(gVar);
        t.d(gVar, "apply(...)");
        return gVar;
    }

    private static i.f checked(i.f value, String parameter) {
        t.d(value, parameter);
        return value;
    }

    private a() {
        super(createGenerator(),
                checked(cb.b.f7225a, "packageFqName"),
                checked(cb.b.f7227c, "constructorAnnotation"),
                checked(cb.b.f7226b, "classAnnotation"),
                checked(cb.b.f7228d, "functionAnnotation"),
                null,
                checked(cb.b.f7229e, "propertyAnnotation"),
                checked(cb.b.f7230f, "propertyGetterAnnotation"),
                checked(cb.b.f7231g, "propertySetterAnnotation"),
                null,
                null,
                null,
                checked(cb.b.f7233i, "enumEntryAnnotation"),
                checked(cb.b.f7232h, "compileTimeValue"),
                checked(cb.b.f7234j, "parameterAnnotation"),
                checked(cb.b.f7235k, "typeAnnotation"),
                checked(cb.b.f7236l, "typeParameterAnnotation"));
    }

    private final String s(gb.c cVar) {
        if (cVar.c()) {
            return "default-package";
        }
        String strF = cVar.f().f();
        t.d(strF, "asString(...)");
        return strF;
    }

    public final String q(gb.c cVar) {
        t.e(cVar, "fqName");
        return s(cVar) + ".kotlin_builtins";
    }

    public final String r(gb.c cVar) {
        t.e(cVar, "fqName");
        return p.H(cVar.a(), '.', '/', false, 4, null) + '/' + q(cVar);
    }
}

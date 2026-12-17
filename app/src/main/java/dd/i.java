package dd;

import ed.o0;
import ed.r0;
import m9.p0;
import m9.u0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ad.f f9507a = cd.c0.a("kotlinx.serialization.json.JsonUnquotedLiteral", zc.a.y(u0.f14430a));

    public static final c0 a(String str) {
        return str == null ? x.INSTANCE : new t(str, true, null, 4, null);
    }

    private static final Void b(h hVar, String str) {
        throw new IllegalArgumentException("Element " + p0.b(hVar.getClass()) + " is not a " + str);
    }

    public static final Boolean c(c0 c0Var) {
        m9.t.e(c0Var, "<this>");
        return r0.d(c0Var.e());
    }

    public static final String d(c0 c0Var) {
        m9.t.e(c0Var, "<this>");
        if (c0Var instanceof x) {
            return null;
        }
        return c0Var.e();
    }

    public static final double e(c0 c0Var) {
        m9.t.e(c0Var, "<this>");
        return Double.parseDouble(c0Var.e());
    }

    public static final float f(c0 c0Var) {
        m9.t.e(c0Var, "<this>");
        return Float.parseFloat(c0Var.e());
    }

    public static final c0 g(h hVar) {
        m9.t.e(hVar, "<this>");
        c0 c0Var = hVar instanceof c0 ? (c0) hVar : null;
        if (c0Var != null) {
            return c0Var;
        }
        b(hVar, "JsonPrimitive");
        throw new y8.k();
    }

    public static final ad.f h() {
        return f9507a;
    }

    public static final long i(c0 c0Var) {
        m9.t.e(c0Var, "<this>");
        return new o0(c0Var.e()).p();
    }
}

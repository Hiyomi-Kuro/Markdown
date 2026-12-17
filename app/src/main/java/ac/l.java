package ac;

import ca.h0;
import ca.y0;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import m9.t;
import yb.r0;
import yb.u1;
import z8.u;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f983a = new l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final h0 f984b = e.f916p;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final a f985c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final r0 f986d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final r0 f987e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final y0 f988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set f989g;

    static {
        String str = String.format(b.ERROR_CLASS.f(), Arrays.copyOf(new Object[]{"unknown class"}, 1));
        t.d(str, "format(...)");
        gb.f fVarO = gb.f.o(str);
        t.d(fVarO, "special(...)");
        f985c = new a(fVarO);
        f986d = d(k.K, new String[0]);
        f987e = d(k.G0, new String[0]);
        f fVar = new f();
        f988f = fVar;
        f989g = x0.c(fVar);
    }

    private l() {
    }

    public static final g a(h hVar, boolean z10, String... strArr) {
        t.e(hVar, "kind");
        t.e(strArr, "formatParams");
        return z10 ? new m(hVar, (String[]) Arrays.copyOf(strArr, strArr.length)) : new g(hVar, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final g b(h hVar, String... strArr) {
        t.e(hVar, "kind");
        t.e(strArr, "formatParams");
        return a(hVar, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final i d(k kVar, String... strArr) {
        t.e(kVar, "kind");
        t.e(strArr, "formatParams");
        return f983a.g(kVar, u.l(), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public static final boolean m(ca.m mVar) {
        if (mVar == null) {
            return false;
        }
        l lVar = f983a;
        return lVar.n(mVar) || lVar.n(mVar.b()) || mVar == f984b;
    }

    private final boolean n(ca.m mVar) {
        return mVar instanceof a;
    }

    public static final boolean o(r0 r0Var) {
        if (r0Var == null) {
            return false;
        }
        u1 u1VarT0 = r0Var.T0();
        return (u1VarT0 instanceof j) && ((j) u1VarT0).g() == k.N;
    }

    public final i c(k kVar, u1 u1Var, String... strArr) {
        t.e(kVar, "kind");
        t.e(u1Var, "typeConstructor");
        t.e(strArr, "formatParams");
        return f(kVar, u.l(), u1Var, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final j e(k kVar, String... strArr) {
        t.e(kVar, "kind");
        t.e(strArr, "formatParams");
        return new j(kVar, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final i f(k kVar, List list, u1 u1Var, String... strArr) {
        t.e(kVar, "kind");
        t.e(list, "arguments");
        t.e(u1Var, "typeConstructor");
        t.e(strArr, "formatParams");
        return new i(u1Var, b(h.ERROR_TYPE_SCOPE, u1Var.toString()), kVar, list, false, (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final i g(k kVar, List list, String... strArr) {
        t.e(kVar, "kind");
        t.e(list, "arguments");
        t.e(strArr, "formatParams");
        return f(kVar, list, e(kVar, (String[]) Arrays.copyOf(strArr, strArr.length)), (String[]) Arrays.copyOf(strArr, strArr.length));
    }

    public final a h() {
        return f985c;
    }

    public final h0 i() {
        return f984b;
    }

    public final Set j() {
        return f989g;
    }

    public final r0 k() {
        return f987e;
    }

    public final r0 l() {
        return f986d;
    }

    public final String p(r0 r0Var) {
        t.e(r0Var, "type");
        dc.d.z(r0Var);
        u1 u1VarT0 = r0Var.T0();
        t.c(u1VarT0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor");
        return ((j) u1VarT0).h(0);
    }
}

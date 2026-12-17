package qa;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final gb.c f16869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gb.c f16870b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final gb.c f16871c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final gb.c f16872d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f16873e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final gb.c[] f16874f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final l0 f16875g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final c0 f16876h;

    static {
        gb.c cVar = new gb.c("org.jspecify.nullness");
        f16869a = cVar;
        gb.c cVar2 = new gb.c("org.jspecify.annotations");
        f16870b = cVar2;
        gb.c cVar3 = new gb.c("io.reactivex.rxjava3.annotations");
        f16871c = cVar3;
        gb.c cVar4 = new gb.c("org.checkerframework.checker.nullness.compatqual");
        f16872d = cVar4;
        String strA = cVar3.a();
        f16873e = strA;
        f16874f = new gb.c[]{new gb.c(strA + ".Nullable"), new gb.c(strA + ".NonNull")};
        gb.c cVar5 = new gb.c("org.jetbrains.annotations");
        c0.a aVar = c0.f16886d;
        y8.v vVarA = y8.c0.a(cVar5, aVar.a());
        y8.v vVarA2 = y8.c0.a(new gb.c("androidx.annotation"), aVar.a());
        y8.v vVarA3 = y8.c0.a(new gb.c("android.support.annotation"), aVar.a());
        y8.v vVarA4 = y8.c0.a(new gb.c("android.annotation"), aVar.a());
        y8.v vVarA5 = y8.c0.a(new gb.c("com.android.annotations"), aVar.a());
        y8.v vVarA6 = y8.c0.a(new gb.c("org.eclipse.jdt.annotation"), aVar.a());
        y8.v vVarA7 = y8.c0.a(new gb.c("org.checkerframework.checker.nullness.qual"), aVar.a());
        y8.v vVarA8 = y8.c0.a(cVar4, aVar.a());
        y8.v vVarA9 = y8.c0.a(new gb.c("javax.annotation"), aVar.a());
        y8.v vVarA10 = y8.c0.a(new gb.c("edu.umd.cs.findbugs.annotations"), aVar.a());
        y8.v vVarA11 = y8.c0.a(new gb.c("io.reactivex.annotations"), aVar.a());
        gb.c cVar6 = new gb.c("androidx.annotation.RecentlyNullable");
        p0 p0Var = p0.WARN;
        y8.v vVarA12 = y8.c0.a(cVar6, new c0(p0Var, null, null, 4, null));
        y8.v vVarA13 = y8.c0.a(new gb.c("androidx.annotation.RecentlyNonNull"), new c0(p0Var, null, null, 4, null));
        y8.v vVarA14 = y8.c0.a(new gb.c("lombok"), aVar.a());
        y8.m mVar = new y8.m(2, 1);
        p0 p0Var2 = p0.STRICT;
        f16875g = new n0(z8.p0.l(vVarA, vVarA2, vVarA3, vVarA4, vVarA5, vVarA6, vVarA7, vVarA8, vVarA9, vVarA10, vVarA11, vVarA12, vVarA13, vVarA14, y8.c0.a(cVar, new c0(p0Var, mVar, p0Var2)), y8.c0.a(cVar2, new c0(p0Var, new y8.m(2, 1), p0Var2)), y8.c0.a(cVar3, new c0(p0Var, new y8.m(1, 8), p0Var2)), y8.c0.a(new gb.c("jakarta.annotation"), new c0(p0Var, new y8.m(2, 4), p0Var2))));
        f16876h = new c0(p0Var, null, null, 4, null);
    }

    public static final h0 a(y8.m mVar) {
        m9.t.e(mVar, "configuredKotlinVersion");
        c0 c0Var = f16876h;
        p0 p0VarC = (c0Var.d() == null || c0Var.d().compareTo(mVar) > 0) ? c0Var.c() : c0Var.b();
        return new h0(p0VarC, b(p0VarC), null, 4, null);
    }

    public static final p0 b(p0 p0Var) {
        m9.t.e(p0Var, "globalReportLevel");
        if (p0Var == p0.WARN) {
            return null;
        }
        return p0Var;
    }

    public static final p0 c(gb.c cVar, y8.m mVar) {
        m9.t.e(cVar, "annotationFqName");
        m9.t.e(mVar, "configuredKotlinVersion");
        return f(cVar, l0.f16968a.a(), mVar);
    }

    public static final gb.c d() {
        return f16870b;
    }

    public static final gb.c[] e() {
        return f16874f;
    }

    public static final p0 f(gb.c cVar, l0 l0Var, y8.m mVar) {
        m9.t.e(cVar, "annotation");
        m9.t.e(l0Var, "configuredReportLevels");
        m9.t.e(mVar, "configuredKotlinVersion");
        p0 p0Var = (p0) l0Var.a(cVar);
        if (p0Var != null) {
            return p0Var;
        }
        c0 c0Var = (c0) f16875g.a(cVar);
        if (c0Var == null) {
            return p0.IGNORE;
        }
        return (c0Var.d() == null || c0Var.d().compareTo(mVar) > 0) ? c0Var.c() : c0Var.b();
    }
}

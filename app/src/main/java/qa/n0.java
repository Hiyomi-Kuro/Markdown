package qa;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class n0 implements l0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f16974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final xb.f f16975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final xb.h f16976d;

    public n0(Map map) {
        m9.t.e(map, "states");
        this.f16974b = map;
        xb.f fVar = new xb.f("Java nullability annotation states");
        this.f16975c = fVar;
        xb.h hVarA = fVar.a(new m0(this));
        m9.t.d(hVarA, "createMemoizedFunctionWithNullableValues(...)");
        this.f16976d = hVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(n0 n0Var, gb.c cVar) {
        m9.t.b(cVar);
        return gb.e.a(cVar, n0Var.f16974b);
    }

    @Override // qa.l0
    public Object a(gb.c cVar) {
        m9.t.e(cVar, "fqName");
        return this.f16976d.m(cVar);
    }
}

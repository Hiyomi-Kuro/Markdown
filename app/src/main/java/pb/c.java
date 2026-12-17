package pb;

import ca.h;
import m9.t;
import rb.k;
import ta.j;
import ua.d0;
import xa.g;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f16552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ra.j f16553b;

    public c(j jVar, ra.j jVar2) {
        t.e(jVar, "packageFragmentProvider");
        t.e(jVar2, "javaResolverCache");
        this.f16552a = jVar;
        this.f16553b = jVar2;
    }

    public final j a() {
        return this.f16552a;
    }

    public final ca.e b(g gVar) {
        d0 d0Var;
        t.e(gVar, "javaClass");
        gb.c cVarE = gVar.e();
        if (cVarE != null && gVar.L() == xa.d0.SOURCE) {
            return this.f16553b.a(cVarE);
        }
        g gVarK = gVar.k();
        if (gVarK == null) {
            if (cVarE == null || (d0Var = (d0) u.d0(this.f16552a.b(cVarE.d()))) == null) {
                return null;
            }
            return d0Var.T0(gVar);
        }
        ca.e eVarB = b(gVarK);
        k kVarE0 = eVarB != null ? eVarB.E0() : null;
        h hVarE = kVarE0 != null ? kVarE0.e(gVar.getName(), ka.d.FROM_JAVA_LOADER) : null;
        if (hVarE instanceof ca.e) {
            return (ca.e) hVarE;
        }
        return null;
    }
}

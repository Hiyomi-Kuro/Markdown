package f3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class m {
    public static float a(n nVar, long j10) {
        if (!z.g(x.g(j10), z.f10027b.b())) {
            o.b("Only Sp can convert to Px");
        }
        g3.b bVar = g3.b.f10666a;
        if (!bVar.f(nVar.L0())) {
            return i.m(x.h(j10) * nVar.L0());
        }
        g3.a aVarB = bVar.b(nVar.L0());
        return aVarB == null ? i.m(x.h(j10) * nVar.L0()) : i.m(aVarB.b(x.h(j10)));
    }

    public static long b(n nVar, float f10) {
        g3.b bVar = g3.b.f10666a;
        if (!bVar.f(nVar.L0())) {
            return y.e(f10 / nVar.L0());
        }
        g3.a aVarB = bVar.b(nVar.L0());
        return y.e(aVarB != null ? aVarB.a(f10) : f10 / nVar.L0());
    }
}

package t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n3 f18807a = new n3();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f18808b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f18809c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f18810d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f18811e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f18812f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f18813g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f18814h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f18815i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f18816j;

    static {
        w0.e eVar = w0.e.f21407a;
        f18808b = eVar.a();
        f18809c = eVar.a();
        f18810d = w0.d.f21404a.a();
        w0.c cVar = w0.c.f21399a;
        f18811e = cVar.a();
        f18812f = cVar.b();
        f18813g = eVar.a();
        f18814h = w0.b.f21396a.a();
        w0.a aVar = w0.a.f21389a;
        f18815i = aVar.a();
        f18816j = aVar.b();
    }

    private n3() {
    }

    public final m3 a(m mVar) {
        m3 m3VarD = mVar.d();
        if (m3VarD != null) {
            return m3VarD;
        }
        w0.f fVar = w0.f.f21411a;
        m3 m3Var = new m3(p.j(mVar, fVar.a()), p.j(mVar, fVar.c()), p.j(mVar, fVar.b()), p.j(mVar, fVar.e()), p.j(mVar, fVar.f()), p.j(mVar, fVar.d()), null);
        mVar.b0(m3Var);
        return m3Var;
    }

    public final float b() {
        return f18808b;
    }

    public final z.i1 c(x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(2143182847, i10, -1, "androidx.compose.material3.TopAppBarDefaults.<get-windowInsets> (AppBar.kt:1526)");
        }
        z.i1 i1VarA = u0.p.a(z.i1.f24121a, oVar, 6);
        z.o1.a aVar = z.o1.f24191a;
        z.i1 i1VarF = z.l1.f(i1VarA, z.o1.l(aVar.f(), aVar.g()));
        if (x0.y.L()) {
            x0.y.T();
        }
        return i1VarF;
    }

    public final m3 d(x0.o oVar, int i10) {
        if (x0.y.L()) {
            x0.y.U(-1388520854, i10, -1, "androidx.compose.material3.TopAppBarDefaults.topAppBarColors (AppBar.kt:1444)");
        }
        m3 m3VarA = a(__NativeAlias_s0_f503cc.f18934a.a(oVar, 6));
        if (x0.y.L()) {
            x0.y.T();
        }
        return m3VarA;
    }
}

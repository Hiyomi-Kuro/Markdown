package w1;

import f3.t;
import f3.u;
import f3.v;
import r1.a3;
import r1.g1;
import r1.i1;
import r1.o1;
import r1.y2;
import r1.z2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y2 f21839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g1 f21840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private f3.e f21841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private v f21842d = v.Ltr;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f21843e = t.f10015b.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f21844f = z2.f17241b.b();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final t1.a f21845g = new t1.a();

    private final void a(t1.g gVar) {
        t1.f.k(gVar, o1.f17182b.a(), 0L, 0L, 0.0f, null, null, androidx.compose.ui.graphics.c.f2426a.a(), 62, null);
    }

    public final void b(int i10, long j10, f3.e eVar, v vVar, l9.l lVar) {
        this.f21841c = eVar;
        this.f21842d = vVar;
        y2 y2VarB = this.f21839a;
        g1 g1VarA = this.f21840b;
        if (y2VarB == null || g1VarA == null || ((int) (j10 >> 32)) > y2VarB.c() || ((int) (j10 & 4294967295L)) > y2VarB.a() || !z2.i(this.f21844f, i10)) {
            y2VarB = a3.b((int) (j10 >> 32), (int) (4294967295L & j10), i10, false, null, 24, null);
            g1VarA = i1.a(y2VarB);
            this.f21839a = y2VarB;
            this.f21840b = g1VarA;
            this.f21844f = i10;
        }
        this.f21843e = j10;
        t1.a aVar = this.f21845g;
        long jC = u.c(j10);
        t1.a.C0348a c0348aH = aVar.H();
        f3.e eVarA = c0348aH.a();
        v vVarB = c0348aH.b();
        g1 g1VarC = c0348aH.c();
        long jD = c0348aH.d();
        t1.a.C0348a c0348aH2 = aVar.H();
        c0348aH2.j(eVar);
        c0348aH2.k(vVar);
        c0348aH2.i(g1VarA);
        c0348aH2.l(jC);
        g1VarA.i();
        a(aVar);
        lVar.m(aVar);
        g1VarA.q();
        t1.a.C0348a c0348aH3 = aVar.H();
        c0348aH3.j(eVarA);
        c0348aH3.k(vVarB);
        c0348aH3.i(g1VarC);
        c0348aH3.l(jD);
        y2VarB.b();
    }

    public final void c(t1.g gVar, float f10, androidx.compose.ui.graphics.d dVar) {
        y2 y2Var = this.f21839a;
        if (!(y2Var != null)) {
            g2.a.b("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        t1.f.f(gVar, y2Var, 0L, this.f21843e, 0L, 0L, f10, null, dVar, 0, 0, 858, null);
    }

    public final y2 d() {
        return this.f21839a;
    }
}

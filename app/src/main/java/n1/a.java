package n1;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import f3.v;
import l9.l;
import m9.k;
import r1.e0;
import r1.g1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends View.DragShadowBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f3.e f14678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f14679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final l f14680c;

    public /* synthetic */ a(f3.e eVar, long j10, l lVar, k kVar) {
        this(eVar, j10, lVar);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onDrawShadow(Canvas canvas) {
        t1.a aVar = new t1.a();
        f3.e eVar = this.f14678a;
        long j10 = this.f14679b;
        v vVar = v.Ltr;
        g1 g1VarB = e0.b(canvas);
        l lVar = this.f14680c;
        t1.a.C0348a c0348aH = aVar.H();
        f3.e eVarA = c0348aH.a();
        v vVarB = c0348aH.b();
        g1 g1VarC = c0348aH.c();
        long jD = c0348aH.d();
        t1.a.C0348a c0348aH2 = aVar.H();
        c0348aH2.j(eVar);
        c0348aH2.k(vVar);
        c0348aH2.i(g1VarB);
        c0348aH2.l(j10);
        g1VarB.i();
        lVar.m(aVar);
        g1VarB.q();
        t1.a.C0348a c0348aH3 = aVar.H();
        c0348aH3.j(eVarA);
        c0348aH3.k(vVarB);
        c0348aH3.i(g1VarC);
        c0348aH3.l(jD);
    }

    @Override // android.view.View.DragShadowBuilder
    public void onProvideShadowMetrics(Point point, Point point2) {
        f3.e eVar = this.f14678a;
        point.set(eVar.b1(eVar.C0(Float.intBitsToFloat((int) (this.f14679b >> 32)))), eVar.b1(eVar.C0(Float.intBitsToFloat((int) (this.f14679b & 4294967295L)))));
        point2.set(point.x / 2, point.y / 2);
    }

    private a(f3.e eVar, long j10, l lVar) {
        this.f14678a = eVar;
        this.f14679b = j10;
        this.f14680c = lVar;
    }
}

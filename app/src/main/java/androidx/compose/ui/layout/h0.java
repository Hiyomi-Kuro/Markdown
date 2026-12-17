package androidx.compose.ui.layout;

import f4.u1;
import h2.l0;
import h2.p0;
import h2.q0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p.m f2570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f0[] f2571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final p.f0 f2572c;

    static {
        p.f0 f0Var = new p.f0(8);
        int iG = u1.m.g();
        f0.a aVar = f0.f2546a;
        f0Var.r(iG, aVar.f());
        f0Var.r(u1.m.f(), aVar.e());
        f0Var.r(u1.m.a(), aVar.a());
        f0Var.r(u1.m.c(), aVar.c());
        f0Var.r(u1.m.i(), aVar.g());
        f0Var.r(u1.m.e(), aVar.d());
        f0Var.r(u1.m.j(), aVar.h());
        f2570a = f0Var;
        f2571b = new f0[]{aVar.f(), aVar.e(), aVar.a(), aVar.h(), aVar.g(), aVar.d(), aVar.c(), aVar.i(), aVar.b()};
        p.f0 f0Var2 = new p.f0(7);
        f0Var2.r(u1.m.g(), aVar.f());
        f0Var2.r(u1.m.f(), aVar.e());
        f0Var2.r(u1.m.a(), aVar.a());
        f0Var2.r(u1.m.i(), aVar.g());
        f0Var2.r(u1.m.j(), aVar.h());
        f0Var2.r(u1.m.e(), aVar.d());
        f0Var2.r(u1.m.c(), aVar.c());
        f2572c = f0Var2;
    }

    public static final k1.n e(k1.n nVar, f fVar) {
        return nVar.e(new RulerProviderModifierElement(fVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(l0 l0Var, u uVar, long j10, int i10, int i11) {
        if (p0.b(j10, q0.a())) {
            return;
        }
        l0Var.p1(uVar.h(), (int) ((j10 >>> 48) & 65535));
        l0Var.p1(uVar.s(), (int) ((j10 >>> 32) & 65535));
        l0Var.p1(uVar.o(), i10 - ((int) ((j10 >>> 16) & 65535)));
        l0Var.p1(uVar.r(), i11 - ((int) (j10 & 65535)));
    }
    public static final p.f0 b() {
        return f2572c;
    }


    public static final f0[] a() {
        return f2571b;
    }

    public static final p.m c() {
        return f2570a;
    }

}

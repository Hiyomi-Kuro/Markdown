package t0;

import u.t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final x0.g3 f18409a = x0.j0.h(null, new l9.a() { // from class: t0.z1
        @Override // l9.a
        public final Object b() {
            return a2.b();
        }
    }, 1, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b2 f18410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final b2 f18411c;

    static {
        f3.i.a aVar = f3.i.f9992q;
        float fC = aVar.c();
        r1.o1.a aVar2 = r1.o1.f17182b;
        f18410b = new b2(true, fC, aVar2.e(), (m9.k) null);
        f18411c = new b2(false, aVar.c(), aVar2.e(), (m9.k) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x1 b() {
        return new x1(0L, null, 3, null);
    }

    public static final x0.g3 c() {
        return f18409a;
    }

    public static final t0 d(boolean z10, float f10, long j10) {
        if (f3.i.o(f10, f3.i.f9992q.c()) && r1.o1.m(j10, r1.o1.f17182b.e())) {
            return z10 ? f18410b : f18411c;
        }
        return new b2(z10, f10, j10, (m9.k) null);
    }

    public static /* synthetic */ t0 e(boolean z10, float f10, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        if ((i10 & 2) != 0) {
            f10 = f3.i.f9992q.c();
        }
        if ((i10 & 4) != 0) {
            j10 = r1.o1.f17182b.e();
        }
        return d(z10, f10, j10);
    }
}

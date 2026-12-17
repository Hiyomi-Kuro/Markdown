package w1;

import java.util.List;
import r1.l3;
import r1.o1;
import r1.x3;
import r1.y0;
import r1.y3;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final List f22014a = u.l();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f22015b = x3.f17229a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f22016c = y3.f17237a.b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f22017d = androidx.compose.ui.graphics.c.f2426a.z();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f22018e = o1.f17182b.d();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f22019f = l3.f17169a.b();

    public static final int a() {
        return f22019f;
    }

    public static final int b() {
        return f22015b;
    }

    public static final int c() {
        return f22016c;
    }

    public static final List d() {
        return f22014a;
    }

    public static final boolean e(long j10, long j11) {
        return o1.r(j10) == o1.r(j11) && o1.q(j10) == o1.q(j11) && o1.o(j10) == o1.o(j11);
    }

    public static final boolean f(androidx.compose.ui.graphics.d dVar) {
        if (!(dVar instanceof y0)) {
            return dVar == null;
        }
        y0 y0Var = (y0) dVar;
        int iB = y0Var.b();
        androidx.compose.ui.graphics.c.a aVar = androidx.compose.ui.graphics.c.f2426a;
        return androidx.compose.ui.graphics.c.E(iB, aVar.z()) || androidx.compose.ui.graphics.c.E(y0Var.b(), aVar.B());
    }

    public static final long g(long j10) {
        return o1.n(j10) == 1.0f ? j10 : o1.k(j10, 1.0f, 0.0f, 0.0f, 0.0f, 14, null);
    }
}

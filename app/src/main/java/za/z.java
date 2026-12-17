package za;

import ca.h1;
import wb.t0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class z implements wb.s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x f24633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ub.y f24634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final t0 f24635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final wb.r f24636e;

    public z(x xVar, ub.y yVar, t0 t0Var, wb.r rVar) {
        m9.t.e(xVar, "binaryClass");
        m9.t.e(t0Var, "preReleaseInfo");
        m9.t.e(rVar, "abiStability");
        this.f24633b = xVar;
        this.f24634c = yVar;
        this.f24635d = t0Var;
        this.f24636e = rVar;
    }

    @Override // ca.g1
    public h1 a() {
        h1 h1Var = h1.f7162a;
        m9.t.d(h1Var, "NO_SOURCE_FILE");
        return h1Var;
    }

    @Override // wb.s
    public String c() {
        return "Class '" + this.f24633b.i().a().a() + '\'';
    }

    public final x d() {
        return this.f24633b;
    }

    public String toString() {
        return z.class.getSimpleName() + ": " + this.f24633b;
    }
}

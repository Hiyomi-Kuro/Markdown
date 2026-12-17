package q2;

import android.graphics.Region;
import r1.p3;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class i implements c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Region f16670a = new Region();

    @Override // q2.c0
    public void a(f3.r rVar) {
        this.f16670a.set(rVar.f(), rVar.h(), rVar.g(), rVar.d());
    }

    @Override // q2.c0
    public boolean b(f3.r rVar) {
        return this.f16670a.op(rVar.f(), rVar.h(), rVar.g(), rVar.d(), Region.Op.DIFFERENCE);
    }

    @Override // q2.c0
    public boolean c(c0 c0Var) {
        Region region = this.f16670a;
        m9.t.c(c0Var, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticRegionImpl");
        return region.op(((i) c0Var).f16670a, Region.Op.INTERSECT);
    }

    @Override // q2.c0
    public f3.r getBounds() {
        return p3.d(this.f16670a.getBounds());
    }

    @Override // q2.c0
    public boolean isEmpty() {
        return this.f16670a.isEmpty();
    }
}

package f1;

import java.util.Set;
import x0.a4;
import x0.b4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class k implements a4 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Set f9951p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final z0.c f9952q = new z0.c(new b4[16], 0);

    public k(Set set) {
        this.f9951p = set;
    }

    public final z0.c a() {
        return this.f9952q;
    }

    @Override // x0.a4
    public void e() {
    }

    @Override // x0.a4
    public void g() {
    }

    @Override // x0.a4
    public void h() {
        z0.c cVar = this.f9952q;
        Object[] objArr = cVar.f24249p;
        int iN = cVar.n();
        for (int i10 = 0; i10 < iN; i10++) {
            a4 a4VarB = ((b4) objArr[i10]).b();
            this.f9951p.remove(a4VarB);
            a4VarB.h();
        }
    }
}

package cd;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b0 extends d1 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f7252m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(String str, a0 a0Var) {
        super(str, a0Var, 1);
        m9.t.e(str, "name");
        m9.t.e(a0Var, "generatedSerializer");
        this.f7252m = true;
    }

    @Override // cd.d1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        ad.f fVar = (ad.f) obj;
        if (!m9.t.a(n(), fVar.n())) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (!b0Var.m() || !Arrays.equals(j(), b0Var.j()) || q() != fVar.q()) {
            return false;
        }
        int iQ = q();
        for (int i10 = 0; i10 < iQ; i10++) {
            if (!m9.t.a(t(i10).n(), fVar.t(i10).n()) || !m9.t.a(t(i10).k(), fVar.t(i10).k())) {
                return false;
            }
        }
        return true;
    }

    @Override // cd.d1
    public int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // cd.d1, ad.f
    public boolean m() {
        return this.f7252m;
    }
}

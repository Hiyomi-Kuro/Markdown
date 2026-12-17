package za;

import ca.g1;
import ca.h1;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class y implements g1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ua.d0 f24632b;

    public y(ua.d0 d0Var) {
        m9.t.e(d0Var, "packageFragment");
        this.f24632b = d0Var;
    }

    @Override // ca.g1
    public h1 a() {
        h1 h1Var = h1.f7162a;
        m9.t.d(h1Var, "NO_SOURCE_FILE");
        return h1Var;
    }

    public String toString() {
        return this.f24632b + ": " + this.f24632b.U0().keySet();
    }
}

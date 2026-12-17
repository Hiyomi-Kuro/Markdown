package yb;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final h2 f23907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f23908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c1 f23909c;

    public g0(h2 h2Var, Set set, c1 c1Var) {
        m9.t.e(h2Var, "howThisTypeIsUsed");
        this.f23907a = h2Var;
        this.f23908b = set;
        this.f23909c = c1Var;
    }

    public abstract c1 a();

    public abstract h2 b();

    public abstract Set c();

    public abstract g0 d(ca.l1 l1Var);

    public abstract int hashCode();
}

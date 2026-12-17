package ec;

import ca.l1;
import m9.t;
import yb.r0;
import zb.e;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l1 f9797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r0 f9798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r0 f9799c;

    public d(l1 l1Var, r0 r0Var, r0 r0Var2) {
        t.e(l1Var, "typeParameter");
        t.e(r0Var, "inProjection");
        t.e(r0Var2, "outProjection");
        this.f9797a = l1Var;
        this.f9798b = r0Var;
        this.f9799c = r0Var2;
    }

    public final r0 a() {
        return this.f9798b;
    }

    public final r0 b() {
        return this.f9799c;
    }

    public final l1 c() {
        return this.f9797a;
    }

    public final boolean d() {
        return e.f24639a.c(this.f9798b, this.f9799c);
    }
}

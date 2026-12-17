package ta;

import ca.h0;
import m9.t;
import qa.f0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d f19523a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f19524b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y8.o f19525c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final va.e f19526d;

    public k(d dVar, p pVar, y8.o oVar) {
        t.e(dVar, "components");
        t.e(pVar, "typeParameterResolver");
        t.e(oVar, "delegateForDefaultTypeQualifiers");
        this.f19523a = dVar;
        this.f19524b = pVar;
        this.f19525c = oVar;
        this.f19526d = new va.e(this, pVar);
    }

    public final d a() {
        return this.f19523a;
    }

    public final f0 b() {
        return (f0) this.f19525c.getValue();
    }

    public final y8.o c() {
        return this.f19525c;
    }

    public final h0 d() {
        return this.f19523a.m();
    }

    public final xb.n e() {
        return this.f19523a.u();
    }

    public final p f() {
        return this.f19524b;
    }

    public final va.e g() {
        return this.f19526d;
    }
}

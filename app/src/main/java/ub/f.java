package ub;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends a implements e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f20444b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ca.h0 h0Var, ca.m0 m0Var, tb.a aVar) {
        super(aVar);
        m9.t.e(h0Var, "module");
        m9.t.e(m0Var, "notFoundClasses");
        m9.t.e(aVar, "protocol");
        this.f20444b = new g(h0Var, m0Var);
    }

    @Override // ub.h
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public da.c l(bb.b bVar, db.d dVar) {
        m9.t.e(bVar, "proto");
        m9.t.e(dVar, "nameResolver");
        return this.f20444b.a(bVar, dVar);
    }

    @Override // ub.e
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public mb.g g(o0 o0Var, bb.o oVar, yb.r0 r0Var) {
        m9.t.e(o0Var, "container");
        m9.t.e(oVar, "proto");
        m9.t.e(r0Var, "expectedType");
        return null;
    }

    @Override // ub.e
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public mb.g c(o0 o0Var, bb.o oVar, yb.r0 r0Var) {
        m9.t.e(o0Var, "container");
        m9.t.e(oVar, "proto");
        m9.t.e(r0Var, "expectedType");
        bb.b.C0104b.c cVar = (bb.b.C0104b.c) db.f.a(oVar, n().b());
        if (cVar == null) {
            return null;
        }
        return this.f20444b.f(r0Var, cVar, o0Var.b());
    }
}

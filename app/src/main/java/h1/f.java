package h1;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final l9.l f11368g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final l f11369h;

    public f(long j10, q qVar, l9.l lVar, l lVar2) {
        super(j10, qVar, null);
        this.f11368g = lVar;
        this.f11369h = lVar2;
        lVar2.m(this);
    }

    public final l A() {
        return this.f11369h;
    }

    @Override // h1.l
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public l9.l g() {
        return this.f11368g;
    }


    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public Void C(l lVar) {
        d0.a();
        throw new y8.k();
    }

    public void m(l lVar) {
        C(lVar);
    }


    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public Void D(l lVar) {
        d0.a();
        throw new y8.k();
    }

    public void n(l lVar) {
        D(lVar);
    }


    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public Void E(m0 m0Var) {
        w.g0();
        throw new y8.k();
    }

    public void p(m0 m0Var) {
        E(m0Var);
    }

    @Override // h1.l
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public f x(l9.l lVar) {
        Map map;
        a1.f fVar = i1.b.a();
        if (fVar != null) {
            y8.v vVarE = i1.b.e(fVar, this, true, lVar, null);
            i1.a aVar = (i1.a) vVarE.c();
            l9.l lVarA = aVar.a();
            aVar.b();
            map = (Map) vVarE.d();
            lVar = lVarA;
        } else {
            map = null;
        }
        f fVar2 = new f(i(), f(), w.Q(lVar, g(), false, 4, null), A());
        if (fVar != null) {
            i1.b.b(fVar, this, fVar2, map);
        }
        return fVar2;
    }

    @Override // h1.l
    public void d() {
        if (e()) {
            return;
        }
        if (i() != this.f11369h.i()) {
            b();
        }
        this.f11369h.n(this);
        super.d();
        i1.b.d(this);
    }

    @Override // h1.l
    public boolean h() {
        return true;
    }

    @Override // h1.l
    public l9.l k() {
        return null;
    }

    @Override // h1.l
    public void o() {
    }
}

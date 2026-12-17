package h1;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends l {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final l9.l f11398g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f11399h;

    public i(long j10, q qVar, l9.l lVar) {
        super(j10, qVar, null);
        this.f11398g = lVar;
        this.f11399h = 1;
    }

    @Override // h1.l
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public l9.l g() {
        return this.f11398g;
    }

    @Override // h1.l
    public void d() {
        if (e()) {
            return;
        }
        n(this);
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
    public void m(l lVar) {
        this.f11399h++;
    }

    @Override // h1.l
    public void n(l lVar) {
        int i10 = this.f11399h - 1;
        this.f11399h = i10;
        if (i10 == 0) {
            b();
        }
    }

    @Override // h1.l
    public void o() {
    }

    @Override // h1.l
    public void p(m0 m0Var) {
        w.g0();
        throw new y8.k();
    }

    @Override // h1.l
    public l x(l9.l lVar) {
        Map map;
        w.o0(this);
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
        f fVar2 = new f(i(), f(), w.Q(lVar, g(), false, 4, null), this);
        if (fVar != null) {
            i1.b.b(fVar, this, fVar2, map);
        }
        return fVar2;
    }
}

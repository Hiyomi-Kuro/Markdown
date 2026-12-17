package ed;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class i0 extends g0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final dd.a0 f9836l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final List f9837m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f9838n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f9839o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(dd.b bVar, dd.a0 a0Var) {
        super(bVar, a0Var, null, null, 12, null);
        m9.t.e(bVar, "json");
        m9.t.e(a0Var, "value");
        this.f9836l = a0Var;
        List listJ0 = z8.u.J0(w0().keySet());
        this.f9837m = listJ0;
        this.f9838n = listJ0.size() * 2;
        this.f9839o = -1;
    }

    @Override // ed.g0, ed.c
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public dd.a0 w0() {
        return this.f9836l;
    }

    @Override // ed.g0, ed.c, bd.d
    public void a(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
    }

    @Override // ed.g0, cd.p0
    protected String d0(ad.f fVar, int i10) {
        m9.t.e(fVar, "descriptor");
        return (String) this.f9837m.get(i10 / 2);
    }

    @Override // ed.g0, ed.c
    public dd.h j0(String str) {
        m9.t.e(str, "tag");
        return this.f9839o % 2 == 0 ? dd.i.a(str) : (dd.h) z8.p0.j(w0(), str);
    }

    @Override // ed.g0, bd.d
    public int r(ad.f fVar) {
        m9.t.e(fVar, "descriptor");
        int i10 = this.f9839o;
        if (i10 >= this.f9838n - 1) {
            return -1;
        }
        int i11 = i10 + 1;
        this.f9839o = i11;
        return i11;
    }
}

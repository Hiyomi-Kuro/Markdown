package u;

import r1.j3;
import r1.y2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private y2 f19789a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private r1.g1 f19790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private t1.a f19791c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private j3 f19792d;

    public h(y2 y2Var, r1.g1 g1Var, t1.a aVar, j3 j3Var) {
        this.f19789a = y2Var;
        this.f19790b = g1Var;
        this.f19791c = aVar;
        this.f19792d = j3Var;
    }

    /* Recovered static accessors from Lu/h.smali. */
    public static final r1.g1 a(h hVar) {
        return hVar.f19790b;
    }

    public static final t1.a b(h hVar) {
        return hVar.f19791c;
    }

    public static final y2 c(h hVar) {
        return hVar.f19789a;
    }

    public static final void d(h hVar, r1.g1 g1Var) {
        hVar.f19790b = g1Var;
    }

    public static final void e(h hVar, t1.a aVar) {
        hVar.f19791c = aVar;
    }

    public static final void f(h hVar, y2 y2Var) {
        hVar.f19789a = y2Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return m9.t.a(this.f19789a, hVar.f19789a) && m9.t.a(this.f19790b, hVar.f19790b) && m9.t.a(this.f19791c, hVar.f19791c) && m9.t.a(this.f19792d, hVar.f19792d);
    }

    public final j3 g() {
        j3 j3Var = this.f19792d;
        if (j3Var != null) {
            return j3Var;
        }
        j3 j3VarA = r1.u0.a();
        this.f19792d = j3VarA;
        return j3VarA;
    }

    public int hashCode() {
        y2 y2Var = this.f19789a;
        int iHashCode = (y2Var == null ? 0 : y2Var.hashCode()) * 31;
        r1.g1 g1Var = this.f19790b;
        int iHashCode2 = (iHashCode + (g1Var == null ? 0 : g1Var.hashCode())) * 31;
        t1.a aVar = this.f19791c;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        j3 j3Var = this.f19792d;
        return iHashCode3 + (j3Var != null ? j3Var.hashCode() : 0);
    }

    public String toString() {
        return "BorderCache(imageBitmap=" + this.f19789a + ", canvas=" + this.f19790b + ", canvasDrawScope=" + this.f19791c + ", borderPath=" + this.f19792d + ')';
    }

    public /* synthetic */ h(y2 y2Var, r1.g1 g1Var, t1.a aVar, j3 j3Var, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? null : y2Var, (i10 & 2) != 0 ? null : g1Var, (i10 & 4) != 0 ? null : aVar, (i10 & 8) != 0 ? null : j3Var);
    }
}

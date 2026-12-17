package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w1 extends tc.q implements n1, y0, l1 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public x1 f15036s;

    @Override // oc.y0
    public void a() {
        w().R0(this);
    }

    @Override // oc.l1
    public boolean b() {
        return true;
    }

    @Override // oc.l1
    public c2 d() {
        return null;
    }

    @Override // tc.q
    public String toString() {
        return n0.a(this) + '@' + n0.b(this) + "[job@" + n0.b(w()) + ']';
    }

    public final x1 w() {
        x1 x1Var = this.f15036s;
        if (x1Var != null) {
            return x1Var;
        }
        m9.t.r("job");
        return null;
    }

    public final void x(x1 x1Var) {
        this.f15036s = x1Var;
    }
}

package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public class t1 extends x1 implements y {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final boolean f15031r;

    public t1(q1 q1Var) {
        super(true);
        y0(q1Var);
        this.f15031r = d1();
    }

    private final boolean d1() {
        x1 x1VarW;
        s sVarS0 = s0();
        t tVar = sVarS0 instanceof t ? (t) sVarS0 : null;
        if (tVar != null && (x1VarW = tVar.w()) != null) {
            while (!x1VarW.p0()) {
                s sVarS1 = x1VarW.s0();
                t tVar2 = sVarS1 instanceof t ? (t) sVarS1 : null;
                if (tVar2 == null || (x1VarW = tVar2.w()) == null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // oc.y
    public boolean K() {
        return F0(y8.n0.f23721a);
    }

    @Override // oc.y
    public boolean a(Throwable th) {
        return F0(new a0(th, false, 2, null));
    }

    @Override // oc.x1
    public boolean p0() {
        return this.f15031r;
    }

    @Override // oc.x1
    public boolean q0() {
        return true;
    }
}

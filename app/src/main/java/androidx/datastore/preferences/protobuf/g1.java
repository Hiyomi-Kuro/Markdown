package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f3998a = 100;

    g1() {
    }

    private final void l(Object obj, y0 y0Var, int i10) throws java.io.IOException {
        while (y0Var.w() != Integer.MAX_VALUE && m(obj, y0Var, i10)) {
        }
    }

    abstract void a(Object obj, int i10, int i11);

    abstract void b(Object obj, int i10, long j10);

    abstract void c(Object obj, int i10, Object obj2);

    abstract void d(Object obj, int i10, f fVar);

    abstract void e(Object obj, int i10, long j10);

    abstract Object f(Object obj);

    abstract Object g(Object obj);

    abstract int h(Object obj);

    abstract int i(Object obj);

    abstract void j(Object obj);

    abstract Object k(Object obj, Object obj2);

    final boolean m(Object obj, y0 y0Var, int i10) throws java.io.IOException {
        int iQ = y0Var.q();
        int iA = l1.a(iQ);
        int iB = l1.b(iQ);
        if (iB == 0) {
            e(obj, iA, y0Var.G());
            return true;
        }
        if (iB == 1) {
            b(obj, iA, y0Var.c());
            return true;
        }
        if (iB == 2) {
            d(obj, iA, y0Var.z());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw v.e();
            }
            a(obj, iA, y0Var.g());
            return true;
        }
        Object objN = n();
        int iC = l1.c(iA, 4);
        int i11 = i10 + 1;
        if (i11 >= f3998a) {
            throw v.i();
        }
        l(objN, y0Var, i11);
        if (iC != y0Var.q()) {
            throw v.b();
        }
        c(obj, iA, r(objN));
        return true;
    }

    abstract Object n();

    abstract void o(Object obj, Object obj2);

    abstract void p(Object obj, Object obj2);

    abstract boolean q(y0 y0Var);

    abstract Object r(Object obj);

    abstract void s(Object obj, m1 m1Var) throws java.io.IOException;

    abstract void t(Object obj, m1 m1Var) throws java.io.IOException;
}

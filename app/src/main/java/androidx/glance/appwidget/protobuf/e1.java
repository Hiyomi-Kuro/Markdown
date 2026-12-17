package androidx.glance.appwidget.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
abstract class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile int f4688a = 100;

    e1() {
    }

    @SuppressWarnings("unchecked")
    private final <T extends java.io.IOException> void l(Object obj, x0 x0Var, int i10) throws T, v, v.a {
            while (x0Var.<T>w() != Integer.MAX_VALUE && this.<T>m(obj, x0Var, i10)) {
            }
    }

    abstract void a(Object obj, int i10, int i11);

    abstract void b(Object obj, int i10, long j10);

    abstract void c(Object obj, int i10, Object obj2);

    abstract void d(Object obj, int i10, f fVar);

    abstract void e(Object obj, int i10, long j10);

    abstract <T extends Throwable> Object f(Object obj) throws T;

    abstract Object g(Object obj);

    abstract int h(Object obj);

    abstract int i(Object obj);

    abstract void j(Object obj);

    abstract Object k(Object obj, Object obj2);

    @SuppressWarnings("unchecked")
    final <T extends java.io.IOException> boolean m(Object obj, x0 x0Var, int i10) throws T, v, v.a {
        int iQ = x0Var.q();
        int iA = j1.a(iQ);
        int iB = j1.b(iQ);
        if (iB == 0) {
            e(obj, iA, x0Var.<T>G());
            return true;
        }
        if (iB == 1) {
            b(obj, iA, x0Var.<T>c());
            return true;
        }
        if (iB == 2) {
            d(obj, iA, x0Var.<T>z());
            return true;
        }
        if (iB != 3) {
            if (iB == 4) {
                return false;
            }
            if (iB != 5) {
                throw (T) v.e();
            }
            a(obj, iA, x0Var.<T>g());
            return true;
        }
        Object objN = n();
        int iC = j1.c(iA, 4);
        int i11 = i10 + 1;
        if (i11 >= f4688a) {
            throw (T) v.i();
        }
        this.<T>l(objN, x0Var, i11);
        if (iC != x0Var.q()) {
            throw (T) v.b();
        }
        c(obj, iA, r(objN));
        return true;
    }

    abstract Object n();

    abstract void o(Object obj, Object obj2);

    abstract void p(Object obj, Object obj2);

    abstract boolean q(x0 x0Var);

    abstract Object r(Object obj);

    abstract void s(Object obj, k1 k1Var);

    abstract void t(Object obj, k1 k1Var);
}

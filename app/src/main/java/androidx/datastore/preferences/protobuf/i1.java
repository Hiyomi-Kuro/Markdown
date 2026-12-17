package androidx.datastore.preferences.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class i1 extends g1 {
    public void a(Object x, int n, int v) { a((h1) x, n, v); }
    public void b(Object x, int n, long v) { b((h1) x, n, v); }
    public void c(Object x, int n, Object v) { c((h1) x, n, (h1) v); }
    public void d(Object x, int n, f v) { d((h1) x, n, v); }
    public void e(Object x, int n, long v) { e((h1) x, n, v); }
    public int h(Object x) { return h((h1) x); }
    public int i(Object x) { return i((h1) x); }
    public Object k(Object x, Object y) { return k((h1) x, (h1) y); }
    public Object r(Object x) { return r((h1) x); }
    public void s(Object x, m1 y) throws java.io.IOException { s((h1) x, y); }
    public void t(Object x, m1 y) throws java.io.IOException { t((h1) x, y); }
    public void o(Object x, Object y) { o(x, (h1) y); }
    public void p(Object x, Object y) { p(x, (h1) y); }

    i1() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.g1
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public h1 g(Object obj) {
        return ((t) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(h1 h1Var) {
        return h1Var.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(h1 h1Var) {
        return h1Var.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public h1 k(h1 h1Var, h1 h1Var2) {
        if (h1.c().equals(h1Var2)) {
            return h1Var;
        }
        return h1.c().equals(h1Var) ? h1.j(h1Var, h1Var2) : h1Var.i(h1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.g1
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public h1 n() {
        return h1.k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, h1 h1Var) {
        p(obj, h1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, h1 h1Var) {
        ((t) obj).unknownFields = h1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public h1 r(h1 h1Var) {
        h1Var.h();
        return h1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(h1 h1Var, m1 m1Var) throws java.io.IOException {
        h1Var.p(m1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    public void t(h1 h1Var, m1 m1Var) throws java.io.IOException {
        h1Var.r(m1Var);
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    void j(Object obj) {
        g(obj).h();
    }

    @Override // androidx.datastore.preferences.protobuf.g1
    boolean q(y0 y0Var) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(h1 h1Var, int i10, int i11) {
        h1Var.n(l1.c(i10, 5), Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(h1 h1Var, int i10, long j10) {
        h1Var.n(l1.c(i10, 1), Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(h1 h1Var, int i10, h1 h1Var2) {
        h1Var.n(l1.c(i10, 3), h1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(h1 h1Var, int i10, f fVar) {
        h1Var.n(l1.c(i10, 2), fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(h1 h1Var, int i10, long j10) {
        h1Var.n(l1.c(i10, 0), Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.datastore.preferences.protobuf.g1
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public h1 f(Object obj) {
        h1 h1VarG = g(obj);
        if (h1VarG != h1.c()) {
            return h1VarG;
        }
        h1 h1VarK = h1.k();
        p(obj, h1VarK);
        return h1VarK;
    }
}

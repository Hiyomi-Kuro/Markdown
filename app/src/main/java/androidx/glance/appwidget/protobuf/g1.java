package androidx.glance.appwidget.protobuf;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
class g1 extends e1 {
    g1() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.glance.appwidget.protobuf.e1
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public f1 g(Object obj) {
        return ((t) obj).unknownFields;
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int h(f1 f1Var) {
        return f1Var.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public int i(f1 f1Var) {
        return f1Var.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public f1 k(f1 f1Var, f1 f1Var2) {
        if (f1.c().equals(f1Var2)) {
            return f1Var;
        }
        return f1.c().equals(f1Var) ? f1.j(f1Var, f1Var2) : f1Var.i(f1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.glance.appwidget.protobuf.e1
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public f1 n() {
        return f1.k();
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void o(Object obj, f1 f1Var) {
        p(obj, f1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public void p(Object obj, f1 f1Var) {
        ((t) obj).unknownFields = f1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public f1 r(f1 f1Var) {
        f1Var.h();
        return f1Var;
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public void s(f1 f1Var, k1 k1Var) {
        f1Var.p(k1Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: J, reason: merged with bridge method [inline-methods] */
    void J(f1 f1Var, k1 k1Var) {
        f1Var.r(k1Var);
    }

    @Override
    void t(Object obj, k1 k1Var) {
        J((f1) obj, k1Var);
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    void j(Object obj) {
        g(obj).h();
    }

    @Override // androidx.glance.appwidget.protobuf.e1
    boolean q(x0 x0Var) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public void a(f1 f1Var, int i10, int i11) {
        f1Var.n(j1.c(i10, 5), Integer.valueOf(i11));
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void b(f1 f1Var, int i10, long j10) {
        f1Var.n(j1.c(i10, 1), Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void c(f1 f1Var, int i10, f1 f1Var2) {
        f1Var.n(j1.c(i10, 3), f1Var2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public void d(f1 f1Var, int i10, f fVar) {
        f1Var.n(j1.c(i10, 2), fVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */

    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public void e(f1 f1Var, int i10, long j10) {
        f1Var.n(j1.c(i10, 0), Long.valueOf(j10));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.glance.appwidget.protobuf.e1
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public f1 f(Object obj) {
        f1 f1VarG = g(obj);
        if (f1VarG != f1.c()) {
            return f1VarG;
        }
        f1 f1VarK = f1.k();
        p(obj, f1VarK);
        return f1VarK;
    }


    @Override
    void a(Object value, int fieldNumber, int fieldValue) {
        a((f1) value, fieldNumber, fieldValue);
    }

    @Override
    void b(Object value, int fieldNumber, long fieldValue) {
        b((f1) value, fieldNumber, fieldValue);
    }

    @Override
    void c(Object value, int fieldNumber, Object fieldValue) {
        c((f1) value, fieldNumber, (f1) fieldValue);
    }

    @Override
    void d(Object value, int fieldNumber, f fieldValue) {
        d((f1) value, fieldNumber, fieldValue);
    }

    @Override
    void e(Object value, int fieldNumber, long fieldValue) {
        e((f1) value, fieldNumber, fieldValue);
    }

    @Override
    int h(Object value) {
        return h((f1) value);
    }

    @Override
    int i(Object value) {
        return i((f1) value);
    }

    @Override
    Object k(Object first, Object second) {
        return k((f1) first, (f1) second);
    }

    @Override
    void o(Object owner, Object value) {
        o(owner, (f1) value);
    }

    @Override
    void p(Object owner, Object value) {
        p(owner, (f1) value);
    }

    @Override
    Object r(Object value) {
        return r((f1) value);
    }

    @Override
    void s(Object value, k1 writer) {
        s((f1) value, writer);
    }
}

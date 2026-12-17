package b3;

import x0.g2;
import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
final class m implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n5 f6216a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends androidx.emoji2.text.f.AbstractC0063f {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ g2 f6217p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ m f6218q;

        a(g2 g2Var, m mVar) {
            this.f6217p = g2Var;
            this.f6218q = mVar;
        }

        @Override // androidx.emoji2.text.f.AbstractC0063f
        public void a(Throwable th) {
            this.f6218q.f6216a = q.a();
        }

        @Override // androidx.emoji2.text.f.AbstractC0063f
        public void b() {
            this.f6217p.setValue(Boolean.TRUE);
            this.f6218q.f6216a = new r(true);
        }
    }

    public m() {
        this.f6216a = androidx.emoji2.text.f.k() ? c() : null;
    }

    private final n5 c() {
        androidx.emoji2.text.f fVarC = androidx.emoji2.text.f.c();
        if (fVarC.g() == 1) {
            return new r(true);
        }
        g2 g2VarC = x0.a5.f(Boolean.FALSE, x0.a5.n());
        fVarC.v(new a(g2VarC, this));
        return g2VarC;
    }

    @Override // b3.p
    public n5 a() {
        n5 n5Var = this.f6216a;
        if (n5Var != null) {
            m9.t.b(n5Var);
            return n5Var;
        }
        if (!androidx.emoji2.text.f.k()) {
            return q.a();
        }
        n5 n5VarC = c();
        this.f6216a = n5VarC;
        m9.t.b(n5VarC);
        return n5VarC;
    }
}

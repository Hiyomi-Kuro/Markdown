package yb;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f23882a = new b(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d2 f23883b = new a();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends d2 {
        a() {
        }

        @Override // yb.d2
        public /* bridge */ /* synthetic */ a2 e(r0 r0Var) {
            return (a2) (Object) i(r0Var);
        }

        @Override // yb.d2
        public boolean f() {
            return true;
        }

        public Void i(r0 r0Var) {
            m9.t.e(r0Var, "key");
            return null;
        }

        public String toString() {
            return "Empty TypeSubstitution";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c extends d2 {
        final d2 c;

        c(d2 d2Var) {
            this.c = d2Var;
        }

        @Override // yb.d2
        public boolean a() {
            return false;
        }

        @Override // yb.d2
        public boolean b() {
            return false;
        }

        @Override // yb.d2
        public da.h d(da.h hVar) {
            m9.t.e(hVar, "annotations");
            return this.c.d(hVar);
        }

        @Override // yb.d2
        public a2 e(r0 r0Var) {
            m9.t.e(r0Var, "key");
            return this.c.e(r0Var);
        }

        @Override // yb.d2
        public boolean f() {
            return this.c.f();
        }

        @Override // yb.d2
        public r0 g(r0 r0Var, m2 m2Var) {
            m9.t.e(r0Var, "topLevelType");
            m9.t.e(m2Var, "position");
            return this.c.g(r0Var, m2Var);
        }
    }

    public boolean a() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public final f2 c() {
        f2 f2VarH = f2.h(this);
        m9.t.d(f2VarH, "create(...)");
        return f2VarH;
    }

    public da.h d(da.h hVar) {
        m9.t.e(hVar, "annotations");
        return hVar;
    }

    public abstract a2 e(r0 r0Var);

    public boolean f() {
        return false;
    }

    public r0 g(r0 r0Var, m2 m2Var) {
        m9.t.e(r0Var, "topLevelType");
        m9.t.e(m2Var, "position");
        return r0Var;
    }

    public final d2 h() {
        return new c(this);
    }
}

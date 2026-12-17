package y2;

import java.util.List;
import t2.a2;
import t2.v2;
import t2.w2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f23539d = new a(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final g1.k f23540e = g1.n.e(new l9.p() { // from class: y2.u0
        @Override // l9.p
        public final Object u(Object obj, Object obj2) {
            return w0.c((g1.o) obj, (w0) obj2);
        }
    }, new l9.l() { // from class: y2.v0
        @Override // l9.l
        public final Object m(Object obj) {
            return w0.d(obj);
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t2.e f23541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f23542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t2.v2 f23543c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ w0(String str, long j10, t2.v2 v2Var, m9.k kVar) {
        this(str, j10, v2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object c(g1.o oVar, w0 w0Var) {
        return z8.u.g(a2.a1(w0Var.f23541a, a2.L0(), oVar), a2.a1(t2.v2.b(w0Var.f23542b), a2.X0(t2.v2.f19282b), oVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final w0 d(Object obj) {
        m9.t.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        Object obj2 = list.get(0);
        g1.k kVarL0 = a2.L0();
        Boolean bool = Boolean.FALSE;
        t2.v2 v2Var = null;
        t2.e eVar = ((!m9.t.a(obj2, bool) || (kVarL0 instanceof t2.u)) && obj2 != null) ? (t2.e) kVarL0.a(obj2) : null;
        m9.t.b(eVar);
        Object obj3 = list.get(1);
        g1.k kVarX0 = a2.X0(t2.v2.f19282b);
        if ((!m9.t.a(obj3, bool) || (kVarX0 instanceof t2.u)) && obj3 != null) {
            v2Var = (t2.v2) kVarX0.a(obj3);
        }
        m9.t.b(v2Var);
        return new w0(eVar, v2Var.r(), (t2.v2) null, 4, (m9.k) null);
    }

    public static /* synthetic */ w0 g(w0 w0Var, String str, long j10, t2.v2 v2Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = w0Var.f23542b;
        }
        if ((i10 & 4) != 0) {
            v2Var = w0Var.f23543c;
        }
        return w0Var.e(str, j10, v2Var);
    }

    public static /* synthetic */ w0 h(w0 w0Var, t2.e eVar, long j10, t2.v2 v2Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = w0Var.f23541a;
        }
        if ((i10 & 2) != 0) {
            j10 = w0Var.f23542b;
        }
        if ((i10 & 4) != 0) {
            v2Var = w0Var.f23543c;
        }
        return w0Var.f(eVar, j10, v2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final w0 e(String str, long j10, t2.v2 v2Var) {
        return new w0(new t2.e(str, null, 2, (m9.k) null), j10, v2Var, (m9.k) null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return t2.v2.g(this.f23542b, w0Var.f23542b) && m9.t.a(this.f23543c, w0Var.f23543c) && m9.t.a(this.f23541a, w0Var.f23541a);
    }

    public final w0 f(t2.e eVar, long j10, t2.v2 v2Var) {
        return new w0(eVar, j10, v2Var, (m9.k) null);
    }

    public int hashCode() {
        int iHashCode = ((this.f23541a.hashCode() * 31) + t2.v2.o(this.f23542b)) * 31;
        t2.v2 v2Var = this.f23543c;
        return iHashCode + (v2Var != null ? t2.v2.o(v2Var.r()) : 0);
    }

    public final t2.e i() {
        return this.f23541a;
    }

    public final t2.v2 j() {
        return this.f23543c;
    }

    public final long k() {
        return this.f23542b;
    }

    public final String l() {
        return this.f23541a.h();
    }

    public String toString() {
        return "TextFieldValue(text='" + ((Object) this.f23541a) + "', selection=" + ((Object) t2.v2.q(this.f23542b)) + ", composition=" + this.f23543c + ')';
    }

    public /* synthetic */ w0(t2.e eVar, long j10, t2.v2 v2Var, m9.k kVar) {
        this(eVar, j10, v2Var);
    }

    private w0(t2.e eVar, long j10, t2.v2 v2Var) {
        this.f23541a = eVar;
        this.f23542b = t2.w2.c(j10, 0, l().length());
        this.f23543c = v2Var != null ? t2.v2.b(t2.w2.c(v2Var.r(), 0, l().length())) : null;
    }

    public /* synthetic */ w0(t2.e eVar, long j10, t2.v2 v2Var, int i10, m9.k kVar) {
        this(eVar, (i10 & 2) != 0 ? t2.v2.f19282b.a() : j10, (i10 & 4) != 0 ? null : v2Var, (m9.k) null);
    }

    public /* synthetic */ w0(String str, long j10, t2.v2 v2Var, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? t2.v2.f19282b.a() : j10, (i10 & 4) != 0 ? null : v2Var, (m9.k) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private w0(String str, long j10, t2.v2 v2Var) {
        this(new t2.e(str, null, 2, (m9.k) null), j10, v2Var, (m9.k) null);
    }
}

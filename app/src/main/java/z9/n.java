package z9;

import ca.h0;
import ca.l1;
import ca.m0;
import ca.y;
import java.util.List;
import m9.g0;
import m9.p0;
import m9.t;
import yb.j1;
import yb.q1;
import yb.r0;
import yb.u0;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m0 f24397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y8.o f24398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f24399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f24400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f24401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f24402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f24403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f24404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f24405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final a f24406j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    static final /* synthetic */ t9.k[] f24396l = {p0.g(new g0(n.class, "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), p0.g(new g0(n.class, "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), p0.g(new g0(n.class, "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), p0.g(new g0(n.class, "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), p0.g(new g0(n.class, "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), p0.g(new g0(n.class, "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), p0.g(new g0(n.class, "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), p0.g(new g0(n.class, "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0))};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final b f24395k = new b(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f24407a;

        public a(int i10) {
            this.f24407a = i10;
        }

        public final ca.e a(n nVar, t9.k kVar) {
            t.e(nVar, "types");
            t.e(kVar, "property");
            return nVar.c(gc.a.a(kVar.getName()), this.f24407a);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
        public /* synthetic */ b(m9.k kVar) {
            this();
        }

        public final r0 a(h0 h0Var) {
            t.e(h0Var, "module");
            ca.e eVarB = y.b(h0Var, o.a.f24479w0);
            if (eVarB == null) {
                return null;
            }
            q1 q1VarK = q1.f23977q.k();
            List listA = eVarB.o().a();
            t.d(listA, "getParameters(...)");
            Object objX0 = u.x0(listA);
            t.d(objX0, "single(...)");
            return u0.h(q1VarK, eVarB, u.e(new j1((l1) objX0)));
        }

        private b() {
        }
    }

    public n(h0 h0Var, m0 m0Var) {
        t.e(h0Var, "module");
        t.e(m0Var, "notFoundClasses");
        this.f24397a = m0Var;
        this.f24398b = y8.p.b(y8.s.PUBLICATION, new m(h0Var));
        this.f24399c = new a(1);
        this.f24400d = new a(1);
        this.f24401e = new a(1);
        this.f24402f = new a(2);
        this.f24403g = new a(3);
        this.f24404h = new a(1);
        this.f24405i = new a(2);
        this.f24406j = new a(3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ca.e c(String str, int i10) {
        gb.f fVarL = gb.f.l(str);
        t.d(fVarL, "identifier(...)");
        ca.h hVarE = e().e(fVarL, ka.d.FROM_REFLECTION);
        ca.e eVar = hVarE instanceof ca.e ? (ca.e) hVarE : null;
        return eVar == null ? this.f24397a.d(new gb.b(o.f24432y, fVarL), u.e(Integer.valueOf(i10))) : eVar;
    }

    private final rb.k e() {
        return (rb.k) this.f24398b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final rb.k f(h0 h0Var) {
        return h0Var.z0(o.f24432y).u();
    }

    public final ca.e d() {
        return this.f24399c.a(this, f24396l[0]);
    }
}

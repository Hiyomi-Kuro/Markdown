package ha;

import ca.h0;
import m9.t;
import ub.n;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f11658c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f11659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ha.a f11660b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final k a(ClassLoader classLoader) {
            t.e(classLoader, "classLoader");
            g gVar = new g(classLoader);
            za.k.a aVar = za.k.f24593b;
            ClassLoader classLoader2 = n0.class.getClassLoader();
            t.d(classLoader2, "getClassLoader(...)");
            za.k.a.C0422a c0422aA = aVar.a(gVar, new g(classLoader2), new d(classLoader), "runtime module for " + classLoader, j.f11657b, l.f11661a);
            return new k(c0422aA.a().a(), new ha.a(c0422aA.b(), gVar), null);
        }

        private a() {
        }
    }

    public /* synthetic */ k(n nVar, ha.a aVar, m9.k kVar) {
        this(nVar, aVar);
    }

    public final n a() {
        return this.f11659a;
    }

    public final h0 b() {
        return this.f11659a.q();
    }

    public final ha.a c() {
        return this.f11660b;
    }

    private k(n nVar, ha.a aVar) {
        this.f11659a = nVar;
        this.f11660b = aVar;
    }
}

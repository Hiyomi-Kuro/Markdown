package na;

import bb.r;
import bb.s;
import java.util.List;
import java.util.ServiceLoader;
import la.q;
import la.v;
import la.w;
import la.x;
import la.z;
import m9.t;
import y8.o;
import y8.p;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f14746a = a.f14747a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f14747a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final o f14748b = p.a(m.f14745p);

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final List a() {
            ServiceLoader serviceLoaderLoad = ServiceLoader.load(n.class, n.class.getClassLoader());
            t.d(serviceLoaderLoad, "load(...)");
            List listJ0 = u.J0(serviceLoaderLoad);
            if (listJ0.isEmpty()) {
                throw new IllegalStateException("No MetadataExtensions instances found in the classpath. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
            }
            return listJ0;
        }

        public final List c() {
            return (List) f14748b.getValue();
        }
    }

    void a(la.j jVar, bb.e eVar, ma.e eVar2);

    i b();

    h c();

    d d();

    j e();

    void f(la.g gVar, bb.c cVar, ma.e eVar);

    void g(w wVar, s sVar, ma.e eVar);

    void h(v vVar, r rVar, ma.e eVar);

    void i(q qVar, bb.h hVar, ma.e eVar);

    b j();

    g k();

    void l(la.s sVar, bb.j jVar, ma.e eVar);

    void m(z zVar, bb.v vVar, ma.e eVar);

    k n();

    void o(la.t tVar, bb.o oVar, ma.e eVar);

    l p();

    void q(x xVar, bb.t tVar, ma.e eVar);

    c r();
}

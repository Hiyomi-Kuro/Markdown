package z9;

import ca.h0;
import ca.o0;
import java.util.ServiceLoader;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f24358a = a.f24359a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f24359a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final y8.o f24360b = y8.p.b(y8.s.PUBLICATION, z9.a.f24357p);

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final b a() {
            ServiceLoader serviceLoaderLoad = ServiceLoader.load(b.class, b.class.getClassLoader());
            t.b(serviceLoaderLoad);
            b bVar = (b) u.c0(serviceLoaderLoad);
            if (bVar != null) {
                return bVar;
            }
            throw new IllegalStateException("No BuiltInsLoader implementation was found. Please ensure that the META-INF/services/ is not stripped from your application and that the Java virtual machine is not running under a security manager");
        }

        public final b c() {
            return (b) f24360b.getValue();
        }
    }

    o0 a(xb.n nVar, h0 h0Var, Iterable iterable, ea.c cVar, ea.a aVar, boolean z10);
}

package s8;

import androidx.lifecycle.i0;
import androidx.lifecycle.q0;
import androidx.lifecycle.t0;
import androidx.lifecycle.u0;
import java.io.Closeable;
import java.util.Map;
import l9.l;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c implements t0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s5.a.c f18284d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f18285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final t0.c f18286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t0.c f18287c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class a implements s5.a.c {
        a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class b implements t0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ r8.d f18288a;

        b(r8.d dVar) {
            this.f18288a = dVar;
        }

        private q0 d(p8.d dVar, Class cls, s5.a aVar) {
            x8.a aVar2 = (x8.a) ((InterfaceC0340c) n8.a.a(dVar, InterfaceC0340c.class)).a().get(cls);
            l lVar = (l) aVar.a(c.f18284d);
            Object obj = ((InterfaceC0340c) n8.a.a(dVar, InterfaceC0340c.class)).b().get(cls);
            if (obj == null) {
                if (lVar != null) {
                    throw new IllegalStateException("Found creation callback but class " + cls.getName() + " does not have an assisted factory specified in @HiltViewModel.");
                }
                if (aVar2 != null) {
                    return (q0) aVar2.get();
                }
                throw new IllegalStateException("Expected the @HiltViewModel-annotated class " + cls.getName() + " to be available in the multi-binding of @HiltViewModelMap but none was found.");
            }
            if (aVar2 != null) {
                throw new AssertionError("Found the @HiltViewModel-annotated class " + cls.getName() + " in both the multi-bindings of @HiltViewModelMap and @HiltViewModelAssistedMap.");
            }
            if (lVar != null) {
                return (q0) lVar.m(obj);
            }
            throw new IllegalStateException("Found @HiltViewModel-annotated class " + cls.getName() + " using @AssistedInject but no creation callback was provided in CreationExtras.");
        }

        @Override // androidx.lifecycle.t0.c
        public /* synthetic */ q0 a(Class cls) {
            return u0.a(this, cls);
        }

        @Override // androidx.lifecycle.t0.c
        public q0 b(Class cls, s5.a aVar) {
            final e eVar = new e();
            q0 q0VarD = d(this.f18288a.a(i0.a(aVar)).b(eVar).build(), cls, aVar);
            q0VarD.a(new Closeable() { // from class: s8.d
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    eVar.a();
                }
            });
            return q0VarD;
        }

        @Override // androidx.lifecycle.t0.c
        public /* synthetic */ q0 c(t9.c cVar, s5.a aVar) {
            return u0.c(this, cVar, aVar);
        }
    }

    /* JADX INFO: renamed from: s8.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface InterfaceC0340c {
        Map a();

        Map b();
    }

    public c(Map map, t0.c cVar, r8.d dVar) {
        this.f18285a = map;
        this.f18286b = cVar;
        this.f18287c = new b(dVar);
    }

    @Override // androidx.lifecycle.t0.c
    public q0 a(Class cls) {
        return this.f18285a.containsKey(cls) ? this.f18287c.a(cls) : this.f18286b.a(cls);
    }

    @Override // androidx.lifecycle.t0.c
    public q0 b(Class cls, s5.a aVar) {
        return this.f18285a.containsKey(cls) ? this.f18287c.b(cls, aVar) : this.f18286b.b(cls, aVar);
    }

    @Override // androidx.lifecycle.t0.c
    public /* synthetic */ q0 c(t9.c cVar, s5.a aVar) {
        return u0.c(this, cVar, aVar);
    }
}

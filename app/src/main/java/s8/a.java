package s8;

import androidx.lifecycle.t0;
import c.__NativeAlias_j_84a516;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: s8.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface InterfaceC0339a {
        b b();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f18282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final r8.d f18283b;

        b(Map map, r8.d dVar) {
            this.f18282a = map;
            this.f18283b = dVar;
        }

        private t0.c b(t0.c cVar) {
            return new c(this.f18282a, (t0.c) v8.c.a(cVar), this.f18283b);
        }

        t0.c a(__NativeAlias_j_84a516 jVar, t0.c cVar) {
            return b(cVar);
        }
    }

    public static t0.c a(__NativeAlias_j_84a516 jVar, t0.c cVar) {
        return ((InterfaceC0339a) n8.a.a(jVar, InterfaceC0339a.class)).b().a(jVar, cVar);
    }
}

package rb;

import java.util.Collection;
import java.util.Set;
import z8.x0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface k extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f17379a = a.f17380a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f17380a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final l9.l f17381b = j.f17378p;

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean a(gb.f fVar) {
            m9.t.e(fVar, "it");
            return true;
        }

        public final l9.l c() {
            return f17381b;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends l {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f17382b = new b();

        private b() {
        }

        @Override // rb.l, rb.k
        public Set a() {
            return x0.d();
        }

        @Override // rb.l, rb.k
        public Set c() {
            return x0.d();
        }

        @Override // rb.l, rb.k
        public Set g() {
            return x0.d();
        }
    }

    Set a();

    Collection b(gb.f fVar, ka.b bVar);

    Set c();

    Collection d(gb.f fVar, ka.b bVar);

    Set g();
}

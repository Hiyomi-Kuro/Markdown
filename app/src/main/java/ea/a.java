package ea;

import ca.e;
import gb.f;
import java.util.Collection;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: ea.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0159a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0159a f9703a = new C0159a();

        private C0159a() {
        }

        @Override // ea.a
        public Collection a(e eVar) {
            t.e(eVar, "classDescriptor");
            return u.l();
        }

        @Override // ea.a
        public Collection b(f fVar, e eVar) {
            t.e(fVar, "name");
            t.e(eVar, "classDescriptor");
            return u.l();
        }

        @Override // ea.a
        public Collection c(e eVar) {
            t.e(eVar, "classDescriptor");
            return u.l();
        }

        @Override // ea.a
        public Collection d(e eVar) {
            t.e(eVar, "classDescriptor");
            return u.l();
        }
    }

    Collection a(e eVar);

    Collection b(f fVar, e eVar);

    Collection c(e eVar);

    Collection d(e eVar);
}

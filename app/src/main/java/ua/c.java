package ua;

import java.util.Collection;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface c {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20305a = new a();

        private a() {
        }

        @Override // ua.c
        public Set a() {
            return z8.x0.d();
        }

        @Override // ua.c
        public xa.n b(gb.f fVar) {
            m9.t.e(fVar, "name");
            return null;
        }

        @Override // ua.c
        public xa.w c(gb.f fVar) {
            m9.t.e(fVar, "name");
            return null;
        }

        @Override // ua.c
        public Set e() {
            return z8.x0.d();
        }

        @Override // ua.c
        public Set f() {
            return z8.x0.d();
        }

        @Override // ua.c
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public List d(gb.f fVar) {
            m9.t.e(fVar, "name");
            return z8.u.l();
        }
    }

    Set a();

    xa.n b(gb.f fVar);

    xa.w c(gb.f fVar);

    Collection d(gb.f fVar);

    Set e();

    Set f();
}

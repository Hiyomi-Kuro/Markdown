package s4;

import java.util.Map;
import m9.t;
import z8.p0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f18177a;

        public a(String str) {
            t.e(str, "name");
            this.f18177a = str;
        }

        public final String a() {
            return this.f18177a;
        }

        public boolean equals(Object obj) {
            if (obj instanceof a) {
                return t.a(this.f18177a, ((a) obj).f18177a);
            }
            return false;
        }

        public int hashCode() {
            return this.f18177a.hashCode();
        }

        public String toString() {
            return this.f18177a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {
    }

    public abstract Map a();

    public abstract Object b(a aVar);

    public final c c() {
        return new c(z8.p0.v(a()), false);
    }

    public final f d() {
        return new c(z8.p0.v(a()), true);
    }
}

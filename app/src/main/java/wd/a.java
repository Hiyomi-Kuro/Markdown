package wd;

import kd.g;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: wd.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0382a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0382a f22473a = new C0382a();

        private C0382a() {
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof C0382a);
        }

        public int hashCode() {
            return 1871608539;
        }

        public String toString() {
            return "Error";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final kd.b f22474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kd.a f22475b;

        public b(kd.b bVar, kd.a aVar) {
            t.e(bVar, "quickAction");
            t.e(aVar, "entrypointSurfaceKey");
            this.f22474a = bVar;
            this.f22475b = aVar;
        }

        public final kd.a a() {
            return this.f22475b;
        }

        public final kd.b b() {
            return this.f22474a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return t.a(this.f22474a, bVar.f22474a) && t.a(this.f22475b, bVar.f22475b);
        }

        public int hashCode() {
            return (this.f22474a.hashCode() * 31) + this.f22475b.hashCode();
        }

        public String toString() {
            return "Loaded(quickAction=" + this.f22474a + ", entrypointSurfaceKey=" + this.f22475b + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final g f22476a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final kd.a f22477b;

        public c(g gVar, kd.a aVar) {
            t.e(gVar, "quickActionKind");
            t.e(aVar, "entrypointSurfaceKey");
            this.f22476a = gVar;
            this.f22477b = aVar;
        }

        public final kd.a a() {
            return this.f22477b;
        }

        public final g b() {
            return this.f22476a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f22476a == cVar.f22476a && t.a(this.f22477b, cVar.f22477b);
        }

        public int hashCode() {
            return (this.f22476a.hashCode() * 31) + this.f22477b.hashCode();
        }

        public String toString() {
            return "Loading(quickActionKind=" + this.f22476a + ", entrypointSurfaceKey=" + this.f22477b + ")";
        }
    }
}

package ha;

import ca.h1;
import ia.u;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements wa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f11661a = new l();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements wa.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u f11662b;

        public a(u uVar) {
            t.e(uVar, "javaElement");
            this.f11662b = uVar;
        }

        @Override // ca.g1
        public h1 a() {
            h1 h1Var = h1.f7162a;
            t.d(h1Var, "NO_SOURCE_FILE");
            return h1Var;
        }

        @Override // wa.a
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public u b() {
            return this.f11662b;
        }

        public String toString() {
            return a.class.getName() + ": " + b();
        }
    }

    private l() {
    }

    @Override // wa.b
    public wa.a a(xa.l lVar) {
        t.e(lVar, "javaElement");
        return new a((u) lVar);
    }
}

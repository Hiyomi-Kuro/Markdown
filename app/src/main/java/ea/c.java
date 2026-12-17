package ea;

import ca.e;
import ca.f1;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface c {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9704a = new a();

        private a() {
        }

        @Override // ea.c
        public boolean e(e eVar, f1 f1Var) {
            t.e(eVar, "classDescriptor");
            t.e(f1Var, "functionDescriptor");
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f9705a = new b();

        private b() {
        }

        @Override // ea.c
        public boolean e(e eVar, f1 f1Var) {
            t.e(eVar, "classDescriptor");
            t.e(f1Var, "functionDescriptor");
            return !f1Var.getAnnotations().i(d.a());
        }
    }

    boolean e(e eVar, f1 f1Var);
}

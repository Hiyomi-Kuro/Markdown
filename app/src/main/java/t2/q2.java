package t2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface q2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f19254a = a.f19255a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f19255a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final q2 f19256b = new q2() { // from class: t2.n2
            @Override // t2.q2
            public final boolean a(q1.g gVar, q1.g gVar2) {
                return q2.a.d(gVar, gVar2);
            }
        };

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final q2 f19257c = new q2() { // from class: t2.o2
            @Override // t2.q2
            public final boolean a(q1.g gVar, q1.g gVar2) {
                return q2.a.e(gVar, gVar2);
            }
        };

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final q2 f19258d = new q2() { // from class: t2.p2
            @Override // t2.q2
            public final boolean a(q1.g gVar, q1.g gVar2) {
                return q2.a.f(gVar, gVar2);
            }
        };

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean d(q1.g gVar, q1.g gVar2) {
            return gVar.p(gVar2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean e(q1.g gVar, q1.g gVar2) {
            return !gVar2.o() && gVar.h() >= gVar2.h() && gVar.i() <= gVar2.i() && gVar.k() >= gVar2.k() && gVar.e() <= gVar2.e();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean f(q1.g gVar, q1.g gVar2) {
            return gVar2.b(gVar.g());
        }

        public final q2 g() {
            return f19256b;
        }

        public final q2 h() {
            return f19258d;
        }
    }

    boolean a(q1.g gVar, q1.g gVar2);
}

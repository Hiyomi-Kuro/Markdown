package k6;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b.c f13313a = new b.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b.C0246b f13314b = new b.C0246b();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class b {

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Throwable f13315a;

            public a(Throwable th) {
                this.f13315a = th;
            }

            public Throwable a() {
                return this.f13315a;
            }

            public String toString() {
                return String.format("FAILURE (%s)", this.f13315a.getMessage());
            }
        }

        /* JADX INFO: renamed from: k6.n$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0246b extends b {
            public String toString() {
                return "IN_PROGRESS";
            }

            private C0246b() {
            }
        }

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class c extends b {
            public String toString() {
                return "SUCCESS";
            }

            private c() {
            }
        }

        b() {
        }
    }


    m8.a a();
}

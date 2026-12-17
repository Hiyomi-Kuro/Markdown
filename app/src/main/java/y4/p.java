package y4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f23596a = a.f23597b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements p {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ a f23597b = new a();

        private a() {
        }

        @Override // y4.p
        public boolean a(l9.l lVar) {
            return true;
        }

        @Override // y4.p
        public Object b(Object obj, l9.p pVar) {
            return obj;
        }

        @Override // y4.p
        public boolean c(l9.l lVar) {
            return false;
        }

        @Override // y4.p
        public p d(p pVar) {
            return pVar;
        }

        public String toString() {
            return "Modifier";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface b extends p {
    }

    boolean a(l9.l lVar);

    Object b(Object obj, l9.p pVar);

    boolean c(l9.l lVar);

    p d(p pVar);
}

package y4;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface d extends p.b {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final m5.a f23569b;

        public a(m5.a aVar) {
            this.f23569b = aVar;
        }

        @Override // y4.p
        public /* synthetic */ boolean a(l9.l lVar) {
            return q.a(this, lVar);
        }

        @Override // y4.p
        public /* synthetic */ Object b(Object obj, l9.p pVar) {
            return q.c(this, obj, pVar);
        }

        @Override // y4.p
        public /* synthetic */ boolean c(l9.l lVar) {
            return q.b(this, lVar);
        }

        @Override // y4.p
        public /* synthetic */ p d(p pVar) {
            return o.a(this, pVar);
        }

        public final m5.a e() {
            return this.f23569b;
        }

        public String toString() {
            return "BackgroundModifier(colorProvider=" + this.f23569b + ')';
        }
    }
}

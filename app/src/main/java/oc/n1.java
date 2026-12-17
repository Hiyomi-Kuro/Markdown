package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface n1 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements n1 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final l9.l f15004p;

        public a(l9.l lVar) {
            this.f15004p = lVar;
        }

        @Override // oc.n1
        public void c(Throwable th) {
            this.f15004p.m(th);
        }

        public String toString() {
            return "InternalCompletionHandler.UserSupplied[" + n0.a(this.f15004p) + '@' + n0.b(this) + ']';
        }
    }

    void c(Throwable th);
}

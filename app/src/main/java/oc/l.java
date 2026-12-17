package oc;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface l extends f2 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l9.l f14990a;

        public a(l9.l lVar) {
            this.f14990a = lVar;
        }

        @Override // oc.l
        public void c(Throwable th) {
            this.f14990a.m(th);
        }

        public String toString() {
            return "CancelHandler.UserSupplied[" + n0.a(this.f14990a) + '@' + n0.b(this) + ']';
        }
    }

    void c(Throwable th);
}

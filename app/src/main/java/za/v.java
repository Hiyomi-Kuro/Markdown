package za;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public interface v extends ub.a0 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static abstract class a {

        /* JADX INFO: renamed from: za.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class C0423a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final x f24630a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final byte[] f24631b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0423a(x xVar, byte[] bArr) {
                super(null);
                m9.t.e(xVar, "kotlinJvmBinaryClass");
                this.f24630a = xVar;
                this.f24631b = bArr;
            }

            public final x b() {
                return this.f24630a;
            }

            public /* synthetic */ C0423a(x xVar, byte[] bArr, int i10, m9.k kVar) {
                this(xVar, (i10 & 2) != 0 ? null : bArr);
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final x a() {
            C0423a c0423a = this instanceof C0423a ? (C0423a) this : null;
            if (c0423a != null) {
                return c0423a.b();
            }
            return null;
        }

        private a() {
        }
    }

    a a(gb.b bVar, db.c cVar);

    a c(xa.g gVar, db.c cVar);
}

package mb;

import ca.h0;
import y8.n0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f14477b = new a(null);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final l a(String str) {
            m9.t.e(str, "message");
            return new b(str);
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends l {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f14478c;

        public b(String str) {
            m9.t.e(str, "message");
            this.f14478c = str;
        }

        @Override // mb.g
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ac.i a(h0 h0Var) {
            m9.t.e(h0Var, "module");
            return ac.l.d(ac.k.f976x0, this.f14478c);
        }

        @Override // mb.g
        public String toString() {
            return this.f14478c;
        }
    }

    public l() {
        super(n0.f23721a);
    }

    @Override // mb.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public n0 b() {
        throw new UnsupportedOperationException();
    }
}

package x2;

import x0.n5;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface k0 extends n5 {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements k0 {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Object f23050p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final boolean f23051q;

        public a(Object obj, boolean z10) {
            this.f23050p = obj;
            this.f23051q = z10;
        }

        @Override // x2.k0
        public boolean f() {
            return this.f23051q;
        }

        @Override // x0.n5
        public Object getValue() {
            return this.f23050p;
        }

        public /* synthetic */ a(Object obj, boolean z10, int i10, m9.k kVar) {
            this(obj, (i10 & 2) != 0 ? true : z10);
        }
    }

    boolean f();
}

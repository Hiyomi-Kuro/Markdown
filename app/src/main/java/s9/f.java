package s9;

import m9.k;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
// The original R8 class retains c but has no e/p implementations.
// The guarded source-class transform restores that exact interface after Javac.
public final class f extends d {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final a f18303t = new a(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final f f18304u = new f(1, 0);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final f a() {
            return f.s();
        }

        private a() {
        }
    }

    public static final f s() {
        return f18304u;
    }

    public f(int i10, int i11) {
        super(i10, i11, 1);
    }

    @Override // s9.d
    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        if (isEmpty() && ((f) obj).isEmpty()) {
            return true;
        }
        f fVar = (f) obj;
        return h() == fVar.h() && j() == fVar.j();
    }

    @Override // s9.d
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (h() * 31) + j();
    }

    @Override // s9.d
    public boolean isEmpty() {
        return h() > j();
    }

    public Integer t() {
        return Integer.valueOf(j());
    }

    @Override // s9.d
    public String toString() {
        return h() + ".." + j();
    }

    public Integer u() {
        return Integer.valueOf(h());
    }
}

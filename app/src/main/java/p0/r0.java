package p0;
import p.r;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f15721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f15722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f15723c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final e3.i f15724a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f15725b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f15726c;

        public a(e3.i iVar, int i10, long j10) {
            this.f15724a = iVar;
            this.f15725b = i10;
            this.f15726c = j10;
        }

        public static /* synthetic */ a b(a aVar, e3.i iVar, int i10, long j10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                iVar = aVar.f15724a;
            }
            if ((i11 & 2) != 0) {
                i10 = aVar.f15725b;
            }
            if ((i11 & 4) != 0) {
                j10 = aVar.f15726c;
            }
            return aVar.a(iVar, i10, j10);
        }

        public final a a(e3.i iVar, int i10, long j10) {
            return new a(iVar, i10, j10);
        }

        public final int c() {
            return this.f15725b;
        }

        public final long d() {
            return this.f15726c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f15724a == aVar.f15724a && this.f15725b == aVar.f15725b && this.f15726c == aVar.f15726c;
        }

        public int hashCode() {
            return (((this.f15724a.hashCode() * 31) + this.f15725b) * 31) + r.a(this.f15726c);
        }

        public String toString() {
            return "AnchorInfo(direction=" + this.f15724a + ", offset=" + this.f15725b + ", selectableId=" + this.f15726c + ')';
        }
    }

    public r0(a aVar, a aVar2, boolean z10) {
        this.f15721a = aVar;
        this.f15722b = aVar2;
        this.f15723c = z10;
    }

    public static /* synthetic */ r0 b(r0 r0Var, a aVar, a aVar2, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = r0Var.f15721a;
        }
        if ((i10 & 2) != 0) {
            aVar2 = r0Var.f15722b;
        }
        if ((i10 & 4) != 0) {
            z10 = r0Var.f15723c;
        }
        return r0Var.a(aVar, aVar2, z10);
    }

    public final r0 a(a aVar, a aVar2, boolean z10) {
        return new r0(aVar, aVar2, z10);
    }

    public final a c() {
        return this.f15722b;
    }

    public final boolean d() {
        return this.f15723c;
    }

    public final a e() {
        return this.f15721a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return m9.t.a(this.f15721a, r0Var.f15721a) && m9.t.a(this.f15722b, r0Var.f15722b) && this.f15723c == r0Var.f15723c;
    }

    public int hashCode() {
        return (((this.f15721a.hashCode() * 31) + this.f15722b.hashCode()) * 31) + u.__NativeAlias_w_51e698.a(this.f15723c);
    }

    public String toString() {
        return "Selection(start=" + this.f15721a + ", end=" + this.f15722b + ", handlesCrossed=" + this.f15723c + ')';
    }
}

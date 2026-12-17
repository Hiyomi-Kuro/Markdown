package s;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class y0 implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f17934a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends __NativeAlias_x0_a0f149 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f17935c;

        public /* synthetic */ a(Object obj, f0 f0Var, int i10, m9.k kVar) {
            this(obj, f0Var, i10);
        }

        public final int d() {
            return this.f17935c;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return m9.t.a(aVar.b(), b()) && m9.t.a(aVar.a(), a()) && w.c(aVar.f17935c, this.f17935c);
        }

        public int hashCode() {
            Object objB = b();
            return ((((objB != null ? objB.hashCode() : 0) * 31) + w.d(this.f17935c)) * 31) + a().hashCode();
        }

        public /* synthetic */ a(Object obj, f0 f0Var, int i10, int i11, m9.k kVar) {
            this(obj, (i11 & 2) != 0 ? h0.e() : f0Var, (i11 & 4) != 0 ? w.f17885a.a() : i10, null);
        }

        private a(Object obj, f0 f0Var, int i10) {
            super(obj, f0Var, null);
            this.f17935c = i10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends __NativeAlias_z0_a0f149 {
        public b() {
            super(null);
        }

        public a f(Object obj, int i10) {
            a aVar = new a(obj, null, 0, 6, null);
            c().r(i10, aVar);
            return aVar;
        }
    }

    public y0(b bVar) {
        this.f17934a = bVar;
    }

    @Override // s.e0, s.l
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public x3 a(q2 q2Var) {
        long[] jArr;
        int[] iArr;
        char c10;
        p.e0 e0Var = new p.e0(this.f17934a.c().d() + 2);
        p.f0 f0Var = new p.f0(this.f17934a.c().d());
        p.f0 f0VarC = this.f17934a.c();
        int[] iArr2 = f0VarC.f15326b;
        Object[] objArr = f0VarC.f15327c;
        long[] jArr2 = f0VarC.f15325a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr2[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            int i14 = iArr2[i13];
                            a aVar = (a) objArr[i13];
                            e0Var.i(i14);
                            c10 = '\b';
                            f0Var.r(i14, new w3((__NativeAlias_t_a0f149) q2Var.a().m(aVar.b()), aVar.a(), aVar.d(), null));
                        } else {
                            c10 = '\b';
                        }
                        j10 >>= c10;
                        i12++;
                        jArr2 = jArr2;
                        iArr2 = iArr2;
                    }
                    jArr = jArr2;
                    iArr = iArr2;
                    if (i11 != 8) {
                        break;
                    }
                } else {
                    jArr = jArr2;
                    iArr = iArr2;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                jArr2 = jArr;
                iArr2 = iArr;
            }
        }
        if (!this.f17934a.c().a(0)) {
            e0Var.h(0, 0);
        }
        if (!this.f17934a.c().a(this.f17934a.b())) {
            e0Var.i(this.f17934a.b());
        }
        e0Var.p();
        return new x3(e0Var, f0Var, this.f17934a.b(), this.f17934a.a(), h0.e(), w.f17885a.a(), null);
    }
}

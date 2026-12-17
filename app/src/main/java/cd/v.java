package cd;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f7361e = new a(null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long[] f7362f = new long[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ad.f f7363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final l9.p f7364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f7365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long[] f7366d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    public v(ad.f fVar, l9.p pVar) {
        m9.t.e(fVar, "descriptor");
        m9.t.e(pVar, "readIfAbsent");
        this.f7363a = fVar;
        this.f7364b = pVar;
        int iQ = fVar.q();
        if (iQ <= 64) {
            this.f7365c = iQ != 64 ? (-1) << iQ : 0L;
            this.f7366d = f7362f;
        } else {
            this.f7365c = 0L;
            this.f7366d = e(iQ);
        }
    }

    private final void b(int i10) {
        int i11 = (i10 >>> 6) - 1;
        long[] jArr = this.f7366d;
        jArr[i11] = jArr[i11] | (1 << (i10 & 63));
    }

    private final int c() {
        int length = this.f7366d.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            int i12 = i11 * 64;
            long j10 = this.f7366d[i10];
            while (j10 != -1) {
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
                j10 |= 1 << iNumberOfTrailingZeros;
                int i13 = iNumberOfTrailingZeros + i12;
                if (((Boolean) this.f7364b.u(this.f7363a, Integer.valueOf(i13))).booleanValue()) {
                    this.f7366d[i10] = j10;
                    return i13;
                }
            }
            this.f7366d[i10] = j10;
            i10 = i11;
        }
        return -1;
    }

    private final long[] e(int i10) {
        long[] jArr = new long[(i10 - 1) >>> 6];
        if ((i10 & 63) != 0) {
            jArr[z8.n.U(jArr)] = (-1) << i10;
        }
        return jArr;
    }

    public final void a(int i10) {
        if (i10 < 64) {
            this.f7365c |= 1 << i10;
        } else {
            b(i10);
        }
    }

    public final int d() {
        int iNumberOfTrailingZeros;
        int iQ = this.f7363a.q();
        do {
            long j10 = this.f7365c;
            if (j10 == -1) {
                if (iQ > 64) {
                    return c();
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j10);
            this.f7365c |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) this.f7364b.u(this.f7363a, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }
}

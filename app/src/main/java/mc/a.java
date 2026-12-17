package mc;

import kotlin.jvm.internal.LongCompanionObject;
import kotlin.time.DurationKt;
import kotlin.time.InstantKt;
import lc.p;
import m9.k;
import m9.t;
import p.r;
import s9.g;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Comparable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C0273a f14497q = new C0273a(null);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f14498r = n(0);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final long f14499s = c.b(DurationKt.MAX_MILLIS);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final long f14500t = c.b(-4611686018427387903L);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final long f14501p;

    /* JADX INFO: renamed from: mc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0273a {
        public /* synthetic */ C0273a(k kVar) {
            this();
        }

        public final long a() {
            return a.f14499s;
        }

        public final long b() {
            return a.f14498r;
        }

        public final long c(String str) {
            t.e(str, "value");
            try {
                return c.p(str, true);
            } catch (IllegalArgumentException e10) {
                throw new IllegalArgumentException("Invalid ISO duration string format: '" + str + "'.", e10);
            }
        }

        private C0273a() {
        }
    }

    private /* synthetic */ a(long j10) {
        this.f14501p = j10;
    }

    private static final d A(long j10) {
        return F(j10) ? d.NANOSECONDS : d.MILLISECONDS;
    }

    private static final long B(long j10) {
        return j10 >> 1;
    }

    public static int C(long j10) {
        return r.a(j10);
    }

    public static final boolean D(long j10) {
        return !G(j10);
    }

    private static final boolean E(long j10) {
        return (((int) j10) & 1) == 1;
    }

    private static final boolean F(long j10) {
        return (((int) j10) & 1) == 0;
    }

    public static final boolean G(long j10) {
        return j10 == f14499s || j10 == f14500t;
    }

    public static final boolean H(long j10) {
        return j10 < 0;
    }

    public static final boolean I(long j10) {
        return j10 > 0;
    }

    public static final long J(long j10, long j11) {
        if (G(j10)) {
            if (D(j11) || (j11 ^ j10) >= 0) {
                return j10;
            }
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (G(j11)) {
            return j11;
        }
        if ((((int) j10) & 1) != (((int) j11) & 1)) {
            return E(j10) ? g(j10, B(j10), B(j11)) : g(j10, B(j11), B(j10));
        }
        long jB = B(j10) + B(j11);
        return F(j10) ? c.m(jB) : c.k(jB);
    }

    public static final String K(long j10) {
        StringBuilder sb2 = new StringBuilder();
        if (H(j10)) {
            sb2.append('-');
        }
        sb2.append("PT");
        long jQ = q(j10);
        long jT = t(jQ);
        int iX = x(jQ);
        int iZ = z(jQ);
        int iY = y(jQ);
        long j11 = G(j10) ? 9999999999999L : jT;
        boolean z10 = false;
        boolean z11 = j11 != 0;
        boolean z12 = (iZ == 0 && iY == 0) ? false : true;
        if (iX != 0 || (z12 && z11)) {
            z10 = true;
        }
        if (z11) {
            sb2.append(j11);
            sb2.append('H');
        }
        if (z10) {
            sb2.append(iX);
            sb2.append('M');
        }
        if (z12 || (!z11 && !z10)) {
            i(j10, sb2, iZ, iY, 9, "S", true);
        }
        return sb2.toString();
    }

    public static final long L(long j10, d dVar) {
        t.e(dVar, "unit");
        if (j10 == f14499s) {
            return LongCompanionObject.MAX_VALUE;
        }
        if (j10 == f14500t) {
            return Long.MIN_VALUE;
        }
        return e.b(B(j10), A(j10), dVar);
    }

    public static String M(long j10) {
        if (j10 == 0) {
            return "0s";
        }
        if (j10 == f14499s) {
            return "Infinity";
        }
        if (j10 == f14500t) {
            return "-Infinity";
        }
        boolean zH = H(j10);
        StringBuilder sb2 = new StringBuilder();
        if (zH) {
            sb2.append('-');
        }
        long jQ = q(j10);
        long jS = s(jQ);
        int iR = r(jQ);
        int iX = x(jQ);
        int iZ = z(jQ);
        int iY = y(jQ);
        int i10 = 0;
        boolean z10 = jS != 0;
        boolean z11 = iR != 0;
        boolean z12 = iX != 0;
        boolean z13 = (iZ == 0 && iY == 0) ? false : true;
        if (z10) {
            sb2.append(jS);
            sb2.append('d');
            i10 = 1;
        }
        if (z11 || (z10 && (z12 || z13))) {
            int i11 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iR);
            sb2.append('h');
            i10 = i11;
        }
        if (z12 || (z13 && (z11 || z10))) {
            int i12 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            sb2.append(iX);
            sb2.append('m');
            i10 = i12;
        }
        if (z13) {
            int i13 = i10 + 1;
            if (i10 > 0) {
                sb2.append(' ');
            }
            if (iZ != 0 || z10 || z11 || z12) {
                i(j10, sb2, iZ, iY, 9, "s", false);
            } else if (iY >= 1000000) {
                i(j10, sb2, iY / DurationKt.NANOS_IN_MILLIS, iY % DurationKt.NANOS_IN_MILLIS, 6, "ms", false);
            } else if (iY >= 1000) {
                i(j10, sb2, iY / 1000, iY % 1000, 3, "us", false);
            } else {
                sb2.append(iY);
                sb2.append("ns");
            }
            i10 = i13;
        }
        if (zH && i10 > 1) {
            sb2.insert(1, '(').append(')');
        }
        return sb2.toString();
    }

    public static final long N(long j10) {
        return c.i(-B(j10), ((int) j10) & 1);
    }

    private static final long g(long j10, long j11, long j12) {
        long jO = c.o(j12);
        long j13 = j11 + jO;
        if (-4611686018426L > j13 || j13 >= 4611686018427L) {
            return c.b(g.m(j13, -4611686018427387903L, DurationKt.MAX_MILLIS));
        }
        return c.l(c.n(j13) + (j12 - c.n(jO)));
    }

    private static final void i(long j10, StringBuilder sb2, int i10, int i11, int i12, String str, boolean z10) {
        sb2.append(i10);
        if (i11 != 0) {
            sb2.append('.');
            String strP0 = p.p0(String.valueOf(i11), i12, '0');
            int i13 = -1;
            int length = strP0.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i14 = length - 1;
                    if (strP0.charAt(length) != '0') {
                        i13 = length;
                        break;
                    } else if (i14 < 0) {
                        break;
                    } else {
                        length = i14;
                    }
                }
            }
            int i15 = i13 + 1;
            if (z10 || i15 >= 3) {
                sb2.append((CharSequence) strP0, 0, ((i13 + 3) / 3) * 3);
                t.d(sb2, "append(...)");
            } else {
                sb2.append((CharSequence) strP0, 0, i15);
                t.d(sb2, "append(...)");
            }
        }
        sb2.append(str);
    }

    public static final /* synthetic */ a j(long j10) {
        return new a(j10);
    }

    public static int m(long j10, long j11) {
        long j12 = j10 ^ j11;
        if (j12 < 0 || (((int) j12) & 1) == 0) {
            return t.h(j10, j11);
        }
        int i10 = (((int) j10) & 1) - (((int) j11) & 1);
        return H(j10) ? -i10 : i10;
    }

    public static long n(long j10) {
        if (!b.a()) {
            return j10;
        }
        if (F(j10)) {
            long jB = B(j10);
            if (-4611686018426999999L <= jB && jB < 4611686018427000000L) {
                return j10;
            }
            throw new AssertionError(B(j10) + " ns is out of nanoseconds range");
        }
        long jB2 = B(j10);
        if (-4611686018427387903L > jB2 || jB2 >= 4611686018427387904L) {
            throw new AssertionError(B(j10) + " ms is out of milliseconds range");
        }
        long jB3 = B(j10);
        if (-4611686018426L > jB3 || jB3 >= 4611686018427L) {
            return j10;
        }
        throw new AssertionError(B(j10) + " ms is denormalized");
    }

    public static boolean o(long j10, Object obj) {
        return (obj instanceof a) && j10 == ((a) obj).O();
    }

    public static final boolean p(long j10, long j11) {
        return j10 == j11;
    }

    public static final long q(long j10) {
        return H(j10) ? N(j10) : j10;
    }

    public static final int r(long j10) {
        if (G(j10)) {
            return 0;
        }
        return (int) (t(j10) % ((long) 24));
    }

    public static final long s(long j10) {
        return L(j10, d.DAYS);
    }

    public static final long t(long j10) {
        return L(j10, d.HOURS);
    }

    public static final long u(long j10) {
        return (E(j10) && D(j10)) ? B(j10) : L(j10, d.MILLISECONDS);
    }

    public static final long v(long j10) {
        return L(j10, d.MINUTES);
    }

    public static final long w(long j10) {
        return L(j10, d.SECONDS);
    }

    public static final int x(long j10) {
        if (G(j10)) {
            return 0;
        }
        return (int) (v(j10) % ((long) 60));
    }

    public static final int y(long j10) {
        if (G(j10)) {
            return 0;
        }
        return (int) (E(j10) ? c.n(B(j10) % ((long) 1000)) : B(j10) % ((long) InstantKt.NANOS_PER_SECOND));
    }

    public static final int z(long j10) {
        if (G(j10)) {
            return 0;
        }
        return (int) (w(j10) % ((long) 60));
    }

    public final /* synthetic */ long O() {
        return this.f14501p;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return l(((a) obj).O());
    }

    public boolean equals(Object obj) {
        return o(this.f14501p, obj);
    }

    public int hashCode() {
        return C(this.f14501p);
    }

    public int l(long j10) {
        return m(this.f14501p, j10);
    }

    public String toString() {
        return M(this.f14501p);
    }
}

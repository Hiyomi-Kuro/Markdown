package r1;

import kotlin.KotlinVersion;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class o1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f17182b = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f17183c = p1.d(4278190080L);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f17184d = p1.d(4282664004L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f17185e = p1.d(4287137928L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f17186f = p1.d(4291611852L);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f17187g = p1.d(4294967295L);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final long f17188h = p1.d(4294901760L);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f17189i = p1.d(4278255360L);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f17190j = p1.d(4278190335L);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f17191k = p1.d(4294967040L);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f17192l = p1.d(4278255615L);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f17193m = p1.d(4294902015L);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f17194n = p1.b(0);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final long f17195o = p1.a(0.0f, 0.0f, 0.0f, 0.0f, s1.k.f18063a.I());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f17196a;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        public final long a() {
            return o1.f17183c;
        }

        public final long b() {
            return o1.f17190j;
        }

        public final long c() {
            return o1.f17188h;
        }

        public final long d() {
            return o1.f17194n;
        }

        public final long e() {
            return o1.f17195o;
        }

        public final long f() {
            return o1.f17187g;
        }

        private a() {
        }
    }

    private /* synthetic */ o1(long j10) {
        this.f17196a = j10;
    }

    public static final /* synthetic */ o1 g(long j10) {
        return new o1(j10);
    }

    public static long h(long j10) {
        return j10;
    }

    public static final long i(long j10, s1.c cVar) {
        return s1.d.i(p(j10), cVar, 0, 2, null).a(j10);
    }

    public static final long j(long j10, float f10, float f11, float f12, float f13) {
        return p1.a(f11, f12, f13, f10, p(j10));
    }

    public static /* synthetic */ long k(long j10, float f10, float f11, float f12, float f13, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = n(j10);
        }
        float f14 = f10;
        if ((i10 & 2) != 0) {
            f11 = r(j10);
        }
        float f15 = f11;
        if ((i10 & 4) != 0) {
            f12 = q(j10);
        }
        float f16 = f12;
        if ((i10 & 8) != 0) {
            f13 = o(j10);
        }
        return j(j10, f14, f15, f16, f13);
    }

    public static boolean l(long j10, Object obj) {
        return (obj instanceof o1) && j10 == ((o1) obj).u();
    }

    public static final boolean m(long j10, long j11) {
        return y8.h0.i(j10, j11);
    }

    public static final float n(long j10) {
        float fC;
        float f10;
        if (y8.h0.f(63 & j10) == 0) {
            fC = (float) y8.p0.c(y8.h0.f(y8.h0.f(j10 >>> 56) & 255));
            f10 = 255.0f;
        } else {
            fC = (float) y8.p0.c(y8.h0.f(y8.h0.f(j10 >>> 6) & 1023));
            f10 = 1023.0f;
        }
        return fC / f10;
    }

    public static final float o(long j10) {
        int i10;
        int i11;
        if (y8.h0.f(63 & j10) == 0) {
            return ((float) y8.p0.c(y8.h0.f(y8.h0.f(j10 >>> 32) & 255))) / 255.0f;
        }
        short sF = (short) y8.h0.f(y8.h0.f(j10 >>> 16) & 65535);
        int i12 = Short.MIN_VALUE & sF;
        int i13 = ((65535 & sF) >>> 10) & 31;
        int i14 = sF & 1023;
        if (i13 != 0) {
            int i15 = i14 << 13;
            if (i13 == 31) {
                if (i15 != 0) {
                    i15 |= 4194304;
                }
                i10 = i15;
                i11 = KotlinVersion.MAX_COMPONENT_VALUE;
            } else {
                int i16 = i13 + 112;
                i10 = i15;
                i11 = i16;
            }
        } else {
            if (i14 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i14 + 1056964608) - v2.a();
                return i12 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i11 = 0;
            i10 = 0;
        }
        return Float.intBitsToFloat((i11 << 23) | (i12 << 16) | i10);
    }

    public static final s1.c p(long j10) {
        s1.k kVar = s1.k.f18063a;
        return kVar.v()[(int) y8.h0.f(j10 & 63)];
    }

    public static final float q(long j10) {
        int i10;
        int i11;
        if (y8.h0.f(63 & j10) == 0) {
            return ((float) y8.p0.c(y8.h0.f(y8.h0.f(j10 >>> 40) & 255))) / 255.0f;
        }
        short sF = (short) y8.h0.f(y8.h0.f(j10 >>> 32) & 65535);
        int i12 = Short.MIN_VALUE & sF;
        int i13 = ((65535 & sF) >>> 10) & 31;
        int i14 = sF & 1023;
        if (i13 != 0) {
            int i15 = i14 << 13;
            if (i13 == 31) {
                if (i15 != 0) {
                    i15 |= 4194304;
                }
                i10 = i15;
                i11 = KotlinVersion.MAX_COMPONENT_VALUE;
            } else {
                int i16 = i13 + 112;
                i10 = i15;
                i11 = i16;
            }
        } else {
            if (i14 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i14 + 1056964608) - v2.a();
                return i12 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i11 = 0;
            i10 = 0;
        }
        return Float.intBitsToFloat((i11 << 23) | (i12 << 16) | i10);
    }

    public static final float r(long j10) {
        int i10;
        int i11;
        if (y8.h0.f(63 & j10) == 0) {
            return ((float) y8.p0.c(y8.h0.f(y8.h0.f(j10 >>> 48) & 255))) / 255.0f;
        }
        short sF = (short) y8.h0.f(y8.h0.f(j10 >>> 48) & 65535);
        int i12 = Short.MIN_VALUE & sF;
        int i13 = ((65535 & sF) >>> 10) & 31;
        int i14 = sF & 1023;
        if (i13 != 0) {
            int i15 = i14 << 13;
            if (i13 == 31) {
                if (i15 != 0) {
                    i15 |= 4194304;
                }
                i10 = i15;
                i11 = KotlinVersion.MAX_COMPONENT_VALUE;
            } else {
                int i16 = i13 + 112;
                i10 = i15;
                i11 = i16;
            }
        } else {
            if (i14 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i14 + 1056964608) - v2.a();
                return i12 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i11 = 0;
            i10 = 0;
        }
        return Float.intBitsToFloat((i11 << 23) | (i12 << 16) | i10);
    }

    public static int s(long j10) {
        return y8.h0.j(j10);
    }

    public static String t(long j10) {
        return "Color(" + r(j10) + ", " + q(j10) + ", " + o(j10) + ", " + n(j10) + ", " + p(j10).f() + ')';
    }

    public boolean equals(Object obj) {
        return l(this.f17196a, obj);
    }

    public int hashCode() {
        return s(this.f17196a);
    }

    public String toString() {
        return t(this.f17196a);
    }

    public final /* synthetic */ long u() {
        return this.f17196a;
    }
}

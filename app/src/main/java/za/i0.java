package za;

import java.util.Spliterator;
import kotlin.io.ConstantsKt;
import kotlin.uuid.Uuid;
import yb.m2;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f24567l = new a(null);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final i0 f24568m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final i0 f24569n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final i0 f24570o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final i0 f24571p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final i0 f24572q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final i0 f24573r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final i0 f24574s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final i0 f24575t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final i0 f24576u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final i0 f24577v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final i0 f24578w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final i0 f24579x;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f24580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f24581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f24582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f24583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f24584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final i0 f24585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f24586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final i0 f24587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final i0 f24588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f24589j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f24590k;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f24591a;

        static {
            int[] iArr = new int[m2.values().length];
            try {
                iArr[m2.IN_VARIANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m2.INVARIANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f24591a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        boolean z15 = false;
        boolean z16 = false;
        i0 i0Var = new i0(z10, z11, z12, z13, z14, null, false, null, null, z15, z16, 2047, null);
        f24568m = i0Var;
        m9.k kVar = null;
        boolean z17 = false;
        boolean z18 = false;
        boolean z19 = false;
        boolean z20 = false;
        i0 i0Var2 = null;
        i0 i0Var3 = null;
        i0 i0Var4 = new i0(z17, z18, z15, z16, z19, null, z20, i0Var2, i0Var3, false, true, 1023, kVar);
        f24569n = i0Var4;
        boolean z21 = false;
        i0 i0Var5 = new i0(z17, z18, z15, z16, z19, null, z20, i0Var2, i0Var3, true, z21, 1535, kVar);
        f24570o = i0Var5;
        f24571p = new i0(z17, true, z15, z16, z19, null, z20, i0Var2, i0Var3, false, z21, 2045, kVar);
        f24572q = new i0(z10, z11, z12, z13, z14, i0Var, false, null, null, z15, z16, 2012, null);
        f24573r = new i0(false, false, z15, z16, false, i0Var5, z20, i0Var2, i0Var3, true, z21, 1500, kVar);
        m9.k kVar2 = null;
        boolean z22 = false;
        i0 i0Var6 = null;
        i0 i0Var7 = null;
        f24574s = new i0(z10, true, z12, z13, z14, i0Var, z22, i0Var6, i0Var7, z15, z16, 2012, kVar2);
        boolean z23 = false;
        f24575t = new i0(z10, z23, z12, true, z14, i0Var, z22, i0Var6, i0Var7, z15, z16, 2007, kVar2);
        boolean z24 = false;
        boolean z25 = false;
        boolean z26 = true;
        boolean z27 = false;
        boolean z28 = false;
        boolean z29 = true;
        f24576u = new i0(z24, z25, z15, z26, z27, i0Var4, z20, i0Var2, i0Var3, z28, z29, 983, kVar);
        f24577v = new i0(z24, z25, z15, z26, z27, i0Var4, z20, i0Var2, i0Var3, z28, z29, 919, kVar);
        boolean z30 = true;
        boolean z31 = false;
        i0 i0Var8 = null;
        boolean z32 = false;
        f24578w = new i0(z10, z23, z30, z31, z14, i0Var, false, null, i0Var8, z15, z32, 2008, null);
        f24579x = new i0(true, z30, z31, z14, false, null, true, i0Var8, null, z32, false, 1980, null);
    }

    public i0(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, i0 i0Var, boolean z15, i0 i0Var2, i0 i0Var3, boolean z16, boolean z17) {
        this.f24580a = z10;
        this.f24581b = z11;
        this.f24582c = z12;
        this.f24583d = z13;
        this.f24584e = z14;
        this.f24585f = i0Var;
        this.f24586g = z15;
        this.f24587h = i0Var2;
        this.f24588i = i0Var3;
        this.f24589j = z16;
        this.f24590k = z17;
    }

    public final boolean a() {
        return this.f24586g;
    }

    public final boolean b() {
        return this.f24589j;
    }

    public final boolean c() {
        return this.f24581b;
    }

    public final boolean d() {
        return this.f24580a;
    }

    public final boolean e() {
        return this.f24582c;
    }

    public final i0 f(m2 m2Var, boolean z10) {
        m9.t.e(m2Var, "effectiveVariance");
        if (!z10 || !this.f24582c) {
            int i10 = b.f24591a[m2Var.ordinal()];
            if (i10 == 1) {
                i0 i0Var = this.f24587h;
                if (i0Var != null) {
                    return i0Var;
                }
            } else if (i10 != 2) {
                i0 i0Var2 = this.f24585f;
                if (i0Var2 != null) {
                    return i0Var2;
                }
            } else {
                i0 i0Var3 = this.f24588i;
                if (i0Var3 != null) {
                    return i0Var3;
                }
            }
        }
        return this;
    }

    public final i0 g() {
        return new i0(this.f24580a, true, this.f24582c, this.f24583d, this.f24584e, this.f24585f, this.f24586g, this.f24587h, this.f24588i, this.f24589j, this.f24590k);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ i0(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, i0 i0Var, boolean z15, i0 i0Var2, i0 i0Var3, boolean z16, boolean z17, int i10, m9.k kVar) {
        this((i10 & 1) != 0 ? true : z10,
                (i10 & 2) != 0 ? true : z11,
                (i10 & 4) != 0 ? false : z12,
                (i10 & 8) != 0 ? false : z13,
                (i10 & 16) != 0 ? false : z14,
                (i10 & 32) != 0 ? null : i0Var,
                (i10 & 64) != 0 ? true : z15,
                (i10 & Uuid.SIZE_BITS) != 0 ? i0Var : i0Var2,
                (i10 & Spliterator.NONNULL) != 0 ? i0Var : i0Var3,
                (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0 ? false : z16,
                (i10 & Spliterator.IMMUTABLE) != 0 ? false : z17);
    }
}

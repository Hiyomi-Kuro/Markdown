package e2;

import m9.k;
import s9.g;
import y8.t;
import z8.n;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f9537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f9538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e2.a[] f9540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float[] f9542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float[] f9543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f9544h;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum a {
        Lsq2,
        Impulse;


        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final /* synthetic */ f9.a f9548s = f9.b.a(values());
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f9549a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.Impulse.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.Lsq2.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9549a = iArr;
        }
    }

    public c(boolean z10, a aVar) {
        this.f9537a = z10;
        this.f9538b = aVar;
        if (z10 && aVar.equals(a.Lsq2)) {
            throw new IllegalStateException("Lsq2 not (yet) supported for differential axes");
        }
        int i10 = b.f9549a[aVar.ordinal()];
        int i11 = 2;
        if (i10 != 1) {
            if (i10 != 2) {
                throw new t();
            }
            i11 = 3;
        }
        this.f9539c = i11;
        this.f9540d = new e2.a[20];
        this.f9542f = new float[20];
        this.f9543g = new float[20];
        this.f9544h = new float[3];
    }

    private final float b(float[] fArr, float[] fArr2, int i10) {
        try {
            return e.j(fArr2, fArr, i10, 2, this.f9544h)[1];
        } catch (IllegalArgumentException unused) {
            return 0.0f;
        }
    }

    public final void a(long j10, float f10) {
        int i10 = (this.f9541e + 1) % 20;
        this.f9541e = i10;
        e.k(this.f9540d, i10, j10, f10);
    }

    public final float c() {
        float fG;
        float[] fArr = this.f9542f;
        float[] fArr2 = this.f9543g;
        int i10 = this.f9541e;
        e2.a aVar = this.f9540d[i10];
        if (aVar == null) {
            return 0.0f;
        }
        int i11 = 0;
        e2.a aVar2 = aVar;
        while (true) {
            e2.a aVar3 = this.f9540d[i10];
            if (aVar3 == null) {
                break;
            }
            float fB = aVar.b() - aVar3.b();
            float fAbs = Math.abs(aVar3.b() - aVar2.b());
            e2.a aVar4 = (this.f9538b == a.Lsq2 || this.f9537a) ? aVar3 : aVar;
            if (fB > 100.0f || fAbs > 40.0f) {
                break;
            }
            fArr[i11] = aVar3.a();
            fArr2[i11] = -fB;
            if (i10 == 0) {
                i10 = 20;
            }
            i10--;
            i11++;
            if (i11 >= 20) {
                break;
            }
            aVar2 = aVar4;
        }
        if (i11 < this.f9539c) {
            return 0.0f;
        }
        int i12 = b.f9549a[this.f9538b.ordinal()];
        if (i12 == 1) {
            fG = e.g(fArr, fArr2, i11, this.f9537a);
        } else {
            if (i12 != 2) {
                throw new t();
            }
            fG = b(fArr, fArr2, i11);
        }
        return fG * 1000;
    }

    public final float d(float f10) {
        if (!(f10 > 0.0f)) {
            g2.a.b("maximumVelocity should be a positive value. You specified=" + f10);
        }
        float fC = c();
        if (fC == 0.0f || Float.isNaN(fC)) {
            return 0.0f;
        }
        return fC > 0.0f ? g.g(fC, f10) : g.d(fC, -f10);
    }

    public final void e() {
        n.v(this.f9540d, null, 0, 0, 6, null);
        this.f9541e = 0;
    }

    public /* synthetic */ c(boolean z10, a aVar, int i10, k kVar) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? a.Lsq2 : aVar);
    }

    public c(boolean z10) {
        this(z10, a.Impulse);
    }
}

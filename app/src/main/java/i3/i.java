package i3;

import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class i implements Comparable {
    private static int G = 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11882p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f11883q;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f11887u;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    a f11891y;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f11884r = -1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    int f11885s = -1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f11886t = 0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f11888v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    float[] f11889w = new float[9];

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    float[] f11890x = new float[9];

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    b[] f11892z = new b[16];
    int A = 0;
    public int B = 0;
    boolean C = false;
    int D = -1;
    float E = 0.0f;
    HashSet F = null;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public i(a aVar, String str) {
        this.f11891y = aVar;
    }

    static void g() {
        G++;
    }

    public final void a(b bVar) {
        int i10 = 0;
        while (true) {
            int i11 = this.A;
            if (i10 >= i11) {
                b[] bVarArr = this.f11892z;
                if (i11 >= bVarArr.length) {
                    this.f11892z = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f11892z;
                int i12 = this.A;
                bVarArr2[i12] = bVar;
                this.A = i12 + 1;
                return;
            }
            if (this.f11892z[i10] == bVar) {
                return;
            } else {
                i10++;
            }
        }
    }

    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int f(i iVar) {
        return this.f11884r - iVar.f11884r;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return f((i) obj);
    }

    public final void i(b bVar) {
        int i10 = this.A;
        int i11 = 0;
        while (i11 < i10) {
            if (this.f11892z[i11] == bVar) {
                while (i11 < i10 - 1) {
                    b[] bVarArr = this.f11892z;
                    int i12 = i11 + 1;
                    bVarArr[i11] = bVarArr[i12];
                    i11 = i12;
                }
                this.A--;
                return;
            }
            i11++;
        }
    }

    public void j() {
        this.f11883q = null;
        this.f11891y = a.UNKNOWN;
        this.f11886t = 0;
        this.f11884r = -1;
        this.f11885s = -1;
        this.f11887u = 0.0f;
        this.f11888v = false;
        this.C = false;
        this.D = -1;
        this.E = 0.0f;
        int i10 = this.A;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f11892z[i11] = null;
        }
        this.A = 0;
        this.B = 0;
        this.f11882p = false;
        Arrays.fill(this.f11890x, 0.0f);
    }

    public void l(d dVar, float f10) {
        this.f11887u = f10;
        this.f11888v = true;
        this.C = false;
        this.D = -1;
        this.E = 0.0f;
        int i10 = this.A;
        this.f11885s = -1;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f11892z[i11].A(dVar, this, false);
        }
        this.A = 0;
    }

    public void m(a aVar, String str) {
        this.f11891y = aVar;
    }

    public final void n(d dVar, b bVar) {
        int i10 = this.A;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f11892z[i11].B(dVar, bVar, false);
        }
        this.A = 0;
    }

    public String toString() {
        if (this.f11883q != null) {
            return "" + this.f11883q;
        }
        return "" + this.f11884r;
    }
}

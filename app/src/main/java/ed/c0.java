package ed;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f9812a = new Object[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f9813b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9814c;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f9815a = new a();

        private a() {
        }
    }

    public c0() {
        int[] iArr = new int[8];
        for (int i10 = 0; i10 < 8; i10++) {
            iArr[i10] = -1;
        }
        this.f9813b = iArr;
        this.f9814c = -1;
    }

    private final void e() {
        int i10 = this.f9814c * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.f9812a, i10);
        m9.t.d(objArrCopyOf, "copyOf(...)");
        this.f9812a = objArrCopyOf;
        int[] iArrCopyOf = Arrays.copyOf(this.f9813b, i10);
        m9.t.d(iArrCopyOf, "copyOf(...)");
        this.f9813b = iArrCopyOf;
    }

    public final String a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("$");
        int i10 = this.f9814c + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = this.f9812a[i11];
            if (obj instanceof ad.f) {
                ad.f fVar = (ad.f) obj;
                if (!m9.t.a(fVar.k(), ad.m.b.f1026a)) {
                    int i12 = this.f9813b[i11];
                    if (i12 >= 0) {
                        sb2.append(".");
                        sb2.append(fVar.r(i12));
                    }
                } else if (this.f9813b[i11] != -1) {
                    sb2.append("[");
                    sb2.append(this.f9813b[i11]);
                    sb2.append("]");
                }
            } else if (obj != a.f9815a) {
                sb2.append("[");
                sb2.append("'");
                sb2.append(obj);
                sb2.append("'");
                sb2.append("]");
            }
        }
        return sb2.toString();
    }

    public final void b() {
        int i10 = this.f9814c;
        int[] iArr = this.f9813b;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            this.f9814c = i10 - 1;
        }
        int i11 = this.f9814c;
        if (i11 != -1) {
            this.f9814c = i11 - 1;
        }
    }

    public final void c(ad.f fVar) {
        m9.t.e(fVar, "sd");
        int i10 = this.f9814c + 1;
        this.f9814c = i10;
        if (i10 == this.f9812a.length) {
            e();
        }
        this.f9812a[i10] = fVar;
    }

    public final void d() {
        int[] iArr = this.f9813b;
        int i10 = this.f9814c;
        if (iArr[i10] == -2) {
            this.f9812a[i10] = a.f9815a;
        }
    }

    public final void f(Object obj) {
        int[] iArr = this.f9813b;
        int i10 = this.f9814c;
        if (iArr[i10] != -2) {
            int i11 = i10 + 1;
            this.f9814c = i11;
            if (i11 == this.f9812a.length) {
                e();
            }
        }
        Object[] objArr = this.f9812a;
        int i12 = this.f9814c;
        objArr[i12] = obj;
        this.f9813b[i12] = -2;
    }

    public final void g(int i10) {
        this.f9813b[this.f9814c] = i10;
    }

    public String toString() {
        return a();
    }
}

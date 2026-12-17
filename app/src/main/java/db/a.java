package db;

import java.util.ArrayList;
import java.util.List;
import m9.t;
import z8.n;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0154a f9406f = new C0154a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int[] f9407a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9408b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f9409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f9410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List f9411e;

    /* JADX INFO: renamed from: db.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0154a {
        public /* synthetic */ C0154a(m9.k kVar) {
            this();
        }

        private C0154a() {
        }
    }

    public a(int... iArr) {
        List listL;
        t.e(iArr, "numbers");
        this.f9407a = iArr;
        Integer numW = n.W(iArr, 0);
        this.f9408b = numW != null ? numW.intValue() : -1;
        Integer numW2 = n.W(iArr, 1);
        this.f9409c = numW2 != null ? numW2.intValue() : -1;
        Integer numW3 = n.W(iArr, 2);
        this.f9410d = numW3 != null ? numW3.intValue() : -1;
        if (iArr.length <= 3) {
            listL = u.l();
        } else {
            if (iArr.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + iArr.length + '.');
            }
            listL = u.J0(n.c(iArr).subList(3, iArr.length));
        }
        this.f9411e = listL;
    }

    public final int a() {
        return this.f9408b;
    }

    public final int b() {
        return this.f9409c;
    }

    public final boolean c(int i10, int i11, int i12) {
        int i13 = this.f9408b;
        if (i13 > i10) {
            return true;
        }
        if (i13 < i10) {
            return false;
        }
        int i14 = this.f9409c;
        if (i14 > i11) {
            return true;
        }
        return i14 >= i11 && this.f9410d >= i12;
    }

    public final boolean d(a aVar) {
        t.e(aVar, "version");
        return c(aVar.f9408b, aVar.f9409c, aVar.f9410d);
    }

    public final boolean e(int i10, int i11, int i12) {
        int i13 = this.f9408b;
        if (i13 < i10) {
            return true;
        }
        if (i13 > i10) {
            return false;
        }
        int i14 = this.f9409c;
        if (i14 < i11) {
            return true;
        }
        return i14 <= i11 && this.f9410d <= i12;
    }

    public boolean equals(Object obj) {
        if (obj == null || !t.a(getClass(), obj.getClass())) {
            return false;
        }
        a aVar = (a) obj;
        return this.f9408b == aVar.f9408b && this.f9409c == aVar.f9409c && this.f9410d == aVar.f9410d && t.a(this.f9411e, aVar.f9411e);
    }

    protected final boolean f(a aVar) {
        t.e(aVar, "ourVersion");
        int i10 = this.f9408b;
        if (i10 == 0) {
            return aVar.f9408b == 0 && this.f9409c == aVar.f9409c;
        }
        return i10 == aVar.f9408b && this.f9409c <= aVar.f9409c;
    }

    public final int[] g() {
        return this.f9407a;
    }

    public int hashCode() {
        int i10 = this.f9408b;
        int i11 = i10 + (i10 * 31) + this.f9409c;
        int i12 = i11 + (i11 * 31) + this.f9410d;
        return i12 + (i12 * 31) + this.f9411e.hashCode();
    }

    public String toString() {
        int[] iArrG = g();
        ArrayList arrayList = new ArrayList();
        for (int i10 : iArrG) {
            if (i10 == -1) {
                break;
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList.isEmpty() ? "unknown" : u.k0(arrayList, ".", null, null, 0, null, null, 62, null);
    }
}

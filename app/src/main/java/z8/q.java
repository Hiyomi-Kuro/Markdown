package z8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q extends p {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a extends d implements RandomAccess {

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ int[] f24347q;

        a(int[] iArr) {
            this.f24347q = iArr;
        }

        @Override // z8.b, java.util.Collection, java.util.List
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof Integer) {
                return m(((Number) obj).intValue());
            }
            return false;
        }

        @Override // z8.b
        public int h() {
            return this.f24347q.length;
        }

        @Override // z8.d, java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof Integer) {
                return r(((Number) obj).intValue());
            }
            return -1;
        }

        @Override // z8.b, java.util.Collection
        public boolean isEmpty() {
            return this.f24347q.length == 0;
        }

        @Override // z8.d, java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof Integer) {
                return s(((Number) obj).intValue());
            }
            return -1;
        }

        public boolean m(int i10) {
            return s.I(this.f24347q, i10);
        }

        @Override // z8.d, java.util.List
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public Integer get(int i10) {
            return Integer.valueOf(this.f24347q[i10]);
        }

        public int r(int i10) {
            return s.Z(this.f24347q, i10);
        }

        public int s(int i10) {
            return s.l0(this.f24347q, i10);
        }
    }

    public static void A(int[] iArr, int i10, int i11) {
        m9.t.e(iArr, "<this>");
        Arrays.sort(iArr, i10, i11);
    }

    public static final void B(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        if (objArr.length > 1) {
            Arrays.sort(objArr);
        }
    }

    public static void C(Object[] objArr, Comparator comparator) {
        m9.t.e(objArr, "<this>");
        m9.t.e(comparator, "comparator");
        if (objArr.length > 1) {
            Arrays.sort(objArr, comparator);
        }
    }

    public static void D(Object[] objArr, Comparator comparator, int i10, int i11) {
        m9.t.e(objArr, "<this>");
        m9.t.e(comparator, "comparator");
        Arrays.sort(objArr, i10, i11, comparator);
    }

    public static List c(int[] iArr) {
        m9.t.e(iArr, "<this>");
        return new a(iArr);
    }

    public static List d(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        List listA = t.a(objArr);
        m9.t.d(listA, "asList(...)");
        return listA;
    }

    public static final int e(float[] fArr, float f10, int i10, int i11) {
        m9.t.e(fArr, "<this>");
        return Arrays.binarySearch(fArr, i10, i11, f10);
    }

    public static /* synthetic */ int f(float[] fArr, float f10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = fArr.length;
        }
        return e(fArr, f10, i10, i11);
    }

    public static char[] g(char[] cArr, char[] cArr2, int i10, int i11, int i12) {
        m9.t.e(cArr, "<this>");
        m9.t.e(cArr2, "destination");
        System.arraycopy(cArr, i11, cArr2, i10, i12 - i11);
        return cArr2;
    }

    public static float[] h(float[] fArr, float[] fArr2, int i10, int i11, int i12) {
        m9.t.e(fArr, "<this>");
        m9.t.e(fArr2, "destination");
        System.arraycopy(fArr, i11, fArr2, i10, i12 - i11);
        return fArr2;
    }

    public static int[] i(int[] iArr, int[] iArr2, int i10, int i11, int i12) {
        m9.t.e(iArr, "<this>");
        m9.t.e(iArr2, "destination");
        System.arraycopy(iArr, i11, iArr2, i10, i12 - i11);
        return iArr2;
    }

    public static long[] j(long[] jArr, long[] jArr2, int i10, int i11, int i12) {
        m9.t.e(jArr, "<this>");
        m9.t.e(jArr2, "destination");
        System.arraycopy(jArr, i11, jArr2, i10, i12 - i11);
        return jArr2;
    }

    public static Object[] k(Object[] objArr, Object[] objArr2, int i10, int i11, int i12) {
        m9.t.e(objArr, "<this>");
        m9.t.e(objArr2, "destination");
        System.arraycopy(objArr, i11, objArr2, i10, i12 - i11);
        return objArr2;
    }

    public static /* synthetic */ float[] l(float[] fArr, float[] fArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = fArr.length;
        }
        return h(fArr, fArr2, i10, i11, i12);
    }

    public static /* synthetic */ int[] m(int[] iArr, int[] iArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = iArr.length;
        }
        return i(iArr, iArr2, i10, i11, i12);
    }

    public static /* synthetic */ long[] n(long[] jArr, long[] jArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = jArr.length;
        }
        return j(jArr, jArr2, i10, i11, i12);
    }

    public static /* synthetic */ Object[] o(Object[] objArr, Object[] objArr2, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = objArr.length;
        }
        return k(objArr, objArr2, i10, i11, i12);
    }

    public static Object[] p(Object[] objArr, int i10, int i11) {
        m9.t.e(objArr, "<this>");
        o.b(i11, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i10, i11);
        m9.t.d(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    public static final void q(int[] iArr, int i10, int i11, int i12) {
        m9.t.e(iArr, "<this>");
        Arrays.fill(iArr, i11, i12, i10);
    }

    public static void r(long[] jArr, long j10, int i10, int i11) {
        m9.t.e(jArr, "<this>");
        Arrays.fill(jArr, i10, i11, j10);
    }

    public static void s(Object[] objArr, Object obj, int i10, int i11) {
        m9.t.e(objArr, "<this>");
        Arrays.fill(objArr, i10, i11, obj);
    }

    public static /* synthetic */ void t(int[] iArr, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = iArr.length;
        }
        q(iArr, i10, i11, i12);
    }

    public static /* synthetic */ void u(long[] jArr, long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = jArr.length;
        }
        r(jArr, j10, i10, i11);
    }

    public static /* synthetic */ void v(Object[] objArr, Object obj, int i10, int i11, int i12, Object obj2) {
        if ((i12 & 2) != 0) {
            i10 = 0;
        }
        if ((i12 & 4) != 0) {
            i11 = objArr.length;
        }
        s(objArr, obj, i10, i11);
    }

    public static int[] w(int[] iArr, int i10) {
        m9.t.e(iArr, "<this>");
        int length = iArr.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + 1);
        iArrCopyOf[length] = i10;
        m9.t.b(iArrCopyOf);
        return iArrCopyOf;
    }

    public static int[] x(int[] iArr, int[] iArr2) {
        m9.t.e(iArr, "<this>");
        m9.t.e(iArr2, "elements");
        int length = iArr.length;
        int length2 = iArr2.length;
        int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
        System.arraycopy(iArr2, 0, iArrCopyOf, length, length2);
        m9.t.b(iArrCopyOf);
        return iArrCopyOf;
    }

    public static Object[] y(Object[] objArr, Object obj) {
        m9.t.e(objArr, "<this>");
        int length = objArr.length;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, length + 1);
        objArrCopyOf[length] = obj;
        m9.t.b(objArrCopyOf);
        return objArrCopyOf;
    }

    public static void z(int[] iArr) {
        m9.t.e(iArr, "<this>");
        if (iArr.length > 1) {
            Arrays.sort(iArr);
        }
    }
}

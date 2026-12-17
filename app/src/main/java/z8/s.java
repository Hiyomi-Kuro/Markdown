package z8;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s extends q {

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a implements Iterable, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ Object[] f24349p;

        public a(Object[] objArr) {
            this.f24349p = objArr;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return m9.c.a(this.f24349p);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements kc.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object[] f24350a;

        public b(Object[] objArr) {
            this.f24350a = objArr;
        }

        @Override // kc.h
        public Iterator iterator() {
            return m9.c.a(this.f24350a);
        }
    }

    public static List A0(long[] jArr) {
        m9.t.e(jArr, "<this>");
        int length = jArr.length;
        if (length != 0) {
            return length != 1 ? J0(jArr) : v.e(Long.valueOf(jArr[0]));
        }
        return w.l();
    }

    public static List B0(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? K0(objArr) : v.e(objArr[0]);
        }
        return w.l();
    }

    public static List C0(short[] sArr) {
        m9.t.e(sArr, "<this>");
        int length = sArr.length;
        if (length != 0) {
            return length != 1 ? L0(sArr) : v.e(Short.valueOf(sArr[0]));
        }
        return w.l();
    }

    public static List D0(boolean[] zArr) {
        m9.t.e(zArr, "<this>");
        int length = zArr.length;
        if (length != 0) {
            return length != 1 ? M0(zArr) : v.e(Boolean.valueOf(zArr[0]));
        }
        return w.l();
    }

    public static final List E0(byte[] bArr) {
        m9.t.e(bArr, "<this>");
        ArrayList arrayList = new ArrayList(bArr.length);
        for (byte b10 : bArr) {
            arrayList.add(Byte.valueOf(b10));
        }
        return arrayList;
    }

    public static Iterable F(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        return objArr.length == 0 ? w.l() : new a(objArr);
    }

    public static final List F0(char[] cArr) {
        m9.t.e(cArr, "<this>");
        ArrayList arrayList = new ArrayList(cArr.length);
        for (char c10 : cArr) {
            arrayList.add(Character.valueOf(c10));
        }
        return arrayList;
    }

    public static kc.h G(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        return objArr.length == 0 ? kc.k.i() : new b(objArr);
    }

    public static final List G0(double[] dArr) {
        m9.t.e(dArr, "<this>");
        ArrayList arrayList = new ArrayList(dArr.length);
        for (double d10 : dArr) {
            arrayList.add(Double.valueOf(d10));
        }
        return arrayList;
    }

    public static boolean H(byte[] bArr, byte b10) {
        m9.t.e(bArr, "<this>");
        return Y(bArr, b10) >= 0;
    }

    public static final List H0(float[] fArr) {
        m9.t.e(fArr, "<this>");
        ArrayList arrayList = new ArrayList(fArr.length);
        for (float f10 : fArr) {
            arrayList.add(Float.valueOf(f10));
        }
        return arrayList;
    }

    public static boolean I(int[] iArr, int i10) {
        m9.t.e(iArr, "<this>");
        return Z(iArr, i10) >= 0;
    }

    public static final List I0(int[] iArr) {
        m9.t.e(iArr, "<this>");
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int i10 : iArr) {
            arrayList.add(Integer.valueOf(i10));
        }
        return arrayList;
    }

    public static boolean J(long[] jArr, long j10) {
        m9.t.e(jArr, "<this>");
        return a0(jArr, j10) >= 0;
    }

    public static final List J0(long[] jArr) {
        m9.t.e(jArr, "<this>");
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j10 : jArr) {
            arrayList.add(Long.valueOf(j10));
        }
        return arrayList;
    }

    public static boolean K(Object[] objArr, Object obj) {
        m9.t.e(objArr, "<this>");
        return b0(objArr, obj) >= 0;
    }

    public static final List K0(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        return new ArrayList(w.i(objArr, false, 1, null));
    }

    public static boolean L(short[] sArr, short s10) {
        m9.t.e(sArr, "<this>");
        return c0(sArr, s10) >= 0;
    }

    public static final List L0(short[] sArr) {
        m9.t.e(sArr, "<this>");
        ArrayList arrayList = new ArrayList(sArr.length);
        for (short s10 : sArr) {
            arrayList.add(Short.valueOf(s10));
        }
        return arrayList;
    }

    public static List M(Object[] objArr, int i10) {
        m9.t.e(objArr, "<this>");
        if (i10 >= 0) {
            return t0(objArr, s9.g.e(objArr.length - i10, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    public static final List M0(boolean[] zArr) {
        m9.t.e(zArr, "<this>");
        ArrayList arrayList = new ArrayList(zArr.length);
        for (boolean z10 : zArr) {
            arrayList.add(Boolean.valueOf(z10));
        }
        return arrayList;
    }

    public static List N(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        return (List) O(objArr, new ArrayList());
    }

    public static Set N0(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        int length = objArr.length;
        if (length != 0) {
            return length != 1 ? (Set) u0(objArr, new LinkedHashSet(r0.e(objArr.length))) : y0.c(objArr[0]);
        }
        return z0.d();
    }

    public static final Collection O(Object[] objArr, Collection collection) {
        m9.t.e(objArr, "<this>");
        m9.t.e(collection, "destination");
        for (Object obj : objArr) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    public static Iterable O0(final Object[] objArr) {
        m9.t.e(objArr, "<this>");
        return new m0(new l9.a() { // from class: z8.r
            @Override // l9.a
            public final Object b() {
                return s.P0(objArr);
            }
        });
    }

    public static int P(int[] iArr) {
        m9.t.e(iArr, "<this>");
        if (iArr.length != 0) {
            return iArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Iterator P0(Object[] objArr) {
        return m9.c.a(objArr);
    }

    public static Object Q(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[0];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static List Q0(Object[] objArr, Iterable iterable) {
        m9.t.e(objArr, "<this>");
        m9.t.e(iterable, "other");
        int length = objArr.length;
        ArrayList arrayList = new ArrayList(Math.min(x.w(iterable, 10), length));
        int i10 = 0;
        for (Object obj : iterable) {
            if (i10 >= length) {
                break;
            }
            arrayList.add(y8.c0.a(objArr[i10], obj));
            i10++;
        }
        return arrayList;
    }

    public static Object R(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        if (objArr.length == 0) {
            return null;
        }
        return objArr[0];
    }

    public static List R0(Object[] objArr, Object[] objArr2) {
        m9.t.e(objArr, "<this>");
        m9.t.e(objArr2, "other");
        int iMin = Math.min(objArr.length, objArr2.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i10 = 0; i10 < iMin; i10++) {
            arrayList.add(y8.c0.a(objArr[i10], objArr2[i10]));
        }
        return arrayList;
    }

    public static s9.f S(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        return new s9.f(0, V(objArr));
    }

    public static int T(int[] iArr) {
        m9.t.e(iArr, "<this>");
        return iArr.length - 1;
    }

    public static int U(long[] jArr) {
        m9.t.e(jArr, "<this>");
        return jArr.length - 1;
    }

    public static int V(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        return objArr.length - 1;
    }

    public static Integer W(int[] iArr, int i10) {
        m9.t.e(iArr, "<this>");
        if (i10 < 0 || i10 >= iArr.length) {
            return null;
        }
        return Integer.valueOf(iArr[i10]);
    }

    public static Object X(Object[] objArr, int i10) {
        m9.t.e(objArr, "<this>");
        if (i10 < 0 || i10 >= objArr.length) {
            return null;
        }
        return objArr[i10];
    }

    public static final int Y(byte[] bArr, byte b10) {
        m9.t.e(bArr, "<this>");
        int length = bArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (b10 == bArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static final int Z(int[] iArr, int i10) {
        m9.t.e(iArr, "<this>");
        int length = iArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (i10 == iArr[i11]) {
                return i11;
            }
        }
        return -1;
    }

    public static final int a0(long[] jArr, long j10) {
        m9.t.e(jArr, "<this>");
        int length = jArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (j10 == jArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static int b0(Object[] objArr, Object obj) {
        m9.t.e(objArr, "<this>");
        int i10 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i10 < length) {
                if (objArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i10 < length2) {
            if (m9.t.a(obj, objArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static final int c0(short[] sArr, short s10) {
        m9.t.e(sArr, "<this>");
        int length = sArr.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (s10 == sArr[i10]) {
                return i10;
            }
        }
        return -1;
    }

    public static final Appendable d0(byte[] bArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar) throws IOException {
        m9.t.e(bArr, "<this>");
        m9.t.e(appendable, "buffer");
        m9.t.e(charSequence, "separator");
        m9.t.e(charSequence2, "prefix");
        m9.t.e(charSequence3, "postfix");
        m9.t.e(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i11 = 0;
        for (byte b10 : bArr) {
            i11++;
            if (i11 > 1) {
                appendable.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            if (lVar != null) {
                appendable.append((CharSequence) lVar.m(Byte.valueOf(b10)));
            } else {
                appendable.append(String.valueOf((int) b10));
            }
        }
        if (i10 >= 0 && i11 > i10) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final Appendable e0(Object[] objArr, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar) throws IOException {
        m9.t.e(objArr, "<this>");
        m9.t.e(appendable, "buffer");
        m9.t.e(charSequence, "separator");
        m9.t.e(charSequence2, "prefix");
        m9.t.e(charSequence3, "postfix");
        m9.t.e(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i11 = 0;
        for (Object obj : objArr) {
            i11++;
            if (i11 > 1) {
                appendable.append(charSequence);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            lc.p.a(appendable, obj, lVar);
        }
        if (i10 >= 0 && i11 > i10) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    public static final String g0(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar) {
        m9.t.e(bArr, "<this>");
        m9.t.e(charSequence, "separator");
        m9.t.e(charSequence2, "prefix");
        m9.t.e(charSequence3, "postfix");
        m9.t.e(charSequence4, "truncated");
        try {
            return ((StringBuilder) d0(bArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, lVar)).toString();
        } catch (IOException failure) {
            throw s.<RuntimeException>nativeRethrow(failure);
        }
    }

    public static final String h0(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar) {
        m9.t.e(objArr, "<this>");
        m9.t.e(charSequence, "separator");
        m9.t.e(charSequence2, "prefix");
        m9.t.e(charSequence3, "postfix");
        m9.t.e(charSequence4, "truncated");
        try {
            return ((StringBuilder) e0(objArr, new StringBuilder(), charSequence, charSequence2, charSequence3, i10, charSequence4, lVar)).toString();
        } catch (IOException failure) {
            throw s.<RuntimeException>nativeRethrow(failure);
        }
    }

    public static /* synthetic */ String i0(byte[] bArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            lVar = null;
        }
        CharSequence charSequence5 = charSequence4;
        l9.l lVar2 = lVar;
        return g0(bArr, charSequence, charSequence2, charSequence3, i10, charSequence5, lVar2);
    }

    public static /* synthetic */ String j0(Object[] objArr, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, l9.l lVar, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i11 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i11 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i11 & 32) != 0) {
            lVar = null;
        }
        CharSequence charSequence5 = charSequence4;
        l9.l lVar2 = lVar;
        return h0(objArr, charSequence, charSequence2, charSequence3, i10, charSequence5, lVar2);
    }

    public static Object k0(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        if (objArr.length != 0) {
            return objArr[V(objArr)];
        }
        throw new NoSuchElementException("Array is empty.");
    }

    public static final int l0(int[] iArr, int i10) {
        m9.t.e(iArr, "<this>");
        int length = iArr.length - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (i10 == iArr[length]) {
                    return length;
                }
                if (i11 >= 0) {
                    length = i11;
                }
            }
        }
        return -1;
    }

    public static int m0(Object[] objArr, Object obj) {
        m9.t.e(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i10 = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i10 >= 0) {
                        length = i10;
                    }
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i11 = length2 - 1;
                    if (m9.t.a(obj, objArr[length2])) {
                        return length2;
                    }
                    if (i11 < 0) {
                        break;
                    }
                    length2 = i11;
                }
            }
        }
        return -1;
    }

    public static Object[] n0(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        for (Object obj : objArr) {
            if (obj == null) {
                throw new IllegalArgumentException("null element found in " + objArr + '.');
            }
        }
        return objArr;
    }

    public static char o0(char[] cArr) {
        m9.t.e(cArr, "<this>");
        int length = cArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return cArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object p0(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        int length = objArr.length;
        if (length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        if (length == 1) {
            return objArr[0];
        }
        throw new IllegalArgumentException("Array has more than one element.");
    }

    public static Object q0(Object[] objArr) {
        m9.t.e(objArr, "<this>");
        if (objArr.length == 1) {
            return objArr[0];
        }
        return null;
    }

    public static final Object[] r0(Object[] objArr, Comparator comparator) {
        m9.t.e(objArr, "<this>");
        m9.t.e(comparator, "comparator");
        if (objArr.length == 0) {
            return objArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        m9.t.d(objArrCopyOf, "copyOf(...)");
        q.C(objArrCopyOf, comparator);
        return objArrCopyOf;
    }

    public static List s0(Object[] objArr, Comparator comparator) {
        m9.t.e(objArr, "<this>");
        m9.t.e(comparator, "comparator");
        return q.d(r0(objArr, comparator));
    }

    public static final List t0(Object[] objArr, int i10) {
        m9.t.e(objArr, "<this>");
        if (i10 < 0) {
            throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
        }
        if (i10 == 0) {
            return w.l();
        }
        int length = objArr.length;
        if (i10 >= length) {
            return B0(objArr);
        }
        if (i10 == 1) {
            return v.e(objArr[length - 1]);
        }
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = length - i10; i11 < length; i11++) {
            arrayList.add(objArr[i11]);
        }
        return arrayList;
    }

    public static final Collection u0(Object[] objArr, Collection collection) {
        m9.t.e(objArr, "<this>");
        m9.t.e(collection, "destination");
        for (Object obj : objArr) {
            collection.add(obj);
        }
        return collection;
    }

    public static List v0(byte[] bArr) {
        m9.t.e(bArr, "<this>");
        int length = bArr.length;
        if (length != 0) {
            return length != 1 ? E0(bArr) : v.e(Byte.valueOf(bArr[0]));
        }
        return w.l();
    }

    public static List w0(char[] cArr) {
        m9.t.e(cArr, "<this>");
        int length = cArr.length;
        if (length != 0) {
            return length != 1 ? F0(cArr) : v.e(Character.valueOf(cArr[0]));
        }
        return w.l();
    }

    public static List x0(double[] dArr) {
        m9.t.e(dArr, "<this>");
        int length = dArr.length;
        if (length != 0) {
            return length != 1 ? G0(dArr) : v.e(Double.valueOf(dArr[0]));
        }
        return w.l();
    }

    public static List y0(float[] fArr) {
        m9.t.e(fArr, "<this>");
        int length = fArr.length;
        if (length != 0) {
            return length != 1 ? H0(fArr) : v.e(Float.valueOf(fArr[0]));
        }
        return w.l();
    }

    public static List z0(int[] iArr) {
        m9.t.e(iArr, "<this>");
        int length = iArr.length;
        if (length != 0) {
            return length != 1 ? I0(iArr) : v.e(Integer.valueOf(iArr[0]));
        }
        return w.l();
    }
    // Source-only adapter for Kotlin unchecked exception propagation.
    @SuppressWarnings("unchecked")
    private static <E extends Throwable> RuntimeException nativeRethrow(Throwable failure) throws E {
        throw (E) failure;
    }

}

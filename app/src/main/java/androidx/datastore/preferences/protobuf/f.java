package androidx.datastore.preferences.protobuf;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.UByte;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f implements Iterable, Serializable {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final f f3964q = new i(u.f4173d);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final InterfaceC0059f f3965r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Comparator f3966s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f3967p = 0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends c {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f3968p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f3969q;

        a() {
            this.f3969q = f.this.size();
        }

        @Override // androidx.datastore.preferences.protobuf.f.g
        public byte a() {
            int i10 = this.f3968p;
            if (i10 >= this.f3969q) {
                throw new NoSuchElementException();
            }
            this.f3968p = i10 + 1;
            return f.this.t(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3968p < this.f3969q;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b implements Comparator {
        b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int a(f fVar, f fVar2) {
            g gVarU = fVar.u();
            g gVarU2 = fVar2.u();
            while (gVarU.hasNext() && gVarU2.hasNext()) {
                int iCompareTo = Integer.valueOf(f.z(gVarU.a())).compareTo(Integer.valueOf(f.z(gVarU2.a())));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
            }
            return Integer.valueOf(fVar.size()).compareTo(Integer.valueOf(fVar2.size()));
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
            return a((f) obj, (f) obj2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static abstract class c implements g {
        c() {
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Byte next() {
            return Byte.valueOf(a());
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class d implements InterfaceC0059f {
        private d() {
        }

        @Override // androidx.datastore.preferences.protobuf.f.InterfaceC0059f
        public byte[] a(byte[] bArr, int i10, int i11) {
            return Arrays.copyOfRange(bArr, i10, i11 + i10);
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class e extends i {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final int f3971u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final int f3972v;

        e(byte[] bArr, int i10, int i11) {
            super(bArr);
            f.l(i10, i10 + i11, bArr.length);
            this.f3971u = i10;
            this.f3972v = i11;
        }

        @Override // androidx.datastore.preferences.protobuf.f.i
        protected int F() {
            return this.f3971u;
        }

        @Override // androidx.datastore.preferences.protobuf.f.i, androidx.datastore.preferences.protobuf.f
        public byte h(int i10) {
            f.j(i10, size());
            return this.f3973t[this.f3971u + i10];
        }

        @Override // androidx.datastore.preferences.protobuf.f.i, androidx.datastore.preferences.protobuf.f
        protected void s(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f3973t, F() + i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.f.i, androidx.datastore.preferences.protobuf.f
        public int size() {
            return this.f3972v;
        }

        @Override // androidx.datastore.preferences.protobuf.f.i, androidx.datastore.preferences.protobuf.f
        byte t(int i10) {
            return this.f3973t[this.f3971u + i10];
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private interface InterfaceC0059f {
        byte[] a(byte[] bArr, int i10, int i11);
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface g extends Iterator {
        byte a();
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static abstract class h extends f {
        /* synthetic */ h(a aVar) {
            this();
        }

        @Override // java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator iterator() {
            return super.u();
        }

        private h() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class i extends h {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        protected final byte[] f3973t;

        i(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f3973t = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.f
        final void D(androidx.datastore.preferences.protobuf.e eVar) throws java.io.IOException {
            eVar.a(this.f3973t, F(), size());
        }

        final boolean E(f fVar, int i10, int i11) {
            if (i11 > fVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i11 + size());
            }
            int i12 = i10 + i11;
            if (i12 > fVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + fVar.size());
            }
            if (!(fVar instanceof i)) {
                return fVar.x(i10, i12).equals(x(0, i11));
            }
            i iVar = (i) fVar;
            byte[] bArr = this.f3973t;
            byte[] bArr2 = iVar.f3973t;
            int iF = F() + i11;
            int iF2 = F();
            int iF3 = iVar.F() + i10;
            while (iF2 < iF) {
                if (bArr[iF2] != bArr2[iF3]) {
                    return false;
                }
                iF2++;
                iF3++;
            }
            return true;
        }

        protected int F() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.f
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof f) || size() != ((f) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof i)) {
                return obj.equals(this);
            }
            i iVar = (i) obj;
            int iW = w();
            int iW2 = iVar.w();
            if (iW == 0 || iW2 == 0 || iW == iW2) {
                return E(iVar, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.f
        public byte h(int i10) {
            return this.f3973t[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.f
        protected void s(byte[] bArr, int i10, int i11, int i12) {
            System.arraycopy(this.f3973t, i10, bArr, i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.f
        public int size() {
            return this.f3973t.length;
        }

        @Override // androidx.datastore.preferences.protobuf.f
        byte t(int i10) {
            return this.f3973t[i10];
        }

        @Override // androidx.datastore.preferences.protobuf.f
        protected final int v(int i10, int i11, int i12) {
            return u.g(i10, this.f3973t, F() + i11, i12);
        }

        @Override // androidx.datastore.preferences.protobuf.f
        public final f x(int i10, int i11) {
            int iL = f.l(i10, i11, size());
            return iL == 0 ? f.f3964q : new e(this.f3973t, F() + i10, iL);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class j implements InterfaceC0059f {
        private j() {
        }

        @Override // androidx.datastore.preferences.protobuf.f.InterfaceC0059f
        public byte[] a(byte[] bArr, int i10, int i11) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            return bArr2;
        }

        /* synthetic */ j(a aVar) {
            this();
        }
    }

    static {
        a aVar = null;
        f3965r = androidx.datastore.preferences.protobuf.d.c() ? new j(aVar) : new d(aVar);
        f3966s = new b();
    }

    f() {
    }

    private String A() {
        if (size() <= 50) {
            return e1.a(this);
        }
        return e1.a(x(0, 47)) + "...";
    }

    static f B(byte[] bArr) {
        return new i(bArr);
    }

    static f C(byte[] bArr, int i10, int i11) {
        return new e(bArr, i10, i11);
    }

    static void j(int i10, int i11) {
        if (((i11 - (i10 + 1)) | i10) < 0) {
            if (i10 < 0) {
                throw new ArrayIndexOutOfBoundsException("Index < 0: " + i10);
            }
            throw new ArrayIndexOutOfBoundsException("Index > length: " + i10 + ", " + i11);
        }
    }

    static int l(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i10 + " < 0");
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i10 + ", " + i11);
        }
        throw new IndexOutOfBoundsException("End index: " + i11 + " >= " + i12);
    }

    public static f m(byte[] bArr) {
        return p(bArr, 0, bArr.length);
    }

    public static f p(byte[] bArr, int i10, int i11) {
        l(i10, i10 + i11, bArr.length);
        return new i(f3965r.a(bArr, i10, i11));
    }

    public static f r(String str) {
        return new i(str.getBytes(u.f4171b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int z(byte b10) {
        return b10 & UByte.MAX_VALUE;
    }

    abstract void D(androidx.datastore.preferences.protobuf.e eVar) throws java.io.IOException;

    public abstract boolean equals(Object obj);

    public abstract byte h(int i10);

    public final int hashCode() {
        int iV = this.f3967p;
        if (iV == 0) {
            int size = size();
            iV = v(size, 0, size);
            if (iV == 0) {
                iV = 1;
            }
            this.f3967p = iV;
        }
        return iV;
    }

    protected abstract void s(byte[] bArr, int i10, int i11, int i12);

    public abstract int size();

    abstract byte t(int i10);

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), A());
    }

    public g u() {
        return new a();
    }

    protected abstract int v(int i10, int i11, int i12);

    protected final int w() {
        return this.f3967p;
    }

    public abstract f x(int i10, int i11);

    public final byte[] y() {
        int size = size();
        if (size == 0) {
            return u.f4173d;
        }
        byte[] bArr = new byte[size];
        s(bArr, 0, 0, size);
        return bArr;
    }
}

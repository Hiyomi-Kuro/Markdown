package androidx.glance.appwidget.protobuf;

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
    public static final f f4689q = new i(u.f4893d);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final InterfaceC0072f f4690r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Comparator f4691s;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f4692p = 0;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    class a extends c {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f4693p = 0;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f4694q;

        a() {
            this.f4694q = f.this.size();
        }

        @Override // androidx.glance.appwidget.protobuf.f.g
        public byte a() {
            int i10 = this.f4693p;
            if (i10 >= this.f4694q) {
                throw new NoSuchElementException();
            }
            this.f4693p = i10 + 1;
            return f.this.s(i10);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4693p < this.f4694q;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class b implements Comparator {
        b() {
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int a(f fVar, f fVar2) {
            g gVarT = fVar.t();
            g gVarT2 = fVar2.t();
            while (gVarT.hasNext() && gVarT2.hasNext()) {
                int iCompareTo = Integer.valueOf(f.x(gVarT.a())).compareTo(Integer.valueOf(f.x(gVarT2.a())));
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
    private static final class d implements InterfaceC0072f {
        private d() {
        }

        @Override // androidx.glance.appwidget.protobuf.f.InterfaceC0072f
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
        private final int f4696u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final int f4697v;

        e(byte[] bArr, int i10, int i11) {
            super(bArr);
            f.l(i10, i10 + i11, bArr.length);
            this.f4696u = i10;
            this.f4697v = i11;
        }

        @Override // androidx.glance.appwidget.protobuf.f.i
        protected int D() {
            return this.f4696u;
        }

        @Override // androidx.glance.appwidget.protobuf.f.i, androidx.glance.appwidget.protobuf.f
        public byte h(int i10) {
            f.j(i10, size());
            return this.f4698t[this.f4696u + i10];
        }

        @Override // androidx.glance.appwidget.protobuf.f.i, androidx.glance.appwidget.protobuf.f
        byte s(int i10) {
            return this.f4698t[this.f4696u + i10];
        }

        @Override // androidx.glance.appwidget.protobuf.f.i, androidx.glance.appwidget.protobuf.f
        public int size() {
            return this.f4697v;
        }
    }

    /* JADX INFO: renamed from: androidx.glance.appwidget.protobuf.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private interface InterfaceC0072f {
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
            return super.t();
        }

        private h() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static class i extends h {

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        protected final byte[] f4698t;

        i(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.f4698t = bArr;
        }

        @Override // androidx.glance.appwidget.protobuf.f
        final void B(androidx.glance.appwidget.protobuf.e eVar) throws java.io.IOException {
            eVar.a(this.f4698t, D(), size());
        }

        final boolean C(f fVar, int i10, int i11) {
            if (i11 > fVar.size()) {
                throw new IllegalArgumentException("Length too large: " + i11 + size());
            }
            int i12 = i10 + i11;
            if (i12 > fVar.size()) {
                throw new IllegalArgumentException("Ran off end of other: " + i10 + ", " + i11 + ", " + fVar.size());
            }
            if (!(fVar instanceof i)) {
                return fVar.w(i10, i12).equals(w(0, i11));
            }
            i iVar = (i) fVar;
            byte[] bArr = this.f4698t;
            byte[] bArr2 = iVar.f4698t;
            int iD = D() + i11;
            int iD2 = D();
            int iD3 = iVar.D() + i10;
            while (iD2 < iD) {
                if (bArr[iD2] != bArr2[iD3]) {
                    return false;
                }
                iD2++;
                iD3++;
            }
            return true;
        }

        protected int D() {
            return 0;
        }

        @Override // androidx.glance.appwidget.protobuf.f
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
            int iV = v();
            int iV2 = iVar.v();
            if (iV == 0 || iV2 == 0 || iV == iV2) {
                return C(iVar, 0, size());
            }
            return false;
        }

        @Override // androidx.glance.appwidget.protobuf.f
        public byte h(int i10) {
            return this.f4698t[i10];
        }

        @Override // androidx.glance.appwidget.protobuf.f
        byte s(int i10) {
            return this.f4698t[i10];
        }

        @Override // androidx.glance.appwidget.protobuf.f
        public int size() {
            return this.f4698t.length;
        }

        @Override // androidx.glance.appwidget.protobuf.f
        protected final int u(int i10, int i11, int i12) {
            return u.g(i10, this.f4698t, D() + i11, i12);
        }

        @Override // androidx.glance.appwidget.protobuf.f
        public final f w(int i10, int i11) {
            int iL = f.l(i10, i11, size());
            return iL == 0 ? f.f4689q : new e(this.f4698t, D() + i10, iL);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private static final class j implements InterfaceC0072f {
        private j() {
        }

        @Override // androidx.glance.appwidget.protobuf.f.InterfaceC0072f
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
        f4690r = androidx.glance.appwidget.protobuf.d.c() ? new j(aVar) : new d(aVar);
        f4691s = new b();
    }

    f() {
    }

    static f A(byte[] bArr, int i10, int i11) {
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
        return new i(f4690r.a(bArr, i10, i11));
    }

    public static f r(String str) {
        return new i(str.getBytes(u.f4891b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int x(byte b10) {
        return b10 & UByte.MAX_VALUE;
    }

    private String y() {
        if (size() <= 50) {
            return c1.a(this);
        }
        return c1.a(w(0, 47)) + "...";
    }

    static f z(byte[] bArr) {
        return new i(bArr);
    }

    abstract void B(androidx.glance.appwidget.protobuf.e eVar) throws java.io.IOException;

    public abstract boolean equals(Object obj);

    public abstract byte h(int i10);

    public final int hashCode() {
        int iU = this.f4692p;
        if (iU == 0) {
            int size = size();
            iU = u(size, 0, size);
            if (iU == 0) {
                iU = 1;
            }
            this.f4692p = iU;
        }
        return iU;
    }

    abstract byte s(int i10);

    public abstract int size();

    public g t() {
        return new a();
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()), y());
    }

    protected abstract int u(int i10, int i11, int i12);

    protected final int v() {
        return this.f4692p;
    }

    public abstract f w(int i10, int i11);
}

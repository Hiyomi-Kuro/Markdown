package ib;

import java.io.IOException;
import java.io.OutputStream;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
class o extends d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected final byte[] f12084q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f12085r = 0;

    /* Source-level stand-in for the compiler's private-access marker type. */
    static abstract class a {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class b implements d.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f12086p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f12087q;

        @Override // ib.d.a
        public byte a() {
            try {
                byte[] bArr = o.this.f12084q;
                int i10 = this.f12086p;
                this.f12086p = i10 + 1;
                return bArr[i10];
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw new NoSuchElementException(e10.getMessage());
            }
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(a());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12086p < this.f12087q;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b() {
            this.f12086p = 0;
            this.f12087q = o.this.size();
        }

        private b(a marker) {
            this();
        }
    }

    o(byte[] bArr) {
        this.f12084q = bArr;
    }

    static int H(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + bArr[i13];
        }
        return i10;
    }

    @Override // ib.d
    public String B(String str) throws java.io.UnsupportedEncodingException {
        return new String(this.f12084q, G(), size(), str);
    }

    @Override // ib.d
    void E(OutputStream outputStream, int i10, int i11) throws IOException {
        outputStream.write(this.f12084q, G() + i10, i11);
    }

    boolean F(o oVar, int i10, int i11) {
        if (i11 > oVar.size()) {
            int size = size();
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(i11);
            sb2.append(size);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i10 + i11 > oVar.size()) {
            int size2 = oVar.size();
            StringBuilder sb3 = new StringBuilder(59);
            sb3.append("Ran off end of other: ");
            sb3.append(i10);
            sb3.append(", ");
            sb3.append(i11);
            sb3.append(", ");
            sb3.append(size2);
            throw new IllegalArgumentException(sb3.toString());
        }
        byte[] bArr = this.f12084q;
        byte[] bArr2 = oVar.f12084q;
        int iG = G() + i11;
        int iG2 = G();
        int iG3 = oVar.G() + i10;
        while (iG2 < iG) {
            if (bArr[iG2] != bArr2[iG3]) {
                return false;
            }
            iG2++;
            iG3++;
        }
        return true;
    }

    protected int G() {
        return 0;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public d.a iterator() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d) || size() != ((d) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof o) {
            return F((o) obj, 0, size());
        }
        if (obj instanceof t) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 49);
        sb2.append("Has a new type of ByteString been created? Found ");
        sb2.append(strValueOf);
        throw new IllegalArgumentException(sb2.toString());
    }

    public int hashCode() {
        int iX = this.f12085r;
        if (iX == 0) {
            int size = size();
            iX = x(size, 0, size);
            if (iX == 0) {
                iX = 1;
            }
            this.f12085r = iX;
        }
        return iX;
    }

    @Override // ib.d
    protected void s(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f12084q, i10, bArr, i11, i12);
    }

    @Override // ib.d
    public int size() {
        return this.f12084q.length;
    }

    @Override // ib.d
    protected int t() {
        return 0;
    }

    @Override // ib.d
    protected boolean u() {
        return true;
    }

    @Override // ib.d
    public boolean v() {
        int iG = G();
        return x.f(this.f12084q, iG, size() + iG);
    }

    @Override // ib.d
    protected int x(int i10, int i11, int i12) {
        return H(i10, this.f12084q, G() + i11, i12);
    }

    @Override // ib.d
    protected int y(int i10, int i11, int i12) {
        int iG = G() + i11;
        return x.g(i10, this.f12084q, iG, i12 + iG);
    }

    @Override // ib.d
    protected int z() {
        return this.f12085r;
    }
}

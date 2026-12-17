package ib;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.uuid.Uuid;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d implements Iterable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f12023p = new o(new byte[0]);

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a extends Iterator {
        byte a();
    }

    d() {
    }

    private static d e(Iterator it, int i10) {
        if (i10 == 1) {
            return (d) it.next();
        }
        int i11 = i10 >>> 1;
        return e(it, i11).h(e(it, i10 - i11));
    }

    public static d j(Iterable iterable) {
        Collection arrayList;
        if (iterable instanceof Collection) {
            arrayList = (Collection) iterable;
        } else {
            arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add((d) it.next());
            }
        }
        return arrayList.isEmpty() ? f12023p : e(arrayList.iterator(), arrayList.size());
    }

    public static d l(byte[] bArr) {
        return m(bArr, 0, bArr.length);
    }

    public static d m(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new o(bArr2);
    }

    public static d p(String str) {
        try {
            return new o(str.getBytes("UTF-8"));
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    public static b w() {
        return new b(Uuid.SIZE_BITS);
    }

    public byte[] A() {
        int size = size();
        if (size == 0) {
            return j.f12078a;
        }
        byte[] bArr = new byte[size];
        s(bArr, 0, 0, size);
        return bArr;
    }

    public abstract String B(String str) throws UnsupportedEncodingException;

    public String C() {
        try {
            return B("UTF-8");
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported?", e10);
        }
    }

    void D(OutputStream outputStream, int i10, int i11) throws java.io.IOException {
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i10);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(23);
            sb3.append("Length < 0: ");
            sb3.append(i11);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        int i12 = i10 + i11;
        if (i12 <= size()) {
            if (i11 > 0) {
                E(outputStream, i10, i11);
            }
        } else {
            StringBuilder sb4 = new StringBuilder(39);
            sb4.append("Source end offset exceeded: ");
            sb4.append(i12);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
    }

    abstract void E(OutputStream outputStream, int i10, int i11) throws java.io.IOException;

    public d h(d dVar) {
        int size = size();
        int size2 = dVar.size();
        if (((long) size) + ((long) size2) < 2147483647L) {
            return t.I(this, dVar);
        }
        StringBuilder sb2 = new StringBuilder(53);
        sb2.append("ByteString would be too long: ");
        sb2.append(size);
        sb2.append("+");
        sb2.append(size2);
        throw new IllegalArgumentException(sb2.toString());
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public void r(byte[] bArr, int i10, int i11, int i12) {
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(30);
            sb2.append("Source offset < 0: ");
            sb2.append(i10);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(30);
            sb3.append("Target offset < 0: ");
            sb3.append(i11);
            throw new IndexOutOfBoundsException(sb3.toString());
        }
        if (i12 < 0) {
            StringBuilder sb4 = new StringBuilder(23);
            sb4.append("Length < 0: ");
            sb4.append(i12);
            throw new IndexOutOfBoundsException(sb4.toString());
        }
        int i13 = i10 + i12;
        if (i13 > size()) {
            StringBuilder sb5 = new StringBuilder(34);
            sb5.append("Source end offset < 0: ");
            sb5.append(i13);
            throw new IndexOutOfBoundsException(sb5.toString());
        }
        int i14 = i11 + i12;
        if (i14 <= bArr.length) {
            if (i12 > 0) {
                s(bArr, i10, i11, i12);
            }
        } else {
            StringBuilder sb6 = new StringBuilder(34);
            sb6.append("Target end offset < 0: ");
            sb6.append(i14);
            throw new IndexOutOfBoundsException(sb6.toString());
        }
    }

    protected abstract void s(byte[] bArr, int i10, int i11, int i12);

    public abstract int size();

    protected abstract int t();

    public String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    protected abstract boolean u();

    public abstract boolean v();

    protected abstract int x(int i10, int i11, int i12);

    protected abstract int y(int i10, int i11, int i12);

    protected abstract int z();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private static final byte[] f12024u = new byte[0];

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final int f12025p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final ArrayList f12026q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f12027r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private byte[] f12028s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private int f12029t;

        b(int i10) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Buffer size < 0");
            }
            this.f12025p = i10;
            this.f12026q = new ArrayList();
            this.f12028s = new byte[i10];
        }

        private byte[] a(byte[] bArr, int i10) {
            byte[] bArr2 = new byte[i10];
            System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i10));
            return bArr2;
        }

        private void b(int i10) {
            this.f12026q.add(new o(this.f12028s));
            int length = this.f12027r + this.f12028s.length;
            this.f12027r = length;
            this.f12028s = new byte[Math.max(this.f12025p, Math.max(i10, length >>> 1))];
            this.f12029t = 0;
        }

        private void c() {
            int i10 = this.f12029t;
            byte[] bArr = this.f12028s;
            if (i10 >= bArr.length) {
                this.f12026q.add(new o(this.f12028s));
                this.f12028s = f12024u;
            } else if (i10 > 0) {
                this.f12026q.add(new o(a(bArr, i10)));
            }
            this.f12027r += this.f12029t;
            this.f12029t = 0;
        }

        public synchronized int d() {
            return this.f12027r + this.f12029t;
        }

        public synchronized d f() {
            c();
            return d.j(this.f12026q);
        }

        public String toString() {
            return String.format("<ByteString.Output@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(d()));
        }

        @Override // java.io.OutputStream
        public synchronized void write(int i10) {
            try {
                if (this.f12029t == this.f12028s.length) {
                    b(1);
                }
                byte[] bArr = this.f12028s;
                int i11 = this.f12029t;
                this.f12029t = i11 + 1;
                bArr[i11] = (byte) i10;
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // java.io.OutputStream
        public synchronized void write(byte[] bArr, int i10, int i11) {
            try {
                byte[] bArr2 = this.f12028s;
                int length = bArr2.length;
                int i12 = this.f12029t;
                if (i11 <= length - i12) {
                    System.arraycopy(bArr, i10, bArr2, i12, i11);
                    this.f12029t += i11;
                } else {
                    int length2 = bArr2.length - i12;
                    System.arraycopy(bArr, i10, bArr2, i12, length2);
                    int i13 = i11 - length2;
                    b(i13);
                    System.arraycopy(bArr, i10 + length2, this.f12028s, 0, i13);
                    this.f12029t = i13;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

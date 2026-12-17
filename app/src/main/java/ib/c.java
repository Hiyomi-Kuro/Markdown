package ib;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
class c extends o {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f12018s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f12019t;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    private class b implements d.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f12020p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f12021q;

        @Override // ib.d.a
        public byte a() {
            int i10 = this.f12020p;
            if (i10 >= this.f12021q) {
                throw new NoSuchElementException();
            }
            byte[] bArr = c.this.f12084q;
            this.f12020p = i10 + 1;
            return bArr[i10];
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Byte next() {
            return Byte.valueOf(a());
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f12020p < this.f12021q;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }

        private b() {
            int iG = c.this.G();
            this.f12020p = iG;
            this.f12021q = iG + c.this.size();
        }
    }

    c(byte[] bArr, int i10, int i11) {
        super(bArr);
        if (i10 < 0) {
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("Offset too small: ");
            sb2.append(i10);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (i11 < 0) {
            StringBuilder sb3 = new StringBuilder(29);
            sb3.append("Length too small: ");
            sb3.append(i10);
            throw new IllegalArgumentException(sb3.toString());
        }
        if (((long) i10) + ((long) i11) <= bArr.length) {
            this.f12018s = i10;
            this.f12019t = i11;
            return;
        }
        StringBuilder sb4 = new StringBuilder(48);
        sb4.append("Offset+Length too large: ");
        sb4.append(i10);
        sb4.append("+");
        sb4.append(i11);
        throw new IllegalArgumentException(sb4.toString());
    }

    @Override // ib.o
    protected int G() {
        return this.f12018s;
    }

    @Override // ib.o, java.lang.Iterable
    /* JADX INFO: renamed from: I */
    public d.a iterator() {
        return new b();
    }

    @Override // ib.o, ib.d
    protected void s(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.f12084q, G() + i10, bArr, i11, i12);
    }

    @Override // ib.o, ib.d
    public int size() {
        return this.f12019t;
    }
}

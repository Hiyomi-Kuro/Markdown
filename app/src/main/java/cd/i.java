package cd;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f7293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7294b;

    public i(byte[] bArr) {
        m9.t.e(bArr, "bufferWithData");
        this.f7293a = bArr;
        this.f7294b = bArr.length;
        b(10);
    }

    @Override // cd.h1
    public void b(int i10) {
        byte[] bArr = this.f7293a;
        if (bArr.length < i10) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, s9.g.e(i10, bArr.length * 2));
            m9.t.d(bArrCopyOf, "copyOf(...)");
            this.f7293a = bArrCopyOf;
        }
    }

    @Override // cd.h1
    public int d() {
        return this.f7294b;
    }

    public final void e(byte b10) {
        h1.c(this, 0, 1, null);
        byte[] bArr = this.f7293a;
        int iD = d();
        this.f7294b = iD + 1;
        bArr[iD] = b10;
    }

    @Override // cd.h1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public byte[] a() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f7293a, d());
        m9.t.d(bArrCopyOf, "copyOf(...)");
        return bArrCopyOf;
    }
}

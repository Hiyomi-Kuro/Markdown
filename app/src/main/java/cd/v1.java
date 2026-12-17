package cd;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class v1 extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private byte[] f7368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7369b;

    public /* synthetic */ v1(byte[] bArr, m9.k kVar) {
        this(bArr);
    }

    @Override // cd.h1
    public /* bridge */ /* synthetic */ Object a() {
        return y8.e0.e(f());
    }

    @Override // cd.h1
    public void b(int i10) {
        if (y8.e0.v(this.f7368a) < i10) {
            byte[] bArr = this.f7368a;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, s9.g.e(i10, y8.e0.v(bArr) * 2));
            m9.t.d(bArrCopyOf, "copyOf(...)");
            this.f7368a = y8.e0.j(bArrCopyOf);
        }
    }

    @Override // cd.h1
    public int d() {
        return this.f7369b;
    }

    public final void e(byte b10) {
        h1.c(this, 0, 1, null);
        byte[] bArr = this.f7368a;
        int iD = d();
        this.f7369b = iD + 1;
        y8.e0.z(bArr, iD, b10);
    }

    public byte[] f() {
        byte[] bArrCopyOf = Arrays.copyOf(this.f7368a, d());
        m9.t.d(bArrCopyOf, "copyOf(...)");
        return y8.e0.j(bArrCopyOf);
    }

    private v1(byte[] bArr) {
        m9.t.e(bArr, "bufferWithData");
        this.f7368a = bArr;
        this.f7369b = y8.e0.v(bArr);
        b(10);
    }
}

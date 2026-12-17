package cd;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class o1 extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private short[] f7327a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7328b;

    public o1(short[] sArr) {
        m9.t.e(sArr, "bufferWithData");
        this.f7327a = sArr;
        this.f7328b = sArr.length;
        b(10);
    }

    @Override // cd.h1
    public void b(int i10) {
        short[] sArr = this.f7327a;
        if (sArr.length < i10) {
            short[] sArrCopyOf = Arrays.copyOf(sArr, s9.g.e(i10, sArr.length * 2));
            m9.t.d(sArrCopyOf, "copyOf(...)");
            this.f7327a = sArrCopyOf;
        }
    }

    @Override // cd.h1
    public int d() {
        return this.f7328b;
    }

    public final void e(short s10) {
        h1.c(this, 0, 1, null);
        short[] sArr = this.f7327a;
        int iD = d();
        this.f7328b = iD + 1;
        sArr[iD] = s10;
    }

    @Override // cd.h1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public short[] a() {
        short[] sArrCopyOf = Arrays.copyOf(this.f7327a, d());
        m9.t.d(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }
}

package cd;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d0 extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f7259a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7260b;

    public d0(int[] iArr) {
        m9.t.e(iArr, "bufferWithData");
        this.f7259a = iArr;
        this.f7260b = iArr.length;
        b(10);
    }

    @Override // cd.h1
    public void b(int i10) {
        int[] iArr = this.f7259a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, s9.g.e(i10, iArr.length * 2));
            m9.t.d(iArrCopyOf, "copyOf(...)");
            this.f7259a = iArrCopyOf;
        }
    }

    @Override // cd.h1
    public int d() {
        return this.f7260b;
    }

    public final void e(int i10) {
        h1.c(this, 0, 1, null);
        int[] iArr = this.f7259a;
        int iD = d();
        this.f7260b = iD + 1;
        iArr[iD] = i10;
    }

    @Override // cd.h1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public int[] a() {
        int[] iArrCopyOf = Arrays.copyOf(this.f7259a, d());
        m9.t.d(iArrCopyOf, "copyOf(...)");
        return iArrCopyOf;
    }
}

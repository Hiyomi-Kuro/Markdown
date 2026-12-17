package cd;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class r extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private double[] f7335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7336b;

    public r(double[] dArr) {
        m9.t.e(dArr, "bufferWithData");
        this.f7335a = dArr;
        this.f7336b = dArr.length;
        b(10);
    }

    @Override // cd.h1
    public void b(int i10) {
        double[] dArr = this.f7335a;
        if (dArr.length < i10) {
            double[] dArrCopyOf = Arrays.copyOf(dArr, s9.g.e(i10, dArr.length * 2));
            m9.t.d(dArrCopyOf, "copyOf(...)");
            this.f7335a = dArrCopyOf;
        }
    }

    @Override // cd.h1
    public int d() {
        return this.f7336b;
    }

    public final void e(double d10) {
        h1.c(this, 0, 1, null);
        double[] dArr = this.f7335a;
        int iD = d();
        this.f7336b = iD + 1;
        dArr[iD] = d10;
    }

    @Override // cd.h1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public double[] a() {
        double[] dArrCopyOf = Arrays.copyOf(this.f7335a, d());
        m9.t.d(dArrCopyOf, "copyOf(...)");
        return dArrCopyOf;
    }
}

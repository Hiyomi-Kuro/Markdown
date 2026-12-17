package cd;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class y1 extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f7382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7383b;

    public /* synthetic */ y1(int[] iArr, m9.k kVar) {
        this(iArr);
    }

    @Override // cd.h1
    public /* bridge */ /* synthetic */ Object a() {
        return y8.g0.e(f());
    }

    @Override // cd.h1
    public void b(int i10) {
        if (y8.g0.v(this.f7382a) < i10) {
            int[] iArr = this.f7382a;
            int[] iArrCopyOf = Arrays.copyOf(iArr, s9.g.e(i10, y8.g0.v(iArr) * 2));
            m9.t.d(iArrCopyOf, "copyOf(...)");
            this.f7382a = y8.g0.j(iArrCopyOf);
        }
    }

    @Override // cd.h1
    public int d() {
        return this.f7383b;
    }

    public final void e(int i10) {
        h1.c(this, 0, 1, null);
        int[] iArr = this.f7382a;
        int iD = d();
        this.f7383b = iD + 1;
        y8.g0.z(iArr, iD, i10);
    }

    public int[] f() {
        int[] iArrCopyOf = Arrays.copyOf(this.f7382a, d());
        m9.t.d(iArrCopyOf, "copyOf(...)");
        return y8.g0.j(iArrCopyOf);
    }

    private y1(int[] iArr) {
        m9.t.e(iArr, "bufferWithData");
        this.f7382a = iArr;
        this.f7383b = y8.g0.v(iArr);
        b(10);
    }
}

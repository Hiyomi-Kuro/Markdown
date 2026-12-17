package cd;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean[] f7280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7281b;

    public f(boolean[] zArr) {
        m9.t.e(zArr, "bufferWithData");
        this.f7280a = zArr;
        this.f7281b = zArr.length;
        b(10);
    }

    @Override // cd.h1
    public void b(int i10) {
        boolean[] zArr = this.f7280a;
        if (zArr.length < i10) {
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, s9.g.e(i10, zArr.length * 2));
            m9.t.d(zArrCopyOf, "copyOf(...)");
            this.f7280a = zArrCopyOf;
        }
    }

    @Override // cd.h1
    public int d() {
        return this.f7281b;
    }

    public final void e(boolean z10) {
        h1.c(this, 0, 1, null);
        boolean[] zArr = this.f7280a;
        int iD = d();
        this.f7281b = iD + 1;
        zArr[iD] = z10;
    }

    @Override // cd.h1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean[] a() {
        boolean[] zArrCopyOf = Arrays.copyOf(this.f7280a, d());
        m9.t.d(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }
}

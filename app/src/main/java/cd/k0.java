package cd;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class k0 extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f7305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7306b;

    public k0(long[] jArr) {
        m9.t.e(jArr, "bufferWithData");
        this.f7305a = jArr;
        this.f7306b = jArr.length;
        b(10);
    }

    @Override // cd.h1
    public void b(int i10) {
        long[] jArr = this.f7305a;
        if (jArr.length < i10) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, s9.g.e(i10, jArr.length * 2));
            m9.t.d(jArrCopyOf, "copyOf(...)");
            this.f7305a = jArrCopyOf;
        }
    }

    @Override // cd.h1
    public int d() {
        return this.f7306b;
    }

    public final void e(long j10) {
        h1.c(this, 0, 1, null);
        long[] jArr = this.f7305a;
        int iD = d();
        this.f7306b = iD + 1;
        jArr[iD] = j10;
    }

    @Override // cd.h1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public long[] a() {
        long[] jArrCopyOf = Arrays.copyOf(this.f7305a, d());
        m9.t.d(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }
}

package cd;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class b2 extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long[] f7254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7255b;

    public /* synthetic */ b2(long[] jArr, m9.k kVar) {
        this(jArr);
    }

    @Override // cd.h1
    public /* bridge */ /* synthetic */ Object a() {
        return y8.i0.e(f());
    }

    @Override // cd.h1
    public void b(int i10) {
        if (y8.i0.v(this.f7254a) < i10) {
            long[] jArr = this.f7254a;
            long[] jArrCopyOf = Arrays.copyOf(jArr, s9.g.e(i10, y8.i0.v(jArr) * 2));
            m9.t.d(jArrCopyOf, "copyOf(...)");
            this.f7254a = y8.i0.j(jArrCopyOf);
        }
    }

    @Override // cd.h1
    public int d() {
        return this.f7255b;
    }

    public final void e(long j10) {
        h1.c(this, 0, 1, null);
        long[] jArr = this.f7254a;
        int iD = d();
        this.f7255b = iD + 1;
        y8.i0.z(jArr, iD, j10);
    }

    public long[] f() {
        long[] jArrCopyOf = Arrays.copyOf(this.f7254a, d());
        m9.t.d(jArrCopyOf, "copyOf(...)");
        return y8.i0.j(jArrCopyOf);
    }

    private b2(long[] jArr) {
        m9.t.e(jArr, "bufferWithData");
        this.f7254a = jArr;
        this.f7255b = y8.i0.v(jArr);
        b(10);
    }
}

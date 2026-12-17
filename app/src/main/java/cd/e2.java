package cd;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class e2 extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private short[] f7278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7279b;

    public /* synthetic */ e2(short[] sArr, m9.k kVar) {
        this(sArr);
    }

    @Override // cd.h1
    public /* bridge */ /* synthetic */ Object a() {
        return y8.l0.e(f());
    }

    @Override // cd.h1
    public void b(int i10) {
        if (y8.l0.v(this.f7278a) < i10) {
            short[] sArr = this.f7278a;
            short[] sArrCopyOf = Arrays.copyOf(sArr, s9.g.e(i10, y8.l0.v(sArr) * 2));
            m9.t.d(sArrCopyOf, "copyOf(...)");
            this.f7278a = y8.l0.j(sArrCopyOf);
        }
    }

    @Override // cd.h1
    public int d() {
        return this.f7279b;
    }

    public final void e(short s10) {
        h1.c(this, 0, 1, null);
        short[] sArr = this.f7278a;
        int iD = d();
        this.f7279b = iD + 1;
        y8.l0.z(sArr, iD, s10);
    }

    public short[] f() {
        short[] sArrCopyOf = Arrays.copyOf(this.f7278a, d());
        m9.t.d(sArrCopyOf, "copyOf(...)");
        return y8.l0.j(sArrCopyOf);
    }

    private e2(short[] sArr) {
        m9.t.e(sArr, "bufferWithData");
        this.f7278a = sArr;
        this.f7279b = y8.l0.v(sArr);
        b(10);
    }
}

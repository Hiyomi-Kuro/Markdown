package cd;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class m extends h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private char[] f7311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7312b;

    public m(char[] cArr) {
        m9.t.e(cArr, "bufferWithData");
        this.f7311a = cArr;
        this.f7312b = cArr.length;
        b(10);
    }

    @Override // cd.h1
    public void b(int i10) {
        char[] cArr = this.f7311a;
        if (cArr.length < i10) {
            char[] cArrCopyOf = Arrays.copyOf(cArr, s9.g.e(i10, cArr.length * 2));
            m9.t.d(cArrCopyOf, "copyOf(...)");
            this.f7311a = cArrCopyOf;
        }
    }

    @Override // cd.h1
    public int d() {
        return this.f7312b;
    }

    public final void e(char c10) {
        h1.c(this, 0, 1, null);
        char[] cArr = this.f7311a;
        int iD = d();
        this.f7312b = iD + 1;
        cArr[iD] = c10;
    }

    @Override // cd.h1
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public char[] a() {
        char[] cArrCopyOf = Arrays.copyOf(this.f7311a, d());
        m9.t.d(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }
}

package nc;

import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract class b {
    public static final void a(long j10, byte[] bArr, int i10, int i11, int i12) {
        t.e(bArr, "dst");
        c.f(j10, bArr, i10, i11, i12);
    }

    public static final a b(String str) {
        t.e(str, "hexString");
        return c.h(str);
    }

    public static final a c(String str) {
        t.e(str, "hexDashString");
        return c.i(str);
    }
}

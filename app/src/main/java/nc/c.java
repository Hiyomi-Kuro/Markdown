package nc;

import lc.e;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
abstract class c extends b {
    public static final void e(String str, int i10) {
        t.e(str, "<this>");
        if (str.charAt(i10) == '-') {
            return;
        }
        throw new IllegalArgumentException(("Expected '-' (hyphen) at index " + i10 + ", but was '" + str.charAt(i10) + '\'').toString());
    }

    public static final void f(long j10, byte[] bArr, int i10, int i11, int i12) {
        t.e(bArr, "dst");
        int i13 = 7 - i11;
        int i14 = 8 - i12;
        if (i14 > i13) {
            return;
        }
        while (true) {
            int i15 = e.d()[(int) ((j10 >> (i13 << 3)) & 255)];
            int i16 = i10 + 1;
            bArr[i10] = (byte) (i15 >> 8);
            i10 += 2;
            bArr[i16] = (byte) i15;
            if (i13 == i14) {
                return;
            } else {
                i13--;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g(String str, int i10) {
        if (str.length() <= i10) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        t.c(str, "null cannot be cast to non-null type java.lang.String");
        String strSubstring = str.substring(0, i10);
        t.d(strSubstring, "substring(...)");
        sb2.append(strSubstring);
        sb2.append("...");
        return sb2.toString();
    }

    public static final a h(String str) {
        t.e(str, "hexString");
        return a.f14755r.a(e.f(str, 0, 16, null, 4, null), e.f(str, 16, 32, null, 4, null));
    }

    public static final a i(String str) {
        t.e(str, "hexDashString");
        long jF = e.f(str, 0, 8, null, 4, null);
        e(str, 8);
        long jF2 = e.f(str, 9, 13, null, 4, null);
        e(str, 13);
        long jF3 = e.f(str, 14, 18, null, 4, null);
        e(str, 18);
        long jF4 = e.f(str, 19, 23, null, 4, null);
        e(str, 23);
        return a.f14755r.a((jF2 << 16) | (jF << 32) | jF3, (jF4 << 48) | e.f(str, 24, 36, null, 4, null));
    }
}

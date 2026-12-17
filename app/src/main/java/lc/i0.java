package lc;

import kotlin.KotlinVersion;
import kotlin.jvm.internal.IntCompanionObject;
import y8.k0;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class i0 {
    public static final byte a(String str) {
        m9.t.e(str, "<this>");
        y8.d0 d0VarB = b(str);
        if (d0VarB != null) {
            return d0VarB.l();
        }
        a0.s(str);
        throw new y8.k();
    }

    public static final y8.d0 b(String str) {
        m9.t.e(str, "<this>");
        return c(str, 10);
    }

    public static final y8.d0 c(String str, int i10) {
        m9.t.e(str, "<this>");
        y8.f0 f0VarF = f(str, i10);
        if (f0VarF == null) {
            return null;
        }
        int iL = f0VarF.l();
        if (Integer.compare(iL ^ IntCompanionObject.MIN_VALUE, y8.f0.f(KotlinVersion.MAX_COMPONENT_VALUE) ^ IntCompanionObject.MIN_VALUE) > 0) {
            return null;
        }
        return y8.d0.a(y8.d0.f((byte) iL));
    }

    public static final int d(String str) {
        m9.t.e(str, "<this>");
        y8.f0 f0VarE = e(str);
        if (f0VarE != null) {
            return f0VarE.l();
        }
        a0.s(str);
        throw new y8.k();
    }

    public static final y8.f0 e(String str) {
        m9.t.e(str, "<this>");
        return f(str, 10);
    }

    public static final y8.f0 f(String str, int i10) {
        int i11;
        m9.t.e(str, "<this>");
        b.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i12 = 0;
        char cCharAt = str.charAt(0);
        if (m9.t.g(cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i11 = 0;
        }
        int iF = y8.f0.f(i10);
        int iA = 119304647;
        while (i11 < length) {
            int iB = b.b(str.charAt(i11), i10);
            if (iB < 0) {
                return null;
            }
            if (Integer.compare(i12 ^ IntCompanionObject.MIN_VALUE, iA ^ IntCompanionObject.MIN_VALUE) > 0) {
                if (iA == 119304647) {
                    iA = h0.a(-1, iF);
                    if (Integer.compare(i12 ^ IntCompanionObject.MIN_VALUE, iA ^ IntCompanionObject.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            int iF2 = y8.f0.f(i12 * iF);
            int iF3 = y8.f0.f(y8.f0.f(iB) + iF2);
            if (Integer.compare(iF3 ^ IntCompanionObject.MIN_VALUE, iF2 ^ IntCompanionObject.MIN_VALUE) < 0) {
                return null;
            }
            i11++;
            i12 = iF3;
        }
        return y8.f0.a(i12);
    }

    public static final long g(String str) {
        m9.t.e(str, "<this>");
        y8.h0 h0VarH = h(str);
        if (h0VarH != null) {
            return h0VarH.m();
        }
        a0.s(str);
        throw new y8.k();
    }

    public static final y8.h0 h(String str) {
        m9.t.e(str, "<this>");
        return i(str, 10);
    }

    public static final y8.h0 i(String str, int i10) {
        m9.t.e(str, "<this>");
        b.a(i10);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i11 = 0;
        char cCharAt = str.charAt(0);
        if (m9.t.g(cCharAt, 48) < 0) {
            i11 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long jF = y8.h0.f(i10);
        long j10 = 0;
        long jA = 512409557603043100L;
        while (i11 < length) {
            int iB = b.b(str.charAt(i11), i10);
            if (iB < 0) {
                return null;
            }
            if (Long.compare(j10 ^ Long.MIN_VALUE, jA ^ Long.MIN_VALUE) > 0) {
                if (jA == 512409557603043100L) {
                    jA = f0.a(-1L, jF);
                    if (Long.compare(j10 ^ Long.MIN_VALUE, jA ^ Long.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            long jF2 = y8.h0.f(j10 * jF);
            long jF3 = y8.h0.f(y8.h0.f(((long) y8.f0.f(iB)) & 4294967295L) + jF2);
            if (Long.compare(jF3 ^ Long.MIN_VALUE, jF2 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i11++;
            j10 = jF3;
        }
        return y8.h0.a(j10);
    }

    public static final short j(String str) {
        m9.t.e(str, "<this>");
        k0 k0VarK = k(str);
        if (k0VarK != null) {
            return k0VarK.l();
        }
        a0.s(str);
        throw new y8.k();
    }

    public static final k0 k(String str) {
        m9.t.e(str, "<this>");
        return l(str, 10);
    }

    public static final k0 l(String str, int i10) {
        m9.t.e(str, "<this>");
        y8.f0 f0VarF = f(str, i10);
        if (f0VarF == null) {
            return null;
        }
        int iL = f0VarF.l();
        if (Integer.compare(iL ^ IntCompanionObject.MIN_VALUE, y8.f0.f(65535) ^ IntCompanionObject.MIN_VALUE) > 0) {
            return null;
        }
        return k0.a(k0.f((short) iL));
    }
}

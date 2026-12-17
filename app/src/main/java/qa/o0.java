package qa;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o0 {
    public static final List a(gb.f fVar) {
        m9.t.e(fVar, "name");
        String strF = fVar.f();
        m9.t.d(strF, "asString(...)");
        if (i0.c(strF)) {
            return z8.u.p(b(fVar));
        }
        return i0.d(strF) ? f(fVar) : j.f16913a.b(fVar);
    }

    public static final gb.f b(gb.f fVar) {
        m9.t.e(fVar, "methodName");
        gb.f fVarE = e(fVar, "get", false, null, 12, null);
        return fVarE == null ? e(fVar, "is", false, null, 8, null) : fVarE;
    }

    public static final gb.f c(gb.f fVar, boolean z10) {
        m9.t.e(fVar, "methodName");
        return e(fVar, "set", false, z10 ? "is" : null, 4, null);
    }

    private static final gb.f d(gb.f fVar, String str, boolean z10, String str2) {
        if (fVar.m()) {
            return null;
        }
        String strI = fVar.i();
        m9.t.d(strI, "getIdentifier(...)");
        if (!lc.p.O(strI, str, false, 2, null) || strI.length() == str.length()) {
            return null;
        }
        char cCharAt = strI.charAt(str.length());
        if ('a' <= cCharAt && cCharAt < '{') {
            return null;
        }
        if (str2 != null) {
            return gb.f.l(str2 + lc.p.r0(strI, str));
        }
        if (!z10) {
            return fVar;
        }
        String strC = gc.a.c(lc.p.r0(strI, str), true);
        if (gb.f.n(strC)) {
            return gb.f.l(strC);
        }
        return null;
    }

    static /* synthetic */ gb.f e(gb.f fVar, String str, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = true;
        }
        if ((i10 & 8) != 0) {
            str2 = null;
        }
        return d(fVar, str, z10, str2);
    }

    public static final List f(gb.f fVar) {
        m9.t.e(fVar, "methodName");
        return z8.u.q(c(fVar, false), c(fVar, true));
    }
}

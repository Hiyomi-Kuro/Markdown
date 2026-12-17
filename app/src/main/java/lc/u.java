package lc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class u extends q {
    private static final l9.l e(final String str) {
        return str.length() == 0 ? new l9.l() { // from class: lc.s
            @Override // l9.l
            public final Object m(Object obj) {
                return u.f((String) obj);
            }
        } : new l9.l() { // from class: lc.t
            @Override // l9.l
            public final Object m(Object obj) {
                return u.g(str, (String) obj);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(String str) {
        m9.t.e(str, "line");
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String g(String str, String str2) {
        m9.t.e(str2, "line");
        return str + str2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0019  */
    /* JADX WARN: Code duplicated, block: B:13:0x001e A[RETURN] */
    private static final int h(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (!b.c(str.charAt(i10))) {
                if (i10 == -1) {
                    return str.length();
                }
                return i10;
            }
            i10++;
        }
        i10 = -1;
        if (i10 == -1) {
            return str.length();
        }
        return i10;
    }

    public static String i(String str, final String str2) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "indent");
        return kc.k.F(kc.k.H(c0.m0(str), new l9.l() { // from class: lc.r
            @Override // l9.l
            public final Object m(Object obj) {
                return u.j(str2, (String) obj);
            }
        }), "\n", null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String j(String str, String str2) {
        m9.t.e(str2, "it");
        if (c0.g0(str2)) {
            return str2.length() < str.length() ? str : str2;
        }
        return str + str2;
    }

    public static final String k(String str, String str2) {
        String str3;
        m9.t.e(str, "<this>");
        m9.t.e(str2, "newIndent");
        List listN0 = c0.n0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listN0) {
            if (!c0.g0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(z8.u.w(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(h((String) it.next())));
        }
        Integer num = (Integer) z8.u.q0(arrayList2);
        int i10 = 0;
        int iIntValue = num != null ? num.intValue() : 0;
        int length = str.length() + (str2.length() * listN0.size());
        l9.l lVarE = e(str2);
        int iN = z8.u.n(listN0);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listN0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                z8.u.v();
            }
            String str4 = (String) obj2;
            if ((i10 == 0 || i10 == iN) && c0.g0(str4)) {
                str4 = null;
            } else {
                String strN0 = e0.N0(str4, iIntValue);
                if (strN0 != null && (str3 = (String) lVarE.m(strN0)) != null) {
                    str4 = str3;
                }
            }
            if (str4 != null) {
                arrayList3.add(str4);
            }
            i10 = i11;
        }
        return ((StringBuilder) z8.u.i0(arrayList3, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null)).toString();
    }

    public static final String l(String str, String str2, String str3) {
        String str4;
        String str5;
        m9.t.e(str, "<this>");
        m9.t.e(str2, "newIndent");
        m9.t.e(str3, "marginPrefix");
        if (c0.g0(str3)) {
            throw new IllegalArgumentException("marginPrefix must be non-blank string.");
        }
        List listN0 = c0.n0(str);
        int length = str.length() + (str2.length() * listN0.size());
        l9.l lVarE = e(str2);
        int iN = z8.u.n(listN0);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : listN0) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                z8.u.v();
            }
            String str6 = (String) obj;
            String strSubstring = null;
            if ((i10 == 0 || i10 == iN) && c0.g0(str6)) {
                str4 = str3;
                str6 = null;
            } else {
                int length2 = str6.length();
                int i12 = 0;
                while (true) {
                    if (i12 >= length2) {
                        i12 = -1;
                        break;
                    }
                    if (!b.c(str6.charAt(i12))) {
                        break;
                    }
                    i12++;
                }
                if (i12 == -1) {
                    str4 = str3;
                } else {
                    int i13 = i12;
                    str4 = str3;
                    if (b0.N(str6, str4, i13, false, 4, null)) {
                        int length3 = str4.length() + i13;
                        m9.t.c(str6, "null cannot be cast to non-null type java.lang.String");
                        strSubstring = str6.substring(length3);
                        m9.t.d(strSubstring, "substring(...)");
                    }
                }
                if (strSubstring != null && (str5 = (String) lVarE.m(strSubstring)) != null) {
                    str6 = str5;
                }
            }
            if (str6 != null) {
                arrayList.add(str6);
            }
            i10 = i11;
            str3 = str4;
        }
        return ((StringBuilder) z8.u.i0(arrayList, new StringBuilder(length), "\n", null, null, 0, null, null, 124, null)).toString();
    }

    public static String m(String str) {
        m9.t.e(str, "<this>");
        return k(str, "");
    }

    public static final String n(String str, String str2) {
        m9.t.e(str, "<this>");
        m9.t.e(str2, "marginPrefix");
        return l(str, "", str2);
    }

    public static /* synthetic */ String o(String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str2 = "|";
        }
        return n(str, str2);
    }
}

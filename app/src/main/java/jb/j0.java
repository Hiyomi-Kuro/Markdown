package jb;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j0 {
    public static final String b(gb.d dVar) {
        m9.t.e(dVar, "<this>");
        return g(dVar.h());
    }

    public static final String c(gb.f fVar) {
        m9.t.e(fVar, "<this>");
        if (!i(fVar)) {
            String strF = fVar.f();
            m9.t.d(strF, "asString(...)");
            return strF;
        }
        StringBuilder sb2 = new StringBuilder();
        String strF2 = fVar.f();
        m9.t.d(strF2, "asString(...)");
        sb2.append('`' + strF2);
        sb2.append('`');
        return sb2.toString();
    }

    public static final String d(String str, String str2, l9.a aVar, l9.a aVar2, l9.l lVar) {
        m9.t.e(str, "lowerRendered");
        m9.t.e(str2, "upperRendered");
        m9.t.e(aVar, "renderKotlinCollectionsPrefix");
        m9.t.e(aVar2, "renderKotlinPrefix");
        m9.t.e(lVar, "escape");
        String str3 = (String) aVar.b();
        String strH = h(str, str3 + "Mutable", str2, str3, str3 + "(Mutable)");
        if (strH != null) {
            return strH;
        }
        String strH2 = h(str, str3 + "MutableMap.MutableEntry", str2, str3 + "Map.Entry", str3 + "(Mutable)Map.(Mutable)Entry");
        if (strH2 != null) {
            return strH2;
        }
        String str4 = (String) aVar2.b();
        String strH3 = h(str, str4 + ((String) lVar.m("Array<")), str2, str4 + ((String) lVar.m("Array<out ")), str4 + ((String) lVar.m("Array<(out) ")));
        if (strH3 != null) {
            return strH3;
        }
        return null;
    }

    public static /* synthetic */ String e(String str, String str2, l9.a aVar, l9.a aVar2, l9.l lVar, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            lVar = i0.f12982p;
        }
        return d(str, str2, aVar, aVar2, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String f(String str) {
        m9.t.e(str, "it");
        return str;
    }

    public static final String g(List list) {
        m9.t.e(list, "pathSegments");
        StringBuilder sb2 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            gb.f fVar = (gb.f) it.next();
            if (sb2.length() > 0) {
                sb2.append(".");
            }
            sb2.append(c(fVar));
        }
        return sb2.toString();
    }

    public static final String h(String str, String str2, String str3, String str4, String str5) {
        m9.t.e(str, "lowerRendered");
        m9.t.e(str2, "lowerPrefix");
        m9.t.e(str3, "upperRendered");
        m9.t.e(str4, "upperPrefix");
        m9.t.e(str5, "foldedPrefix");
        if (lc.p.O(str, str2, false, 2, null) && lc.p.O(str3, str4, false, 2, null)) {
            String strSubstring = str.substring(str2.length());
            m9.t.d(strSubstring, "substring(...)");
            String strSubstring2 = str3.substring(str4.length());
            m9.t.d(strSubstring2, "substring(...)");
            String str6 = str5 + strSubstring;
            if (m9.t.a(strSubstring, strSubstring2)) {
                return str6;
            }
            if (j(strSubstring, strSubstring2)) {
                return str6 + '!';
            }
        }
        return null;
    }

    private static final boolean i(gb.f fVar) {
        String strF = fVar.f();
        m9.t.d(strF, "asString(...)");
        if (d0.f12957a.contains(strF)) {
            return true;
        }
        for (int i10 = 0; i10 < strF.length(); i10++) {
            char cCharAt = strF.charAt(i10);
            if (!Character.isLetterOrDigit(cCharAt) && cCharAt != '_') {
                return true;
            }
        }
        return strF.length() == 0 || !Character.isJavaIdentifierStart(strF.codePointAt(0));
    }

    public static final boolean j(String str, String str2) {
        m9.t.e(str, "lower");
        m9.t.e(str2, "upper");
        if (m9.t.a(str, lc.p.I(str2, "?", "", false, 4, null))) {
            return true;
        }
        if (lc.p.A(str2, "?", false, 2, null)) {
            if (m9.t.a(str + '?', str2)) {
                return true;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('(');
        sb2.append(str);
        sb2.append(")?");
        return m9.t.a(sb2.toString(), str2);
    }
}

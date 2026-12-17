package ed;

import c.j0;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final s.a f9806a = new s.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s.a f9807b = new s.a();

    private static final Map b(ad.f fVar, dd.b bVar) {
        String lowerCase;
        String[] strArrNames;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zD = d(bVar, fVar);
        l(fVar, bVar);
        int iQ = fVar.q();
        for (int i10 = 0; i10 < iQ; i10++) {
            List listS = fVar.s(i10);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listS) {
                if (obj instanceof dd.v) {
                    arrayList.add(obj);
                }
            }
            dd.v vVar = (dd.v) z8.u.z0(arrayList);
            if (vVar != null && (strArrNames = vVar.names()) != null) {
                for (String lowerCase2 : strArrNames) {
                    if (zD) {
                        lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                        m9.t.d(lowerCase2, "toLowerCase(...)");
                    }
                    c(linkedHashMap, fVar, lowerCase2, i10);
                }
            }
            if (zD) {
                lowerCase = fVar.r(i10).toLowerCase(Locale.ROOT);
                m9.t.d(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase != null) {
                c(linkedHashMap, fVar, lowerCase, i10);
            }
        }
        return linkedHashMap.isEmpty() ? z8.p0.i() : linkedHashMap;
    }

    private static final void c(Map map, ad.f fVar, String str, int i10) {
        String str2 = m9.t.a(fVar.k(), ad.l.b.f1024a) ? "enum value" : "property";
        if (!map.containsKey(str)) {
            map.put(str, Integer.valueOf(i10));
            return;
        }
        throw new y("The suggested name '" + str + "' for " + str2 + ' ' + fVar.r(i10) + " is already one of the names for " + str2 + ' ' + fVar.r(((Number) z8.p0.j(map, str)).intValue()) + " in " + fVar);
    }

    private static final boolean d(dd.b bVar, ad.f fVar) {
        return bVar.c().h() && m9.t.a(fVar.k(), ad.l.b.f1024a);
    }

    public static final Map e(final dd.b bVar, final ad.f fVar) {
        m9.t.e(bVar, "<this>");
        m9.t.e(fVar, "descriptor");
        return (Map) dd.e0.a(bVar).b(fVar, f9806a, new l9.a() { // from class: ed.a0
            @Override // l9.a
            public final Object b() {
                return b0.f(fVar, bVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map f(ad.f fVar, dd.b bVar) {
        return b(fVar, bVar);
    }

    public static final s.a g() {
        return f9806a;
    }

    public static final String h(ad.f fVar, dd.b bVar, int i10) {
        m9.t.e(fVar, "<this>");
        m9.t.e(bVar, "json");
        l(fVar, bVar);
        return fVar.r(i10);
    }

    public static final int i(ad.f fVar, dd.b bVar, String str) {
        m9.t.e(fVar, "<this>");
        m9.t.e(bVar, "json");
        m9.t.e(str, "name");
        if (d(bVar, fVar)) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            m9.t.d(lowerCase, "toLowerCase(...)");
            return j(fVar, bVar, lowerCase);
        }
        l(fVar, bVar);
        int iP = fVar.p(str);
        return (iP == -3 && bVar.c().o()) ? j(fVar, bVar, str) : iP;
    }

    private static final int j(ad.f fVar, dd.b bVar, String str) {
        Integer num = (Integer) e(bVar, fVar).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final boolean k(ad.f fVar, dd.b bVar) {
        m9.t.e(fVar, "<this>");
        m9.t.e(bVar, "json");
        if (bVar.c().k()) {
            return true;
        }
        List annotations = fVar.getAnnotations();
        if (j0.a(annotations) && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof dd.s) {
                return true;
            }
        }
        return false;
    }

    public static final dd.w l(ad.f fVar, dd.b bVar) {
        m9.t.e(fVar, "<this>");
        m9.t.e(bVar, "json");
        if (m9.t.a(fVar.k(), ad.m.a.f1025a)) {
            bVar.c().l();
        }
        return null;
    }
}

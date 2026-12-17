package aa;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lc.p;
import m9.k;
import m9.t;
import z8.u;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f858c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final g f859d = new g(u.o(f.a.f854f, f.d.f857f, f.b.f855f, f.c.f856f));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f861b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        public final g a() {
            return g.f859d;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final f f862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f863b;

        public b(f fVar, int i10) {
            t.e(fVar, "kind");
            this.f862a = fVar;
            this.f863b = i10;
        }

        public final f a() {
            return this.f862a;
        }

        public final int b() {
            return this.f863b;
        }

        public final f c() {
            return this.f862a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return t.a(this.f862a, bVar.f862a) && this.f863b == bVar.f863b;
        }

        public int hashCode() {
            return (this.f862a.hashCode() * 31) + this.f863b;
        }

        public String toString() {
            return "KindWithArity(kind=" + this.f862a + ", arity=" + this.f863b + ')';
        }
    }

    public g(List list) {
        t.e(list, "kinds");
        this.f860a = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            gb.c cVarB = ((f) obj).b();
            Object arrayList = linkedHashMap.get(cVarB);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(cVarB, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f861b = linkedHashMap;
    }

    private final Integer d(String str) {
        if (str.length() == 0) {
            return null;
        }
        int length = str.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int iCharAt = str.charAt(i11) - '0';
            if (iCharAt < 0 || iCharAt >= 10) {
                return null;
            }
            i10 = (i10 * 10) + iCharAt;
        }
        return Integer.valueOf(i10);
    }

    public final f b(gb.c cVar, String str) {
        t.e(cVar, "packageFqName");
        t.e(str, "className");
        b bVarC = c(cVar, str);
        if (bVarC != null) {
            return bVarC.c();
        }
        return null;
    }

    public final b c(gb.c cVar, String str) {
        t.e(cVar, "packageFqName");
        t.e(str, "className");
        List<f> list = (List) this.f861b.get(cVar);
        if (list == null) {
            return null;
        }
        for (f fVar : list) {
            if (p.O(str, fVar.a(), false, 2, null)) {
                String strSubstring = str.substring(fVar.a().length());
                t.d(strSubstring, "substring(...)");
                Integer numD = d(strSubstring);
                if (numD != null) {
                    return new b(fVar, numD.intValue());
                }
            }
        }
        return null;
    }
}

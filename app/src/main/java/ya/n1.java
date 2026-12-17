package ya;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
final class n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f23821a = new LinkedHashMap();

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f23822a;


        /* JADX INFO: renamed from: ya.n1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public final class C0405a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final String f23824a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f23825b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final List f23826c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private y8.v f23827d;


            public C0405a(String str, String str2) {
                m9.t.e(str, "functionName");
                this.f23824a = str;
                this.f23825b = str2;
                this.f23826c = new ArrayList();
                this.f23827d = y8.c0.a("V", null);
            }

            public final y8.v a() {
                za.f0 f0Var = za.f0.f24538a;
                String strC = a.this.c();
                String str = this.f23824a;
                List list = this.f23826c;
                ArrayList arrayList = new ArrayList(z8.u.w(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((y8.v) it.next()).c());
                }
                String strM = f0Var.m(strC, f0Var.k(str, arrayList, (String) this.f23827d.c()));
                r1 r1Var = (r1) this.f23827d.d();
                List list2 = this.f23826c;
                ArrayList arrayList2 = new ArrayList(z8.u.w(list2, 10));
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add((r1) ((y8.v) it2.next()).d());
                }
                return y8.c0.a(strM, new g1(r1Var, arrayList2, this.f23825b));
            }

            public final void b(String str, i... iVarArr) {
                r1 r1Var;
                m9.t.e(str, "type");
                m9.t.e(iVarArr, "qualifiers");
                List list = this.f23826c;
                if (iVarArr.length == 0) {
                    r1Var = null;
                } else {
                    Iterable<z8.l0> iterableO0 = z8.n.O0(iVarArr);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(s9.g.e(z8.p0.e(z8.u.w(iterableO0, 10)), 16));
                    for (z8.l0 l0Var : iterableO0) {
                        linkedHashMap.put(Integer.valueOf(l0Var.c()), (i) l0Var.d());
                    }
                    r1Var = new r1(linkedHashMap);
                }
                list.add(y8.c0.a(str, r1Var));
            }

            public final void c(String str, i... iVarArr) {
                m9.t.e(str, "type");
                m9.t.e(iVarArr, "qualifiers");
                Iterable<z8.l0> iterableO0 = z8.n.O0(iVarArr);
                LinkedHashMap linkedHashMap = new LinkedHashMap(s9.g.e(z8.p0.e(z8.u.w(iterableO0, 10)), 16));
                for (z8.l0 l0Var : iterableO0) {
                    linkedHashMap.put(Integer.valueOf(l0Var.c()), (i) l0Var.d());
                }
                this.f23827d = y8.c0.a(str, new r1(linkedHashMap));
            }

            public final void d(pb.e eVar) {
                m9.t.e(eVar, "type");
                String strI = eVar.i();
                m9.t.d(strI, "getDesc(...)");
                this.f23827d = y8.c0.a(strI, null);
            }
        }

        public a(String str) {
            m9.t.e(str, "className");
            this.f23822a = str;
        }

        public static /* synthetic */ void b(a aVar, String str, String str2, l9.l lVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                str2 = null;
            }
            aVar.a(str, str2, lVar);
        }

        public final void a(String str, String str2, l9.l lVar) {
            m9.t.e(str, "name");
            m9.t.e(lVar, "block");
            Map map = n1.this.f23821a;
            C0405a c0405a = new C0405a(str, str2);
            lVar.m(c0405a);
            y8.v vVarA = c0405a.a();
            map.put(vVarA.c(), vVarA.d());
        }

        public final String c() {
            return this.f23822a;
        }
    }

    public final Map b() {
        return this.f23821a;
    }
}

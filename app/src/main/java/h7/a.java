package h7;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: h7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class C0206a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f11640a;

        C0206a(List list) {
            this.f11640a = list;
        }

        static C0206a b(String... strArr) {
            ArrayList arrayList = new ArrayList();
            for (String str : strArr) {
                arrayList.add(d.b(str));
            }
            return new C0206a(arrayList);
        }

        @Override // h7.a
        public boolean a(String str) {
            Iterator it = this.f11640a.iterator();
            while (it.hasNext()) {
                if (((a) it.next()).a(str)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class b implements a {
        @Override // h7.a
        public boolean a(String str) {
            return false;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static a f11641a = new b();

        public static a a(String str) {
            return str == null ? f11641a : d.b(str);
        }

        public static a b(String[] strArr) {
            return strArr == null ? f11641a : C0206a.b(strArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class d implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f11642a;

        private d(List list) {
            if (list == null) {
                throw new IllegalArgumentException("Mask parts can not be null");
            }
            this.f11642a = list;
        }

        static d b(String str) {
            return new d(e.b(str));
        }

        @Override // h7.a
        public boolean a(String str) {
            if (str == null) {
                return false;
            }
            List listB = e.b(str);
            int size = listB.size();
            int size2 = this.f11642a.size();
            if (size2 > 1 && size != size2) {
                return false;
            }
            int iMin = Math.min(size, size2);
            for (int i10 = 0; i10 < iMin; i10++) {
                if (!e.a((String) this.f11642a.get(i10), (String) listB.get(i10))) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class e {
        static boolean a(String str, String str2) {
            if (str == null) {
                return false;
            }
            if ("*".equals(str)) {
                return true;
            }
            if (str2 == null) {
                return false;
            }
            return str.toUpperCase().equals(str2.toUpperCase());
        }

        static List b(String str) {
            if (str == null) {
                throw new IllegalArgumentException("Can not split null argument");
            }
            List listAsList = Arrays.asList(str.split("\\."));
            Collections.reverse(listAsList);
            return listAsList;
        }
    }

    boolean a(String str);
}

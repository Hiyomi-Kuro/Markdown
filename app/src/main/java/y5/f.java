package y5;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f23653b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f23654c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f23655d;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f23656a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f23657b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f23658c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f23659d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f23660e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f23661f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final int f23662g;

        public a(String str, String str2, boolean z10, int i10, String str3, int i11) {
            this.f23656a = str;
            this.f23657b = str2;
            this.f23659d = z10;
            this.f23660e = i10;
            this.f23658c = a(str2);
            this.f23661f = str3;
            this.f23662g = i11;
        }

        private static int a(String str) {
            if (str == null) {
                return 5;
            }
            String upperCase = str.toUpperCase(Locale.US);
            if (upperCase.contains("INT")) {
                return 3;
            }
            if (upperCase.contains("CHAR") || upperCase.contains("CLOB") || upperCase.contains("TEXT")) {
                return 2;
            }
            if (upperCase.contains("BLOB")) {
                return 5;
            }
            return (upperCase.contains("REAL") || upperCase.contains("FLOA") || upperCase.contains("DOUB")) ? 4 : 1;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            String str3;
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f23660e != aVar.f23660e || !this.f23656a.equals(aVar.f23656a) || this.f23659d != aVar.f23659d) {
                    return false;
                }
                if (this.f23662g == 1 && aVar.f23662g == 2 && (str3 = this.f23661f) != null && !str3.equals(aVar.f23661f)) {
                    return false;
                }
                if (this.f23662g == 2 && aVar.f23662g == 1 && (str2 = aVar.f23661f) != null && !str2.equals(this.f23661f)) {
                    return false;
                }
                int i10 = this.f23662g;
                if ((i10 == 0 || i10 != aVar.f23662g || ((str = this.f23661f) == null ? aVar.f23661f == null : str.equals(aVar.f23661f))) && this.f23658c == aVar.f23658c) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (((((this.f23656a.hashCode() * 31) + this.f23658c) * 31) + (this.f23659d ? 1231 : 1237)) * 31) + this.f23660e;
        }

        public String toString() {
            return "Column{name='" + this.f23656a + "', type='" + this.f23657b + "', affinity='" + this.f23658c + "', notNull=" + this.f23659d + ", primaryKeyPosition=" + this.f23660e + ", defaultValue='" + this.f23661f + "'}";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f23663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f23664b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f23665c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f23666d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List f23667e;

        public b(String str, String str2, String str3, List list, List list2) {
            this.f23663a = str;
            this.f23664b = str2;
            this.f23665c = str3;
            this.f23666d = Collections.unmodifiableList(list);
            this.f23667e = Collections.unmodifiableList(list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f23663a.equals(bVar.f23663a) && this.f23664b.equals(bVar.f23664b) && this.f23665c.equals(bVar.f23665c) && this.f23666d.equals(bVar.f23666d)) {
                return this.f23667e.equals(bVar.f23667e);
            }
            return false;
        }

        public int hashCode() {
            return (((((((this.f23663a.hashCode() * 31) + this.f23664b.hashCode()) * 31) + this.f23665c.hashCode()) * 31) + this.f23666d.hashCode()) * 31) + this.f23667e.hashCode();
        }

        public String toString() {
            return "ForeignKey{referenceTable='" + this.f23663a + "', onDelete='" + this.f23664b + "', onUpdate='" + this.f23665c + "', columnNames=" + this.f23666d + ", referenceColumnNames=" + this.f23667e + '}';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    static class c implements Comparable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final int f23668p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final int f23669q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final String f23670r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final String f23671s;

        c(int i10, int i11, String str, String str2) {
            this.f23668p = i10;
            this.f23669q = i11;
            this.f23670r = str;
            this.f23671s = str2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int a(c cVar) {
            int i10 = this.f23668p - cVar.f23668p;
            return i10 == 0 ? this.f23669q - cVar.f23669q : i10;
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return a((c) obj);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f23672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f23673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List f23674c;

        public d(String str, boolean z10, List list) {
            this.f23672a = str;
            this.f23673b = z10;
            this.f23674c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f23673b == dVar.f23673b && this.f23674c.equals(dVar.f23674c)) {
                return this.f23672a.startsWith("index_") ? dVar.f23672a.startsWith("index_") : this.f23672a.equals(dVar.f23672a);
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f23672a.startsWith("index_") ? -1184239155 : this.f23672a.hashCode()) * 31) + (this.f23673b ? 1 : 0)) * 31) + this.f23674c.hashCode();
        }

        public String toString() {
            return "Index{name='" + this.f23672a + "', unique=" + this.f23673b + ", columns=" + this.f23674c + '}';
        }
    }

    public f(String str, Map map, Set set, Set set2) {
        this.f23652a = str;
        this.f23653b = Collections.unmodifiableMap(map);
        this.f23654c = Collections.unmodifiableSet(set);
        this.f23655d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public static f a(c6.b bVar, String str) {
        return new f(str, b(bVar, str), d(bVar, str), f(bVar, str));
    }

    private static Map b(c6.b bVar, String str) {
        Cursor cursorD = bVar.D("PRAGMA table_info(`" + str + "`)");
        HashMap map = new HashMap();
        try {
            if (cursorD.getColumnCount() > 0) {
                int columnIndex = cursorD.getColumnIndex("name");
                int columnIndex2 = cursorD.getColumnIndex("type");
                int columnIndex3 = cursorD.getColumnIndex("notnull");
                int columnIndex4 = cursorD.getColumnIndex("pk");
                int columnIndex5 = cursorD.getColumnIndex("dflt_value");
                while (cursorD.moveToNext()) {
                    String string = cursorD.getString(columnIndex);
                    map.put(string, new a(string, cursorD.getString(columnIndex2), cursorD.getInt(columnIndex3) != 0, cursorD.getInt(columnIndex4), cursorD.getString(columnIndex5), 2));
                }
            }
            return map;
        } finally {
            cursorD.close();
        }
    }

    private static List c(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < count; i10++) {
            cursor.moveToPosition(i10);
            arrayList.add(new c(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private static Set d(c6.b bVar, String str) {
        HashSet hashSet = new HashSet();
        Cursor cursorD = bVar.D("PRAGMA foreign_key_list(`" + str + "`)");
        try {
            int columnIndex = cursorD.getColumnIndex("id");
            int columnIndex2 = cursorD.getColumnIndex("seq");
            int columnIndex3 = cursorD.getColumnIndex("table");
            int columnIndex4 = cursorD.getColumnIndex("on_delete");
            int columnIndex5 = cursorD.getColumnIndex("on_update");
            List<c> listC = c(cursorD);
            int count = cursorD.getCount();
            for (int i10 = 0; i10 < count; i10++) {
                cursorD.moveToPosition(i10);
                if (cursorD.getInt(columnIndex2) == 0) {
                    int i11 = cursorD.getInt(columnIndex);
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (c cVar : listC) {
                        if (cVar.f23668p == i11) {
                            arrayList.add(cVar.f23670r);
                            arrayList2.add(cVar.f23671s);
                        }
                    }
                    hashSet.add(new b(cursorD.getString(columnIndex3), cursorD.getString(columnIndex4), cursorD.getString(columnIndex5), arrayList, arrayList2));
                }
            }
            return hashSet;
        } finally {
            cursorD.close();
        }
    }

    private static d e(c6.b bVar, String str, boolean z10) {
        Cursor cursorD = bVar.D("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorD.getColumnIndex("seqno");
            int columnIndex2 = cursorD.getColumnIndex("cid");
            int columnIndex3 = cursorD.getColumnIndex("name");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                TreeMap treeMap = new TreeMap();
                while (cursorD.moveToNext()) {
                    if (cursorD.getInt(columnIndex2) >= 0) {
                        treeMap.put(Integer.valueOf(cursorD.getInt(columnIndex)), cursorD.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                return new d(str, z10, arrayList);
            }
            return null;
        } finally {
            cursorD.close();
        }
    }

    private static Set f(c6.b bVar, String str) {
        Cursor cursorD = bVar.D("PRAGMA index_list(`" + str + "`)");
        try {
            int columnIndex = cursorD.getColumnIndex("name");
            int columnIndex2 = cursorD.getColumnIndex("origin");
            int columnIndex3 = cursorD.getColumnIndex("unique");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                HashSet hashSet = new HashSet();
                while (cursorD.moveToNext()) {
                    if ("c".equals(cursorD.getString(columnIndex2))) {
                        String string = cursorD.getString(columnIndex);
                        boolean z10 = true;
                        if (cursorD.getInt(columnIndex3) != 1) {
                            z10 = false;
                        }
                        d dVarE = e(bVar, string, z10);
                        if (dVarE == null) {
                            cursorD.close();
                            return null;
                        }
                        hashSet.add(dVarE);
                    }
                }
                cursorD.close();
                return hashSet;
            }
            cursorD.close();
            return null;
        } catch (Throwable th) {
            cursorD.close();
            throw th;
        }
    }

    public boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        String str = this.f23652a;
        if (str == null ? fVar.f23652a != null : !str.equals(fVar.f23652a)) {
            return false;
        }
        Map map = this.f23653b;
        if (map == null ? fVar.f23653b != null : !map.equals(fVar.f23653b)) {
            return false;
        }
        Set set2 = this.f23654c;
        if (set2 == null ? fVar.f23654c != null : !set2.equals(fVar.f23654c)) {
            return false;
        }
        Set set3 = this.f23655d;
        if (set3 == null || (set = fVar.f23655d) == null) {
            return true;
        }
        return set3.equals(set);
    }

    public int hashCode() {
        String str = this.f23652a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map map = this.f23653b;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set set = this.f23654c;
        return iHashCode2 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "TableInfo{name='" + this.f23652a + "', columns=" + this.f23653b + ", foreignKeys=" + this.f23654c + ", indices=" + this.f23655d + '}';
    }
}

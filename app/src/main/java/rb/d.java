package rb;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f17341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f17342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f17343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f17344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f17345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f17346h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f17347i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f17348j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f17349k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f17350l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f17351m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f17352n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final d f17353o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final d f17354p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final d f17355q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final d f17356r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final d f17357s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final d f17358t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final d f17359u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final d f17360v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final d f17361w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final d f17362x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final List f17363y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final List f17364z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f17365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f17366b;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {

        /* JADX INFO: renamed from: rb.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        private static final class C0324a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f17367a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f17368b;

            public C0324a(int i10, String str) {
                m9.t.e(str, "name");
                this.f17367a = i10;
                this.f17368b = str;
            }

            public final int a() {
                return this.f17367a;
            }

            public final String b() {
                return this.f17368b;
            }
        }

        public /* synthetic */ a(m9.k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int j() {
            int i10 = d.f17342d;
            d.f17342d <<= 1;
            return i10;
        }

        public final int b() {
            return d.f17349k;
        }

        public final int c() {
            return d.f17350l;
        }

        public final int d() {
            return d.f17347i;
        }

        public final int e() {
            return d.f17343e;
        }

        public final int f() {
            return d.f17346h;
        }

        public final int g() {
            return d.f17344f;
        }

        public final int h() {
            return d.f17345g;
        }

        public final int i() {
            return d.f17348j;
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        a.C0324a c0324a;
        a.C0324a c0324a2;
        a aVar = new a(null);
        f17341c = aVar;
        f17342d = 1;
        int iJ = aVar.j();
        f17343e = iJ;
        int iJ2 = aVar.j();
        f17344f = iJ2;
        int iJ3 = aVar.j();
        f17345g = iJ3;
        int iJ4 = aVar.j();
        f17346h = iJ4;
        int iJ5 = aVar.j();
        f17347i = iJ5;
        int iJ6 = aVar.j();
        f17348j = iJ6;
        int iJ7 = aVar.j() - 1;
        f17349k = iJ7;
        int i10 = iJ | iJ2 | iJ3;
        f17350l = i10;
        int i11 = iJ2 | iJ5 | iJ6;
        f17351m = i11;
        int i12 = iJ5 | iJ6;
        f17352n = i12;
        int i13 = 2;
        f17353o = new d(iJ7, null, i13, null);
        f17354p = new d(i12, null, i13, null);
        f17355q = new d(iJ, null, i13, null);
        f17356r = new d(iJ2, null, i13, null);
        f17357s = new d(iJ3, null, i13, null);
        f17358t = new d(i10, null, i13, null);
        f17359u = new d(iJ4, null, i13, null);
        f17360v = new d(iJ5, null, i13, null);
        f17361w = new d(iJ6, null, i13, null);
        f17362x = new d(i11, null, i13, null);
        Field[] fields = d.class.getFields();
        m9.t.d(fields, "getFields(...)");
        ArrayList<Field> arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Field field2 : arrayList) {
            Object obj;
            try {
                obj = field2.get(null);
            } catch (IllegalAccessException failure) {
                throw new ExceptionInInitializerError(failure);
            }
            d dVar = obj instanceof d ? (d) obj : null;
            if (dVar != null) {
                int i14 = dVar.f17366b;
                String name = field2.getName();
                m9.t.d(name, "getName(...)");
                c0324a2 = new a.C0324a(i14, name);
            } else {
                c0324a2 = null;
            }
            if (c0324a2 != null) {
                arrayList2.add(c0324a2);
            }
        }
        f17363y = arrayList2;
        Field[] fields2 = d.class.getFields();
        m9.t.d(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList<Field> arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            if (m9.t.a(((Field) obj2).getType(), Integer.TYPE)) {
                arrayList4.add((Field) obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        for (Field field4 : arrayList4) {
            Object obj3;
            try {
                obj3 = field4.get(null);
            } catch (IllegalAccessException failure) {
                throw new ExceptionInInitializerError(failure);
            }
            m9.t.c(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                m9.t.d(name2, "getName(...)");
                c0324a = new a.C0324a(iIntValue, name2);
            } else {
                c0324a = null;
            }
            if (c0324a != null) {
                arrayList5.add(c0324a);
            }
        }
        f17364z = arrayList5;
    }

    public d(int i10, List list) {
        m9.t.e(list, "excludes");
        this.f17365a = list;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i10 &= ~((c) it.next()).a();
        }
        this.f17366b = i10;
    }

    public final boolean a(int i10) {
        return (i10 & this.f17366b) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!m9.t.a(d.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        m9.t.c(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        d dVar = (d) obj;
        return m9.t.a(this.f17365a, dVar.f17365a) && this.f17366b == dVar.f17366b;
    }

    public int hashCode() {
        return (this.f17365a.hashCode() * 31) + this.f17366b;
    }

    public final List l() {
        return this.f17365a;
    }

    public final int m() {
        return this.f17366b;
    }

    public final d n(int i10) {
        int i11 = i10 & this.f17366b;
        if (i11 == 0) {
            return null;
        }
        return new d(i11, this.f17365a);
    }

    public String toString() {
        Object next;
        Iterator it = f17363y.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((a.C0324a) next).a() != this.f17366b);
        a.C0324a c0324a = (a.C0324a) next;
        String strB = c0324a != null ? c0324a.b() : null;
        if (strB == null) {
            List<a.C0324a> list = f17364z;
            ArrayList arrayList = new ArrayList();
            for (a.C0324a c0324a2 : list) {
                String strB2 = a(c0324a2.a()) ? c0324a2.b() : null;
                if (strB2 != null) {
                    arrayList.add(strB2);
                }
            }
            strB = z8.u.k0(arrayList, " | ", null, null, 0, null, null, 62, null);
        }
        return "DescriptorKindFilter(" + strB + ", " + this.f17365a + ')';
    }

    public /* synthetic */ d(int i10, List list, int i11, m9.k kVar) {
        this(i10, (i11 & 2) != 0 ? z8.u.l() : list);
    }
}

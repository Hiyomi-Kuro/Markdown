package a9;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import m9.k;
import m9.t;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Map, Serializable, n9.d {
    public static final a C = new a(null);
    private static final d D;
    private a9.e A;
    private boolean B;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Object[] f808p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Object[] f809q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int[] f810r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int[] f811s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f812t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f813u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f814v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f815w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f816x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private a9.f f817y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private g f818z;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class a {
        public /* synthetic */ a(k kVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int c(int i10) {
            return Integer.highestOneBit(s9.g.e(i10, 1) * 3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int d(int i10) {
            return Integer.numberOfLeadingZeros(i10) + 1;
        }

        public final d e() {
            return d.D;
        }

        private a() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b extends C0011d implements Iterator, n9.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(d dVar) {
            super(dVar);
            t.e(dVar, "map");
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public c next() {
            c();
            if (d() >= f().f813u) {
                throw new NoSuchElementException();
            }
            int iD = d();
            j(iD + 1);
            k(iD);
            c cVar = new c(f(), e());
            h();
            return cVar;
        }

        public final void n(StringBuilder sb2) {
            t.e(sb2, "sb");
            if (d() >= f().f813u) {
                throw new NoSuchElementException();
            }
            int iD = d();
            j(iD + 1);
            k(iD);
            Object obj = f().f808p[e()];
            if (obj == f()) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj);
            }
            sb2.append('=');
            Object[] objArr = f().f809q;
            t.b(objArr);
            Object obj2 = objArr[e()];
            if (obj2 == f()) {
                sb2.append("(this Map)");
            } else {
                sb2.append(obj2);
            }
            h();
        }

        public final int o() {
            if (d() >= f().f813u) {
                throw new NoSuchElementException();
            }
            int iD = d();
            j(iD + 1);
            k(iD);
            Object obj = f().f808p[e()];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = f().f809q;
            t.b(objArr);
            Object obj2 = objArr[e()];
            int iHashCode2 = iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
            h();
            return iHashCode2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c implements Map.Entry, n9.a {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final d f819p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final int f820q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final int f821r;

        public c(d dVar, int i10) {
            t.e(dVar, "map");
            this.f819p = dVar;
            this.f820q = i10;
            this.f821r = dVar.f815w;
        }

        private final void a() {
            if (this.f819p.f815w != this.f821r) {
                throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
            }
        }

        @Override // java.util.Map.Entry
        public boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return t.a(entry.getKey(), getKey()) && t.a(entry.getValue(), getValue());
        }

        @Override // java.util.Map.Entry
        public Object getKey() {
            a();
            return this.f819p.f808p[this.f820q];
        }

        @Override // java.util.Map.Entry
        public Object getValue() {
            a();
            Object[] objArr = this.f819p.f809q;
            t.b(objArr);
            return objArr[this.f820q];
        }

        @Override // java.util.Map.Entry
        public int hashCode() {
            Object key = getKey();
            int iHashCode = key != null ? key.hashCode() : 0;
            Object value = getValue();
            return iHashCode ^ (value != null ? value.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public Object setValue(Object obj) {
            a();
            this.f819p.p();
            Object[] objArrN = this.f819p.n();
            int i10 = this.f820q;
            Object obj2 = objArrN[i10];
            objArrN[i10] = obj;
            return obj2;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(getKey());
            sb2.append('=');
            sb2.append(getValue());
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a9.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static class C0011d {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final d f822p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private int f823q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private int f824r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private int f825s;

        public C0011d(d dVar) {
            t.e(dVar, "map");
            this.f822p = dVar;
            this.f824r = -1;
            this.f825s = dVar.f815w;
            h();
        }

        public final void c() {
            if (this.f822p.f815w != this.f825s) {
                throw new ConcurrentModificationException();
            }
        }

        public final int d() {
            return this.f823q;
        }

        public final int e() {
            return this.f824r;
        }

        public final d f() {
            return this.f822p;
        }

        public final void h() {
            while (this.f823q < this.f822p.f813u) {
                int[] iArr = this.f822p.f810r;
                int i10 = this.f823q;
                if (iArr[i10] >= 0) {
                    return;
                } else {
                    this.f823q = i10 + 1;
                }
            }
        }

        public final boolean hasNext() {
            return this.f823q < this.f822p.f813u;
        }

        public final void j(int i10) {
            this.f823q = i10;
        }

        public final void k(int i10) {
            this.f824r = i10;
        }

        public final void remove() {
            c();
            if (this.f824r == -1) {
                throw new IllegalStateException("Call next() before removing element from the iterator.");
            }
            this.f822p.p();
            this.f822p.O(this.f824r);
            this.f824r = -1;
            this.f825s = this.f822p.f815w;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class e extends C0011d implements Iterator, n9.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(d dVar) {
            super(dVar);
            t.e(dVar, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            c();
            if (d() >= f().f813u) {
                throw new NoSuchElementException();
            }
            int iD = d();
            j(iD + 1);
            k(iD);
            Object obj = f().f808p[e()];
            h();
            return obj;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class f extends C0011d implements Iterator, n9.a {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(d dVar) {
            super(dVar);
            t.e(dVar, "map");
        }

        @Override // java.util.Iterator
        public Object next() {
            c();
            if (d() >= f().f813u) {
                throw new NoSuchElementException();
            }
            int iD = d();
            j(iD + 1);
            k(iD);
            Object[] objArr = f().f809q;
            t.b(objArr);
            Object obj = objArr[e()];
            h();
            return obj;
        }
    }

    static {
        d dVar = new d(0);
        dVar.B = true;
        D = dVar;
    }

    private d(Object[] objArr, Object[] objArr2, int[] iArr, int[] iArr2, int i10, int i11) {
        this.f808p = objArr;
        this.f809q = objArr2;
        this.f810r = iArr;
        this.f811s = iArr2;
        this.f812t = i10;
        this.f813u = i11;
        this.f814v = C.d(C());
    }

    private final int C() {
        return this.f811s.length;
    }

    private final int G(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f814v;
    }

    private final boolean I(Collection collection) {
        boolean z10 = false;
        if (collection.isEmpty()) {
            return false;
        }
        w(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (J((Map.Entry) it.next())) {
                z10 = true;
            }
        }
        return z10;
    }

    private final boolean J(Map.Entry entry) {
        int iM = m(entry.getKey());
        Object[] objArrN = n();
        if (iM >= 0) {
            objArrN[iM] = entry.getValue();
            return true;
        }
        int i10 = (-iM) - 1;
        if (t.a(entry.getValue(), objArrN[i10])) {
            return false;
        }
        objArrN[i10] = entry.getValue();
        return true;
    }

    private final boolean K(int i10) {
        int iG = G(this.f808p[i10]);
        int i11 = this.f812t;
        while (true) {
            int[] iArr = this.f811s;
            if (iArr[iG] == 0) {
                iArr[iG] = i10 + 1;
                this.f810r[i10] = iG;
                return true;
            }
            i11--;
            if (i11 < 0) {
                return false;
            }
            iG = iG == 0 ? C() - 1 : iG - 1;
        }
    }

    private final void L() {
        this.f815w++;
    }

    private final void M(int i10) {
        L();
        int i11 = 0;
        if (this.f813u > size()) {
            r(false);
        }
        this.f811s = new int[i10];
        this.f814v = C.d(i10);
        while (i11 < this.f813u) {
            int i12 = i11 + 1;
            if (!K(i11)) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            i11 = i12;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O(int i10) {
        a9.c.f(this.f808p, i10);
        Object[] objArr = this.f809q;
        if (objArr != null) {
            a9.c.f(objArr, i10);
        }
        P(this.f810r[i10]);
        this.f810r[i10] = -1;
        this.f816x = size() - 1;
        L();
    }

    private final void P(int i10) {
        int iH = s9.g.h(this.f812t * 2, C() / 2);
        int i11 = 0;
        int i12 = i10;
        do {
            i10 = i10 == 0 ? C() - 1 : i10 - 1;
            i11++;
            if (i11 > this.f812t) {
                this.f811s[i12] = 0;
                return;
            }
            int[] iArr = this.f811s;
            int i13 = iArr[i10];
            if (i13 == 0) {
                iArr[i12] = 0;
                return;
            }
            if (i13 < 0) {
                iArr[i12] = -1;
            } else {
                int i14 = i13 - 1;
                if (((G(this.f808p[i14]) - i10) & (C() - 1)) >= i11) {
                    this.f811s[i12] = i13;
                    this.f810r[i14] = i12;
                }
                iH--;
            }
            i12 = i10;
            i11 = 0;
            iH--;
        } while (iH >= 0);
        this.f811s[i12] = -1;
    }

    private final boolean S(int i10) {
        int iA = A();
        int i11 = this.f813u;
        int i12 = iA - i11;
        int size = i11 - size();
        return i12 < i10 && i12 + size >= i10 && size >= A() / 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object[] n() {
        Object[] objArr = this.f809q;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArrD = a9.c.d(A());
        this.f809q = objArrD;
        return objArrD;
    }

    private final void r(boolean z10) {
        int i10;
        Object[] objArr = this.f809q;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.f813u;
            if (i11 >= i10) {
                break;
            }
            int[] iArr = this.f810r;
            int i13 = iArr[i11];
            if (i13 >= 0) {
                Object[] objArr2 = this.f808p;
                objArr2[i12] = objArr2[i11];
                if (objArr != null) {
                    objArr[i12] = objArr[i11];
                }
                if (z10) {
                    iArr[i12] = i13;
                    this.f811s[i13] = i12 + 1;
                }
                i12++;
            }
            i11++;
        }
        a9.c.g(this.f808p, i12, i10);
        if (objArr != null) {
            a9.c.g(objArr, i12, this.f813u);
        }
        this.f813u = i12;
    }

    private final boolean u(Map map) {
        return size() == map.size() && s(map.entrySet());
    }

    private final void v(int i10) {
        if (i10 < 0) {
            throw new OutOfMemoryError();
        }
        if (i10 > A()) {
            int iE = z8.d.f24319p.e(A(), i10);
            this.f808p = a9.c.e(this.f808p, iE);
            Object[] objArr = this.f809q;
            this.f809q = objArr != null ? a9.c.e(objArr, iE) : null;
            int[] iArrCopyOf = Arrays.copyOf(this.f810r, iE);
            t.d(iArrCopyOf, "copyOf(...)");
            this.f810r = iArrCopyOf;
            int iC = C.c(iE);
            if (iC > C()) {
                M(iC);
            }
        }
    }

    private final void w(int i10) {
        if (S(i10)) {
            r(true);
        } else {
            v(this.f813u + i10);
        }
    }

    private final int y(Object obj) {
        int iG = G(obj);
        int i10 = this.f812t;
        while (true) {
            int i11 = this.f811s[iG];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (t.a(this.f808p[i12], obj)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            iG = iG == 0 ? C() - 1 : iG - 1;
        }
    }

    private final int z(Object obj) {
        int i10 = this.f813u;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.f810r[i10] >= 0) {
                Object[] objArr = this.f809q;
                t.b(objArr);
                if (t.a(objArr[i10], obj)) {
                    return i10;
                }
            }
        }
    }

    public final int A() {
        return this.f808p.length;
    }

    public Set B() {
        a9.e eVar = this.A;
        if (eVar != null) {
            return eVar;
        }
        a9.e eVar2 = new a9.e(this);
        this.A = eVar2;
        return eVar2;
    }

    public Set D() {
        a9.f fVar = this.f817y;
        if (fVar != null) {
            return fVar;
        }
        a9.f fVar2 = new a9.f(this);
        this.f817y = fVar2;
        return fVar2;
    }

    public int E() {
        return this.f816x;
    }

    public Collection F() {
        g gVar = this.f818z;
        if (gVar != null) {
            return gVar;
        }
        g gVar2 = new g(this);
        this.f818z = gVar2;
        return gVar2;
    }

    public final e H() {
        return new e(this);
    }

    public final boolean N(Map.Entry entry) {
        t.e(entry, "entry");
        p();
        int iY = y(entry.getKey());
        if (iY < 0) {
            return false;
        }
        Object[] objArr = this.f809q;
        t.b(objArr);
        if (!t.a(objArr[iY], entry.getValue())) {
            return false;
        }
        O(iY);
        return true;
    }

    public final boolean Q(Object obj) {
        p();
        int iY = y(obj);
        if (iY < 0) {
            return false;
        }
        O(iY);
        return true;
    }

    public final boolean R(Object obj) {
        p();
        int iZ = z(obj);
        if (iZ < 0) {
            return false;
        }
        O(iZ);
        return true;
    }

    public final f T() {
        return new f(this);
    }

    @Override // java.util.Map
    public void clear() {
        p();
        int i10 = this.f813u - 1;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.f810r;
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    this.f811s[i12] = 0;
                    iArr[i11] = -1;
                }
                if (i11 == i10) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        a9.c.g(this.f808p, 0, this.f813u);
        Object[] objArr = this.f809q;
        if (objArr != null) {
            a9.c.g(objArr, 0, this.f813u);
        }
        this.f816x = 0;
        this.f813u = 0;
        L();
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return y(obj) >= 0;
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        return z(obj) >= 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set entrySet() {
        return B();
    }

    @Override // java.util.Map
    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof Map) && u((Map) obj);
        }
        return true;
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        int iY = y(obj);
        if (iY < 0) {
            return null;
        }
        Object[] objArr = this.f809q;
        t.b(objArr);
        return objArr[iY];
    }

    @Override // java.util.Map
    public int hashCode() {
        b bVarX = x();
        int iO = 0;
        while (bVarX.hasNext()) {
            iO += bVarX.o();
        }
        return iO;
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public final /* bridge */ Set keySet() {
        return D();
    }

    public final int m(Object obj) {
        p();
        while (true) {
            int iG = G(obj);
            int iH = s9.g.h(this.f812t * 2, C() / 2);
            int i10 = 0;
            while (true) {
                int i11 = this.f811s[iG];
                if (i11 <= 0) {
                    if (this.f813u >= A()) {
                        w(1);
                        break;
                    }
                    int i12 = this.f813u;
                    int i13 = i12 + 1;
                    this.f813u = i13;
                    this.f808p[i12] = obj;
                    this.f810r[i12] = iG;
                    this.f811s[iG] = i13;
                    this.f816x = size() + 1;
                    L();
                    if (i10 > this.f812t) {
                        this.f812t = i10;
                    }
                    return i12;
                }
                if (t.a(this.f808p[i11 - 1], obj)) {
                    return -i11;
                }
                i10++;
                if (i10 > iH) {
                    M(C() * 2);
                    break;
                }
                iG = iG == 0 ? C() - 1 : iG - 1;
            }
        }
    }

    public final Map o() {
        p();
        this.B = true;
        if (size() > 0) {
            return this;
        }
        d dVar = D;
        t.c(dVar, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return dVar;
    }

    public final void p() {
        if (this.B) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        p();
        int iM = m(obj);
        Object[] objArrN = n();
        if (iM >= 0) {
            objArrN[iM] = obj2;
            return null;
        }
        int i10 = (-iM) - 1;
        Object obj3 = objArrN[i10];
        objArrN[i10] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public void putAll(Map map) {
        t.e(map, "from");
        p();
        I(map.entrySet());
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        p();
        int iY = y(obj);
        if (iY < 0) {
            return null;
        }
        Object[] objArr = this.f809q;
        t.b(objArr);
        Object obj2 = objArr[iY];
        O(iY);
        return obj2;
    }

    public final boolean s(Collection collection) {
        t.e(collection, "m");
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    if (!t((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final /* bridge */ int size() {
        return E();
    }

    public final boolean t(Map.Entry entry) {
        t.e(entry, "entry");
        int iY = y(entry.getKey());
        if (iY < 0) {
            return false;
        }
        Object[] objArr = this.f809q;
        t.b(objArr);
        return t.a(objArr[iY], entry.getValue());
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder((size() * 3) + 2);
        sb2.append("{");
        b bVarX = x();
        int i10 = 0;
        while (bVarX.hasNext()) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            bVarX.n(sb2);
            i10++;
        }
        sb2.append("}");
        String string = sb2.toString();
        t.d(string, "toString(...)");
        return string;
    }

    @Override // java.util.Map
    public final /* bridge */ Collection values() {
        return F();
    }

    public final b x() {
        return new b(this);
    }

    public d() {
        this(8);
    }

    public d(int i10) {
        this(a9.c.d(i10), null, new int[i10], new int[C.c(i10)], 2, 0);
    }
}

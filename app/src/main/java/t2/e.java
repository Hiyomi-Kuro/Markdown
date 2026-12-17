package t2;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements CharSequence {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final c f19156t = new c(null);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final g1.k f19157u = a2.L0();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final List f19158p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final String f19159q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final List f19160r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List f19161s;

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public interface a {
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class c {
        public /* synthetic */ c(m9.k kVar) {
            this();
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: t2.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class C0350e implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return b9.a.d(Integer.valueOf(((d) obj).h()), Integer.valueOf(((d) obj2).h()));
        }
    }

    public e(List list, String str) {
        ArrayList arrayList;
        ArrayList arrayList2;
        this.f19158p = list;
        this.f19159q = str;
        if (list != null) {
            int size = list.size();
            arrayList = null;
            arrayList2 = null;
            for (int i10 = 0; i10 < size; i10++) {
                d dVar = (d) list.get(i10);
                if (dVar.g() instanceof i2) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    m9.t.c(dVar, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.SpanStyle>");
                    arrayList.add(dVar);
                } else if (dVar.g() instanceof c0) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    m9.t.c(dVar, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.ParagraphStyle>");
                    arrayList2.add(dVar);
                }
            }
        } else {
            arrayList = null;
            arrayList2 = null;
        }
        this.f19160r = arrayList;
        this.f19161s = arrayList2;
        List listC0 = arrayList2 != null ? z8.u.C0(arrayList2, new C0350e()) : null;
        if (listC0 == null || listC0.isEmpty()) {
            return;
        }
        p.e0 e0VarB = p.l.b(((d) z8.u.b0(listC0)).f());
        int size2 = listC0.size();
        for (int i11 = 1; i11 < size2; i11++) {
            d dVar2 = (d) listC0.get(i11);
            while (e0VarB.f15315b != 0) {
                int iG = e0VarB.g();
                if (dVar2.h() < iG) {
                    if (!(dVar2.f() <= iG)) {
                        __nativeprobe.T2ErrorBridge.illegalArgument("Paragraph overlap not allowed, end " + dVar2.f() + " should be less than or equal to " + iG);
                        break;
                    }
                    break;
                }
                e0VarB.m(e0VarB.f15315b - 1);
            }
            e0VarB.i(dVar2.f());
        }
    }

    public char a(int i10) {
        return this.f19159q.charAt(i10);
    }

    public final List b() {
        return this.f19158p;
    }

    public int c() {
        return this.f19159q.length();
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ char charAt(int i10) {
        return a(i10);
    }

    public final List d(int i10, int i11) {
        List listL;
        List list = this.f19158p;
        if (list != null) {
            listL = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                d dVar = (d) obj;
                if ((dVar.g() instanceof j) && g.j(i10, i11, dVar.h(), dVar.f())) {
                    listL.add(obj);
                }
            }
        } else {
            listL = z8.u.l();
        }
        m9.t.c(listL, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.LinkAnnotation>>");
        return listL;
    }

    public final List e() {
        return this.f19161s;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return m9.t.a(this.f19159q, eVar.f19159q) && m9.t.a(this.f19158p, eVar.f19158p);
    }

    public final List f() {
        List list = this.f19160r;
        return list == null ? z8.u.l() : list;
    }

    public final List g() {
        return this.f19160r;
    }

    public final String h() {
        return this.f19159q;
    }

    public int hashCode() {
        int iHashCode = this.f19159q.hashCode() * 31;
        List list = this.f19158p;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final List i(int i10, int i11) {
        List listL;
        List list = this.f19158p;
        if (list != null) {
            listL = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                d dVar = (d) obj;
                if ((dVar.g() instanceof z2) && g.j(i10, i11, dVar.h(), dVar.f())) {
                    listL.add(obj);
                }
            }
        } else {
            listL = z8.u.l();
        }
        m9.t.c(listL, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.TtsAnnotation>>");
        return listL;
    }

    public final List j(int i10, int i11) {
        List listL;
        List list = this.f19158p;
        if (list != null) {
            listL = new ArrayList(list.size());
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                Object obj = list.get(i12);
                d dVar = (d) obj;
                if ((dVar.g() instanceof __NativeAlias_a3_2a5bd0) && g.j(i10, i11, dVar.h(), dVar.f())) {
                    listL.add(obj);
                }
            }
        } else {
            listL = z8.u.l();
        }
        m9.t.c(listL, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString.Range<androidx.compose.ui.text.UrlAnnotation>>");
        return listL;
    }

    public final boolean k(e eVar) {
        return m9.t.a(this.f19158p, eVar.f19158p);
    }

    public final boolean l(int i10, int i11) {
        List list = this.f19158p;
        if (list != null) {
            int size = list.size();
            for (int i12 = 0; i12 < size; i12++) {
                d dVar = (d) list.get(i12);
                if ((dVar.g() instanceof j) && g.j(i10, i11, dVar.h(), dVar.f())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.lang.CharSequence
    public final /* bridge */ int length() {
        return c();
    }

    public final e m(e eVar) {
        b bVar = new b(this);
        bVar.e(eVar);
        return bVar.g();
    }

    @Override // java.lang.CharSequence
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public e subSequence(int i10, int i11) {
        if (!(i10 <= i11)) {
            __nativeprobe.T2ErrorBridge.illegalArgument("start (" + i10 + ") should be less or equal to end (" + i11 + ')');
        }
        if (i10 == 0 && i11 == this.f19159q.length()) {
            return this;
        }
        String strSubstring = this.f19159q.substring(i10, i11);
        m9.t.d(strSubstring, "substring(...)");
        return new e(g.g(this.f19158p, i10, i11), strSubstring);
    }

    public final e o(long j10) {
        return subSequence(t2.v2.l(j10), t2.v2.k(j10));
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f19159q;
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f19173a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f19174b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f19175c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f19176d;

        public d(Object obj, int i10, int i11, String str) {
            this.f19173a = obj;
            this.f19174b = i10;
            this.f19175c = i11;
            this.f19176d = str;
            if (i10 <= i11) {
                return;
            }
            __nativeprobe.T2ErrorBridge.illegalArgument("Reversed range is not supported");
        }

        public static /* synthetic */ d e(d dVar, Object obj, int i10, int i11, String str, int i12, Object obj2) {
            if ((i12 & 1) != 0) {
                obj = dVar.f19173a;
            }
            if ((i12 & 2) != 0) {
                i10 = dVar.f19174b;
            }
            if ((i12 & 4) != 0) {
                i11 = dVar.f19175c;
            }
            if ((i12 & 8) != 0) {
                str = dVar.f19176d;
            }
            return dVar.d(obj, i10, i11, str);
        }

        public final Object a() {
            return this.f19173a;
        }

        public final int b() {
            return this.f19174b;
        }

        public final int c() {
            return this.f19175c;
        }

        public final d d(Object obj, int i10, int i11, String str) {
            return new d(obj, i10, i11, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return m9.t.a(this.f19173a, dVar.f19173a) && this.f19174b == dVar.f19174b && this.f19175c == dVar.f19175c && m9.t.a(this.f19176d, dVar.f19176d);
        }

        public final int f() {
            return this.f19175c;
        }

        public final Object g() {
            return this.f19173a;
        }

        public final int h() {
            return this.f19174b;
        }

        public int hashCode() {
            Object obj = this.f19173a;
            return ((((((obj == null ? 0 : obj.hashCode()) * 31) + this.f19174b) * 31) + this.f19175c) * 31) + this.f19176d.hashCode();
        }

        public final String i() {
            return this.f19176d;
        }

        public String toString() {
            return "Range(item=" + this.f19173a + ", start=" + this.f19174b + ", end=" + this.f19175c + ", tag=" + this.f19176d + ')';
        }

        public d(Object obj, int i10, int i11) {
            this(obj, i10, i11, "");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
    public static final class b implements Appendable {

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final StringBuilder f19162p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final List f19163q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final List f19164r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final a f19165s;

        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final b f19166a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final List f19167b = new ArrayList();

            public a(b bVar) {
                this.f19166a = bVar;
            }
        }

        public b(int i10) {
            this.f19162p = new StringBuilder(i10);
            this.f19163q = new ArrayList();
            this.f19164r = new ArrayList();
            this.f19165s = new a(this);
        }

        public final void a(i2 i2Var, int i10, int i11) {
            this.f19164r.add(new C0349b(i2Var, i10, i11, null, 8, null));
        }

        @Override // java.lang.Appendable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public b append(char c10) {
            this.f19162p.append(c10);
            return this;
        }

        @Override // java.lang.Appendable
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public b append(CharSequence charSequence) {
            if (charSequence instanceof e) {
                e((e) charSequence);
                return this;
            }
            this.f19162p.append(charSequence);
            return this;
        }

        @Override // java.lang.Appendable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public b append(CharSequence charSequence, int i10, int i11) {
            if (charSequence instanceof e) {
                f((e) charSequence, i10, i11);
                return this;
            }
            this.f19162p.append(charSequence, i10, i11);
            return this;
        }

        public final void e(e eVar) {
            int length = this.f19162p.length();
            this.f19162p.append(eVar.h());
            List listB = eVar.b();
            if (listB != null) {
                int size = listB.size();
                for (int i10 = 0; i10 < size; i10++) {
                    d dVar = (d) listB.get(i10);
                    this.f19164r.add(new C0349b(dVar.g(), dVar.h() + length, dVar.f() + length, dVar.i()));
                }
            }
        }

        public final void f(e eVar, int i10, int i11) {
            int length = this.f19162p.length();
            this.f19162p.append((CharSequence) eVar.h(), i10, i11);
            List listI = g.i(eVar, i10, i11, null, 4, null);
            if (listI != null) {
                int size = listI.size();
                for (int i12 = 0; i12 < size; i12++) {
                    d dVar = (d) listI.get(i12);
                    this.f19164r.add(new C0349b(dVar.g(), dVar.h() + length, dVar.f() + length, dVar.i()));
                }
            }
        }

        public final e g() {
            String string = this.f19162p.toString();
            List list = this.f19164r;
            ArrayList arrayList = new ArrayList(list.size());
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(((C0349b) list.get(i10)).a(this.f19162p.length()));
            }
            return new e(string, arrayList);
        }

        /* JADX INFO: renamed from: t2.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
        private static final class C0349b {

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public static final a f19168e = new a(null);

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Object f19169a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f19170b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f19171c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final String f19172d;

            /* JADX INFO: renamed from: t2.e$b$b$a */
            /* JADX INFO: compiled from: r8-map-id-e97bd7f18ab90a4271a9c42251e1e890c2db1d341af678596cff9e0c1a59f872 */
            public static final class a {
                public /* synthetic */ a(m9.k kVar) {
                    this();
                }

                private a() {
                }
            }

            public C0349b(Object obj, int i10, int i11, String str) {
                this.f19169a = obj;
                this.f19170b = i10;
                this.f19171c = i11;
                this.f19172d = str;
            }

            public final d a(int i10) {
                int i11 = this.f19171c;
                if (i11 != Integer.MIN_VALUE) {
                    i10 = i11;
                }
                if (!(i10 != Integer.MIN_VALUE)) {
                    __nativeprobe.T2ErrorBridge.illegalState("Item.end should be set first");
                }
                return new d(this.f19169a, this.f19170b, i10, this.f19172d);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0349b)) {
                    return false;
                }
                C0349b c0349b = (C0349b) obj;
                return m9.t.a(this.f19169a, c0349b.f19169a) && this.f19170b == c0349b.f19170b && this.f19171c == c0349b.f19171c && m9.t.a(this.f19172d, c0349b.f19172d);
            }

            public int hashCode() {
                Object obj = this.f19169a;
                return ((((((obj == null ? 0 : obj.hashCode()) * 31) + this.f19170b) * 31) + this.f19171c) * 31) + this.f19172d.hashCode();
            }

            public String toString() {
                return "MutableRange(item=" + this.f19169a + ", start=" + this.f19170b + ", end=" + this.f19171c + ", tag=" + this.f19172d + ')';
            }

            public /* synthetic */ C0349b(Object obj, int i10, int i11, String str, int i12, m9.k kVar) {
                this(obj, i10, (i12 & 4) != 0 ? IntCompanionObject.MIN_VALUE : i11, (i12 & 8) != 0 ? "" : str);
            }
        }

        public /* synthetic */ b(int i10, int i11, m9.k kVar) {
            this((i11 & 1) != 0 ? 16 : i10);
        }

        public b(e eVar) {
            this(0, 1, null);
            e(eVar);
        }
    }

    public /* synthetic */ e(String str, List list, List list2, int i10, m9.k kVar) {
        this(str, (i10 & 2) != 0 ? z8.u.l() : list, (i10 & 4) != 0 ? z8.u.l() : list2);
    }

    public e(String str, List list, List list2) {
        this(g.e(list, list2), str);
    }

    public /* synthetic */ e(String str, List list, int i10, m9.k kVar) {
        this(str, (i10 & 2) != 0 ? z8.u.l() : list);
    }

    public e(String str, List list) {
        this(list.isEmpty() ? null : list, str);
    }
}
